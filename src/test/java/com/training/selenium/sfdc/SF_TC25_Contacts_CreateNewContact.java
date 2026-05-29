package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SF_TC25_Contacts_CreateNewContact extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);

        WebElement contactsTab = waitForElement(driver.findElement(By.id("Contact_Tab")),30);
        click(contactsTab, "Contacts Tab");
        String contactsPageTitle = "Contacts: Home ~ Salesforce - Developer Edition";
        validatePageTitle(contactsPageTitle);

        WebElement newBtn = waitForElement(driver.findElement(By.name("new")));
        click(newBtn, "'New' Button");
        String newContactPageTitle = "Contact Edit: New Contact ~ Salesforce - Developer Edition";
        validatePageTitle(newContactPageTitle);

        WebElement lastNameField = waitForElement(driver.findElement(By.id("name_lastcon2")));
        String lastName = "LastName" + System.currentTimeMillis();
        sendText(lastNameField, lastName, "Last Name Field");

        WebElement accountNameField = waitForElement(driver.findElement(By.id("con4")));
        sendText(accountNameField, "ABCAccount", "Account Name Field");

        WebElement saveButton = waitForElementToBeClickable(driver.findElement(By.name("save")));
        click(saveButton, "Save Button");

        String contactPageTitle = "Contact: "+ lastName + " ~ Salesforce - Developer Edition";
        validatePageTitle(contactPageTitle);

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
