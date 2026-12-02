# Test Scenarios – Gmail Login

## Positive scenarios
| ID | Scenario | Expected result |
|---|---|---|
| TS_GL_01 | Login with valid email and valid password | User logs in and Inbox opens |
| TS_GL_02 | Login using phone number instead of email with valid password | Login successful |
| TS_GL_03 | Verify password is masked (dots/asterisks) while typing | Characters not visible |
| TS_GL_04 | "Show password" checkbox toggles visibility | Password shown/hidden correctly |
| TS_GL_05 | Click "Forgot password?" | Account recovery page opens |
| TS_GL_06 | Press Enter key after typing credentials | Login/Next action triggered |

## Negative scenarios
| ID | Scenario | Expected result |
|---|---|---|
| TS_GL_07 | Valid email with invalid password | "Wrong password" error; no login |
| TS_GL_08 | Invalid / unregistered email | "Couldn't find your Google Account" message |
| TS_GL_09 | Blank email field and click Next | "Enter an email or phone number" error |
| TS_GL_10 | Blank password field and click Next | "Enter a password" error; no login |
| TS_GL_11 | Both fields blank | Validation error; no login |
| TS_GL_12 | Invalid email format (e.g. `abc@`) | Format error shown |
| TS_GL_13 | Copy/paste from masked password field | Copying not allowed |
| TS_GL_14 | Multiple wrong password attempts | Captcha / temporary lock / extra verification |
| TS_GL_15 | SQL injection / script text in email field | Input rejected safely; no error leak |
