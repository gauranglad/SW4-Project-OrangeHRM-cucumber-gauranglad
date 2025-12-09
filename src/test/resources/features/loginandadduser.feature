#@regression
Feature: Login and Add user feature
  In Order to perform successful login and add user
  As a User
  I have to enter correct username and password and add user details

  @sanity @regression
  Scenario: User should login successfully with valid credentials
    Given I am on loginpage
    When I enter valid username and password
    Then I should login successfully

  @smoke @regression
  Scenario: User should go to admin panel successfully
    Given I am on loginpage
    When I enter valid username and password
    And  I should login successfully
    And  I click on admin panel
    Then I should navigate to admin panel successfully
@regression
  Scenario: User should go to admin panel successfully and click on add user
    Given I am on loginpage
    When I enter valid username and password
    And  I should login successfully
    And  I click on admin panel
    And I should navigate to admin panel successfully
    And I click on add user
    Then I should navigate to add user page successfully

    @regression
  Scenario: User should go to admin panel successfully and click on add user
    Given I am on loginpage
    When I enter valid username and password
    And  I should login successfully
    And  I click on admin panel
    And I should navigate to admin panel successfully
    And I click on add user
    And I should navigate to add user page successfully
    And I enter user details to add user
      | UserRole   | ESS        |
      | Employee   | John Smith |
      | Username   | test.user1 |
      | Status     | Enabled    |
      | Password   | Pass@123   |
      | ConfirmPwd | Pass@123   |
    Then I should add user successfully
