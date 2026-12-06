# Test execution record

## Local validation — 2026-12-06 (Europe/Vilnius)

| Run | Source identity | Tests | Passed | Failures | Errors | Skipped | Maven result |
| --- | --- | ---: | ---: | ---: | ---: | ---: | ---: | --- |
| Baseline, 12:17:22 +02:00 | `d9cf7078d8d8c4e95ba699ec5d5fa83585a652af` (HEAD verified before edits) | 11 | 8 | 0 | 3 | 0 | BUILD FAILURE |
| After registration confirmation fix, 13:12:41 +02:00 | Local feature branch, uncommitted changes based on `d9cf7078` | 11 | 11 | 0 | 0 | 0 | BUILD SUCCESS |
| After remaining improvements, 13:35:53 +02:00 | Local feature branch, uncommitted changes based on `d9cf7078` | 11 | 11 | 0 | 0 | 0 | BUILD SUCCESS |

The baseline compiled 13 Java files (release 21). OC-01, OC-03 and OC-04 timed out waiting for an `h1` containing `Your Account Has Been Created!`. The two login tests stopped during account fixture setup, before the login assertions. All seven DemoQA tests and OC-02 passed.

Debugging confirmed the successful registration URL (`route=account/success`), the actual document title, two `h1` values (`Your Store`, `Account`), and the confirmation message located by `#content p`. The test was incorrectly treating the document title as a heading. The fix checks the visible message, document title and success URL in a shared assertion helper. A targeted JUnit run passed (1/1), followed by the full Maven run (11/11).

Environment reported in baseline logs: Windows 10, IntelliJ IDEA 2026.2.2, Java 26.0.2.1, release 21, Selenium 4.51.0, Chrome 158.0.8127.91, ChromeDriver 158.0.8127.107, Surefire 3.5.4. The Maven goal was `test` using IntelliJ's bundled Maven and the default headless configuration. The CDP 158/155 mismatch warning appeared in both runs and did not prevent the second run passing. The full runs took 2:14 and 1:11 respectively; the first also downloaded dependencies.

### Final local regression and repeat checks

After applying the remaining improvements, Maven compiled 13 Java files (release 21) and all 11 tests passed in 1:13. Per-class results: ButtonsTest 3/3 (10.20 s), DynamicPropertiesTest 3/3 (20.93 s), ProgressBarTest 1/1 (12.21 s), LoginTest 3/3 (18.96 s), RegisterTest 1/1 (5.290 s). The CDP 158/155 warning persisted without preventing success.

DynamicPropertiesTest also passed two additional documented IntelliJ JUnit runs (3/3 each, 24.739 s and 23.498 s; process exit code 0). Including the final Maven run, 9/9 test executions passed across three documented runs. No instability was observed in this sample; this does not establish that the tests are never flaky. Another successful run was reported by the tester but no screenshot was retained; it is not included in the documented count.

See the [local validation summary](../evidence/validation-summary-2026-12-06.txt). Results are based on supplied Maven output and IntelliJ screenshots. The final tested working tree was not committed and its exact source fingerprint was not captured at execution time. **CI execution remains unverified.**

## Historical validation — 2026-11-09

**Validation date:** 2026-11-09 (Europe/Vilnius).

## Result

Source compilation succeeded. Maven discovered all 11 tests, but live browser validation is **blocked by the execution environment**. No application test is claimed as passed, and no application defect is inferred from the setup errors.

| Check | Result |
| --- | --- |
| Java compilation | PASS: 13 source files compiled with release 21 |
| Maven/JUnit discovery | 11 tests discovered across five test classes |
| First live attempt: Selenium Manager | 11 setup errors; driver metadata download unavailable |
| Second live attempt: explicit matching ChromeDriver | 11 setup errors; Chromium could not start because the container denied a socket operation |
| Verified application assertions | None; both attempts stopped in browser setup |
| Current scenario status | All OC-01–OC-04 and DQ-01–DQ-07 are implemented; live verification blocked |

The two attempts were environment checks on the same 11 tests, not 22 different tests. Surefire reported 0 assertion failures and 11 errors for each attempt; this is not a passing run.

## Environment

| Item | Version / configuration |
| --- | --- |
| OS | Linux x86_64 container |
| JDK | Microsoft OpenJDK 21.0.13.0.2 |
| Maven | 3.9.9 |
| Selenium | 4.51.0 |
| JUnit Jupiter | 6.1.3 |
| Surefire | 3.5.4 |
| Chromium | 156.0.8078.79 |
| Explicit ChromeDriver | 156.0.8078.80 (same 156.0.8078 build family) |
| Browser mode | Headless; isolated-container no-sandbox option enabled for the attempted run |

Dependency resolution required the execution environment's proxy and system Java trust store. These local settings and temporary executable paths are not part of the repository.

## Commands

Portable project commands:

```bash
mvn test-compile
mvn test
```

For the second attempt a matching local driver and browser binary were supplied through `webdriver.chrome.driver` and `chrome.binary`, with `chrome.noSandbox=true`. The final browser startup error was:

```text
SessionNotCreatedException: Chrome instance exited
socket() failed: Operation not permitted (1)
```

## Source identity

SHA-256 of the sorted source set (pom.xml first, then Java paths; each relative UTF-8 path, NUL, exact bytes, NUL):

```text
87bc2af43593861ec15e3bd075af0320dc3a59ad9b324e19d259c200b8775dfa
```

See the [selected validation summary](../evidence/validation-summary.txt). Full build output stays in the ignored `target/` directory or the local validation workspace.

## Next verification

Run on a machine where Chrome can launch, using the README instructions. Record the tested commit SHA, actual command, environment and passed/failed/skipped/error counts. For login tests, record registration-fixture failures separately from login assertions. Replace the blocked statuses only after observing actual application results.
