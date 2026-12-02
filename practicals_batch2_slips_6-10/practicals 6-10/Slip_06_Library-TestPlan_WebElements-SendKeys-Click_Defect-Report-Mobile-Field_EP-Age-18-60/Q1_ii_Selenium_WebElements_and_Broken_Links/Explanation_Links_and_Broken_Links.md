# Handling form WebElements
| WebElement | Locate with | Action | Method |
|---|---|---|---|
| TextBox | `find_element(By.NAME / ID / XPATH, ...)` | type text | `send_keys("text")` (use `clear()` first) |
| Submit Button | `find_element(By.CSS_SELECTOR / ID, ...)` | press button | `click()` |

Expected output of `form_webelements_demo.py`:
```
Text entered : Hello Selenium
Result message: Received!
Page title    : Web form
```

# Identifying all links and broken links with Selenium WebDriver
1. Open the page using `driver.get(url)`.
2. All links are `<a>` tags → `links = driver.find_elements(By.TAG_NAME, "a")`.
3. Read each link's URL → `link.get_attribute("href")`; ignore empty, `javascript:` and `mailto:` values.
4. Selenium cannot read HTTP status codes, so send an HTTP request to each URL using Python `requests` (`requests.head(url)` / `requests.get(url)`).
5. Check status code: **< 400 → valid link**, **>= 400 (404 Not Found, 500 Server Error, etc.) or connection failure → broken link**.
6. Print every link with status and count the broken ones.

The complete working program is in `broken_links_checker.py` (same folder).
