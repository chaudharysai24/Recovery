"""
Selenium WebDriver program: find all links on a webpage and check for broken links.

Install : pip install selenium requests
Run     : python broken_links_checker.py
(Selenium 4.6+ downloads the matching ChromeDriver automatically.)
"""
from selenium import webdriver
from selenium.webdriver.common.by import By
import requests

URL = "https://the-internet.herokuapp.com/status_codes"   # change to any page


def check_link(url):
    """Return (status_code, result) for a URL."""
    try:
        resp = requests.head(url, allow_redirects=True, timeout=10)
        if resp.status_code in (403, 405):          # some servers reject HEAD
            resp = requests.get(url, allow_redirects=True, timeout=10, stream=True)
        code = resp.status_code
        return code, ("BROKEN" if code >= 400 else "VALID")
    except requests.RequestException as e:
        return "ERR", f"BROKEN ({type(e).__name__})"


def main():
    driver = webdriver.Chrome()
    driver.maximize_window()
    driver.get(URL)

    # Collect hrefs first (avoids StaleElementReferenceException)
    anchors = driver.find_elements(By.TAG_NAME, "a")
    hrefs = []
    for a in anchors:
        href = a.get_attribute("href")
        if href and href.startswith(("http://", "https://")):
            hrefs.append(href)
    hrefs = list(dict.fromkeys(hrefs))               # remove duplicates, keep order
    driver.quit()

    print(f"Total links found: {len(hrefs)}\n")
    print(f"{'No':<4}{'Status':<8}{'Result':<28}Link")
    print("-" * 90)

    broken = 0
    for i, link in enumerate(hrefs, 1):
        code, result = check_link(link)
        if result.startswith("BROKEN"):
            broken += 1
        print(f"{i:<4}{str(code):<8}{result:<28}{link}")

    print("-" * 90)
    print(f"Valid links : {len(hrefs) - broken}")
    print(f"Broken links: {broken}")


if __name__ == "__main__":
    main()
