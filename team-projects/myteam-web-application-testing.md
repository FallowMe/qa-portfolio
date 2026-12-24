# MyTeam — Team QA Case Study

## Project and my role

MyTeam was a responsive, multi-page web application developed as a team project during my Software Testing studies at TECHIN. The completed application was presented to the instructor.

My role was **Software Tester / QA**. I verified the implemented functionality and UI, compared the implementation with design requirements, reported defects and worked with developers on verification after changes.

| Contribution | Documented scope |
| --- | --- |
| Defect reporting | 6 Jira defect reports described in this case study |
| Responsive verification | Desktop, tablet and mobile layouts |
| Development workflow | Testing individual Git branches before merge |
| Collaboration | Direct communication with developers, retesting and regression checks |

This is an educational team project. The application source code is maintained in the [original team repository](https://github.com/kestas121/figma-project); the case study describes my QA role.

## Testing scope and approach

| Area | Checks |
| --- | --- |
| Functional | Navigation behaviour, implemented features and section consistency |
| UI / design | Figma comparison, alignment, positioning, spacing, text wrapping and section dimensions |
| Responsive | Desktop, tablet and mobile layouts; content visibility, horizontal overflow, footer and navigation behaviour |
| After changes | Retesting reported issues and regression checks around changed areas |

I used Chrome DevTools for viewport-specific checks and Pixel Perfect Pro to compare design screenshots with the implemented website.

## QA workflow

1. Fetch the latest changes and switch to the assigned development branch.
2. Run the application locally.
3. Verify the feature against the provided requirements and design.
4. Check relevant responsive layouts.
5. Record confirmed defects in Jira, including reproduction steps and expected versus actual behaviour.
6. Communicate smaller visual inconsistencies directly to developers when the team's agreed workflow did not require a separate Jira ticket.
7. Retest after developers make changes and check for regressions before the work is considered complete.

The Git workflow included `git status`, `git fetch --prune`, `git branch -r`, `git branch -a`, `git switch`, `git switch --track origin/<branch-name>` and `git pull`.

Individual development branches were tested before they were merged into the main project branch.

## Defect reporting and selected evidence

I created 6 Jira bug reports for confirmed UI, layout and responsive behaviour issues during the project. The reports included a summary, description, reproduction steps, expected and actual results, priority, related task or branch, and screenshots where useful.

### Selected Jira report

[View the selected Jira defect report (K2-55 screenshot)](evidence/jira-bug-report-k2-55.png)

This is one example of a report documented during the team project. The original case study describes its summary, description, reproduction steps, expected and actual results, environment and supporting screenshot.

The portfolio does not currently contain a case-specific written record of its fix, retest execution or final status. This screenshot is presented as an example of defect reporting, not as evidence of a complete verified defect lifecycle.

### Responsive testing

[View the 768 × 1024 tablet testing screenshot](evidence/responsive-tablet-testing-768x1024.png)

The check covered alignment, element positioning, text readability, content visibility and horizontal overflow at a tablet viewport.

### Git branch testing

[View the Git branch testing screenshot](evidence/git-branch-testing.png)

This illustrates the workflow used to inspect and switch to development branches and obtain the latest changes for local validation.

## Tools

Jira, Git, GitHub, Google Chrome, Chrome DevTools, Figma, Pixel Perfect Pro and VS Code.

## What I learned

- How to integrate manual QA into a branch-based development workflow.
- How to report actionable defects and distinguish them from minor visual inconsistencies.
- How to verify design requirements across desktop, tablet and mobile layouts.
- How to work with developers, retest changes and perform regression checks.

## Project materials

- [Selected evidence index](evidence/README.md)
- [Original team repository](https://github.com/kestas121/figma-project)

The original design files are not included in this portfolio.
