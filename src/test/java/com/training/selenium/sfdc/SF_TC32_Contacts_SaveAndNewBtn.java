package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SF_TC32_Contacts_SaveAndNewBtn extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        goToContactsTab();

        WebElement newButton = waitForElementToBeClickable(driver.findElement(By.name("new")));
        click(newButton, "New Button");

        String newContactPageTitle = "Contact Edit: New Contact ~ Salesforce - Developer Edition";
        validatePageTitle(newContactPageTitle);

        WebElement lastNameField = waitForElement(driver.findElement(By.id("name_lastcon2")));
        String lastName = "Indian" + System.currentTimeMillis();
        sendText(lastNameField, lastName, "Last Name Field");

        WebElement accountNameField = waitForElement(driver.findElement(By.id("con4")));
        sendText(accountNameField,"Global Media", "Account Name Field");
        WebElement saveAndNewBtn = waitForElementToBeClickable(driver.findElement(By.name("save_new")));
        click(saveAndNewBtn, "Save & New Button");

        // --- VALIDATION ---
        // Page title after clicking on 'Save & New' button should be: "Contact Edit: New Contact Page" (same as new contact creation page)
        validatePageTitle(newContactPageTitle);

        System.out.println("Verifying creation of Contact" );

        // To Verify that the created contact is created and displayed in the 'Recent Contacts' in the Contacts home page
        WebElement contactsTabAgain = waitForElementToBeClickable(driver.findElement(By.id("Contact_Tab")));
        click(contactsTabAgain, "Contacts Tab");

        // Locate the recently created contact name in the table
        WebElement recentlyCreatedContact = waitForVisibility(By.xpath("//table[@class='list']//tr[2]//th//a"));
        String actualName = recentlyCreatedContact.getText().trim();

        if (actualName.contains(lastName)) {
            System.out.println("PASS: The created contact was found in Recent Contacts.");
        } else {
            System.out.println("FAIL: The created contact was not found in Recent Contacts.");
        }

        // ASSERTION: Check that the contact name matches 'lastName'
        /*Assert.assertTrue(actualName.contains(lastName),
                "FAIL: The created contact was not found in Recent Contacts.");
        System.out.println("PASS: Created contact successfully verified in Recent Contacts.");*/

        // --- CLEANUP  *** optional*** (Delete the created contact so you can run this test again) ---
        recentlyCreatedContact.click();

        WebElement deleteButton = waitForElementToBeClickable(driver.findElement(By.xpath("//input[@value='Delete']")));
        deleteButton.click();

        // Handling the browser confirmation popup
        driver.switchTo().alert().accept();
        //System.out.println("Cleanup successful: recent created contact deleted.");
        // --- CLEANUP END ---

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
