"""
Demonstrates handling of form WebElements (TextBox and Submit Button)
using send_keys() and click() with Selenium (Python).

Install : pip install selenium
Run     : python form_webelements_demo.py
Site    : official Selenium practice form
"""
import time
from selenium import webdriver
from selenium.webdriver.common.by import By

driver = webdriver.Chrome()
driver.maximize_window()
driver.get("https://www.selenium.dev/selenium/web/web-form.html")

# 1. Locate TextBox and type text -> send_keys()
text_box = driver.find_element(By.NAME, "my-text")
text_box.clear()
text_box.send_keys("Hello Selenium")
print("Text entered :", text_box.get_attribute("value"))

# 2. Locate Submit button and click -> click()
submit_btn = driver.find_element(By.CSS_SELECTOR, "button[type='submit']")
submit_btn.click()

# 3. Verify result
time.sleep(2)
message = driver.find_element(By.ID, "message").text
print("Result message:", message)          # Received!
print("Page title    :", driver.title)

driver.save_screenshot("form_output.png")  # attach this screenshot
driver.quit()
