package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminPage extends Utility {
    @FindBy(xpath = "//li[@class='oxd-topbar-body-nav-tab --parent --visited']")
    WebElement userManagement;

    @FindBy(xpath = "//body/div[@id='app']/div[@class='oxd-layout orangehrm-upgrade-layout']/div[@class='oxd-layout-navigation']/header[@class='oxd-topbar']/div[@class='oxd-topbar-body']/nav[@aria-label='Topbar Menu']/ul/li[1]")
    WebElement jobTab;

    @FindBy(xpath = "//li[@class='--active oxd-topbar-body-nav-tab --parent']")
    WebElement organization;

    @FindBy(xpath = "//h5[text()='System Users']")
    WebElement systemUserText;

    public String getSystemUSerText(){
       return getTextFromElement(systemUserText);
    }

    public void clickUserManagement(){
        clickOnElement(userManagement);
    }

    public void clickJobTab(){
        clickOnElement(jobTab);
    }

    public void clickOrganizationTab(){
        clickOnElement(organization);
    }

}
