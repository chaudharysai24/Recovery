# Boundary Value Analysis – Quantity field (valid range 1 to 10)

Boundaries: **minimum = 1**, **maximum = 10**.

| TC ID | Boundary | Test Input | Valid / Invalid | Expected Result |
|---|---|---|---|---|
| TC_BVA_01 | Min − 1 | 0 | Invalid | Rejected – error "Quantity must be between 1 and 10" |
| TC_BVA_02 | Min | 1 | Valid | Accepted – 1 item added |
| TC_BVA_03 | Min + 1 | 2 | Valid | Accepted – 2 items added |
| TC_BVA_04 | Max − 1 | 9 | Valid | Accepted – 9 items added |
| TC_BVA_05 | Max | 10 | Valid | Accepted – 10 items added |
| TC_BVA_06 | Max + 1 | 11 | Invalid | Rejected – error "Quantity must be between 1 and 10" |

Defects typically occur at boundaries (e.g. `<` coded instead of `<=`), so these six values give maximum defect-detection with minimum test cases.
