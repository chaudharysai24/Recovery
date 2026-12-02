# Equivalence Partitioning (EP) and Boundary Value Analysis (BVA)

## Equivalence Partitioning
A black-box technique that divides input data into **partitions (classes)** whose members are expected to behave the same way. Testing **one representative value** per class is enough, which reduces the number of test cases while keeping coverage.

## Boundary Value Analysis
A black-box technique based on the fact that defects cluster at the **edges** of input ranges. Test values **at, just below and just above** each boundary (min−1, min, min+1, max−1, max, max+1). BVA complements EP.

## Quantity field accepting 1 to 10

### Equivalence classes
| Class | Range | Type | Representative value | Expected result |
|---|---|---|---|---|
| EC1 | ≤ 0 (below 1) | Invalid | −5 (or 0) | Error: quantity must be between 1 and 10 |
| EC2 | 1 – 10 | **Valid** | 5 | Accepted |
| EC3 | ≥ 11 (above 10) | Invalid | 15 | Error: quantity must be between 1 and 10 |
| EC4 (optional) | Non-numeric / blank | Invalid | "abc" / blank | Error: enter a valid number |

### Boundary test values
| Test value | Boundary | Valid / Invalid | Expected result |
|---|---|---|---|
| 0 | min − 1 | Invalid | Rejected |
| 1 | min | Valid | Accepted |
| 2 | min + 1 | Valid | Accepted |
| 9 | max − 1 | Valid | Accepted |
| 10 | max | Valid | Accepted |
| 11 | max + 1 | Invalid | Rejected |
