# Viva – Slip 1

1. **What is a test plan?** A document describing scope, approach, resources, schedule and risks of testing activities.
2. **Difference between entry and exit criteria?** Entry = conditions to start testing; Exit = conditions to stop/declare testing complete.
3. **What is RTM?** A table mapping requirements to test cases (and defects) to ensure complete coverage.
4. **What is a broken link?** A link whose URL returns HTTP status 400 or above (e.g. 404, 500) or fails to connect.
5. **Which Selenium method finds all links?** `driver.find_elements(By.TAG_NAME, "a")`.
6. **Which attribute gives the URL?** `href` via `get_attribute("href")`.
7. **Why use `requests` with Selenium?** Selenium doesn't expose HTTP status codes; `requests` checks them.
8. **Formula for requirement coverage?** (Mapped requirements ÷ Total requirements) × 100.
9. **What is a risk in a test plan? Give an example.** A possible problem affecting testing, e.g. late build delivery; mitigated with buffer time.
10. **Define in-scope vs out-of-scope.** Features to be tested vs features explicitly not tested.
