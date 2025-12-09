package com.orangehrmlive.demo.steps;

import com.orangehrmlive.demo.pages.ViewSystemUsersPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class SearcDifferentUser {

    @And("I enter user name {string}")
    public void iEnterUserName(String userName) {
        new ViewSystemUsersPage().enterUsername(userName);
    }
    @And("I enter user role {string}")
    public void iEnterUserRole(String userRole) {
        new ViewSystemUsersPage().selectUserRole(userRole);
    }
    @And("I enter status {string}")
    public void iEnterStatus(String status) {
        new ViewSystemUsersPage().selectStatus(status);
    }

    @Then("I should see different username{string} in search result")
    public void iShouldSeeDifferentUsernameInSearchResult(String userName) {
        Assert.assertEquals(new ViewSystemUsersPage().findUser(userName),userName,"User not found ");
    }
}
