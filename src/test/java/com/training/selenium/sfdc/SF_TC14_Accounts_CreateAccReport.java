package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SF_TC14_Accounts_CreateAccReport extends Base_SFBase {
    public static void main(String[] args) throws InterruptedException {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        WebElement accounts = waitForElement(driver.findElement(By.id("Account_Tab")));
        click(accounts,"Accounts Tab");
        String expectedAccPage = "Accounts: Home ~ Salesforce - Developer Edition";
        validatePageTitle(expectedAccPage);
        WebElement lastActivity = driver.findElement(By.xpath("//a[contains(text(),'Accounts with last activity > 30 days')]"));
        click(lastActivity,"Accounts with last activity > 30 days link ");
        String expectedReportPage = "Unsaved Report ~ Salesforce - Developer Edition";
        validatePageTitle(expectedReportPage);
        WebElement dateField = waitForElementToBeClickable(driver.findElement(By.id("ext-gen20")));
        click(dateField,"Date Field");
        WebElement createdDate = driver.findElement(By.xpath("//div[contains(text(),'Created Date')]"));
        click(createdDate,"Date Field");

        // --- Dynamic Date Generation for testing ---
        // 1. Define the required date format (Salesforce typically uses MM/dd/yyyy)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        // 2. Get today's date
        LocalDate today = LocalDate.now();
        // 3. Format today's date into the required string format
        String todayDateString = today.format(formatter); // e.g., "12/10/2025"
        // Use the dynamic string for both start and end dates
        WebElement startDate =  driver.findElement(By.name("startDate"));
        sendText(startDate,todayDateString,"Start Date");
        WebElement endDate = driver.findElement(By.name("endDate"));
        sendText(endDate,todayDateString,"End Date");
        WebElement save = driver.findElement(By.id("ext-gen50"));
        click(save,"Save Button");
        WebElement reportName =  driver.findElement(By.name("reportName"));
        String reportNameText = "ReportName" + System.currentTimeMillis();
        sendText(reportName,reportNameText,"Report Name");
        WebElement reportUniName =  waitForElement(driver.findElement(By.name("reportDevName")));
        sendText(reportUniName,"\t","Report Unique Name"); // \t to TAB out of the field and accept the auto-filled unique Report name (same as Report Name)
        getWait().until(ExpectedConditions.elementToBeClickable(By.id("dlgSaveAndRun")));
        WebElement saveAndRun = waitForElementToBeClickable(driver.findElement(By.id("dlgSaveAndRun")));
        Thread.sleep(4000);
        click(saveAndRun,"Save and Run Button");
        getWait().until(ExpectedConditions.elementToBeClickable(By.id("stateCountryPicklistWarningX")));
        WebElement popUp =  waitForElement(driver.findElement(By.id("stateCountryPicklistWarningX")));
        popUp.click();
        String expectedFinalPage = reportNameText + " ~ Salesforce - Developer Edition";
        validatePageTitle(expectedFinalPage);
        closeBrowser();
        System.out.println("Test case passed");
    }
}
