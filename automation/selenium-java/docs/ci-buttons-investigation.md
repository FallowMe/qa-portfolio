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
4. Completed: diagnostic commit `43fd24d` was published and run with `buttons_only=true`. Both report and diagnostic artifacts were uploaded; 1/3 tests passed.
5. Evidence reviewed: both timeouts followed a 76 CSS-pixel layout shift and mouse events hit the wrong targets. A targeted readiness/stability wait was implemented and validated as recorded below.
6. Completed: targeted CI repeat checks and full local/CI regression after the additional OpenCart fix; see the [execution record](test-execution.md).

## Current status

Reproduced twice on CI before instrumentation and again on diagnostic commit `43fd24d`. The immediate failure mechanism is confirmed by event and geometry evidence. The specific resource triggering the layout shift is not proven. The correction passed three targeted Linux CI runs (9/9 executions) and both subsequent full-suite ButtonsTest runs. Test count and original expected results are unchanged.

The Windows reference trace recorded a stable button center (327, 242), `hitIsButton=true` at all three snapshots and 11 trusted events ending in `dblclick` targeting `doubleClickBtn`. The expected message appeared. The Linux trace below provides the comparison.

## CI diagnostic findings — 2026-12-06

- [Targeted CI run #5](https://github.com/FallowMe/qa-portfolio/actions/runs/47653742939), commit `43fd24d42717e96869c7bd539cff12cfdff42034`: 3 tests, 1 passed, 0 failures, 2 errors, 0 skipped. Compilation and both artifact uploads succeeded.
- Linux, Java 21.0.13.1, Chrome 158.0.8127.88, headless viewport 1440 x 857 CSS pixels.
- [Diagnostic artifact](https://github.com/FallowMe/qa-portfolio/actions/runs/47653742939/artifacts/15989546576) contained screenshot, HTML and diagnostics for each error; both HTML snapshots lacked the expected messages. Artifact retention is limited.

| Scenario | Center before | Center after | Observed event target |
| --- | --- | --- | --- |
| Double click | (336, 166) | (336, 242) | `H1`, trusted `dblclick` at (336, 166) |
| Context click | (329, 228) | (329, 304) | `doubleClickBtn`, trusted `contextmenu` at (329, 228) |

Both buttons shifted down 76 CSS pixels while their viewport and horizontal coordinates remained unchanged. The before/after center hit-tests were true, but the mouse events reached the old coordinates. The double-click screenshot also shows the selected Buttons heading. The immediate mechanism is a layout/interaction timing race, not a missing native event or a demonstrated application-message defect. The final DOM contains a header image without explicit width/height attributes; late image loading is a plausible contributor, not a proven trigger.

### Implemented correction

Before double and context clicks, wait for the header image load/error to complete, fonts to settle, and the clickable button's in-view center to be unobstructed with unchanged geometry and viewport across observations spanning at least one second. Reset stability tracking when the geometry changes, the button is unavailable, or the center is obstructed. Use the existing explicit wait budget and native Selenium Actions, without retrying clicks, forcing JavaScript clicks, removing elements or changing assertions. A later layout shift between the last observation and the action remains possible.

The correction was published as `89e408f`. Local ButtonsTest passed 3/3, and [CI run #7](https://github.com/FallowMe/qa-portfolio/actions/runs/47655111318) passed 3/3 in each of three attempts. Full CI #8 passed all three ButtonsTest scenarios but encountered a separate OpenCart fixture error. After the OpenCart correction, full local regression and [CI run #10](https://github.com/FallowMe/qa-portfolio/actions/runs/47657371565) both passed 11/11. See the [execution record](test-execution.md) for the exact source identities and limitations. The specific resource triggering the layout shift remains unconfirmed.
