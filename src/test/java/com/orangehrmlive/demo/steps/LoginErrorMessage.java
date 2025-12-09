package com.orangehrmlive.demo.steps;

import com.orangehrmlive.demo.pages.HomePage;
import com.orangehrmlive.demo.pages.LoginPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginErrorMessage {
    @And("I should see company logo is displayed on homepage")
    public void iShouldSeeCompanyLogoIsDisplayedOnHomepage() {
        new HomePage().isLogoDisplayed();
    }

    @And("I click on user profile logo and click on logout link")
    public void iClickOnUserProfileLogoAndClickOnLogoutLink() {
       new HomePage().clickOnUserDropdown("Logout");
    }

    @Then("I should logout successfully and back to login page")
    public void iShouldLogoutSuccessfullyAndBackToLoginPage() {
        Assert.assertEquals(new LoginPage().getLoginText(),"Login","Heading not display as per requirement");
    }

    @When("I enter {string} and {string}")
    public void iEnterAnd(String userName, String password) {
        new LoginPage().enterUsername(userName);
        new LoginPage().enterPassword(password);
    }

    @Then("I should see error message {string}")
    public void iShouldSeeErrorMessage(String errorMessage) {
        Assert.assertEquals(new LoginPage().errorMessage(),errorMessage,"Error Message not display");
    }

    @And("I click on login button")
    public void iClickOnLoginButton() {
        new LoginPage().clickLoginButton();
    }
}
