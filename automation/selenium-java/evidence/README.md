# Automation evidence

- [Local validation summary — 2026-12-06](validation-summary-2026-12-06.txt): baseline 8/11 passed; after registration fix 11/11 passed; after all code improvements 11/11 passed on Windows, with three documented DynamicPropertiesTest runs passing.
- [Validation summary — 2026-11-09](validation-summary.txt): historical compilation success; live test execution blocked during browser setup.
- [Execution record](../docs/test-execution.md): environment, source identity, results and limitations.

The summaries are selected, sanitized records, not raw Surefire reports. The final local run includes the state-transition and locator changes. CI execution remains unverified; the exact tested source fingerprint was not captured at execution time.

Add selected evidence with scenario ID, date, tested commit or source fingerprint, environment and actual result. Maven build output under `target/` remains ignored.
