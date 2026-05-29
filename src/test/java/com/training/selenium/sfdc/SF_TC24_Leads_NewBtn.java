package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SF_TC24_Leads_NewBtn extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        goToLeadsTab();

        WebElement newBtn = waitForElement(driver.findElement(By.name("new")));
        click(newBtn, "New Button");

        String newLeadPageTitle = "Lead Edit: New Lead ~ Salesforce - Developer Edition";
        validatePageTitle(newLeadPageTitle);

        WebElement lastNameField = waitForElement(driver.findElement(By.id("name_lastlea2")));
        String lastnameText = "ABCD";
        sendText(lastNameField, lastnameText, "Last Name Field");

        WebElement companyField = waitForElement(driver.findElement(By.id("lea3")));
        sendText(companyField, "ABCD", "Company Field");

        WebElement saveBtn = waitForElement(driver.findElement(By.name("save")));
        click(saveBtn, "Save Button");

        //new lead should be saved and the newly created lead view page should be opened
        String leadViewPageTitle = "Lead: " + lastnameText + " ~ Salesforce - Developer Edition";
        validatePageTitle(leadViewPageTitle);

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
