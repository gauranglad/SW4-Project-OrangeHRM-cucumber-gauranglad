package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddUserPage extends Utility {

    @FindBy(xpath = "//label[text()='User Role']/parent::div/following-sibling::div//div[contains(@class,'oxd-select-text-input')]")
    WebElement userRole;

    @FindBy(xpath = "//label[text()='Employee Name']/parent::div/following-sibling::div//input")
    WebElement employeeName;

    @FindBy(xpath = "//label[text()='Username']/parent::div/following-sibling::div//input")
    WebElement username;

    @FindBy(xpath = "//label[text()='Status']/parent::div/following-sibling::div//div[contains(@class,'oxd-select-text-input')]")
    WebElement status;

    @FindBy(xpath = "//label[text()='Password']/parent::div/following-sibling::div//input")
    WebElement password;

    @FindBy(xpath = "//label[text()='Confirm Password']/parent::div/following-sibling::div//input")
    WebElement confirmPassword;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement saveButton;

    @FindBy(xpath = "//button[text()='Cancel']")
    WebElement cancelButton;

    public void selectUserRole(String role) {
        userRole.click();
        driver.findElement(By.xpath("//div[@role='option']//span[text()='" + role + "']")).click();
    }

    public void enterEmployeeName(String nameEmployee) {
        employeeName.clear();
        employeeName.sendKeys(nameEmployee);
    }

    public void enterUsername(String userName) {
        username.clear();
        username.sendKeys(userName);
    }

    public void selectStatus(String statusDropdown) {
        status.click();
        driver.findElement(By.xpath("//div[@role='option']//span[text()='" + statusDropdown + "']")).click();
    }

    public void enterPassword(String passwordE) {
        password.clear();
        password.sendKeys(passwordE);
    }

    public void enterConfirmPassword(String confirmPasswordE) {
        confirmPassword.clear();
        confirmPassword.sendKeys(confirmPasswordE);
    }

    public void clickSave() {
        saveButton.click();
    }

    public void clickCancel() {
        cancelButton.click();
    }
}
