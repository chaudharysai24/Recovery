```
user='tomsmith' | URL=https://the-internet.herokuapp.com/secure
   message  : You logged into a secure area!
   expected : You logged into a secure area!  ->  PASS

user='tomsmith' | URL=https://the-internet.herokuapp.com/login
   message  : Your password is invalid!
   expected : Your password is invalid!  ->  PASS
```
(Illustrative – verify with your own run. Replace the URL/locators for your own login page.)
