package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ViewSystemUsersPage extends Utility {

    @FindBy(xpath = "//h6[text()='System Users']")
    WebElement systemUserText;

    @FindBy(xpath = "//label[text()='Username']/parent::div/following-sibling::div//input")
    WebElement userName;

    @FindBy(xpath = "//label[text()='User Role']/parent::div/following-sibling::div//div[contains(@class,'oxd-select-text-input')]")
    WebElement userRole;

    @FindBy(xpath = "//label[text()='Employee Name']/parent::div/following-sibling::div//input")
    WebElement employeeName;


    @FindBy(xpath = "//label[text()='Status']/parent::div/following-sibling::div//div[contains(@class,'oxd-select-text-input')]")
    WebElement status;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement searchButton;

    @FindBy(xpath = "//button[normalize-space()='Reset']")
    WebElement resetButton;

    @FindBy(xpath = "//button[normalize-space()='Add']")
    WebElement addButton;

    @FindBy(xpath = "//i[@class='oxd-icon bi-trash']")
    WebElement deleteButton;

    @FindBy(xpath = "//h6[text()='Add User']")
    WebElement addUserText;

    @FindBy(xpath = "//div[@class='oxd-table-card-cell-checkbox']")
    WebElement userCheckbox;

    @FindBy(xpath = "//button[normalize-space()='No, Cancel']")
    WebElement yesDelete;

    public void clickOnDeleteButton() {
        clickOnElement(yesDelete);
    }

    public void clickOnUserCheckbox() {
        clickOnElement(userCheckbox);
    }

    public String getAddUserText() {
        return getTextFromElement(addUserText);
    }

    public void enterUsername(String username) {
        userName.clear();
        userName.sendKeys(username);
    }


    public void selectUserRole(String role) {
        userRole.click();
        driver.findElement(By.xpath("//div[@role='listbox']//span[text()='" + role + "']")).click();
    }

    public String findUser(String username) {
        return driver.findElement(By.xpath("//div[contains(text(),'" + username + "')]")).getText();
    }

    public void enterEmployeeName(String nameEmployee) {
        employeeName.clear();
        employeeName.sendKeys(nameEmployee);
    }

    public void selectStatus(String statusDropdown) {
        status.click();
        driver.findElement(By.xpath("//div[@role='listbox']//span[text()='" + statusDropdown + "']")).click();
    }

    public void clickSearchButton() {
        searchButton.click();
    }

    public void clickResetButton() {
        resetButton.click();
    }

    public void clickAddButton() {
        addButton.click();
    }

    public void clickDeleteButton() {
        deleteButton.click();
    }

}
