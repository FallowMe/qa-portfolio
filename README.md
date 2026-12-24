# Tomas Ščerbinskas — QA Portfolio

I am studying Software Testing at TECHIN and seeking a Junior QA Engineer / Software Tester role. This portfolio presents my educational QA projects, from manual and exploratory testing to Java/Selenium UI automation, CI validation and failure investigation.

## QA at a glance

| Evidence | Result |
| --- | --- |
| [Selenium UI scenarios](automation/selenium-java/docs/test-scenarios.md) | 11 implemented scenarios across OpenCart and DemoQA |
| [TodoMVC exploratory session](session-logs/todomvc-session-log.md) | 31 recorded checks: 27 PASS, 2 FAIL, 2 OBSERVATION |
| [MyTeam team project](team-projects/myteam-web-application-testing.md) | 6 Jira defect reports described in the case study |
| [Full Linux headless UI run](https://github.com/FallowMe/qa-portfolio/actions/runs/47657371565/job/146106843830) | 11/11 passed, as documented in the execution record (2026-12-06, commit `b68e67f`) |

## Projects

| Project | Focus | Explore |
| --- | --- | --- |
| Selenium Java | UI automation, POM, explicit waits, assertions, CI and failure diagnostics | [Project README](automation/selenium-java/README.md) · [Test scenarios](automation/selenium-java/docs/test-scenarios.md) |
| MyTeam | Team-based functional, UI and responsive testing, Jira defects and retesting | [QA case study](team-projects/myteam-web-application-testing.md) · [Evidence index](team-projects/evidence/README.md) |
| TodoMVC (Ember.js) | Manual, exploratory, accessibility and cross-browser testing | [Exploratory report](exploratory-testing/todomvc-exploratory-testing.md) · [Bug reports](bug-reports/todomvc-accessibility-bugs.md) |

## Selenium Java — automation and CI investigation

The project uses Java 21+, Selenium WebDriver, JUnit Jupiter, Maven and GitHub Actions. OpenCart uses Page Object Model and PageFactory, with shared setup and cleanup, explicit waits, independent synthetic demo data and assertions.

- **OpenCart (4 scenarios):** valid login, unregistered email, incorrect password and registration.
- **DemoQA (7 scenarios):** enabled, visible and colour state changes; progress-bar completion and reset; normal, double and context clicks.

A CI investigation documented a layout/interaction race in DemoQA and a separate stale-element error during OpenCart registration fixture verification. The recorded corrections preserved the original assertions. Three targeted ButtonsTest runs passed 9/9 test executions across the same three scenarios; the subsequent full Linux headless run was recorded as 11/11 passed.

**CI status as of 2026-12-24:**

| Check | Observed result |
| --- | --- |
| [Full UI run — 2026-12-06, `b68e67f`](https://github.com/FallowMe/qa-portfolio/actions/runs/47657371565) | Successful complete UI suite; 11/11 documented |
| [Main push — `17b0d2e`](https://github.com/FallowMe/qa-portfolio/actions/runs/47658586345) | Test-source compilation passed; live UI job skipped |

The [comparison](https://github.com/FallowMe/qa-portfolio/compare/b68e67f8d624868f84d770232299d0501cabb609...17b0d2e48112536e0627132e3e76de64180de40e) between these two revisions shows documentation-only changes. Live UI execution is manual opt-in because the full suite creates demo accounts; compilation alone does not establish passing UI tests.

- [CI failure investigation and corrections](automation/selenium-java/docs/ci-buttons-investigation.md)
- [Execution history, evidence and limitations](automation/selenium-java/docs/test-execution.md)
- [Architecture and local run instructions](automation/selenium-java/README.md)

## MyTeam — QA in a development team

My role in this TECHIN team project was Software Tester / QA. I tested functional behaviour and responsive layouts, compared the implementation with the design, tested Git branches, reported defects in Jira, communicated with developers and retested fixes.

- [QA case study](team-projects/myteam-web-application-testing.md)
- [Selected project evidence](team-projects/evidence/README.md)
- [Original team repository](https://github.com/kestas121/figma-project)

## TodoMVC (Ember.js) — manual and exploratory testing

The session covered core todo functionality, input and edge cases, keyboard accessibility, Firefox smoke testing and a 375 × 667 responsive viewport. Two reproducible keyboard accessibility defects were documented. Touch-emulated editing remains an observation, not a confirmed physical-device defect.

- [Exploratory testing report](exploratory-testing/todomvc-exploratory-testing.md)
- [Accessibility defect reports](bug-reports/todomvc-accessibility-bugs.md)
- [Functional testing checklist](checklists/todomvc-functional-checklist.md)
- [Session log and results](session-logs/todomvc-session-log.md)
- [Selected testing evidence](evidence/README.md)
- [Excel testing documentation](documents/TodoMVC_Manual_Testing.xlsx)

## Skills and tools demonstrated

| Area | Skills and tools |
| --- | --- |
| Manual testing | Functional, exploratory, UI, responsive, keyboard accessibility and compatibility checks |
| QA documentation | Defect reports, checklists, session logs, retesting and regression checks |
| Automation | Java, Selenium WebDriver, JUnit Jupiter, Maven, POM and explicit waits |
| CI and investigation | GitHub Actions, headless Chrome, failure diagnostics and documented regression validation |
| Team collaboration | Jira, Git/GitHub, Chrome DevTools, Figma and Pixel Perfect Pro |

## Contact

- [LinkedIn](https://www.linkedin.com/in/tomas-scerbinskas)
- [GitHub](https://github.com/FallowMe)
