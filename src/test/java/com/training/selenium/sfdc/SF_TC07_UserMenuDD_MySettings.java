package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import com.training.utils.ConfigReader;
import com.training.utils.Constants;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.io.IOException;
import java.util.List;
import java.util.Set;

public class SF_TC07_UserMenuDD_MySettings extends Base_SFBase {
    public static void main(String[] args) throws InterruptedException, IOException {
        openBrowser();
        //logInToSalesForce();
        //Thread.sleep(25000);
        logInSalesForceNoAuth();

        // Click on the user menu and validate the dropdown is displayed.
        WebElement userMenu = waitForVisibility(By.id("userNavLabel"));
        click(userMenu,"User Menu");
        WebElement userMenuDD = driver.findElement(By.id("userNavMenu"));
        Assert.assertTrue(userMenuDD.isDisplayed(),"FAIL: User menu dropdown is not displayed.");
        System.out.println("User menu dropdown is displayed.");

        //click on "My Settings" from the user menu dropdown and validate the "My Settings" page is displayed.
        WebElement mySettings = driver.findElement(By.xpath("//a[text()='My Settings']"));
        click(mySettings,"My Settings");
        WebElement mySettingsHeader = driver.findElement(By.xpath("//span[contains(text(),'My Settings')]"));
        Assert.assertTrue(mySettingsHeader.isDisplayed(),"FAIL: Settings page is NOT displayed.");
        System.out.println("My Settings page is displayed.");

        //Personal Tab and Login History
        WebElement personalTab = driver.findElement(By.id("PersonalInfo"));
        click(personalTab,"Personal Tab");
        WebElement loginHistoryLink = driver.findElement(By.id("LoginHistory_font"));
        click(loginHistoryLink,"Login History Link");

        String expectedPageTitle = "Login History ~ Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);

        //downloading .csv file
        WebElement downloadLink = driver.findElement(By.xpath("//a[contains(text(),'Download login history for last six months, including')]"));
        click(downloadLink,"Download Login History Link");

        System.out.println("File downloaded in .csv format."); //manual verification and print statement.

        //Display and Layout
        WebElement displayAndLayout = driver.findElement(By.id(("DisplayAndLayout")));
        click(displayAndLayout,"Display And Layout Tab");
        WebElement customizeMyTabs = driver.findElement(By.id("CustomizeTabs_font"));
        click(customizeMyTabs,"Customize My Tabs Link");
        //dropdown to select SalesForce Chatter
        WebElement customAppDD = driver.findElement(By.id("p4"));
        selectFromDropDown(customAppDD,"Salesforce Chatter", "Custom App Dropdown");

        WebElement availableTabsDD = waitForVisibility(By.id("duel_select_0"));
        selectFromDropDown(availableTabsDD,"Reports", "Available Tabs Dropdown");
        WebElement addButton = driver.findElement(By.id("duel_select_0_right"));
        click(addButton,"Add Button");

        WebElement saveBtn = waitForVisibility(By.xpath("//input[@value=' Save ']"));
        click(saveBtn,"Save Button");

        //validating if the selected element is in Selected Tabs dropdown after saving
        //going back to display and Layout
        By displayAndLayoutAfterSaveLocator = By.id("DisplayAndLayout");
        WebElement displayAndLayoutAfterSave = waitForVisibility(displayAndLayoutAfterSaveLocator);
        click(displayAndLayoutAfterSave,"Display And Layout Tab");
        WebElement customizeMyTabsAfterSave = waitForElementToBeClickable(By.id("CustomizeTabs_font"));
        click(customizeMyTabsAfterSave,"Customize My Tabs Link");
        WebElement customAppDDAfterSave = driver.findElement(By.id("p4"));
        selectFromDropDown(customAppDDAfterSave,"Salesforce Chatter", "Custom App Dropdown");
        WebElement selectedTabs = waitForVisibility(By.id("duel_select_1"));
        Select selectTabsDDAfterSaveOptions = new Select(selectedTabs);
        List<WebElement> availableElements = selectTabsDDAfterSaveOptions.getOptions();
        boolean isReportTabAdded = false;
        for(WebElement element : availableElements) {
            if(element.getText().equals("Reports")) {
                isReportTabAdded = true;
                break;
            }
        }
        Assert.assertTrue(isReportTabAdded, "Report tab is NOT added in the selected tabs dropdown.");
        System.out.println("Report tab is added successfully in the selected tabs dropdown.");

        //validating if the Reports tab is added to the displayed tabs in the Salesforce Chatter.
        //WebElement appMenu = driver.findElement(By.id("tsid"));
        WebElement appMenu = waitForElementToBeClickable(By.id("tsidLabel"));
        if (!appMenu.getText().equals("Salesforce Chatter")) {
            click(appMenu,"App Menu dropdown on the top right side.");
            WebElement sfChatter = driver.findElement(By.xpath("//a[contains(text(),'Salesforce Chatter')]"));
            click(sfChatter,"Salesforce Chatter");
        } else {
            System.out.println("Salesforce Chatter is selected in the app menu dropdown.");
        }

        WebElement reportsTab = waitForVisibility(By.xpath("//div[@class='zen']//li[@id='report_Tab']"));
        Assert.assertTrue(reportsTab.isDisplayed(),"FAIL: Reports Tab is NOT added in the all tabs available in top of Salesforce page of Salesforce Chatter.");
        System.out.println("Reports Tab is added in the all tabs available in top of Salesforce page of Salesforce Chatter.");

/* Note: Adding 'Reports' tab by selecting Salesforce chatter in the customs dropdown does not display the 'Reports' tab on the all tabs home page or on the Sales and Marketing page (Marketing CRM classic).
      //validating if the Reports tab is added to the displayed tabs in the Marketing CRM Classic.
        WebElement appMenuLocate = waitForElementToBeClickable(By.id("tsidLabel"));
        if (!appMenuLocate.getText().equals("Marketing CRM Classic")) {
            click(appMenuLocate,"App Menu dropdown on the top right side.");
            WebElement marketing = driver.findElement(By.xpath("//a[contains(text(),'Marketing CRM Classic')]"));
            click(marketing,"Marketing CRM Classic");
        } else {
            System.out.println("Marketing CRM Classic is selected in the app menu dropdown.");
        }
        WebElement reportsTabOnMarketingPage = waitForVisibility(By.xpath("//div[@class='zen']//li[@id='report_Tab']"));
        Assert.assertTrue(reportsTabOnMarketingPage.isDisplayed(),"FAIL: Reports Tab is NOT added in the all tabs available in top of Salesforce page of Marketing CRM Classic.");
        System.out.println("Reports Tab is added in the all tabs available in top of Salesforce page of Marketing CRM Classic.");
*/

        //Email Tab in My Settings
        WebElement userMenu1 = driver.findElement(By.id("userNav"));
        click(userMenu1,"User Menu");
        WebElement mySetting = driver.findElement(By.xpath("//a[@title='My Settings']"));
        click(mySetting,"My Settings");
        WebElement email = driver.findElement(By.id("EmailSetup"));
        click(email,"Email");
        WebElement myEmailSettings = driver.findElement(By.id("EmailSettings_font"));
        click(myEmailSettings,"Email Settings");
        WebElement emailName = driver.findElement(By.id("sender_name"));
        sendText(emailName, "TestUser","Email Name Field");
        WebElement emailAddress = driver.findElement(By.id("sender_email"));
        sendText(emailAddress, ConfigReader.read(Constants.CONFIG_FILE_PATH,"userName"),"Email Address Field");
        WebElement bccRadioButton = driver.findElement(By.id("auto_bcc1"));
        click(bccRadioButton,"BCC Radio Button");
        WebElement saveButton = driver.findElement(By.name("save"));
        click(saveButton,"Save Button");

        //Calender & Remainders
        WebElement calendarAndReminders = waitForElementToBeClickable(By.id("CalendarAndReminders"));
        click(calendarAndReminders,"Calendar And Reminders Tab");
        WebElement activityReminders = waitForVisibility(By.id("Reminders_font"));
        click(activityReminders,"Reminders Tab");
        String parentWindow = driver.getWindowHandle();
        Set<String> beforeClickHandles = driver.getWindowHandles();
        WebElement testReminder = waitForVisibility(By.className("btn"));
        click(testReminder,"Test Reminder Link");

        // Explicitly wait for a new window/tab to appear (i.e., the set of handles to increase by 1)
        getWait().until(ExpectedConditions.numberOfWindowsToBe(beforeClickHandles.size() + 1));
        boolean isPopupDisplayed = false;
        Set<String> afterClickHandles = driver.getWindowHandles();
        // Iterate over the new set of handles
        for (String handle : afterClickHandles) {
            if (!handle.equals(parentWindow)) {
                driver.switchTo().window(handle);

                // Capture the URL
                String currentUrl = driver.getCurrentUrl();

                // 1. Assert that we are on the correct page
                Assert.assertTrue(currentUrl.contains("ActivityReminderPage"),
                        "FAILURE: Switched to new window, but the page is NOT ActivityReminderPage. Current URL: " + currentUrl);

                // 2. Assert that it is specifically the 'test' reminder
                Assert.assertTrue(currentUrl.contains("test=1"),
                        "FAILURE: The popup is not the 'test' reminder. Current URL: " + currentUrl);

                System.out.println("SUCCESS: Sample event pop-up window is displayed correctly.");
                break; // Exit the loop once the popup is found and validated
            }
        }

        closeBrowser();
        System.out.println("Test case execution completed.");
    }
}
