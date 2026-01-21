Feature: Login functionality
  As a registered user
  I want to log into the application
  So that I can access my account

  #Sending data via DataTable with header

  Scenario Outline: Successful login with given valid credentials
    Given the user is on the login site
    When the user enters <Username> and <Password>
    And clicks login

    Examples:
      | Username            | Password  |
      | "user@premiumbank.com" | "Bank@123"  |
      | "user@premium.com"     | "Bank@321"  |



