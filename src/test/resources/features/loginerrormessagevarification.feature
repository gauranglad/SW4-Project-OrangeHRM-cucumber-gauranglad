Feature: Login Error Message verification
  In order to verify loggin error message
  As a User
  I want to see correct error message when i enter invalid data on login page
  and i wan to check company logo is present after login successfully

  @sanity @regression
  Scenario: User should login successfully and verify company logo is displayed
    Given I am on loginpage
    When I enter valid username and password
    And I should login successfully
    Then I should see company logo is displayed on homepage

  @smoke @regression
  Scenario: User should logout successfully and verify user back to login page
    Given I am on loginpage
    When I enter valid username and password
    And I should login successfully
    And I click on user profile logo and click on logout link
    Then I should logout successfully and back to login page

  @regression
  Scenario Outline: User should see error message with invlaid credentials
    Given I am on loginpage
    When I enter "<username>" and "<password>"
    And  I click on login button
    Then I should see error message "<errormessage>"
    Examples:
      | username | password | errormessage        |
      | adm      | admin123 | Invalid credentials |
      | admin    | pass     | Invalid credentials |
      |          | admin123 | Required            |
      | admin    |          | Required            |
      |          |          | Required            |
