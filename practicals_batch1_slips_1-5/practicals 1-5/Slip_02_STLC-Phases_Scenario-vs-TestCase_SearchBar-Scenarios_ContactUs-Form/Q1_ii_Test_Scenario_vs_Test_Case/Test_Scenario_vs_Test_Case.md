# Test Scenario vs Test Case

| Basis | Test Scenario | Test Case |
|---|---|---|
| Definition | A high-level statement of **what** to test (a functionality/situation) | A detailed set of steps, data and expected result describing **how** to test |
| Level of detail | Low – one-line description | High – step-by-step |
| Derived from | Requirements / use cases | Test scenarios |
| Number | One scenario → many test cases | Several test cases per scenario |
| Contains | Title / objective only | ID, preconditions, steps, test data, expected result, actual result, status |
| Effort | Less time to create | More time to create and maintain |
| Purpose | Quick coverage view, estimation | Precise execution and verification |
| Focus | "What to test" | "How to test" |

## Example
**Test Scenario:** Verify the login functionality of a website.

**Test Case (one of many for the scenario):**

| Field | Value |
|---|---|
| ID | TC_LOGIN_01 |
| Precondition | User is registered; login page is open |
| Steps | 1. Enter username 2. Enter password 3. Click *Login* |
| Test Data | user: `john@abc.com`, pass: `Test@123` |
| Expected Result | User is redirected to the dashboard |
