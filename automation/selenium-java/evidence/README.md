# Automation evidence

- [Local validation summary — 2026-12-06](validation-summary-2026-12-06.txt): baseline 8/11 passed; after registration fix 11/11 passed; after all code improvements 11/11 passed on Windows, with three documented DynamicPropertiesTest runs passing.
- [Validation summary — 2026-11-09](validation-summary.txt): historical compilation success; live test execution blocked during browser setup.
- [Execution record](../docs/test-execution.md): environment, source identity, results and limitations.

The summaries are selected, sanitized records, not raw Surefire reports. The final local run includes the state-transition and locator changes. The exact locally tested source fingerprint was not captured at execution time. CI compilation passed and two live runs each produced 9/11 passing tests; see the execution record and [CI mouse-action investigation](../docs/ci-buttons-investigation.md).

Add selected evidence with scenario ID, date, tested commit or source fingerprint, environment and actual result. Maven build output under `target/` remains ignored. The new diagnostic collector is designed to store failure metadata and, for allowlisted public DemoQA exercises only, screenshots and HTML. CI uploads these separately for seven days. Do not commit raw artifacts, cookies, credentials, personal data or session information; review any evidence before sharing. Local capture was demonstrated with a controlled assertion failure: three files were created, and the screenshot and diagnostic text were reviewed. Raw evidence is not committed. CI upload of the new diagnostic artifacts remains unverified.
