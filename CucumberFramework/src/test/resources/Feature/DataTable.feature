Feature: Login functionality
  As a registered user
  I want to log into the application
  So that I can access my account

  #Sending data via DataTable without header

  Scenario: Successful login with valid credentials
    Given the user is on login
    When the user enters valid username and password
      |user@premiumbank.com|Bank@123|
    And click the login button
