package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SF_TC19_Opty_TestQuarterlySummaryReport extends Base_SFBase {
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

        WebElement qSummary = driver.findElement(By.xpath("//*[contains(text(),'Quarterly Summary')]"));
        if (qSummary.isDisplayed()) {
            System.out.println("Quarterly Summary section is displayed");
        } else {
            System.out.println("Quarterly Summary section is not displayed");
        }

        WebElement interval = driver.findElement(By.id("quarter_q"));
        selectFromDropDown(interval, "Current and Next FQ", "Interval");

        WebElement include = driver.findElement(By.id("open"));
        selectFromDropDown(include, "Open Opportunities", "Include");

        WebElement runReportBtn = driver.findElement(By.xpath("//input[@title='Run Report']"));
        click(runReportBtn,"Run Report Button");

        String reportPageTitle = "Opportunity Report ~ Salesforce - Developer Edition";
        validatePageTitle(reportPageTitle);

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
