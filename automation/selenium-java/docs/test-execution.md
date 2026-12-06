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

See the [local validation summary](../evidence/validation-summary-2026-12-06.txt). Results are based on supplied Maven output and IntelliJ screenshots. The final tested working tree was not committed and its exact source fingerprint was not captured at execution time. The subsequent CI runs tested the merged commit documented below.

## GitHub Actions validation — 2026-12-06

Source: merge commit [`531c101`](https://github.com/FallowMe/qa-portfolio/commit/531c1018c8907142b027724ab1bc795596064c89) for the two live attempts; PR compilation tested `2617138`.

| CI execution | Tests | Passed | Failures | Errors | Skipped | Result |
| --- | ---: | ---: | ---: | ---: | ---: | --- |
| [PR compile](https://github.com/FallowMe/qa-portfolio/actions/runs/47648072290) | Not run | — | — | — | — | Compile PASS |
| [Main compile](https://github.com/FallowMe/qa-portfolio/actions/runs/47648402053) | Not run | — | — | — | — | Compile PASS |
| [Live UI attempt 1](https://github.com/FallowMe/qa-portfolio/actions/runs/47648576194/job/146079252353) | 11 | 9 | 0 | 2 | 0 | BUILD FAILURE |
| [Live UI attempt 2](https://github.com/FallowMe/qa-portfolio/actions/runs/47648576194/job/146081699555) | 11 | 9 | 0 | 2 | 0 | BUILD FAILURE |

Both manual live executions used Linux, Chrome 158.0.8127.88, Java 21 configured in CI and headless Chrome. Both failed in `ButtonsTest` (DQ-06 and DQ-07): `TimeoutException` while waiting for `doubleClickMessage` and `rightClickMessage`. All other scenarios passed. Surefire report upload succeeded. The CDP 158/155 warning persisted; causality is not established.

The [CI mouse-action investigation](ci-buttons-investigation.md) records the hypotheses, evidence-collection design and next validation steps. At this baseline stage, no fix or passing CI UI execution had been established; subsequent results are recorded below.

## Stage 2 local diagnostic validation — 2026-12-06

| Check | Observed result |
| --- | --- |
| Full Maven run, 14:53:25 +02:00 | 14 Java source files compiled (release 21); 11/11 passed, zero failures, errors or skipped; BUILD SUCCESS; 74 s |
| Controlled double-click assertion failure, 14:55 +02:00 | Expected failure; original AssertionFailedError retained; screenshot.png, page.html and diagnostics.txt generated |
| Restored double-click test, 15:01 +02:00 | 1/1 passed; IntelliJ exit code 0; 5.365 s total |

The full run used Windows 10 and the local feature branch based on `531c101`; the diagnostic record reports Java 26.0.2.1, headless Chrome 158.0.8127.91 and a 1424 x 849 CSS pixel viewport. The controlled failure recorded an unobstructed button center (327, 242) at all three snapshots, 11 trusted mouse events ending in `dblclick`, and the expected application message. The screenshot and diagnostic text were reviewed; HTML file creation was observed but its contents were not separately reviewed. The deliberate failure was removed and the restored assertion passed.

The tested working tree was not committed and no exact source fingerprint was captured at execution time. The later exported diff and new file contents matched the diagnostic patch after normalizing terminal display encoding. At the end of this local-only stage, CI diagnosis and functional fixes had not yet been validated; see the subsequent results below.

## Stage 2 CI diagnosis and final regression — 2026-12-06

| Execution | Tested source | Tests | Passed | Failures | Errors | Skipped |
| --- | --- | ---: | ---: | ---: | ---: | ---: | ---: |
| [Diagnostic ButtonsTest #5](https://github.com/FallowMe/qa-portfolio/actions/runs/47653742939) | `43fd24d` | 3 | 1 | 0 | 2 | 0 |
| [ButtonsTest #7 attempt 1](https://github.com/FallowMe/qa-portfolio/actions/runs/47655111318/job/146099718603) | `89e408f` | 3 | 3 | 0 | 0 | 0 |
| [ButtonsTest #7 attempt 2](https://github.com/FallowMe/qa-portfolio/actions/runs/47655111318/job/146100550852) | `89e408f` | 3 | 3 | 0 | 0 | 0 |
| [ButtonsTest #7 attempt 3](https://github.com/FallowMe/qa-portfolio/actions/runs/47655111318/job/146100911486) | `89e408f` | 3 | 3 | 0 | 0 | 0 |
| [Full CI #8](https://github.com/FallowMe/qa-portfolio/actions/runs/47655898103/job/146102174607) | `89e408f` | 11 | 10 | 0 | 1 | 0 |
| Full local Maven, 15:48:21 +02:00 | Uncommitted OpenCart fix based on `89e408f` | 11 | 11 | 0 | 0 | 0 |
| [Full CI #10](https://github.com/FallowMe/qa-portfolio/actions/runs/47657371565/job/146106843830) | `b68e67f8d624868f84d770232299d0501cabb609` | 11 | 11 | 0 | 0 | 0 |

Targeted run #5 confirmed a 76 CSS-pixel layout shift and wrong mouse-event targets. After adding a resource-readiness and geometry-stability wait, the three targeted CI runs passed (9/9 executions, 22.21 s, 10.24 s and 29.69 s per ButtonsTest class). All three ButtonsTest scenarios also passed in both subsequent full CI runs. See the [mouse-action investigation](ci-buttons-investigation.md). These observations do not guarantee permanent stability.

### OpenCart registration fixture race

Full CI #8 failed in `LoginTest.userCannotLoginWithIncorrectPassword()` before the login action: `createAccountAndLogout()` called `assertAccountCreated()`, which called `AccountSuccessPage.getSuccessMessage()` and `BasePage.text()` (line 31). A `StaleElementReferenceException` occurred during `isDisplayed` on `#content p`. The [diagnostic artifact](https://github.com/FallowMe/qa-portfolio/actions/runs/47655898103/artifacts/15990451211) recorded the account success URL, Linux, Java 21.0.13.1 and Chrome 158.0.8127.88. Raw OpenCart evidence was omitted by design. The exact DOM change trigger is unknown; no incorrect-password application defect was demonstrated.

The targeted fix in `AccountSuccessPage` waits for the account success URL, then locates `#content p` on each explicit-wait poll and retries the lookup/read if a stale element is detected. Existing expected results and test count are unchanged; the registration submission is not retried. The three local login tests passed, followed by the full local and CI suites.

### Final observed full-suite results

| Class | Windows passed | Windows class time (s) | Linux passed | Linux class time (s) |
| --- | ---: | ---: | ---: | ---: |
| ButtonsTest | 3/3 | 9.349 | 3/3 | 8.088 |
| DynamicPropertiesTest | 3/3 | 21.74 | 3/3 | 19.60 |
| ProgressBarTest | 1/1 | 12.15 | 1/1 | 11.87 |
| LoginTest | 3/3 | 19.30 | 3/3 | 9.711 |
| RegisterTest | 1/1 | 5.396 | 1/1 | 12.50 |

Windows: Maven `test`, 14 Java files compiled with release 21, BUILD SUCCESS in 73 s. Local source identity is based on the supplied diff and run output; an exact source fingerprint at execution was not captured. Linux: `mvn -B test -Dheadless=true -DfailIfNoTests=true`, Chrome 158.0.8127.88, BUILD SUCCESS in 67 s; full workflow duration 93 s. Compile job and Surefire upload succeeded. [CI report artifact](https://github.com/FallowMe/qa-portfolio/actions/runs/47657371565/artifacts/15990698675) (retention limited). The CDP 158/155 warning persisted; it did not prevent these passing runs. Public demo dependencies remain a source of variability. UI execution remains manual opt-in, not a required automatic PR check. At validation time PR #2 was open and main remained `531c101`; the final UI run tested the feature commit above.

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
