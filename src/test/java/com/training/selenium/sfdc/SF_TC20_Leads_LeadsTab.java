package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.*;

public class SF_TC20_Leads_LeadsTab extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        //click on leads tab
        WebElement leadsTab = driver.findElement(By.id("Lead_Tab"));
        click(leadsTab,"Leads Tab");

        String leadsPageTitle = "Leads: Home ~ Salesforce - Developer Edition";
        validatePageTitle(leadsPageTitle);

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
