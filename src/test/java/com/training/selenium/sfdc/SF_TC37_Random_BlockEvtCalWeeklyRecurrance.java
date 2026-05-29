package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

public class SF_TC37_Random_BlockEvtCalWeeklyRecurrance extends Base_SFBase {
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
        Assert.assertNotNull(dateLink.getAttribute("href"), "The date is not a clickable link!");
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

        WebElement link4PM = waitForVisibility(By.xpath("//a[contains(text(),'4:00 PM')]")); // Click on 4:00 PM link
        click(link4PM,"4PM Link"); // click on 4PM link
        String newEventPageTitle = "Calendar: New Event ~ Salesforce - Developer Edition"; // New Event Page Title
        validatePageTitle(newEventPageTitle); // Validating New Event Page Title

        //The cursor should be at the Subject field.
        WebElement subjectField = waitForVisibility(By.id("evt5"));
        // Get the element that currently has the cursor focus
        WebElement activeElement = driver.switchTo().activeElement();
        // Compare the two
        Assert.assertEquals(activeElement, subjectField, "The cursor is NOT in the Subject field by default!");
        System.out.println("The 'Calendar: New Event' page is displayed with the cursor in the Subject field by default!");

        //get the current window handle before clicking on the Subject combo icon,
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
        Assert.assertEquals(subjectValue,"Other","The Subject field was NOT populated with 'Other'!");
        System.out.println("The Subject field is populated with 'Other' after selecting it from the combo box pop-up!");

        WebElement endtimeField = waitForVisibility(By.id("EndDateTime_time"));
        click(endtimeField,"End Time field"); // Click on End Time field to open the dropdown
        //Drop down should be displayed with time starting from 12:00 AM  till 11:30 PM.
        waitForVisibility(By.id("simpleTimePicker")); // Wait for the dropdown container to be visible

        // Capture all individual time entries
        List<WebElement> timeOptions = driver.findElements(By.xpath("//div[@id='simpleTimePicker']//div[contains(@class, 'simpleHour')]"));
        //Convert WebElements to Strings
        List<String> availableTimes = timeOptions.stream()
                .map(WebElement::getText)
                .map(String::trim)
                .filter(t -> !t.isBlank())
                .toList();

        // Verify the full 24-hour range exists in the dropdown
        String firstSlot = availableTimes.get(0);
        String lastSlot = availableTimes.get(availableTimes.size() - 1);
        Assert.assertEquals(firstSlot, "12:00 AM", "Dropdown range start mismatch!");
        Assert.assertEquals(lastSlot, "11:30 PM", "Dropdown range end mismatch!");
        Assert.assertEquals(availableTimes.size(), 48, "The dropdown should contain all 48 half-hour slots!"); // optional additional check to ensure all expected slots are present
        System.out.println("The End Time dropdown contains the full 24-hour range in half-hour increments, starting from " + firstSlot + " to " + lastSlot);

        // Select the desired end time (7:00 PM)
        // Note: We use the 'dot' in XPath for maximum compatibility with nested spans
        WebElement link7PM = waitForVisibility(By.xpath("//div[@class='hourPicker']//div[contains(.,'7:00 PM')]"));
        click(link7PM,"7PM link");// Click on the '7:00 PM' option in the dropdown
        // Verify the selection was successful
        String selectedEndTime = endtimeField.getAttribute("value").trim();
        Assert.assertEquals(selectedEndTime, "7:00 PM", "The End Time field did not update!");
        System.out.println("The End Time field is updated to '7:00 PM' after selecting it from the dropdown!");

        WebElement recurrenceCheckbox = waitForVisibility(By.name("IsRecurrence"));
        if (!recurrenceCheckbox.isSelected()) {
            recurrenceCheckbox.click(); // Check the Recurrence checkbox
        }
        // Verify the Recurrence fields is checked.
        Assert.assertTrue(recurrenceCheckbox.isSelected(), "The Recurrence checkbox is NOT selected!");
        System.out.println("The Recurrence checkbox is selected successfully!");

        // Verify 'Frequency', 'Start Date', 'End Date' sections should be displayed.
        Assert.assertTrue(waitForVisibility(By.className("recurrenceTable")).isDisplayed(), "The 'Frequency' section is NOT displayed!");
        Assert.assertTrue(waitForVisibility(By.id("RecurrenceStartDateTime")).isDisplayed(), "The 'Start Date' section is NOT displayed!");
        Assert.assertTrue(waitForVisibility(By.id("RecurrenceEndDateOnly")).isDisplayed(), "The 'End Date' section is NOT displayed!");
        System.out.println("'Frequency', 'Start Date', and 'End Date' sections are displayed successfully after checking the Recurrence checkbox!");

        WebElement weekly = driver.findElement(By.id("rectypeftw")); // Select 'Weekly' option
        click(weekly,"Weekly radio button");
        // Verify the 'Weekly' option is selected.
        Assert.assertTrue(weekly.isSelected(), "The 'Weekly' option is NOT selected!");
        System.out.println("The 'Weekly' option is selected successfully!");
        // Verify 'Recur every 1 week(s)' is set by default
        WebElement recurEvery = driver.findElement(By.id("wi"));
        Assert.assertEquals(recurEvery.getAttribute("value"), "1", "The default 'Recur every' value should be 1!");
        System.out.println("The default 'Recurs every' value is set to 1 successfully!");

        // Current day of the week should be checked by default. Ex:Thursday
        String today = LocalDate.now().getDayOfWeek().getDisplayName(TextStyle.FULL,Locale.ENGLISH); // Get today's day of the week (e.g., "Tuesday")
        String dayCBXpath = "//label[text()='"+ today + "']/preceding-sibling::input[1]"; // (** Notes at the end.) Construct the XPath to locate the checkbox for the current day of the week (e.g., "//label[text()='Tuesday']")
        WebElement dayCheckbox = driver.findElement(By.xpath(dayCBXpath)); // Locate the checkbox for the current day
        Assert.assertTrue(dayCheckbox.isSelected(), "The 'Day' option is NOT selected!"); // Verify the checkbox for the current day of the week is selected
        System.out.println("The checkbox for the current day of the week (" + today + ") is selected by default!");

        //Click on the 'End Date' field and select 2 weeks from then.
        String recurrenceEndDate = LocalDate.now().plusWeeks(2).format(DateTimeFormatter.ofPattern("M/d/yyyy")); // Calculate the date 2 weeks from now and format it as M/d/yyyy
        WebElement endDateField = driver.findElement(By.id("RecurrenceEndDateOnly"));
        click(endDateField,"End Date field");
        sendText(endDateField,recurrenceEndDate,"End Date field"); // Enter the calculated end date into the 'End Date' field
        endDateField.sendKeys(Keys.TAB); // Press TAB to close the date picker popup and "commit" the change
        // Verify the selected date is populated in the 'End Date' field and the date picker popup is closed.
        String selectedEndDate = endDateField.getAttribute("value").trim();
        Assert.assertEquals(selectedEndDate, recurrenceEndDate, "The 'End Date' field did not update with the selected date!");
        System.out.println("The 'End Date' field is updated to '" + selectedEndDate + "' after entering the date.");
        WebElement saveBtn = waitForVisibility(By.name("save"));
        click(saveBtn,"Save Button"); // Click on Save button to save the event

        //The 'Calendar for FirstName LastName' page should be displayed with 'Other' event in the time slot 4:00PM to 7:00PM, as a link.
        validatePageTitle(expectedCalendarPageTitle); // Validating Calendar Page Title after saving the event

        By eventLocator = By.xpath("//tbody[@id='calTableBody']//td[@class='fixedTable']//a[contains(text(),'4:00')]/ancestor::td/following-sibling::td//a[contains(.,'Other')]");
        WebElement eventLink = waitForVisibility(eventLocator);
        String href = eventLink.getAttribute("href");
        Assert.assertTrue(eventLink.isDisplayed(), "The 'Other' event link is not displayed in the 4:00 PM slot!");
        Assert.assertNotNull(href, "The 'Other' event is not a clickable link!");
        System.out.println("The 'Other' event is displayed as a clickable link in the 4:00 PM slot on the calendar!");

        // Verify the event is displayed in the Month view.
        WebElement monthView = waitForVisibility(By.xpath("//a[@title='Month View']/img"));
        click(monthView,"Month View");
        //The 'Calendar for FirstName LastName - Month View' page should be displayed.
        String mothViewPageTitle = "Calendar for " + displayedNameLink + " - Month View ~ Salesforce - Developer Edition"; // Month View Calendar Page Title
        validatePageTitle(mothViewPageTitle); // Validating Month View Calendar Page Title
        //Current date and a week from current date should have the 'Other' event blocked as a link.
        // 1. Calculate the day of the month for Today and 7 days from now
        String dayToday = String.valueOf(LocalDate.now().getDayOfMonth());
        String dayOneWeekOut = String.valueOf(LocalDate.now().plusWeeks(1).getDayOfMonth());
        String dayTwoWeeksOut = String.valueOf(LocalDate.now().plusWeeks(2).getDayOfMonth());
        System.out.println("dayToday: " + dayToday);
        System.out.println("dayOneWeekOut: " + dayOneWeekOut);
        System.out.println("dayTwoWeeksOut: " + dayTwoWeeksOut);
        //Current date and a week from current date should have the 'Other' event blocked as a link.
        //String[] daysToVerify = {dayToday, dayOneWeekOut, dayTwoWeeksOut};
        String[] daysToVerify = {dayToday, dayOneWeekOut}; // Since the calendar may not show the 2-weeks-out date if it's in the next month, we will verify only Today and 1 week out dates to ensure the test is robust across different months.
        for (String day : daysToVerify) {
            By monthViewEventLocator = By.xpath("//table[@class='calendarMonthView secondaryPalette']//td[.//a[text()='" + day + "']]//a[contains(.,'Other')]");
            WebElement monthEvent = waitForVisibility(monthViewEventLocator);
            Assert.assertTrue(monthEvent.isDisplayed(), "The 'Other' event link is not displayed in the Month view for day: " + day);
            Assert.assertNotNull(monthEvent.getAttribute("href"), "Event on Day " + day + " is not a clickable link!");
        }
        System.out.println("Testcase PASS: The event 'Other' was created and displayed as a link on the calendar!");

        //------ Cleanup: delete the created event to maintain test data integrity -----
        By todayEvent = By.xpath("//table[@class='calendarMonthView secondaryPalette']//td[.//a[text()='" + dayToday + "']]//a[contains(.,'Other')]");
        waitForVisibility(todayEvent).click();
        waitForVisibility(By.xpath("//div[@class='miniTab secondaryPalette']//a[text()='View Series']")).click();
        //waitForElementToBeClickable(By.xpath("//div[@class='pbHeader']//td[@id='topButtonRow']//input[@name='del']")).click();
        waitForVisibility(By.xpath("//td[@id='topButtonRow']//input[@value='Delete Series']")).click();
        getWait().until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        boolean isClean = driver.findElements(todayEvent).isEmpty();
        Assert.assertTrue(isClean, "Cleanup failed! The 'Other' event still exists on the calendar.");
        //System.out.println("CleanUp: The event 'Other' was deleted successfully!");
        closeBrowser();
        //------ Cleanup end -----*/


    }
}

/*  Notes:
- String dayCBXpath = "//label[text()='"+ today + "']/preceding-sibling::input[1]"; //Construct the XPath to locate the checkbox for the current day of the week (e.g., "//label[text()='Tuesday']")
    - A <label> tag itself cannot be selected. In Selenium, the .isSelected() method only works on <input> elements (like checkboxes or radio buttons).
    If we try to run .isSelected() on the //label, it will always return false or throw an error because a label is just text, hence we construct the
    xpath to locate the checkbox input that is associated with the label of the current day of the week. The XPath looks for a <label> element with the text
    of today's day and then selects the preceding sibling <input> element, which is the actual checkbox we want to verify.
 */

