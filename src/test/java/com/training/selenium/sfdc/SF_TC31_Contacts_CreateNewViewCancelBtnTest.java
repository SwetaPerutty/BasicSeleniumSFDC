package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class SF_TC31_Contacts_CreateNewViewCancelBtnTest extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        goToContactsTab();

        WebElement createNewView = waitForElement(driver.findElement(By.xpath("//a[contains(text(),'Create New View')]")));
        click(createNewView, "Create New View");
        String newViewPageTitle = "Contacts: Create New View ~ Salesforce - Developer Edition";
        validatePageTitle(newViewPageTitle);

        WebElement viewNameField = waitForElement(driver.findElement(By.id("fname")));
        String viewName = "ABCD";
        sendText(viewNameField,viewName, "'View Name' Field");

        WebElement viewUniqueNameField = waitForElement(driver.findElement(By.id("devname")));
        String uniqueName = "EFGH";
        viewUniqueNameField.clear();
        sendText(viewUniqueNameField,uniqueName, "'View Unique Name' Field");

        WebElement cancelBtn = driver.findElement(By.name("cancel"));
        click(cancelBtn, "Cancel Button");

        // --- VALIDATION ---
        String pageTitle = "Contacts: Home ~ Salesforce - Developer Edition";
        validatePageTitle(pageTitle);

        //validate that the new view is not created and is not showing in the view dropdown
        // 1. Get all options from the dropdown
        WebElement viewDropDown = waitForVisibility(By.id("fcf"));
        Select select = new Select(viewDropDown);
        List<WebElement> allOptions = select.getOptions(); //.getOptions() is a method in Select class which returns a List<WebElement>
        // 2. Create a flag to track if we find the name
        boolean isViewPresent = false;
        // 3. Loop through and check each option's text
        for (WebElement option : allOptions) {
            if (option.getText().trim().equals(viewName)) {
                isViewPresent = true;
                break; // Stop looking once we find it
            }
        }
        // validate
        if (isViewPresent) {
            System.out.println("FAIL: The view '" + viewName + "' was created and found in the dropdown list even though Cancel was clicked!");
        } else {
            System.out.println("PASS | Cancel Logic Verified | View Name: '" + viewName +
                    "' was successfully NOT created.");
        }

        /*// Validate using Assert. Assert that it was NOT found
        Assert.assertFalse(isViewPresent,
                "FAIL: The view '" + viewName + "' was created and found in the dropdown list even though Cancel was clicked!");

        System.out.println("PASS | Cancel Logic Verified | View Name: '" + viewName +
                "' was successfully NOT created.");*/

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}

/* The for-each loop can be replaced with the following Streams API code:
        boolean isViewPresent = allOptions.stream()
                .anyMatch(option -> option.getText().trim().equals(viewName));
 */

/* FYI:
how the Stream API code works:
Loop version:
List<String> results = new ArrayList<>();
for (WebElement opt : allOptions) {
    String text = opt.getText();
    if (text.startsWith("B")) {
        results.add(text.toUpperCase());
    }
}
Streams version:
List<String> results = allOptions.stream()
    .map(WebElement::getText)       // Extract text
    .filter(s -> s.startsWith("B")) // Filter names
    .map(String::toUpperCase)       // Transform to uppercase
    .collect(Collectors.toList());  // Save to a new list
 */
