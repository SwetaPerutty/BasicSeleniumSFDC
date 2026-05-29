package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SF_TC26_Contacts_CreateNewView extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);

        goToContactsTab();

        // - Click 'Create New View'
        WebElement newView = waitForElement(driver.findElement(By.xpath("//a[contains(text(),'Create New View')]")));
        click(newView, "'Create New View' Link");
        String newViewPageTitle = "Contacts: Create New View ~ Salesforce - Developer Edition";
        validatePageTitle(newViewPageTitle);

        // - Fill in the view details
        WebElement viewNameField = waitForElement(driver.findElement(By.id("fname")));
        String viewName = "TestingView_" + System.currentTimeMillis(); // Unique name to avoid conflicts
        sendText(viewNameField, viewName, "'View Name' Field");

        //viewUniqueName : It will be automatically given by the salesforce application, one can modify if they wish to do so using the below code
        WebElement viewUniqueNameField = waitForElement(driver.findElement(By.id("devname")));
        //the below to send text with a unique name:
        //sendText(viewUniqueNameField, "viewUniqueName", "'View Unique Name' Field");
        // OR the below. If the application does not auto-populate, you can use the code above to set it manually.
        sendText(viewUniqueNameField, "", "'View Unique Name' Field");

        WebElement saveButton = waitForElement(driver.findElement(By.xpath("//div[@class='pbHeader']//input[@name='save']")));
        click(saveButton, "Save Button");

        // --- VALIDATION ---
        String contactsHomePageTitle = "Contacts ~ Salesforce - Developer Edition";
        validatePageTitle(contactsHomePageTitle);

        // Re-finding the dropdown after the page refresh from 'Save'
        WebElement createdViewDD = waitForVisibility(driver.findElement(By.className("title")));
        Select createdViewSelect = new Select(createdViewDD);
        String actualViewName = createdViewSelect.getFirstSelectedOption().getText().trim();

        if (actualViewName.equals(viewName)) {
            System.out.println("Test case passed: New view '" + viewName + "' created and selected by default in the view dropdown list.");

            // --- CLEANUP  *** optional*** (Delete the view so you can run this test again) ---
            WebElement editLink = driver.findElement(By.linkText("Edit"));
            editLink.click();

            WebElement deleteButton = waitForElementToBeClickable(driver.findElement(By.xpath("//input[@value='Delete']")));
            deleteButton.click();

            // Handling the browser confirmation popup
            driver.switchTo().alert().accept();
            System.out.println("Cleanup successful: View deleted.");
            // --- CLEANUP END ---

        } else {
            System.out.println("Test case failed: Expected " + viewName + " but found " + actualViewName);
        }

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
