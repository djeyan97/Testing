Feature: Login functionality
  As a registered user
  I want to log into the application
  So that I can access my account

  #Sending data from feature file to step definition

  Scenario: Successful login with valid credentials
    Given the user is on login page
    When the user enters valid username "user@premiumbank.com"
    And the user enters a valid password "Bank@123"
    And clicks login button
    Then the user should be redirected.