# TodoMVC — Accessibility Defect Reports

Two keyboard accessibility defects documented during exploratory testing of TodoMVC (Ember.js). See the [session log](../session-logs/todomvc-session-log.md), [functional checklist](../checklists/todomvc-functional-checklist.md) and [exploratory report](../exploratory-testing/todomvc-exploratory-testing.md).

The suggested severity and priority below are proposed triage assessments based on user impact, not assigned project values. [WCAG 2.2, Success Criterion 2.1.1 Keyboard (Level A)](https://www.w3.org/TR/WCAG22/#keyboard) is a relevant accessibility reference for these observations; this is not a comprehensive WCAG conformance audit.

## Defect overview

| ID | Affected action | Suggested severity | Suggested priority | Status | Session log |
| --- | --- | --- | --- | --- | --- |
| BUG-001 | Edit an existing todo using only the keyboard | Major | High | New | Check 25 |
| BUG-002 | Delete an individual todo using only the keyboard | Major | High | New | Check 26 |

---

## BUG-001 — Existing todo cannot be edited using keyboard-only interaction

- **Type:** Accessibility / Keyboard navigation
- **Status:** New
- **Environment:** Google Chrome 151.0.7922.174 (64-bit), Windows 10, desktop viewport
- **Application:** TodoMVC (Ember.js); exact tested build and deployment URL not recorded in this report
- **Preconditions:** At least one todo item exists.
### Steps to reproduce

1. Open TodoMVC (Ember.js).
2. Create a todo item.
3. Navigate the page using only the keyboard.
4. Attempt to enter edit mode using Tab, Enter or Space.

### Expected result

A keyboard-only user can enter edit mode and edit an existing todo without requiring a mouse.

### Actual result

None of the tested keyboard interactions opened edit mode. Editing is available by double-clicking with a mouse.

### Impact and suggested triage

- **Severity: Major (suggested).** A key workflow is unavailable to users who rely exclusively on keyboard input; the mouse-based interaction is not an accessible workaround for these users.
- **Priority: High (suggested).** Recommended for accessibility remediation; the actual project priority has not been assigned.

### Reproducibility

Reproduced twice, including after a page refresh, as recorded during the original testing session.

### Evidence and traceability

- [Session log](../session-logs/todomvc-session-log.md), check 25 (FAIL).
- [Functional checklist](../checklists/todomvc-functional-checklist.md), Accessibility: enter todo edit mode using keyboard only.
- [Exploratory report](../exploratory-testing/todomvc-exploratory-testing.md), selected results for BUG-001.
- A defect-specific screenshot or recording is not included in the current portfolio. The existing [accessibility inspection screenshot](../evidence/devtools-checkbox-accessibility.png) supports checkbox inspection only; it is not direct evidence of this edit failure.

---

## BUG-002 — Individual todo delete action cannot be reached or operated using the keyboard

- **Type:** Accessibility / Keyboard navigation
- **Status:** New
- **Environment:** Google Chrome 151.0.7922.174 (64-bit), Windows 10, desktop viewport
- **Application:** TodoMVC (Ember.js); exact tested build and deployment URL not recorded in this report
- **Preconditions:** At least one todo item exists.
### Steps to reproduce

1. Open TodoMVC (Ember.js).
2. Create at least one todo item.
3. Refresh the page.
4. Navigate through the todo controls using only the keyboard.
5. Attempt to reach and activate the individual delete action using Tab, Shift+Tab, Enter or Space.

### Expected result

A keyboard-only user can reach and activate the delete control for an individual todo item without requiring a mouse.

### Actual result

The individual delete control could not be reached or activated using the tested keyboard interactions. The delete action is available through mouse interaction.

### Impact and suggested triage

- **Severity: Major (suggested).** Users who rely on keyboard input cannot perform the individual delete action through the tested interaction path.
- **Priority: High (suggested).** Recommended for accessibility remediation; the actual project priority has not been assigned.

### Reproducibility

Reproduced twice, including after a page refresh, as recorded during the original testing session.

### Evidence and traceability

- [Session log](../session-logs/todomvc-session-log.md), check 26 (FAIL).
- [Functional checklist](../checklists/todomvc-functional-checklist.md), Accessibility: reach and activate the individual delete action using keyboard only.
- [Exploratory report](../exploratory-testing/todomvc-exploratory-testing.md), selected results for BUG-002.
- A defect-specific screenshot or recording is not included in the current portfolio. The existing [accessibility inspection screenshot](../evidence/devtools-checkbox-accessibility.png) is not direct evidence of this delete failure.

---

## Verification notes

These are two separate reports because they prevent two distinct user actions. No fix or successful retest has been documented. The touch-emulation observation in the exploratory report is separate and has not been classified as a confirmed physical-device defect.
