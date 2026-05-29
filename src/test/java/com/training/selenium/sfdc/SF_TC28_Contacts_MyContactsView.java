package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class SF_TC28_Contacts_MyContactsView extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        goToContactsTab();

        WebElement viewDropdown = waitForElement(driver.findElement(By.name("fcf")));
        selectFromDropDown(viewDropdown, "My Contacts", "View Dropdown List");

        Select select = new Select(waitForElement(driver.findElement(By.name("fcf"))));
        //Get the currently selected option (the one visible in the box)
        WebElement selectedOption = select.getFirstSelectedOption();
        String actualSelectedText = selectedOption.getText().trim();
        String expectedText = "My Contacts";
        if (actualSelectedText.equals(expectedText)) {
            System.out.println("Verification PASSED: '" + expectedText + "' is correctly selected as the default view.");
        } else {
            System.out.println("Verification FAILED: Expected '" + expectedText + "' but found '" + actualSelectedText + "'");
            // Standard practice: throw an error to fail the TestNG/JUnit test
            throw new AssertionError("Dropdown selection mismatch!");
        }

        String pageTitle = "Contacts ~ Salesforce - Developer Edition";
        validatePageTitle(pageTitle);

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
