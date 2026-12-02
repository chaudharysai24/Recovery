"""
Python Selenium program: launch a browser and open a specified website.

Install : pip install selenium
Run     : python open_website.py
"""
import time
from selenium import webdriver

URL = "https://www.google.com"        # specified website

driver = webdriver.Chrome()           # launch Chrome (Selenium Manager handles the driver)
driver.maximize_window()              # maximise browser window

driver.get(URL)                       # open the website
time.sleep(3)                         # keep it open to observe

print("Website opened :", driver.current_url)
print("Page title     :", driver.title)

driver.quit()                         # close browser
