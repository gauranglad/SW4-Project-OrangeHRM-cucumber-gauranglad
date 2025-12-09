package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends Utility {

    @FindBy(xpath = "//img[@alt='client brand banner']")
    WebElement orangeHRMlogo;

    public boolean isLogoDisplayed() {
        return orangeHRMlogo.isDisplayed();
    }

    @FindBy(xpath = "//li[1]//a[1]//span[1]")
    WebElement adminTab;

    public void clickAdminTab() {
        clickOnElement(adminTab);
    }

    @FindBy(xpath = "//span[normalize-space()='PIM']")
    WebElement pimTab;

    public void clickPIMTab() {
        clickOnElement(pimTab);
    }

    @FindBy(xpath = "//span[normalize-space()='Leave']")
    WebElement leaveTab;

    public void clickLeaveTab() {
        clickOnElement(leaveTab);
    }

    @FindBy(xpath = "//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='Dashboard']")
    WebElement dashboardTab;

    public void clickDashboardTab() {
        clickOnElement(dashboardTab);
    }

    @FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
    WebElement userMenuSelect;

    public void clickOnUserDropdown(String menuClick) {
        clickOnElement(userMenuSelect);
        driver.findElement(By.xpath("//div[@class='oxd-topbar-header-userarea']//ul[@class='oxd-dropdown-menu']//li/a[text()='" + menuClick + "']")).click();
    }

}
