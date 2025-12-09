Feature: Search user created and delete user feature
  In order to perform successful search and delete user
  As a User
  I have to enter correct username to search and delete user

@sanity @regression
  Scenario:User should login successfully and search user created
    Given I am on loginpage
    When I enter valid username and password
    And I should login successfully
    And I click on admin panel
    And  I should navigate to admin panel successfully
    And I enter username to search user
      | UserName | CtmmuFBxYF |
      | UserRole | ESS        |
      | Status   | Enabled    |
    And I click on search button
    Then I should see user created in search result

@smoke @regression
  Scenario: User should login successfully search user created and delete user
    Given I am on loginpage
    When I enter valid username and password
    And I should login successfully
    And I click on admin panel
    And  I should navigate to admin panel successfully
    And I enter username to search user
      | UserName | FMLName1 |
      | UserRole | ESS      |
      | Status   | Enabled  |
    And I click on search button
    And I should see user created in search result
    And I select user created from search result
    And I click on delete button
    Then I confirm to delete user

