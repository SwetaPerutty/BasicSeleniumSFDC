package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SF_TC18_Opty_TestStuckOpportunitiesReport extends Base_SFBase {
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

        WebElement stuckOpportunity = driver.findElement(By.xpath("//a[contains(text(),'Stuck Opportunities')]"));
        click(stuckOpportunity,"Stuck Opportunities Link");

        String pageTitle = "Stuck Opportunities ~ Salesforce - Developer Edition";
        validatePageTitle(pageTitle);

        closeBrowser();
        System.out.println("End of test case execution");
    }
}
