# CI mouse-action investigation

## Observed issue (2026-12-06)

- Tested merge commit: `531c1018c8907142b027724ab1bc795596064c89`.
- [Workflow run #3](https://github.com/FallowMe/qa-portfolio/actions/runs/47648576194), attempts 1 and 2: 11 tests, 9 passed, 0 assertion failures, 2 errors, 0 skipped.
- DQ-05 single click passed; DQ-06 double click and DQ-07 context click timed out in `ButtonsTest.message()` waiting for the expected message IDs. The `Actions` calls themselves did not throw the recorded errors.
- Both live attempts used Linux headless Chrome 158.0.8127.88 and Selenium 4.51.0. CDP 158/155 warnings also occurred locally where all 11 tests passed. No causal connection is established.
- Existing Surefire reports were uploaded: [attempt 1](https://github.com/FallowMe/qa-portfolio/actions/runs/47648576194/artifacts/15986883005), [attempt 2](https://github.com/FallowMe/qa-portfolio/actions/runs/47648576194/artifacts/15987671391). Artifact links expire according to retention settings.

## Evidence required before changing interaction logic

| Hypothesis (not confirmed) | Evidence to examine |
| --- | --- |
| Another element covers the intended button | Before/after `hit`, `hitIsButton`, bounds, screenshot and DOM |
| Layout or viewport changes during the action | Bounds, viewport and event coordinates across snapshots |
| Native action does not deliver the expected mouse event | Captured `pointerdown`, `pointerup`, `mousedown`, `mouseup`, `click`, `dblclick`, `contextmenu`; target ID and `trusted` |
| Expected event arrives but application does not create the message | Event trace, final DOM and screenshot |
| Browser/application environment issue | Compare the same commit, browser mode, OS, browser versions and test results |

`elementToBeClickable` checks visibility and enabled state, but does not prove that the button is the topmost element at the action coordinates. The probes only observe the DOM and mouse events: they do not scroll, remove overlays, dispatch synthetic clicks, retry actions or increase waits. Absence of observed events does not prove their absence in an iframe or across navigation.

## Diagnostic design and limitations

The JUnit extension handles test-method and beforeEach exceptions, before `@AfterEach` closes Chrome. Original exceptions are rethrown, and collection failures do not replace them. Startup without a browser produces metadata only. Errors during teardown itself are not covered. `target/failure-diagnostics/` contains unique per-failure folders and is ignored by Git. Each may contain `diagnostics.txt`, `screenshot.png` and `page.html`. Raw evidence is restricted to the three allowlisted public DemoQA exercise URLs; OpenCart/custom/other pages get metadata only (known public OpenCart paths and approved account routes may be recorded without other URL parameters). The probes store a bounded list of mouse events in the test's own browser session, and save it only on failure. Evidence collection is best effort; a browser failure may prevent capture. Raw DOM and images may contain third-party page data: review before sharing. Never run this public demo workflow with real credentials.

## Validation plan and observed progress

1. Completed: applied the patch on a new local branch based on `531c101`; the Maven test goal compiled all 14 Java files (release 21).
2. Completed: full local Maven regression passed 11/11, including all three ButtonsTest scenarios, at 14:53:25 +02:00. No assertion was weakened.
3. Completed: local-only controlled failure produced screenshot.png, page.html and diagnostics.txt while retaining AssertionFailedError. The diagnostic text and screenshot were reviewed; the original assertion was restored and its targeted run passed (1/1, exit code 0). The reviewed diff contains the original expected message. HTML contents were not separately reviewed.
4. After publication approval, push the diagnostic branch and use the workflow's manual live-run option on that branch. Use `buttons_only=true` if available; otherwise the full opt-in run creates three demo OpenCart accounts. Verify the Surefire artifact and (if a failure occurs) the separate diagnostic artifact. No capture is expected for a passing run.
5. If the timeout recurs, inspect the failure evidence and make a targeted fix only when supported. If it does not recur, document that observation without claiming a root cause or proof of stability.
6. Run the complete local and CI suites after any confirmed fix; record the exact tested commit, actual results and remaining limitations before merging.

## Current status

Reproduced twice on CI before instrumentation; root cause unconfirmed. This change is diagnostic instrumentation, not a confirmed functional fix. Test count and original expected results are unchanged. Local validation passed as documented in [the execution record](test-execution.md); the diagnostic branch has not yet been published or run in CI.

The Windows reference trace recorded a stable button center (327, 242), `hitIsButton=true` at all three snapshots and 11 trusted events ending in `dblclick` targeting `doubleClickBtn`. The expected message appeared. Compare the Linux trace against this reference before altering interaction logic; the observations do not establish the Linux root cause.
