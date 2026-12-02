"""
Python Selenium script:
launch Chrome -> open website -> search keyword -> submit -> print page title -> close browser

Install : pip install selenium
Run     : python search_keyword.py
"""
import time
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.common.keys import Keys
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC

KEYWORD = "Selenium WebDriver"        # keyword to search

driver = webdriver.Chrome()           # 1. launch Google Chrome
driver.maximize_window()

try:
    driver.get("https://www.google.com")                    # 2. open website

    # accept cookie/consent popup if it appears (ignore if not)
    try:
        WebDriverWait(driver, 3).until(
            EC.element_to_be_clickable((By.XPATH, "//button[.//div[contains(text(),'Accept all')]]"))
        ).click()
    except Exception:
        pass

    search_box = WebDriverWait(driver, 10).until(
        EC.presence_of_element_located((By.NAME, "q"))
    )
    search_box.clear()
    search_box.send_keys(KEYWORD)                           # 3. type keyword
    search_box.send_keys(Keys.RETURN)                       # 4. submit search

    WebDriverWait(driver, 10).until(EC.title_contains(KEYWORD))
    print("Page Title:", driver.title)                      # 5. display page title
    time.sleep(2)
finally:
    driver.quit()                                           # 6. close browser
