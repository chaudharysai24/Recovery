# High-Level Test Scenarios – E-commerce Website Search Bar

| Scenario ID | Type | Test Scenario | Expected Outcome | Priority |
|---|---|---|---|---|
| TS_SRCH_01 | Valid search | Search for an existing product by full name (e.g. "Samsung Galaxy S24") | Relevant matching products are listed | High |
| TS_SRCH_02 | Invalid search | Search for a non-existing product (e.g. "xyzabc123") | "No results found" message with suggestions; no crash | High |
| TS_SRCH_03 | Partial / auto-suggestion | Type partial keyword (e.g. "sams") | Auto-suggestion dropdown shows matching products/categories; selecting one opens results | Medium |
| TS_SRCH_04 | Invalid input | Submit search with empty field / only spaces | No search performed or validation message shown | Medium |
| TS_SRCH_05 | Special characters | Search with special characters / script (e.g. `@#$%`, `<script>`) | Handled safely; no error page or script execution | Medium |

**Priority legend:** High = core functionality, Medium = important, Low = cosmetic.
