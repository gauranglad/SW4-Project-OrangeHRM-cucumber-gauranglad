Feature: Search different users feature
  In order to perform successful search for different users
  As a User
  I have to enter correct username to search different users

  @sanity @regression
  Scenario Outline: User should login successfully and search different username
    Given I am on loginpage
    When I enter valid username and password
    And I should login successfully
    And I click on admin panel
    And I should navigate to admin panel successfully
    And I enter user name "<UserName>"
    And I enter user role "<UserRole>"
    And I enter status "<Status>"
    And I click on search button
    Then I should see different username"<UserName>" in search result
    Examples:
      | UserName      | UserRole | Status  |
      | Admin         | Admin    | Enabled |
      | FMLName       | ESS      | Enabled |
      | FMLName1      | ESS      | Enabled |
      | Jobinsam@6742 | ESS      | Enabled |