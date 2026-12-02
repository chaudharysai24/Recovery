"""
Automate a login form with Selenium (Python): locate username & password fields,
enter test data, click Login, and verify the resulting message/page.

Install : pip install selenium
Run     : python login_automation.py
Demo site: https://the-internet.herokuapp.com/login
Valid credentials -> tomsmith / SuperSecretPassword!
"""
import time
from selenium import webdriver
from selenium.webdriver.common.by import By


def login_and_verify(driver, username, password, expected_text):
    driver.get("https://the-internet.herokuapp.com/login")
    driver.find_element(By.ID, "username").send_keys(username)
    driver.find_element(By.ID, "password").send_keys(password)
    driver.find_element(By.CSS_SELECTOR, "button.radius").click()
    time.sleep(1)
    message = driver.find_element(By.ID, "flash").text
    status = "PASS" if expected_text in message else "FAIL"
    print(f"user='{username}' | URL={driver.current_url}")
    print(f"   message  : {message.strip().splitlines()[0]}")
    print(f"   expected : {expected_text}  ->  {status}\n")
    return status


driver = webdriver.Chrome()
driver.maximize_window()
try:
    # Test 1: valid credentials
    login_and_verify(driver, "tomsmith", "SuperSecretPassword!",
                     "You logged into a secure area!")
    # Test 2: invalid password
    login_and_verify(driver, "tomsmith", "wrongpass",
                     "Your password is invalid!")
finally:
    driver.quit()
