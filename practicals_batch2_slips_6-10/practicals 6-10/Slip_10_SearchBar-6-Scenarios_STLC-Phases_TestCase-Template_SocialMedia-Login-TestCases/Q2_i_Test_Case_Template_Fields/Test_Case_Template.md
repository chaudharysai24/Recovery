# Standard Test Case Template

## Essential fields
| Field | Description |
|---|---|
| Test Case ID | Unique identifier (e.g. TC_LOGIN_01) |
| Module / Feature | Area under test |
| Test Scenario / Title | Short description of what is verified |
| Priority | High / Medium / Low |
| Preconditions | Conditions that must be true before execution |
| Test Steps | Ordered actions to perform |
| Test Data | Input values used |
| Expected Result | Behaviour required by the specification |
| Actual Result | Behaviour observed during execution |
| Status | Pass / Fail / Blocked / Not Run |
| Remarks / Defect ID | Comments, linked defect |
| Executed by / Date | Tester name and date |

## Purpose of key fields
- **Preconditions:** the setup/state needed before running the test (e.g. "user is registered and browser is open"). Without them the test may not be reproducible.
- **Test Data:** the specific inputs (valid, invalid, boundary) used in the steps so that the test can be repeated with identical values.
- **Expected Result:** the correct outcome as per requirements; it is the oracle against which actual behaviour is compared.
- **Actual Result:** what the application really did when the steps were executed; recorded to compare with expected result and to describe defects.
- **Status:** the verdict – **Pass** (actual = expected), **Fail** (mismatch), **Blocked** (cannot execute due to dependency), **Not Run** – used for progress tracking and reporting.
