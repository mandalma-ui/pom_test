Feature:Customers

Scenario: Add a new Customer
  Given User launches Chrome Driver
  When User opens URL "http://admin-demo.nopcommerce.com/login"
  And User enters email as "admin@yourstore.com" and password "admin"
  And User clicks on Login
  Then User can view Dashboard
  When User click on customer Menu
  And click on customer Menu Item
  And click on Add new button
  Then User can view add new customer page
  When user Enter customer info
  And  click on Search button
  Then User can view text message "No data available in table" 
  And User closes the browser
  