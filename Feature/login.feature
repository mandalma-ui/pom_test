Feature: Login

Scenario: Login Functionality
  Given User launches Chrome Driver
  When User opens URL "http://admin-demo.nopcommerce.com/login"
  And User enters email as "admin@yourstore.com" and password "admin"
  And User clicks on Login
  Then Page Title should be "Dashboard / nopCommerce administration"
  When User clicks on Log out link
  Then Page Title should be "nopCommerce demo store. Login"
  And User closes the browser
  
