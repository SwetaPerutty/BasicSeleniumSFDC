package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class SF_TC36_Random_BlockEventInCalender extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String pageTitle = "Salesforce - Developer Edition";
        validatePageTitle(pageTitle); // Validating Login Page Title
        WebElement homeTab = waitForVisibility(By.id("home_Tab"));
        click(homeTab,"Home Tab");
        String homePageTitle = "Salesforce - Developer Edition"; //Home Page Title
        validatePageTitle(homePageTitle); // Validating Home Page Title

        WebElement nameLink = waitForVisibility(By.xpath("//h1[@class='currentStatusUserName']/a"));
        String displayedNameLink = nameLink.getText().trim(); // Get the logged user's name
        Assert.assertFalse(displayedNameLink.isEmpty(), "User name link is empty!");
        System.out.println("User name '" + displayedNameLink + "' is displayed as a link on the Home page!");

        WebElement dateLink = waitForVisibility(By.xpath("//span[@class='pageDescription']/a"));
        Assert.assertNotNull(dateLink.getAttribute("href"), "The date is NOT a clickable link!");
        System.out.println("The date is displayed as a clickable link on the Home page!");
        String dateText = dateLink.getText().trim(); // Get the date text from the UI
        //Generate Today's Date/expected date in the specific format: EEEE MMMM d, yyyy
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE MMMM d, yyyy", Locale.ENGLISH);
        String expectedDateText = LocalDate.now().format(formatter); // Get today's date in the expected format
        Assert.assertEquals(dateText,expectedDateText,"The date displayed on the Home page is incorrect!");
        System.out.println("Current date is correctly displayed on the Home page in the expected format: " + dateText);

        click(dateLink,"Date Link");

        String expectedCalendarPageTitle = "Calendar for " + displayedNameLink + " ~ Salesforce - Developer Edition"; // Calendar Page Title
        validatePageTitle(expectedCalendarPageTitle); // Validating Calendar Page Title

        WebElement link8PM = waitForVisibility(By.xpath("//a[contains(text(),'8:00 PM')]"));
        click(link8PM,"8PM Link"); // Click on 8:00 PM link
        String newEventPageTitle = "Calendar: New Event ~ Salesforce - Developer Edition"; // New Event Page Title
        validatePageTitle(newEventPageTitle); // Validating New Event Page Title

        //The cursor should be at the Subject field.
        WebElement subjectField = waitForVisibility(By.id("evt5"));
        // Get the element that currently has the cursor focus
        WebElement activeElement = driver.switchTo().activeElement();
        // Compare the two
        Assert.assertEquals(activeElement, subjectField, "The cursor is NOT in the Subject field by default!");
        System.out.println("The 'Calendar: New Event' page is displayed with the cursor in the Subject field by default!");
        //Before clicking on the Subject combo icon, get the current window handle
        String parentWindow = driver.getWindowHandle();

        WebElement subjectComboIcon = waitForVisibility(By.className("comboboxIcon"));
        click(subjectComboIcon,"Subject Combo icon"); // Click on the Subject combo icon

        // Wait for the pop-iup(new window) to appear and switch to it
        getWait().until(d->d.getWindowHandles().size()>1); // Wait until there are 2 windows
        // Switch to the new window that opened
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(parentWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        getWait().until(ExpectedConditions.titleContains("ComboBox")); // Wait until the title contains 'ComboBox'
        //Now the driver is in the new window
        Assert.assertTrue(driver.getTitle().contains("ComboBox"),"The ComboBox pop-up did not open!");
        System.out.println("The Subject combo box pop-up is displayed successfully in a new window!");
        // In the new window, select 'Other' as the Subject
        WebElement others = waitForVisibility(By.xpath("//a[text()='Other']"));
        click(others,"Others");

        // Verify the popup is closed by waiting for the window count to return to 1
        getWait().until(d->d.getWindowHandles().size()==1); // Wait until only 1 window is present (the pop-up is closed)
        System.out.println("The Subject combo box pop-up is closed after selecting 'Other'!");

        // Switch back to the parent window
        driver.switchTo().window(parentWindow);

        // Verify the 'Other' value was successfully passed back to the Subject field
        String subjectValue = subjectField.getAttribute("value").trim();
        Assert.assertEquals(subjectValue,"Other","The Subject field was not populated with 'Other'!");
        System.out.println("The Subject field is populated with 'Other' after selecting it from the combo box pop-up!");

        WebElement endtimeField = waitForVisibility(By.id("EndDateTime_time"));
        String defaultEndTimeValue = endtimeField.getAttribute("value").trim();
        click(endtimeField,"End Time field"); // Click on End Time field to open the dropdown

        //Drop down should be displayed with time starting from 9:00 PM till 11:30 PM.
        WebElement endTimeDD = waitForVisibility(By.id("simpleTimePicker")); // Wait for the dropdown container to be visible
        Assert.assertTrue(endTimeDD.isDisplayed(),"The End Time dropdown is not displayed!");
        System.out.println("The End Time dropdown is displayed successfully after clicking on the End Time field!");

        // Capture all individual time entries
        List<WebElement> timeOptions = driver.findElements(By.xpath("//div[@id='simpleTimePicker']//div[contains(@class, 'simpleHour')]"));
        //Convert WebElements to Strings
        List<String> availableTimes = timeOptions.stream()
                .map(WebElement::getText)
                .map(String::trim)
                .filter(t -> !t.isBlank())
                .toList();

        // Filter the list starting from the Default End Time value (9:00 PM)
        List<String> filteredTimes = availableTimes.stream()
                .dropWhile(time -> !time.equals(defaultEndTimeValue))
                .toList();

        // Validate the START of the list. The first element of our filtered list should be the default
        Assert.assertEquals(filteredTimes.get(0), defaultEndTimeValue,
                "The dropdown should start with the default time: " + defaultEndTimeValue);

        // Validate the END of the list
        String lastTime = availableTimes.get(availableTimes.size() - 1);
        Assert.assertEquals(lastTime, "11:30 PM", "The dropdown should end at 11:30 PM!");
        // Click the 9:00 PM option to select it
        WebElement link9PM = waitForVisibility(By.xpath("//div[@class='hourPicker']//div[text()='9:00 PM']"));
        click(link9PM,"9PM Link");
        // Verify 9:00 PM is now populated in the End Time field
        String selectedEndTime = endtimeField.getAttribute("value").trim();
        Assert.assertEquals(selectedEndTime, "9:00 PM", "The End Time field was not populated with '9:00 PM'!");
        System.out.println("The End Time field is populated with '9:00 PM' after selecting it from the dropdown!");
        WebElement saveBtn = waitForVisibility(By.name("save"));
        click(saveBtn,"Save Button"); // Click on Save button
        validatePageTitle(expectedCalendarPageTitle); //'Calendar for FirstName LastName' page should be displayed

        WebElement eventLink = waitForVisibility(By.xpath("//div[@class='eventBlockDnD']//a[contains(.,'Other')]"));
        Assert.assertTrue(eventLink.isDisplayed(), "The 'Other' event link is not displayed!");
        // Verify it's a link (check for href)
        String href = eventLink.getAttribute("href");
        Assert.assertTrue(href !=null && !href.isEmpty() , "The 'Other' event is not displayed as a clickable link!");
        Assert.assertTrue(eventLink.isDisplayed(),"The event 'Other' was not created successfully!");
        System.out.println("Test case PASS: The event 'Other' was created and displayed as a link on the calendar!");

        //------ Cleanup: delete the created event to maintain test data integrity -----
        eventLink.click();
        waitForVisibility(By.name("del")).click(); // Click on Delete button
        boolean exists = !driver.findElements(By.xpath("//div[@class='eventBlockDnD']//a[contains(.,'Other')]")).isEmpty();
        Assert.assertFalse(exists, "CleanUp: The 'Other' event was NOT deleted successfully!");
        //System.out.println("CleanUp: The event 'Other' was deleted successfully!");
        closeBrowser();
        //------ Cleanup end -----
    }
}
