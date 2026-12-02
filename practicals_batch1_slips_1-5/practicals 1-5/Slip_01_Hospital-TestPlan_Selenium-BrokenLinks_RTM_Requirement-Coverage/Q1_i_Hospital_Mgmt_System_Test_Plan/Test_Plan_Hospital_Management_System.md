# TEST PLAN – HOSPITAL MANAGEMENT SYSTEM (HMS)

| Field | Detail |
|---|---|
| Document ID | TP-HMS-001 |
| Version | 1.0 |
| Prepared by | Test Lead |
| Reviewed by | Project Manager |

## 1. Introduction & Objectives
The HMS automates hospital operations: patient registration, appointments, billing, pharmacy, lab and reporting.
**Objectives**
- Verify that all functional requirements are implemented correctly.
- Detect and report defects before release.
- Ensure patient data is accurate, secure and confidential.
- Validate usability for receptionists, doctors, billing staff and admins.
- Confirm the system is stable for go-live.

## 2. Scope
### In-Scope
- Login & role-based access (Admin, Doctor, Receptionist, Billing)
- Patient Registration / Search / Update
- Appointment Booking, Rescheduling, Cancellation
- Doctor & Department Management
- Billing & Payment (bill generation, discounts, receipts)
- Pharmacy and Lab modules
- Reports (daily OPD, revenue, patient history)
- Compatibility on supported browsers

### Out-of-Scope
- Third-party payment gateway / insurance provider internal systems
- Medical hardware integration (scanners, biometric devices)
- HR / Payroll module
- Legacy data migration testing
- Large-scale load/stress testing (only baseline performance is tested)

## 3. Testing Approach
| Aspect | Details |
|---|---|
| Levels | Unit (developers), Integration, System, UAT |
| Types | Smoke, Functional, Regression, Usability, Security, Compatibility, Basic Performance |
| Techniques | Equivalence Partitioning, Boundary Value Analysis, Decision Table, Error Guessing |
| Execution | Manual for new features; Selenium (Python) for regression & smoke suites |
| Defect handling | Logged in Jira/Bugzilla with severity & priority; lifecycle New → Assigned → Open → Fixed → Retest → Closed/Reopened |
| Traceability | RTM maintained to map requirements → test cases → defects |

## 4. Test Environment
| Item | Specification |
|---|---|
| Client | Windows 11 / Ubuntu PCs, 8 GB RAM, i5 or above |
| Browsers | Chrome, Firefox, Edge (latest) |
| App Server | Apache Tomcat / IIS (QA instance) |
| Database | MySQL / SQL Server with masked test data |
| Network | Hospital LAN simulation + broadband |
| Tools | Selenium WebDriver, Python, Jira, Excel/TestRail, Postman |

## 5. Schedule
| Activity | Duration | Timeline |
|---|---|---|
| Requirement analysis & test planning | 1 week | Week 1 |
| Test case design & review | 2 weeks | Weeks 2–3 |
| Environment setup & smoke test | 3 days | Week 3 |
| Test execution – Cycle 1 | 2 weeks | Weeks 4–5 |
| Defect fixing & retest – Cycle 2 | 1 week | Week 6 |
| Regression & UAT | 1 week | Week 7 |
| Test closure & sign-off | 3 days | Week 8 |

## 6. Resources & Responsibilities
| Role | Count | Responsibility |
|---|---|---|
| Test Manager / Lead | 1 | Planning, tracking, reporting |
| Test Engineers | 3 | Test design & execution |
| Automation Engineer | 1 | Selenium scripts, regression |
| Developer (support) | 2 | Fix defects |
| Business Analyst / Hospital staff | 1–2 | Clarifications, UAT |
| DBA / DevOps | 1 | Environment & data support |

## 7. Deliverables
Test Plan, Test Scenarios, Test Cases, RTM, Test Data, Automation Scripts, Defect Reports, Daily/Weekly Status Reports, Test Summary Report, UAT Sign-off.

## 8. Entry & Exit Criteria
**Entry**
- Requirements (SRS) approved and baselined
- Test plan and test cases reviewed
- Build deployed and smoke test passed
- Test environment and test data ready

**Exit**
- 100% planned test cases executed
- No open Critical/High defects; Medium/Low have agreed workarounds
- Pass rate ≥ 95% and requirement coverage 100%
- Test Summary Report approved by stakeholders

## 9. Risks & Mitigation
| # | Risk | Impact | Mitigation |
|---|---|---|---|
| 1 | Requirements change frequently | High | Change control; update RTM and test cases early |
| 2 | Test environment unavailable/unstable | High | Dedicated QA server; backups; environment checklist |
| 3 | Real patient data privacy exposure | High | Use masked/dummy data only |
| 4 | Late build delivery | Medium | Buffer time; prioritise critical modules first |
| 5 | Shortage of skilled testers | Medium | Cross-training; automate regression |
| 6 | Critical defects found late | High | Early smoke testing; risk-based testing |

## 10. Approval
| Name | Role | Signature / Date |
|---|---|---|
| | Project Manager | |
| | Test Lead | |
