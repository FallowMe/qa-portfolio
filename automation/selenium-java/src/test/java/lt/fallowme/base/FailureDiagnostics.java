package lt.fallowme.base;

import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.LifecycleMethodExecutionExceptionHandler;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

/** Best-effort failure evidence, captured before the browser is closed. */
public final class FailureDiagnostics implements TestExecutionExceptionHandler,
        LifecycleMethodExecutionExceptionHandler {

    @Override
    public void handleTestExecutionException(ExtensionContext context, Throwable failure)
            throws Throwable {
        captureAndRethrow(context, failure, "test");
    }

    @Override
    public void handleBeforeEachMethodExecutionException(ExtensionContext context, Throwable failure)
            throws Throwable {
        captureAndRethrow(context, failure, "beforeEach");
    }

    private void captureAndRethrow(ExtensionContext context, Throwable failure, String phase)
            throws Throwable {
        try {
            capture(context, failure, phase);
        } catch (Exception diagnosticError) {
            System.err.println("Failure diagnostics unavailable: "
                    + diagnosticError.getClass().getSimpleName());
        } finally {
            // Never replace, swallow or retry the original test failure.
            throw failure;
        }
    }

    private void capture(ExtensionContext context, Throwable failure, String phase) throws IOException {
        if (!(context.getRequiredTestInstance() instanceof TestBase base)) {
            return;
        }
        Path root = Files.createDirectories(Path.of("target", "failure-diagnostics"));
        String method = context.getTestMethod().map(Method::getName).orElse("setup");
        String prefix = (context.getRequiredTestClass().getSimpleName() + "-" + method + "-")
                .replaceAll("[^A-Za-z0-9._-]", "_");
        Path directory = Files.createTempDirectory(root, prefix);
        List<String> info = new ArrayList<>();
        info.add("time.utc=" + Instant.now());
        info.add("test=" + context.getRequiredTestClass().getName() + "." + method);
        info.add("phase=" + phase);
        info.add("exception=" + failure.getClass().getName());
        info.add("os=" + System.getProperty("os.name"));
        info.add("java=" + System.getProperty("java.version"));
        info.add("headless=" + System.getProperty("headless", "true"));
        WebDriver driver = base.driver;
        if (driver == null) {
            info.add("browser=unavailable");
        } else {
            attempt(info, "browser capabilities", () -> {
                if (driver instanceof RemoteWebDriver remote) {
                    Capabilities caps = remote.getCapabilities();
                    info.add("browser=" + caps.getBrowserName());
                    info.add("browser.version=" + caps.getBrowserVersion());
                    info.add("platform=" + caps.getPlatformName());
                }
            });
            // Only public DemoQA exercise pages may have raw page evidence uploaded.
            // Custom OpenCart URLs and other hosts receive metadata only, not raw content.
            attempt(info, "page evidence", () -> {
                URI url = URI.create(driver.getCurrentUrl());
                if (!isDemoQaExercise(url)) {
                    info.add("url=" + safeNonDemoQaUrl(url));
                    info.add("page.rawEvidence=omitted (not an allowlisted DemoQA exercise)");
                    return;
                }
                info.add("url=" + url.getScheme() + "://" + url.getHost() + url.getPath());
                info.add("page.rawEvidence=public DemoQA exercise; review before sharing");
                attempt(info, "screenshot", () -> {
                    if (driver instanceof TakesScreenshot screenshot) {
                        Files.write(directory.resolve("screenshot.png"),
                                screenshot.getScreenshotAs(OutputType.BYTES));
                    } else {
                        info.add("screenshot=unsupported");
                    }
                });
                attempt(info, "page source", () -> Files.writeString(directory.resolve("page.html"),
                        driver.getPageSource(), StandardCharsets.UTF_8));
            });
        }
        info.addAll(base.diagnosticNotes);
        Files.writeString(directory.resolve("diagnostics.txt"),
                String.join(System.lineSeparator(), info) + System.lineSeparator(), StandardCharsets.UTF_8);
        System.out.println("Failure diagnostics: " + directory);
    }

    private static boolean isDemoQaExercise(URI url) {
        return "https".equalsIgnoreCase(url.getScheme())
                && "demoqa.com".equalsIgnoreCase(url.getHost())
                && url.getRawUserInfo() == null
                && (url.getPort() == -1 || url.getPort() == 443)
                && url.getRawQuery() == null
                && url.getRawFragment() == null
                && List.of("/buttons", "/dynamic-properties", "/progress-bar").contains(url.getPath());
    }

    private static String safeNonDemoQaUrl(URI url) {
        // Record only a known public OpenCart path/route; never echo arbitrary URLs or tokens.
        if ("https".equalsIgnoreCase(url.getScheme())
                && "opencart.abstracta.us".equalsIgnoreCase(url.getHost())
                && url.getRawUserInfo() == null
                && (url.getPort() == -1 || url.getPort() == 443)) {
            if ("/".equals(url.getPath())) {
                return "https://opencart.abstracta.us/";
            }
            if ("/index.php".equals(url.getPath())) {
                String query = url.getRawQuery();
                if (query != null && query.matches("route=(account/(login|register|account|success|logout)|common/home)")) {
                    return "https://opencart.abstracta.us/index.php?" + query;
                }
                return "https://opencart.abstracta.us/index.php";
            }
        }
        return "omitted (unknown or non-allowlisted URL)";
    }

    private static void attempt(List<String> info, String name, Capture action) {
        try {
            action.run();
        } catch (Exception error) {
            info.add(name + " unavailable: " + error.getClass().getSimpleName());
        }
    }

    @FunctionalInterface
    private interface Capture {
        void run() throws IOException;
    }
}
