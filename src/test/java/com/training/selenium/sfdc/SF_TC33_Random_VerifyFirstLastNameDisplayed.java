package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class SF_TC33_Random_VerifyFirstLastNameDisplayed extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);

        // Navigate to Home and verify the name link.
        WebElement homeTab = waitForElementToBeClickable(driver.findElement(By.id("home_Tab")));
        click(homeTab, "Home Tab");

        // Verify that the FirstName LastName link is displayed.
        WebElement firstAndLastNameLink = waitForVisibility(By.xpath("//h1[@class='currentStatusUserName']//a"));
        String firstAndLastNameLinkText = firstAndLastNameLink.getText(); // get the text of the name.
        Assert.assertTrue(firstAndLastNameLink.isDisplayed(), "The User Name link was not displayed on the page!");

        click(firstAndLastNameLink, "First and Last Name Link"); //click on the displayed first and last name link on home page.

        //verify 1. 'User:FirstName LastName' page should be displayed.
        String userPageTitle = getPageTitle(); // Get User Page Title
        String expectedUserPageTitle = "User: " + firstAndLastNameLinkText + " ~ Salesforce - Developer Edition";

        if (userPageTitle.equals(expectedUserPageTitle)) {
            System.out.println("Pass: User Page Title correctly shows as: " + userPageTitle);
        } else {
            System.out.println("Fail: User Page Title mismatch. Expected: " + expectedUserPageTitle + ", but got: " + userPageTitle);
        }

        // verify 2. This page should be same as the 'My Profile' page.
        WebElement profileTab = waitForElement(driver.findElement(By.xpath("//div[@class='zen']//li[@id='UserProfile_Tab']")));
        String classAttribute = profileTab.getAttribute("class");
        if (classAttribute.contains("zen-active")) {
            System.out.println("Pass: The User Profile Tab is currently SELECTED indicating the current page is same as current User Page.");
        } else {
            System.out.println("The User Profile Tab is NOT selected.");
        }
        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
