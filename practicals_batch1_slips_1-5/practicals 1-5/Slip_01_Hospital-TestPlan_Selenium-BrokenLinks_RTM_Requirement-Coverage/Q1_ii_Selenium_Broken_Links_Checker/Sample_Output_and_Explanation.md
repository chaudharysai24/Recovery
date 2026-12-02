# Logic (steps)
1. Launch Chrome and open the page.
2. `find_elements(By.TAG_NAME, "a")` → all anchor tags.
3. `get_attribute("href")` → URL of each link; skip empty / `javascript:` / `mailto:` links.
4. Send an HTTP request (`requests.head`, fallback `get`) to each URL.
5. Status code **>= 400** (or connection error) → **Broken**; otherwise **Valid**.
6. Print every link with its status and the final count.

# Sample Output (illustrative – actual output depends on the page and network)
```
Total links found: 5

No  Status  Result                      Link
------------------------------------------------------------------------------------------
1   200     VALID                       https://the-internet.herokuapp.com/
2   200     VALID                       https://the-internet.herokuapp.com/status_codes/200
3   200     VALID                       https://the-internet.herokuapp.com/status_codes/301
4   404     BROKEN                      https://the-internet.herokuapp.com/status_codes/404
5   500     BROKEN                      https://the-internet.herokuapp.com/status_codes/500
------------------------------------------------------------------------------------------
Valid links : 3
Broken links: 2
```
> Take a screenshot of your real console output during the exam and paste it here.
