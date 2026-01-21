Feature: Login functionality
  As a registered user
  I want to log into the application
  So that I can access my account

  #Sending data via DataTable with header

  Scenario: Successful login with given valid credentials
    Given the user is on login site
    When the user enters his/her valid username and password
    |Username|Password|
    |user@premiumbank.com|Bank@123|
    And clicks login.