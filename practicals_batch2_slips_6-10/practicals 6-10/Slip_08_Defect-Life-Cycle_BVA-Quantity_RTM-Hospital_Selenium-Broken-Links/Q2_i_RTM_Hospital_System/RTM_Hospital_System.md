# Requirements Traceability Matrix (RTM) – Hospital System

| Req ID | Requirement | Test Case ID | Test Case Description | Priority | Execution Status |
|---|---|---|---|---|---|
| REQ-01 | Register Patient | TC_REG_01 | Register patient with all valid mandatory details | High | Pass |
| REQ-01 | Register Patient | TC_REG_02 | Register with mandatory fields blank – error shown | High | Pass |
| REQ-01 | Register Patient | TC_REG_03 | Register duplicate patient (same mobile/ID) – rejected | Medium | Fail |
| REQ-02 | Book Appointment | TC_APT_04 | Book appointment for available doctor slot | High | Pass |
| REQ-02 | Book Appointment | TC_APT_05 | Book an already-booked slot – system blocks | High | Pass |
| REQ-02 | Book Appointment | TC_APT_06 | Book appointment with past date – rejected | Medium | Blocked |
| REQ-03 | Generate Bill | TC_BIL_07 | Generate bill for completed appointment with correct total | High | Pass |
| REQ-03 | Generate Bill | TC_BIL_08 | Generate bill with discount/tax – calculation verified | Medium | Not Run |

**Summary:** 3 requirements → 8 test cases | Pass: 5 | Fail: 1 | Blocked: 1 | Not Run: 1

**Status legend:** Pass = expected = actual · Fail = mismatch (defect raised) · Blocked = cannot run due to dependency/defect · Not Run = pending.
