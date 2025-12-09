package com.orangehrmlive.demo.steps;

import com.orangehrmlive.demo.pages.*;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Map;

public class LoginStep {
    @Given("I am on loginpage")
    public void iAmOnLoginpage() {

    }

    @When("I enter valid username and password")
    public void iEnterValidUsernameAndPassword() {
        new LoginPage().enterUsername("Admin");
        new LoginPage().enterPassword("admin123");
    }

    @Then("I should login successfully")
    public void iShouldLoginSuccessfully() {
        new LoginPage().clickLoginButton();
    }

    @When("I click on admin panel")
    public void iClickOnAdminPanel() {
        new HomePage().clickAdminTab();
    }

    @Then("I should navigate to admin panel successfully")
    public void iShouldNavigateToAdminPanelSuccessfully() {
        Assert.assertEquals(new AdminPage().getSystemUSerText(), "System Users", "Not display as per requirement");
    }

    @And("I click on add user")
    public void iClickOnAddUser() {
        new ViewSystemUsersPage().clickAddButton();
    }

    @Then("I should navigate to add user page successfully")
    public void iShouldNavigateToAddUserPageSuccessfully() {
        Assert.assertEquals(new ViewSystemUsersPage().getAddUserText(), "Add User", "Not display as per requirement");
    }

    @And("I enter user details to add user")
    public void iEnterUserDetailsToAddUser(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMap(String.class, String.class);
        new AddUserPage().selectUserRole(userData.get("UserRole"));
        new AddUserPage().enterEmployeeName(userData.get("Employee"));
        new AddUserPage().enterUsername(userData.get("Username"));
        new AddUserPage().selectStatus(userData.get("Status"));
        new AddUserPage().enterPassword(userData.get("Password"));
        new AddUserPage().enterConfirmPassword(userData.get("ConfirmPwd"));
    }

    @Then("I should add user successfully")
    public void iShouldAddUserSuccessfully() {
        new AddUserPage().clickSave();
    }
}
