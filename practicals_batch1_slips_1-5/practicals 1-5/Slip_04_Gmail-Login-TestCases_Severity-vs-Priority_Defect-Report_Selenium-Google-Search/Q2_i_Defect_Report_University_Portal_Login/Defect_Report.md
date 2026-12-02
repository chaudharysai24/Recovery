# DEFECT REPORT

| Field | Details |
|---|---|
| **Defect ID** | DEF_UNIV_001 |
| **Summary** | Valid registered users cannot log in; portal displays "Invalid Credentials" |
| **Module** | Login / Authentication |
| **Reported by** | QA Tester |
| **Date reported** | 02-Dec-2026 |
| **Status** | New |
| **Build / Version** | University Portal v1.0 (QA build) |
| **Environment** | Windows 11, Google Chrome (latest), QA server URL, 100 Mbps network, MySQL DB |
| **Test Data** | Username: `student101` · Password: `Stud@1234` (verified as registered in database) |

### Steps to Reproduce
1. Open the university portal login page.
2. Enter the registered username `student101`.
3. Enter the correct password `Stud@1234`.
4. Click the **Login** button.

### Expected Result
User is authenticated and redirected to the student dashboard.

### Actual Result
Login fails and the message **"Invalid Credentials"** is displayed; the user remains on the login page. Reproducible 5/5 times with multiple registered accounts.

| Severity | Priority |
|---|---|
| **Critical** (S1) – core function blocked; no user can access the portal | **High** (P1) – must be fixed immediately |

**Attachments:** screenshot of error message, browser console/network log.
**Remarks:** Possible cause – password hash comparison or authentication API/DB issue; to be investigated by the developer.
