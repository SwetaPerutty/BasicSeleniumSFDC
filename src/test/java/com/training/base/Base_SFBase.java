package com.training.base;

import com.training.utils.SeleniumUtils;
import org.openqa.selenium.*;
import playground.utils.ConfigReader;
import playground.utils.Constants;

public class Base_SFBase extends SeleniumUtils {

    public static void goToSFUrl() {
        String appUrl = ConfigReader.read(Constants.CONFIG_FILE_PATH, "url");

        driver.get(appUrl);
        System.out.println("Navigated to: " + appUrl);
    }

    public static void logInToSalesForce(){
        // 1. Fetch data (ConfigReader handles the file errors internally)
        //String appUrl = ConfigReader.read(Constants.CONFIG_FILE_PATH, "url");
        String username = ConfigReader.read(Constants.CONFIG_FILE_PATH, "sf_username");
        String password = ConfigReader.read(Constants.CONFIG_FILE_PATH, "sf_password");

        try {
            // 2. Navigation
            /*driver.get(appUrl);
            System.out.println("Navigated to: " + appUrl);*/

            // 3. Interaction
            WebElement userNameField = driver.findElement(By.id("username"));
            sendText(userNameField, username, "Username field");

            WebElement passwordField = driver.findElement(By.id("password"));
            sendText(passwordField, password, "Password field");

            WebElement loginBtn = driver.findElement(By.id("Login"));
            click(loginBtn, "Login Button");

        } catch (Exception e) {
            // This handles Selenium-specific failures (ElementNotVisible, Timeout, etc.)
            System.out.println("Automation Error during Login: " + e.getMessage());
            throw e; // Important: This ensures TestNG fails the test properly
        }
    }

    public static void logInSalesForceNoAuth(){
        // 1. Fetch the URL (ConfigReader handles file errors internally)
        String appUrl = ConfigReader.read(Constants.CONFIG_FILE_PATH, "sf_url");

        try {
            // 2. Navigate
            driver.get(appUrl);
            System.out.println("Logged in to Salesforce - Developer Edition");
        } catch (Exception e) {
            // 3. Catch general Automation/Browser errors (e.g. WebDriver timeout)
            System.out.println("Automation Error during Login: " + e.getMessage());
            throw e;
        }
    }

    public static void logoutFromSalesForce() {
        try {
            WebElement userNav = waitForElementToBeClickable(driver.findElement(By.id("userNavButton"))); // Click on user navigation button
            click(userNav, "User Navigation button");
            WebElement logout = waitForElementToBeClickable(driver.findElement(By.xpath("//a[@title='Logout']"))); // Click on Logout
            click(logout, "Logout");
            String pageTitleAfterLogout = "Login | Salesforce";
            validatePageTitle(pageTitleAfterLogout);
            System.out.println("Logged out successfully.");
        } catch (Exception e) {
            System.out.println("Automation Error during Logout: " + e.getMessage());
            throw e;
        }
    }

    public static void goToLeadsTab(){
        WebElement leadsTab = waitForElement(driver.findElement(By.id("Lead_Tab")),30);
        click(leadsTab,"Leads Tab");
        String leadsPageTitle = "Leads: Home ~ Salesforce - Developer Edition";
        validatePageTitle(leadsPageTitle);
    }

    public static void goToContactsTab() {
        WebElement contactsTab = waitForElement(driver.findElement(By.id("Contact_Tab")),30);
        click(contactsTab, "Contacts Tab");
        String contactsPageTitle = "Contacts: Home ~ Salesforce - Developer Edition";
        validatePageTitle(contactsPageTitle);
    }
}
