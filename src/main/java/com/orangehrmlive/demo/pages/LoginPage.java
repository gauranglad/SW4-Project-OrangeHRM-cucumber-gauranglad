package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends Utility {

    @FindBy(name = "username")
    WebElement userName;

    public void enterUsername(String username) {
        sendTextToElement(userName, username);
    }

    @FindBy(name = "password")
    WebElement password;

    public void enterPassword(String pass) {
        sendTextToElement(password, pass);
    }

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginButton;

    public void clickLoginButton() {
        clickOnElement(loginButton);
    }

    @FindBy(xpath = "//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']")
    WebElement loginPanel;

    public String getLoginPanelText() {
        return getTextFromElement(loginPanel);
    }

    @FindBy(xpath = "//h5[text()='Login']")
    WebElement loginText;

    public String getLoginText() {
        return getTextFromElement(loginText);
    }

    @FindBy(xpath = "//span[contains(@class,'oxd-input-field-error-message') or contains(text(),'Invalid credentials')]")
    WebElement errorMessage;

    public String errorMessage() {
        return getTextFromElement(errorMessage);
    }
}
