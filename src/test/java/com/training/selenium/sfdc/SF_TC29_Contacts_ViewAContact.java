package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SF_TC29_Contacts_ViewAContact extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        goToContactsTab();

        //Click on the first <contact name> under the Name field in the Recent Contact Frame
        List<WebElement> contactRows = driver.findElements(By.xpath("//table[@class='list']//tr[contains(@class, 'dataRow')]"));
        int rowCount = contactRows.size(); //get row count.
        // Validate if there are any rows in the 'Recently Created' list. If there are, print success message with the count. If not, print failure message.
        if (rowCount > 0) {
            WebElement firstContactLink = contactRows.get(0).findElement(By.xpath(".//th/a | .//td[contains(@class, 'Name')]//a"));
            String contactName = firstContactLink.getText().trim();
            click(firstContactLink, "The first contact name under 'Recent Contacts' section.");

            String expectedContactPageTitle = "Contact: " + contactName + " ~ Salesforce - Developer Edition";
            validatePageTitle(expectedContactPageTitle);
        } else {
            System.out.println("The 'Recently Contacts' list is empty.");
        }

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
