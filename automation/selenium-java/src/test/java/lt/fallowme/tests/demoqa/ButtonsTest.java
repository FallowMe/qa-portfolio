package lt.fallowme.tests.demoqa;

import lt.fallowme.base.TestBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ButtonsTest extends TestBase {
    @BeforeEach
    void openButtonsPage() {
        driver.get("https://demoqa.com/buttons");
        installMouseProbe();
    }

    @Test
    void singleClickShowsMessage() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Click Me']"))).click();
        assertEquals("You have done a dynamic click", message("dynamicClickMessage"));
    }

    @Test
    void doubleClickShowsMessage() {
        try {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(By.id("doubleClickBtn")));
            recordButtonState("before double click", "doubleClickBtn");
            new Actions(driver).doubleClick(button).perform();
            recordButtonState("after double click", "doubleClickBtn");
            assertEquals("You have done a double click", message("doubleClickMessage"));
        } finally {
            recordButtonState("after verification", "doubleClickBtn");
        }
    }

    @Test
    void rightClickShowsMessage() {
        try {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(By.id("rightClickBtn")));
            recordButtonState("before right click", "rightClickBtn");
            new Actions(driver).contextClick(button).perform();
            recordButtonState("after right click", "rightClickBtn");
            assertEquals("You have done a right click", message("rightClickMessage"));
        } finally {
            recordButtonState("after verification", "rightClickBtn");
        }
    }

    private void installMouseProbe() {
        try {
            ((JavascriptExecutor) driver).executeScript("""
                    if (location.origin !== 'https://demoqa.com' || location.pathname !== '/buttons'
                            || location.search || location.hash) return;
                    const events = [];
                    window.__qaPortfolioMouseEvents = events;
                    for (const type of ['pointerdown', 'pointerup', 'mousedown', 'mouseup',
                            'click', 'dblclick', 'contextmenu']) {
                        document.addEventListener(type, event => {
                            const target = event.target;
                            events.push({type: event.type, tag: target.tagName, id: target.id,
                                x: event.clientX, y: event.clientY, button: event.button,
                                detail: event.detail, trusted: event.isTrusted});
                            if (events.length > 50) events.shift();
                        }, {capture: true, passive: true});
                    }
                    """);
        } catch (RuntimeException error) {
            diagnosticNotes.add("Mouse event probe unavailable: " + error.getClass().getSimpleName());
        }
    }

    private void recordButtonState(String phase, String id) {
        try {
            Object state = ((JavascriptExecutor) driver).executeScript("""
                    if (location.origin !== 'https://demoqa.com' || location.pathname !== '/buttons'
                            || location.search || location.hash) return 'probe omitted (unexpected URL)';
                    const button = document.getElementById(arguments[0]);
                    const events = window.__qaPortfolioMouseEvents || [];
                    const viewport = {width: innerWidth, height: innerHeight,
                        scrollX: scrollX, scrollY: scrollY, devicePixelRatio: devicePixelRatio};
                    const describe = element => element ? {tag: element.tagName,
                        id: element.id, classes: element.getAttribute('class')} : null;
                    if (!button) return JSON.stringify({button: null, viewport, events});
                    const rect = button.getBoundingClientRect();
                    const left = Math.max(0, rect.left), right = Math.min(innerWidth, rect.right);
                    const top = Math.max(0, rect.top), bottom = Math.min(innerHeight, rect.bottom);
                    const center = right > left && bottom > top
                        ? {x: Math.floor((left + right) / 2), y: Math.floor((top + bottom) / 2)} : null;
                    const hit = center ? document.elementFromPoint(center.x, center.y) : null;
                    const style = getComputedStyle(button);
                    return JSON.stringify({viewport, button: describe(button),
                        bounds: {x: rect.x, y: rect.y, width: rect.width, height: rect.height},
                        center, hit: describe(hit), hitIsButton: !!hit && button.contains(hit),
                        display: style.display, visibility: style.visibility,
                        pointerEvents: style.pointerEvents, disabled: button.disabled, events});
                    """, id);
            diagnosticNotes.add(phase + ": " + state);
        } catch (RuntimeException error) {
            diagnosticNotes.add(phase + " probe unavailable: " + error.getClass().getSimpleName());
        }
    }

    private String message(String id) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id))).getText();
    }
}
