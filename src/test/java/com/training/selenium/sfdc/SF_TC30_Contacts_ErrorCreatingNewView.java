package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SF_TC30_Contacts_ErrorCreatingNewView extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        goToContactsTab();

        WebElement createNewView = waitForElement(driver.findElement(By.xpath("//a[contains(text(),'Create New View')]")));
        click(createNewView, "Create New View");

        String newViewPageTitle = "Contacts: Create New View ~ Salesforce - Developer Edition";
        validatePageTitle(newViewPageTitle);

        WebElement viewUniqueNameField = waitForElement(driver.findElement(By.id("devname")));
        sendText(viewUniqueNameField,"EFGH", "'View Unique Name' Field");

        WebElement saveButton = waitForElementToBeClickable(driver.findElement(By.name("save")));
        click(saveButton, "Save Button");

        waitForVisibility(By.className("pbBody"));

        WebElement errorMsg = driver.findElement(By.xpath("//div[contains(text(),'You must enter a value')]"));
        String actualMsg = errorMsg.getText();
        String expectedErrorMsg = "Error: You must enter a value";

        if (errorMsg.isDisplayed() && actualMsg.equals(expectedErrorMsg)) {
            System.out.println("Test Passed: The expected error message is displayed.");
        } else {
            System.out.println("Test Failed: The expected error message is not displayed or does not match. Expected: "
                    + expectedErrorMsg + ", but found: "+actualMsg);
        }

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
