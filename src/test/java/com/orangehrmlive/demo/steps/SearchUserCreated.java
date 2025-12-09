package com.orangehrmlive.demo.steps;

import com.beust.ah.A;
import com.orangehrmlive.demo.pages.ViewSystemUsersPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import javax.swing.text.View;
import java.util.Map;

public class SearchUserCreated {
    @And("I enter username to search user")
    public void iEnterUsernameToSearchUser(DataTable dataTable) {
        Map<String,String> userData = dataTable.asMap(String.class,String.class);
        new ViewSystemUsersPage().enterUsername(userData.get("UserName"));
        new ViewSystemUsersPage().selectUserRole(userData.get("UserRole"));
        new ViewSystemUsersPage().selectStatus(userData.get("Status"));
    }

    @And("I click on search button")
    public void iClickOnSearchButton() {
        new ViewSystemUsersPage().clickSearchButton();
    }

    @Then("I should see user created in search result")
    public void iShouldSeeUserCreatedInSearchResult() {
        Assert.assertEquals(new ViewSystemUsersPage().findUser("FMLName1"),"FMLName1","User not found ");
    }

    @And("I select user created from search result")
    public void iSelectUserCreatedFromSearchResult() {
        new ViewSystemUsersPage().clickOnUserCheckbox();
    }

    @And("I click on delete button")
    public void iClickOnDeleteButton() {
        new ViewSystemUsersPage().clickDeleteButton();
    }

    @And("I confirm to delete user")
    public void iConfirmToDeleteUser() {
        new ViewSystemUsersPage().clickOnDeleteButton();
    }

}
