package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class SF_TC15_Opty_DropDown extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        WebElement opportunitiesTab = driver.findElement(By.id("Opportunity_Tab"));
        click(opportunitiesTab,"Opportunities Tab");
        String optyPageTitle = "Opportunities: Home ~ Salesforce - Developer Edition";
        validatePageTitle(optyPageTitle);
        //list of expected dropdown options
        List<String> expectedViewDropDown = List.of(
                "All Opportunities",
                "Closing Next Month",
                "Closing This Month",
                "My Opportunities",
                "New Last Week",
                "New This Week",
                "Opportunity Pipeline",
                "Private",
                "Recently Viewed Opportunities",
                "Won"
        );
        // creating empty list to hold actualDropDown items.
        List<String> actualViewDropDown = new ArrayList<>();
        //Locate the dropdown and wrap it in the Select class
        WebElement viewDropDown = driver.findElement(By.id("fcf")); //Locate the dropdown
        Select select = new Select(viewDropDown); // creating select class object and passing the dropdown element as an argument to the constructor.

        List<WebElement> allOptions = select.getOptions(); // get all the options from the dropdown and store them in a List of WebElements. The getOptions() method returns a list of all options available in the dropdown.
        for (WebElement option : allOptions) { // looping through each element in the list of WebElements
            String item = option.getText().trim(); // get the text of each option using the getText() method. The trim() method is used to remove any leading or trailing whitespace from the text, ensuring that we are comparing the actual content of the option without any extra spaces.
            if (!item.isEmpty()) { // isEmpty() method checks if the resulting string is not empty
                System.out.println("Dropdown option: " + option.getText()); // print the text
                actualViewDropDown.add(item); // add the string item to the actualViewDropDown list.
            }
        }
        //compare the lists
        if (actualViewDropDown.equals(expectedViewDropDown)){
            System.out.println("Test Case Passed: Dropdown options match expected values.");
        } else {
            System.out.println("Test Case Failed: Dropdown options do not match expected values.");
        }
         closeBrowser();
         System.out.println("End of Test Case");
    }
}
