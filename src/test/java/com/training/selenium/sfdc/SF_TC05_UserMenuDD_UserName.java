package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.Arrays;
import java.util.List;

public class SF_TC05_UserMenuDD_UserName extends Base_SFBase {
    public static void main(String[] args) throws InterruptedException {
        openBrowser();
        logInSalesForceNoAuth();

        WebElement userMenu = waitForVisibility(By.id("userNavLabel"));
        if (userMenu.isDisplayed()) {
            System.out.println("User logged in successfully.");
        } else {
            System.out.println("User login failed.");
        }

        click(userMenu,"User Menu");
        WebElement userMenuDD = driver.findElement(By.id("userNavMenu"));
        if (userMenuDD.isDisplayed()) {
            System.out.println("User menu dropdown is displayed.");
        } else {
            System.out.println("User menu dropdown is not displayed.");
        }

        // Validate the expected menu items in the user menu dropdown
        List<String> expectedMenuItems = Arrays.asList( // List of expected menu items
                "My Profile",
                "My Settings",
                "Developer Console",
                "Switch to Lightning Experience",
                "Logout"
        );

        List<WebElement> actualMenuItems = driver.findElements(By.xpath("//div[@id='userNav-menuItems']//a")); // Locate the actual menu items in the dropdown
        for (WebElement item : actualMenuItems) { // Iterate through the actual menu items and compare with expected menu items
            String menuItemText = item.getText(); // Get the text of the current menu item
            if (expectedMenuItems.contains(menuItemText)) { // Check if the menu item is in the list of expected menu items
                System.out.println("Menu item: '" + menuItemText + "' is displayed as expected.");
            } else {
                System.out.println("Menu item: '" + menuItemText + "' is not expected.");
            }
        }
        closeBrowser();
        System.out.println("Test case execution completed.");
    }
}
