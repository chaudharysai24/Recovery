# End-to-End Test Scenarios – ATM System

| Module | Scenario ID | Description | Priority |
|---|---|---|---|
| Cash Withdrawal | ATM_E2E_01 | Insert valid card → enter correct PIN → select Withdraw → choose account type → enter valid amount (within balance & limit) → cash dispensed → balance deducted → receipt printed → card returned | High |
| PIN Change | ATM_E2E_02 | Insert valid card → enter current PIN → select PIN Change → enter new PIN twice (matching) → confirmation shown → logout → re-login with new PIN succeeds, old PIN fails | High |
| Authentication | ATM_E2E_03 | Insert valid card → enter wrong PIN three times → card is blocked/retained → message shown → further transactions denied until card is unblocked by bank | High |
| Cash Withdrawal | ATM_E2E_04 | Withdraw amount greater than account balance (or above daily limit) → transaction declined with message; no cash dispensed; balance unchanged | High |
| Balance Enquiry / Mini Statement | ATM_E2E_05 | Insert card → PIN → Balance Enquiry → balance shown → Mini Statement → last transactions (including the earlier withdrawal) displayed/printed | Medium |
