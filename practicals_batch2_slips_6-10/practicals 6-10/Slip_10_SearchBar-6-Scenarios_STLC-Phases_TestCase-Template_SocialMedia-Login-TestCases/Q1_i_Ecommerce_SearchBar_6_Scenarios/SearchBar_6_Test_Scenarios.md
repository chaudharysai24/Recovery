# Test Scenarios – E-commerce Search Bar

| Scenario ID | Category | Test Scenario | Expected Result | Priority |
|---|---|---|---|---|
| TS_SB_01 | Valid search | Enter an exact existing product name (e.g. "iPhone 15") and press Enter/click Search | Matching products displayed | High |
| TS_SB_02 | Invalid / non-existing | Search for a product that doesn't exist (e.g. "qwerty12345") | "No results found" with suggestions; no error | High |
| TS_SB_03 | Partial keyword / auto-suggestion | Type partial text (e.g. "lap") | Auto-suggest list appears with relevant items; clicking one opens its results | Medium |
| TS_SB_04 | Empty search | Click Search with empty box / spaces only | No results page or prompt to enter keyword; no crash | Medium |
| TS_SB_05 | Special characters | Enter `@#$%^&*` or `<script>alert(1)</script>` | Input handled safely; no script execution or server error | High |
| TS_SB_06 | Response & navigation | Verify result load time and that clicking a result opens the product detail page; back button returns to results | Results load within acceptable time (≈ 2–3 s); navigation correct | Medium |
| TS_SB_07 | Case-insensitivity (extra) | Search "SHOES", "shoes", "ShOeS" | Same results for all | Low |
