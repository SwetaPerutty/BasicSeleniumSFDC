package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SF_TC27_Contacts_RecentlyCreate extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);

        goToContactsTab();

        // - Select 'Recently Created' from the 'View' dropdown
        WebElement recentlyCreated = waitForElementToBeClickable(driver.findElement(By.id("hotlist_mode")));
        selectFromDropDown(recentlyCreated, "Recently Created", "Recently Created Dropdown");

        // Validation. Find all rows that contain the class 'dataRow'
        List<WebElement> contactRows = driver.findElements(By.xpath("//table[@class='list']//tr[contains(@class, 'dataRow')]"));
        int rowCount = contactRows.size(); //get row count.
        // Validate if there are any rows in the 'Recently Created' list. If there are, print success message with the count. If not, print failure message.
        if (rowCount > 0) {
            System.out.println("Success: There are " + rowCount + " contacts displayed in the list.");
        } else {
            System.out.println("Failure: The 'Recently Created' list is empty.");
        }

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
