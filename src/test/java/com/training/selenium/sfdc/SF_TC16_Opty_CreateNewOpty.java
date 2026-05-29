package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.*;

public class SF_TC16_Opty_CreateNewOpty extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        //click on opportunities tab
        WebElement opportunitiesTab = driver.findElement(By.id("Opportunity_Tab"));
        click(opportunitiesTab,"Opportunities Tab");

        String optyPageTitle = "Opportunities: Home ~ Salesforce - Developer Edition";
        validatePageTitle(optyPageTitle);

        WebElement newBtn = waitForElementToBeClickable(driver.findElement(By.name("new")));
        click(newBtn,"New Button");

        String OptyEditPageTitle = "Opportunity Edit: New Opportunity ~ Salesforce - Developer Edition";
        validatePageTitle(OptyEditPageTitle);

        WebElement optyName = driver.findElement(By.id("opp3"));
        String name = "ABCD" + System.currentTimeMillis();
        sendText(optyName,name,"Opportunity Name Field");

        WebElement accName = driver.findElement(By.id("opp4"));
        String accNameValue = "NewTestAccount";
        sendText(accName,accNameValue,"Account Name Field");

        WebElement closeDate = driver.findElement(By.id("opp9"));
        sendText(closeDate,"12/31/2026","Close Date Field");

        WebElement stageDropdown = driver.findElement(By.id("opp11"));
        selectFromDropDown(stageDropdown,"Prospecting", "Stage Dropdown");

        WebElement probability = driver.findElement(By.id("opp12"));
        sendText(probability,"10","Probability Field");

        WebElement leadSourceDropdown = driver.findElement(By.id("opp6"));
        selectFromDropDown(leadSourceDropdown,"Web",  "Lead Source Dropdown");

        WebElement primaryCampaignSource = driver.findElement(By.id("opp17"));
        sendText(primaryCampaignSource,"user","Primary Campaign Source Field");

        WebElement saveBtn = driver.findElement(By.xpath("//td[@id='bottomButtonRow']//input[@name='save']"));
        click(saveBtn,"Save Button");

        String OptyDetailPageTitle = "Opportunity: "+name+" ~ Salesforce - Developer Edition";
        validatePageTitle(OptyDetailPageTitle);

        closeBrowser();
        System.out.println("End of Test case");
    }
}
