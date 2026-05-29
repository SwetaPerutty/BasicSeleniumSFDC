package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import playground.utils.ConfigReader;
import playground.utils.Constants;

public class SF_TC22_Leads_DefaultView extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        goToLeadsTab();

        WebElement viewDropDownList = waitForElement(driver.findElement(By.name("fcf")));
        String selectFromDropdown = "My Unread Leads";
        selectFromDropDown(viewDropDownList, selectFromDropdown, "View Dropdown List");

        WebElement userMenu = driver.findElement(By.id("userNavLabel"));
        click(userMenu,"User Menu");
        WebElement logOut = driver.findElement(By.xpath("//a[text()='Logout']"));
        click(logOut,"Logout");

        String expectedTitle = "Login | Salesforce";
        validatePageTitle(expectedTitle); //validate user is logged out and login page is displayed.

        //Login again to Salesforce application
        System.out.println("Logging back in to Salesforce");
        WebElement userName = driver.findElement(By.id("username"));    //username
        String userId = ConfigReader.read(Constants.CONFIG_FILE_PATH,"userName");
        userName.sendKeys(userId);
        WebElement password = driver.findElement(By.id("password"));    //pass
        String pass = ConfigReader.read(Constants.CONFIG_FILE_PATH,"password");
        password.sendKeys(pass);
        WebElement loginBtn = driver.findElement(By.id("Login"));       //login
        loginBtn.click();
        System.out.println("Logged in back to Salesforce - Developer Edition");

        String expectedPageTitle1 = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle1);

        goToLeadsTab();

        WebElement viewDDAfterLogin = waitForElement(driver.findElement(By.name("fcf")));
        click(viewDDAfterLogin, "View Dropdown List");

        Select viewSelect1 = new Select(viewDDAfterLogin);
        String defaultViewSelected = viewSelect1.getFirstSelectedOption().getText().trim();

        //validate
        if (defaultViewSelected.equals(selectFromDropdown)) {
            System.out.println("The default view '" +defaultViewSelected+ "' matches correctly to the selected view.");
        } else {
            System.out.println("The default view value does not match the selected view value. Expected: " + selectFromDropdown + ", but found: " + defaultViewSelected);
        }

        WebElement goBtn = driver.findElement(By.xpath("//input[@title='Go!']"));
        click(goBtn, "Go Button");

        String expectedPageTitle2 = "Leads ~ Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle2);

        //Assert.assertEquals(defaultViewSelected, selectFromDropdown, "The default view dropdown value is incorrect!");

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
