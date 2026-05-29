package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class SF_TC34_Random_VerifyEditedLNameUpdated extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);

        WebElement homeTab = waitForElement(driver.findElement(By.id("home_Tab")),30);
        click(homeTab, "Home Tab");

        WebElement firstAndLastNameLink = waitForVisibility(By.xpath("//h1[@class='currentStatusUserName']//a"));
        String firstAndLastNameLinkText = firstAndLastNameLink.getText(); // get the text of the name.
        Assert.assertTrue(firstAndLastNameLink.isDisplayed(), "The User Name link was not displayed on the page!");
        click(firstAndLastNameLink, "First and Last Name Link"); //click on the displayed first and last name link on home page.

        //verify the 'User:FirstName LastName' page should be displayed.
        String userPageTitle = getPageTitle(); // Get User Page Title
        String expectedUserPageTitle = "User: " + firstAndLastNameLinkText + " ~ Salesforce - Developer Edition";

        if (userPageTitle.equals(expectedUserPageTitle)) {
            System.out.println("Pass: User Page Title correctly shows as: " + userPageTitle);
        } else {
            System.out.println("Fail: User Page Title mismatch. Expected: " + expectedUserPageTitle + ", but got: " + userPageTitle);
        }

        WebElement editProfile = driver.findElement(By.xpath("//a[@class='contactInfoLaunch editLink']//img"));
        click(editProfile, "Edit Profile Icon");

        WebElement popupHeader = waitForVisibility(By.xpath("//div[@class='topLeft']//h2[@id='contactInfoTitle']"));
        //Assert.assertTrue(popupHeader.isDisplayed(), "Popup header is not displayed!");
        if (popupHeader.isDisplayed()) {
            System.out.println("Pass: The Edit Profile popup header is displayed with text: " + popupHeader.getText());
        } else {
            System.out.println("Fail: The Edit Profile popup header is NOT displayed!");
        }
        WebElement profileIframe = waitForVisibility(By.id("contactInfoContentId"));
        switchFrame(driver,profileIframe);

        WebElement contactTab = driver.findElement(By.id("contactTab"));
        String tabClass = contactTab.getAttribute("class");
        //Assert.assertTrue(tabClass.contains("zen-current"), "Contact Tab is not selected!");
        if (tabClass.contains("zen-current")) {
            System.out.println("Pass: Contact Tab is currently selected as expected.");
        } else {
            System.out.println("Fail: Contact Tab is NOT selected.");
        }
        WebElement aboutTab = driver.findElement(By.id("aboutTab"));
        click(aboutTab, "About Tab");

        /*//needs work on the below validation as the below code is not working on mac with focus not showing
        active element unless switched between apps.
        // Focus should be in the First Name field.
        getWait().until(ExpectedConditions.attributeContains(aboutTab, "class", "zen-current"));
        WebElement firstNameField = driver.findElement(By.id("firstName"));
        // Wait until the element is actually the focused element on the page
        getWait().until(d -> d.switchTo().activeElement().equals(firstNameField));
        WebElement currentlyFocused = driver.switchTo().activeElement();
        Assert.assertEquals(firstNameField, currentlyFocused, "Focus is NOT in the First Name field!");
        System.out.println("Pass: Focus is correctly set in the First Name field.");
        //the below code using JS executor is also not working on mac.
        WebElement firstNameField = driver.findElement(By.id("firstName"));
        boolean isFocused = (boolean) ((JavascriptExecutor) driver).executeScript(
                "return document.activeElement === arguments[0]", firstNameField);
        Assert.assertTrue(isFocused, "FAIL: Focus is NOT in the First Name field!");
        System.out.println("PASS: Focus is correctly set in the First Name field.");*/

        WebElement lastNameField = driver.findElement(By.id("lastName"));
        String updatedLastName = "Abcd";
        sendText(lastNameField, updatedLastName, "Last Name Field");

        WebElement saveAllButton = driver.findElement(By.xpath("//input[@value='Save All']"));
        click(saveAllButton, "Save All Button");

        //---- Validation ---
        // 1. The 'Edit Profile' popup should be closed.
        boolean isClosed = getWait().until(ExpectedConditions.invisibilityOf(popupHeader));
        //Assert.assertTrue(isClosed, "The Edit Profile popup did not close after clicking Save All!");
        if (isClosed) {
            System.out.println("Pass: The Edit Profile popup closed successfully after clicking Save All.");
        } else {
            System.out.println("Fail: The Edit Profile popup did NOT close after clicking Save All.");
        }

        // Switch back to the main page context
        driver.switchTo().defaultContent();
        driver.navigate().refresh(); // Force the browser to get the latest data from the server

        //2. Verify that the updated LastName is displayed at the top left hand side of the page.
        // Locate the Top-Left Name Header (Commonly id='tailBreadcrumbNode' or similar)
        // Wait specifically for the NEW timestamped name to appear in the header.
        getWait().until(ExpectedConditions.textToBePresentInElementLocated(
                By.id("tailBreadcrumbNode"), updatedLastName));
        // Now retrieve the header text
        WebElement profileHeaderName = waitForVisibility(By.id("tailBreadcrumbNode"));
        String actualFullName = profileHeaderName.getText().trim();
        // ASSERT: Check if the new LastName is present
        //Assert.assertTrue(actualFullName.contains(updatedLastName),"FAIL: The name did not update to the current timestamp! Found: " + actualFullName);
        if (actualFullName.contains(updatedLastName)) {
            System.out.println("Pass: The main page header updated with the new Last Name: " + actualFullName);
        } else {
            System.out.println("Fail: The main page header did NOT update with the new Last Name! Found: " + actualFullName);
        }

        //3. Verify that the 'User menu for FirstName LastName' menu button shows the updated Last Name, at the top right hand side of the page
        By userNavLabel = By.id("userNavLabel"); // User Menu Dropdown
        getWait().until(ExpectedConditions.textToBePresentInElementLocated(userNavLabel, updatedLastName));
        String actualUserMenuText = driver.findElement(userNavLabel).getText().trim();
        //Assert.assertTrue(actualUserMenuText.contains(updatedLastName), "FAIL: Top-right User Menu mismatch! Expected: " + updatedLastName + " Found: " + actualUserMenuText);
        if (actualUserMenuText.contains(updatedLastName)) {
            System.out.println("Pass: The top-right User Menu updated with the new Last Name: " + actualUserMenuText);
        } else {
            System.out.println("Fail: The top-right User Menu did NOT update with the new Last Name! Found: " + actualUserMenuText);
        }
        //4. Verify that the 'User:FirstName LastName' page has the updated LastName.
        By mainPageHeaderLocator = By.id("tailBreadcrumbNode");
        getWait().until(ExpectedConditions.visibilityOfElementLocated(mainPageHeaderLocator));
        WebElement mainPageHeader = driver.findElement(mainPageHeaderLocator);
        String finalHeaderText = mainPageHeader.getText().trim();
        //Assert.assertTrue(finalHeaderText.contains(updatedLastName), "FAIL: The main page header 'User: FirstName LastName' did not update! " + "Expected to find: " + updatedLastName + " but found: " + finalHeaderText);
        if (finalHeaderText.contains(updatedLastName)) {
            System.out.println("Pass: The main page header 'User: FirstName LastName' updated with the new Last Name: " + finalHeaderText);
        } else {
            System.out.println("Fail: The main page header 'User: FirstName LastName' did NOT update! Expected to find: " + updatedLastName + " but found: " + finalHeaderText);
        }
        // Optional: Verify the Browser Tab Title
        String finalTabTitle = getPageTitle(); // Get User Page Title
        //Assert.assertTrue(finalTabTitle.contains(updatedLastName), "FAIL: The Browser Tab Title did not update! Found: " + finalTabTitle);
        if (finalTabTitle.contains(updatedLastName)) {
            System.out.println("Pass: The Browser Tab Title updated with the new Last Name: " + finalTabTitle);
        } else {
            System.out.println("Fail: The Browser Tab Title did NOT update with the new Last Name! Found: " + finalTabTitle);
        }

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
