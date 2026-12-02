# Requirement Coverage Calculation

**Formula**

Requirement Coverage % = (Requirements mapped to test cases ÷ Total requirements) × 100

**Calculation**

= (45 ÷ 50) × 100 = 0.9 × 100 = **90 %**

- Covered requirements: 45
- Uncovered requirements: 50 − 45 = **5** (10 % gap)

**Next action to reach 100 % coverage**
1. Scan the RTM and identify the **5 requirements with no test case** mapped.
2. Review them with the BA/stakeholders to confirm they are valid and testable.
3. Design new test cases (positive, negative, boundary) for each of the 5 requirements.
4. Add the new test case IDs to the RTM against those requirements.
5. Review, execute the new test cases, log defects and update the status.
6. Re-calculate coverage → (50 ÷ 50) × 100 = **100 %**.

> Note: Coverage shows requirements *mapped*; also track execution/pass percentage separately.
