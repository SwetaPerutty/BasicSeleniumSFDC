package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class SF_TC21_Leads_ViewDropDown extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        goToLeadsTab();

        WebElement viewDropDownList = waitForElement(driver.findElement(By.name("fcf")));
        click(viewDropDownList, "View Dropdown List");

        //validate
        List<String> expectedViewDropDown = List.of(
                "All Open Leads",
                "My Unread Leads",
                "Recently Viewed Leads",
                "Today's Leads",
                "View - Custom 1",
                "View - Custom 2"
        );

        List<String> actualViewDropDown = new ArrayList<>();

        Select select = new Select(viewDropDownList);
        List<WebElement> allOptions = select.getOptions();
        for (WebElement option : allOptions) {
            actualViewDropDown.add(option.getText().trim());
        }

        if (actualViewDropDown.equals(expectedViewDropDown)) {
            System.out.println("Test case passed: All dropdown options verified");
        } else {
            System.out.println("Test case failed: Dropdown options did not match expected list");
        }

        //Assert.assertEquals(actualViewDropDown, expectedViewDropDown, "The dropdown options did not match the expected list!");

        closeBrowser();
        System.out.println("End of test case execution.");

    }
}
