@Android @Login
Feature: Invalid Login
  The purpose of this feature is to test invalid login scenarios

  Scenario: Login with invalid credentials
    Given I am on the login page
    When I fill the email field with "usuario@invalido.com"
    And I fill the password field with "passwordIncorrecto123"
    Then an error message is displayed
    And the error message contains "Incorrect password"

  Scenario: Login with empty email
    Given I am on the login page
    When I click on Sign in with email button
    And I leave the email field empty
    And I try to continue
    Then an error message is displayed
    And the error message contains "Enter an email address to continue"

  Scenario: Login with empty password
    Given I am on the login page
    When I fill the email field with "usuario@email.com"
    And I leave the password field empty
    Then the password field should be empty or disabled
