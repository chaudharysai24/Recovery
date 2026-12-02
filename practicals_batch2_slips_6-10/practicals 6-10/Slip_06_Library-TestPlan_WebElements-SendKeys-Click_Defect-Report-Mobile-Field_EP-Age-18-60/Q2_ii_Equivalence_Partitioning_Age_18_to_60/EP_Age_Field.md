# Equivalence Partitioning – Age field (valid 18 to 60)

## Equivalence classes
| Class | Description | Range | Type |
|---|---|---|---|
| EC1 | Age below minimum | < 18 (≤ 17) | Invalid |
| EC2 | Age within range | 18 – 60 | **Valid** |
| EC3 | Age above maximum | > 60 (≥ 61) | Invalid |
| EC4 | Non-numeric characters | letters / special characters | Invalid |
| EC5 | Blank / empty | – | Invalid |
| EC6 | Decimal / negative | 25.5, −5 | Invalid |

## Representative test inputs
| TC ID | Class | Input | Expected result |
|---|---|---|---|
| TC_AGE_01 | EC1 | 10 | Rejected – "Age must be between 18 and 60" |
| TC_AGE_02 | EC2 | 35 | Accepted |
| TC_AGE_03 | EC3 | 75 | Rejected – "Age must be between 18 and 60" |
| TC_AGE_04 | EC4 | abc | Rejected – "Enter numeric value" |
| TC_AGE_05 | EC5 | (blank) | Rejected – "Age is required" |
| TC_AGE_06 | EC6 | 25.5 | Rejected – "Enter a whole number" |
| TC_AGE_07 | EC6 | −5 | Rejected – "Age must be between 18 and 60" |

One value from each class is enough because all values of a class are expected to behave identically. (BVA values 17, 18, 19, 59, 60, 61 can further be added for boundary checking.)
