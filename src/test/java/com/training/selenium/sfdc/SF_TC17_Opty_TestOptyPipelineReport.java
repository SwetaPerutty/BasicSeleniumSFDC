package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SF_TC17_Opty_TestOptyPipelineReport extends Base_SFBase {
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

        WebElement opptyPipelineLink = driver.findElement(By.xpath("//a[contains(text(),'Opportunity Pipeline')]"));
        click(opptyPipelineLink,"Opportunity Pipeline Link");

        String optyPipelinePageTitle = "Opportunity Pipeline ~ Salesforce - Developer Edition";
        validatePageTitle(optyPipelinePageTitle);

        WebElement reportArea = driver.findElement(By.id("fchArea"));
        if (reportArea.isDisplayed()) {
            System.out.println("Report area is displayed");
        } else {
            System.out.println("Report area is not displayed");
        }

        closeBrowser();
        System.out.println("End of test case execution");
    }
}
