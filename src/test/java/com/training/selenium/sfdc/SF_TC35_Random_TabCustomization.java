package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.List;

public class SF_TC35_Random_TabCustomization extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);

        // Additional --  Baseline: Get a list of displayed tabs in the tab bar to validate later.
        List<WebElement> tabs = driver.findElements(By.xpath("//ul[@id='tabBar']//li"));
        List<String> tabNames = tabs.stream()
                .map(tab -> tab.getText().trim())// Convert to text and trim spaces
                .filter(name -> !name.isBlank())// ONLY keep strings that are NOT empty OR just spaces
                .toList();
        //tabNames.forEach(System.out::println); // Print all tab names in the baseline

        WebElement allTabs = waitForElementToBeClickable(driver.findElement(By.id("AllTab_Tab"))); // Click on All Tabs icon
        click(allTabs, "All Tabs");
        String allTabsPageTitle = "All Tabs ~ Salesforce - Developer Edition"; // All Tabs Page Title
        validatePageTitle(allTabsPageTitle); // Validating All Tabs Page Title

        WebElement customizeMyTabs = waitForElementToBeClickable(driver.findElement(By.name("customize")));
        click(customizeMyTabs, "Customize My Tabs");
        String customizeMyTabsPageTitle = "Customize My Tabs ~ Salesforce - Developer Edition"; // Customize My Tabs Page Title
        validatePageTitle(customizeMyTabsPageTitle); // Validating Customize My Tabs Page Title

        WebElement selectedTabs = waitForElementToBeClickable(driver.findElement(By.id("duel_select_1")));
        String removedTab = selectFromDDByInt(selectedTabs,1,"Selected tabs"); // Capture the name of the tab at index 1 BEFORE selecting/removing it
        //String removedTab = select.getOptions().get(1).getText().trim();

        // Additional -- Verify the tab to be removed was actually present in the Baseline (main Tab Bar).
        boolean isTabInMainBar = tabNames.stream().anyMatch(name -> name.contains(removedTab));
        Assert.assertTrue(isTabInMainBar,
                "FAIL: The tab '" + removedTab + "' to be removed was NOT in the original tab list");

        WebElement removeBtn = waitForElementToBeClickable(driver.findElement(By.id("duel_select_0_left")));
        click(removeBtn, "Remove button"); // Click on the remove button to remove the selected tab

        //verify the tab is removed from Selected tabs section
        Select reSelect = new Select(waitForElement(driver.findElement(By.id("duel_select_1"))));
        boolean isTabRemoved = reSelect.getOptions().stream()
                .noneMatch(option -> option.getText().equals(removedTab));
        Assert.assertTrue(isTabRemoved, "FAIL: The tab '" + removedTab + "' was NOT removed from the selected list!");


        //Assert the removed tab is in the Available tabs section.
        WebElement availableTabs = waitForElement(driver.findElement(By.id("duel_select_0")));
        Select availableSelect = new Select(availableTabs);
        boolean isTabInAvailable = availableSelect.getOptions().stream()
                .anyMatch(option -> option.getText().equals(removedTab));
        Assert.assertTrue(isTabInAvailable,
                "FAIL: The tab '" + removedTab + "' was not found in the 'Available Tabs' list after removal!");

        WebElement saveBtn = waitForElementToBeClickable(driver.findElement(By.name("save")));
        click(saveBtn, "Save button"); // Click on Save button
        validatePageTitle(allTabsPageTitle); // Validating All Tabs Page Title after removing a tab.

        //validate the removed tab is not present in the main tab bar
        List<WebElement> tabsAfterRemoval = driver.findElements(By.xpath("//ul[@id='tabBar']//li"));
        boolean isTabPresent = tabsAfterRemoval.stream()
                .anyMatch(tab -> tab.getText().trim().contains(removedTab));
        Assert.assertFalse(isTabPresent,
                "FAIL: The removed tab '"+removedTab+"' is still exists in the main Tab Bar!");

        System.out.println("PASS: Verified that '"+removedTab+"' no longer reflects in the Tab Bar.");

        logoutFromSalesForce();

        logInToSalesForce();
        validatePageTitle(expectedPageTitle);

        //validate the removed tab is not displayed in the tab bar after re-login
        List<WebElement> tabsAfterReLogin = driver.findElements(By.xpath("//ul[@id='tabBar']//li"));
        boolean isTabGone = tabsAfterReLogin.stream()
                .noneMatch(tab -> tab.getText().trim().contains(removedTab));
        Assert.assertTrue(isTabGone,
                "FAIL: The removed tab '"+removedTab+"' reappeared after Logout/Login! Persistence check failed.");

        closeBrowser();
        System.out.println("End of test case execution.");
    }
}
