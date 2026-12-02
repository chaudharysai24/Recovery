# TEST PLAN – LIBRARY MANAGEMENT SYSTEM (LMS)

| Field | Detail |
|---|---|
| Document ID | TP-LMS-001 |
| Version | 1.0 |
| Prepared by | Test Lead |

## 1. Introduction / Objective
The Library Management System automates book cataloguing, member management, issue/return, fine calculation and reporting for a college/public library. This plan describes how the LMS will be tested to confirm it meets the specified requirements and is ready for release.

## 2. Scope
### In-Scope
- Login & role management (Admin, Librarian, Member)
- Member registration / update / deactivation
- Book catalogue: add, edit, delete, search (title, author, ISBN)
- Issue, return and renew books
- Fine calculation and payment for late returns
- Reservation of issued books
- Reports (issued books, overdue list, fine collection)
- Basic security and browser compatibility

### Out-of-Scope
- Barcode/RFID scanner hardware testing
- Integration with external e-journal/e-book providers
- Accounting/ERP integration
- Full load and stress testing
- Data migration of old library records

## 3. Test Objectives
- Verify every functional requirement works as specified.
- Ensure issue/return and fine calculations are accurate.
- Validate input validations and error handling.
- Confirm role-based access control.
- Identify and track defects to closure; ensure no critical defects at release.

## 4. Testing Approach
| Aspect | Details |
|---|---|
| Levels | Unit (dev), Integration, System, UAT |
| Types | Smoke, Functional, Regression, Usability, Security, Compatibility |
| Techniques | EP, BVA, Decision table (fine rules), Error guessing |
| Execution | Manual + Selenium (Python) for login, search and regression |
| Defect management | Jira / Excel tracker; lifecycle New → Assigned → Open → Fixed → Retest → Closed/Reopened |
| Traceability | RTM linking requirements → test cases → defects |

## 5. Schedule
| Activity | Duration |
|---|---|
| Requirement study & planning | 1 week |
| Test case design & review | 1.5 weeks |
| Environment setup + smoke test | 3 days |
| Test execution (Cycle 1) | 2 weeks |
| Defect retest & Cycle 2 | 1 week |
| Regression + UAT | 1 week |
| Test closure & report | 3 days |

## 6. Test Environment
| Item | Specification |
|---|---|
| Hardware | PC i5, 8 GB RAM, 256 GB SSD |
| OS | Windows 11 / Ubuntu |
| Browsers | Chrome, Firefox, Edge |
| Server | Apache + PHP/Java server (QA instance) |
| Database | MySQL with dummy library data |
| Tools | Selenium, Python, Jira, Excel |

## 7. Resources & Responsibilities
| Role | Responsibility |
|---|---|
| Test Lead | Plan, assign, monitor, report |
| Test Engineers (2) | Design and execute test cases, log defects |
| Automation Tester (1) | Selenium scripts |
| Developers | Fix defects, unit testing |
| Librarian (user rep.) | Clarifications and UAT |

## 8. Risks & Mitigation
| Risk | Mitigation |
|---|---|
| Requirement changes mid-cycle | Change control; update RTM and cases |
| Test environment downtime | Backup server; regular DB snapshots |
| Incomplete/late build | Buffer in schedule; prioritise core modules |
| Wrong fine calculation logic found late | Early decision-table testing of fine rules |
| Limited tester availability | Cross-training; automation of regression |

## 9. Deliverables
Test Plan, Test Scenarios & Cases, RTM, Test Data, Automation Scripts, Defect Reports, Status Reports, Test Summary Report.

## 10. Entry & Exit Criteria
**Entry:** SRS approved · test cases reviewed · build deployed & smoke test passed · environment and data ready.

**Exit:** All planned test cases executed · no open Critical/High defects · ≥ 95% pass rate · RTM coverage 100% · Test Summary Report signed off.
