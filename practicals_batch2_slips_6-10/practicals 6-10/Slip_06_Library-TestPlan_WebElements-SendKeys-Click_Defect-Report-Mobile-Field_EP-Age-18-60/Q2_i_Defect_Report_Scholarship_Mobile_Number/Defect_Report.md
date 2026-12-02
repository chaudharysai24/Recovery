# DEFECT REPORT

| Field | Details |
|---|---|
| **Defect ID** | DEF_SCH_001 |
| **Project / Module** | Scholarship Application Portal / Application Form |
| **Summary** | "Student Mobile Number" field accepts alphabetic characters (e.g. `ABCDEFGHIJ`); only 10 numeric digits should be allowed |
| **Reported by** | QA Tester |
| **Date** | 02-Dec-2026 |
| **Status** | New |
| **Build version** | v1.0 (QA) |
| **Environment** | Windows 11, Google Chrome (latest), QA server, 100 Mbps network |
| **Test Data** | Student Mobile Number = `ABCDEFGHIJ` (other fields valid) |

### Steps to Reproduce
1. Open the scholarship application form.
2. Fill all mandatory fields with valid data.
3. In **Student Mobile Number**, enter `ABCDEFGHIJ`.
4. Click **Submit**.

### Expected Result
Field accepts only 10 numeric digits; alphabetic input is rejected / blocked with a message such as "Enter a valid 10-digit mobile number" and the form is not submitted.

### Actual Result
The alphabetic value is accepted in the field and the form is submitted successfully with an invalid mobile number.

| Severity | Priority |
|---|---|
| **Major** – invalid data is stored; students cannot be contacted | **High** – fix before release |

**Attachments:** screenshot of field showing `ABCDEFGHIJ`, screenshot of submission success.
**Suggested fix:** add numeric-only and 10-digit length validation on both client side and server side.
