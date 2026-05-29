package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SF_TC23_Leads_TodaysLeads extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        goToLeadsTab();
        WebElement viewDropDownList = waitForElement(driver.findElement(By.name("fcf")));
        String selectFromDropdown = "Today's Leads";
        selectFromDropDown(viewDropDownList, selectFromDropdown, "View Dropdown List");
        String expectedPageTitle2 = "Leads ~ Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle2);
        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
