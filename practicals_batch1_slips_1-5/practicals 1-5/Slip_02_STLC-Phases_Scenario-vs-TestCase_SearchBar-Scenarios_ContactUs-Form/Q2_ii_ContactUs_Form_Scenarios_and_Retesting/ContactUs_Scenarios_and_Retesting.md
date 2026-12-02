# Contact Us Form (Name, Email, Message) – Test Scenarios

## Positive Scenarios
| ID | Scenario | Expected |
|---|---|---|
| TS_CU_P1 | Submit form with valid Name, valid Email and valid Message | Form submitted; success/confirmation message displayed |
| TS_CU_P2 | Submit with maximum allowed characters in Name and Message | Accepted and submitted successfully |

## Negative Scenarios
| ID | Scenario | Expected |
|---|---|---|
| TS_CU_N1 | Submit with all fields blank | Mandatory field validation messages displayed; form not submitted |
| TS_CU_N2 | Enter invalid email format (e.g. `abc@`, `abc.com`) | "Enter a valid email" error; form not submitted |

## Testing activity after a developer fixes a reported defect
After the fix is delivered, the tester performs **Retesting (Confirmation Testing)** – re-executing the *same failed test case* in the same environment to confirm the defect is fixed.
- If it passes → defect status becomes **Closed**.
- If it still fails → defect is **Reopened**.

This is followed by **Regression Testing** to ensure the fix has not broken any other existing functionality.
