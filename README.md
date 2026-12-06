# Tomas Ščerbinskas — QA Portfolio

I am studying Software Testing at TECHIN and building practical skills in manual testing and UI test automation with Java and Selenium WebDriver.

This portfolio presents educational and practice-based QA projects, test documentation, defect reports and team testing experience. I am seeking a Junior QA Engineer / Software Tester role.

## Portfolio overview

| Project | Focus | Available materials |
| --- | --- | --- |
| [Selenium Java](automation/selenium-java/README.md) | UI automation learning: OpenCart and DemoQA | Java source, Maven configuration, POM page objects and 11 documented test scenarios |
| [MyTeam](team-projects/myteam-web-application-testing.md) | Team-based functional, UI and responsive testing | QA case study, Jira defect reporting and testing evidence |
| [TodoMVC](exploratory-testing/todomvc-exploratory-testing.md) | Individual manual and exploratory testing | Test checklist, bug reports, session log and evidence |

## Selenium Java — UI Test Automation

An ongoing educational project documenting my transition from manual testing to browser automation.

**Learning tools:** Java, Selenium WebDriver, JUnit Jupiter, Maven, ChromeDriver, IntelliJ IDEA, Git and GitHub.

| Application | Learning scope |
| --- | --- |
| OpenCart | Positive and negative login scenarios; registration with unique test data |
| DemoQA | Delayed visibility, enabled state, colour changes, progress bar completion/reset and mouse interactions |

**Design:** Page Object Model (POM), PageFactory initialization, shared browser setup and cleanup, ID/CSS/XPath locators, explicit waits and assertions.

**Latest validation (2026-12-06):** 11/11 tests passed locally on Windows and 11/11 passed in [Linux headless CI](https://github.com/FallowMe/qa-portfolio/actions/runs/47657371565) at commit `b68e67f`. Three targeted CI runs of ButtonsTest passed 9/9 test executions after the layout-stability fix. Automatic failure diagnostics and artifact upload were verified. See the [execution record](automation/selenium-java/docs/test-execution.md) for the failure history, source identity and remaining limitations.

- [Project details and architecture](automation/selenium-java/README.md)
- [Scenario catalogue and expected results](automation/selenium-java/docs/test-scenarios.md)
- [Execution status](automation/selenium-java/docs/test-execution.md)

---

## MyTeam Web Application – Team Testing Project

Team-based web application project completed during my Software Testing studies at TECHIN.

My main role in the project was **Software Tester / QA**.

Testing activities included:

- UI and responsive testing
- Functional testing
- Figma/design comparison
- Desktop, tablet and mobile testing
- Git branch testing
- Jira defect reporting
- Retesting after fixes
- Regression checks
- Communication with developers

During the project I created **6 Jira bug reports** for confirmed issues and also communicated smaller visual inconsistencies directly with developers.

### Project materials

- [Full QA Case Study](team-projects/myteam-web-application-testing.md)
- [Testing Evidence](team-projects/evidence/README.md)
- [Original Team Repository](https://github.com/kestas121/figma-project)

---

## TodoMVC – Ember.js

Manual and exploratory testing of the TodoMVC web application.

Testing activities included:

- Exploratory testing
- Functional testing
- Edge-case testing
- Bug reporting
- Keyboard accessibility testing
- Cross-browser testing
- Responsive testing
- Test documentation

### Portfolio materials

- [Exploratory Testing Report](exploratory-testing/todomvc-exploratory-testing.md)
- [Accessibility Bug Reports](bug-reports/todomvc-accessibility-bugs.md)
- [Functional Testing Checklist](checklists/todomvc-functional-checklist.md)
- [Testing Session Log](session-logs/todomvc-session-log.md)
- [Testing Evidence](evidence/README.md)
- [Excel Testing Documentation](documents/TodoMVC_Manual_Testing.xlsx)

## Skills and tools

| Area | Skills and tools |
| --- | --- |
| Manual testing | Functional, exploratory, UI, responsive, accessibility and compatibility testing |
| QA documentation | Bug reports, checklists, session logs, retesting and regression checks |
| Automation learning | Java, Selenium WebDriver, JUnit Jupiter, Maven, POM and explicit waits |
| Tools and collaboration | Jira, Git/GitHub, Chrome DevTools, Figma, Pixel Perfect Pro and team QA workflows |

## Contact

- [LinkedIn](https://www.linkedin.com/in/tomas-scerbinskas)
- [GitHub](https://github.com/FallowMe)
