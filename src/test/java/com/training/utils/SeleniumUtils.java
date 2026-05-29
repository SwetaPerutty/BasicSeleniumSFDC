package com.training.utils;

import com.training.base.GlobalBase;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class SeleniumUtils extends GlobalBase {
    //public static WebDriver driver;

    // --- ELEMENT INTERACTION METHODS ---
    public static void sendText(WebElement element, String text, String elementName) {
        try {
            waitForElement(element);
            element.clear();
            element.sendKeys(text);
            System.out.println("Data entered into: " + elementName);
        } catch (Exception e) {
            System.out.println("Failed to enter data into: " + elementName);
        }
    }

    public static void click(WebElement element, String elementName) {
        try {
            waitForElementToBeClickable(element);
            element.click();
            System.out.println("Clicked on: " + elementName);
        } catch (Exception e) {
            System.out.println("Failed to click on: " + elementName);
        }
    }

    // --- DROPDOWN METHODS ---
    public static void selectFromDropDown(WebElement element, String visibleText, String fieldName) {
        Select sel = new Select(element);
        sel.selectByVisibleText(visibleText);
        System.out.println("Selected: '" + visibleText + "' from " + fieldName);
    }

    public static String selectFromDDByInt(WebElement element, int indexNumber, String fieldName) {
        Select sel = new Select(element);
        sel.selectByIndex(indexNumber);
        String selectedText = sel.getFirstSelectedOption().getText();
        //System.out.println("Selected from dropdown at index: " + indexNumber);
        System.out.println("Selected : '" + selectedText  + "' from " + fieldName);
        return selectedText;
    }

    public static void selectFromDDByValue(WebElement element, String value, String fieldName) {
        Select sel = new Select(element);
        sel.selectByValue(value);
        System.out.println("Selected: '" + value + "' from " + fieldName);
    }

    // --- Checkbox & radio button methods ---
    public static void selectCheckBox(WebElement element, String elementName) {
        if (!element.isSelected()) {
            element.click();
            System.out.println("Selected checkbox: " + elementName);
        } else {
            System.out.println("Checkbox already selected: " + elementName);
        }
    }

    //Switch to iframe using webElement
    public static void switchFrame( WebDriver driver,WebElement obj) {
        if(obj.isDisplayed()) {
            driver.switchTo().frame(obj);
            System.out.println("Switched to the iframe");
        } else {
            System.out.println("Failed to switch to iframe");
        }
    }

    // switch to iframe using id or name
    public static void switchFrameId( WebDriver driver,String obj) {
        driver.switchTo().frame(obj);
        System.out.println("Switched to the "+obj+ " frame");
    }

    // --- WAIT METHODS ---
    // 1. Base Wait/The Core Wait (This is the one that does the actual waiting work, the others will call this one)
    public static WebDriverWait getWait(int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }
    // 2. Overloaded Base Wait - The Shortcut
    public static WebDriverWait getWait() {
        return getWait(Constants.EXPLICIT_WAIT); // Calls the method above with a default of 20
    }
    // 3. Standard Visibility Wait

    /**
     * Waits for an element to be visible on the page using the default timeout.
     * @param element
     * @return The WebElement once it becomes visible.
     */
    public static WebElement waitForElement(WebElement element) {
        return waitForElement(element, Constants.EXPLICIT_WAIT); // Calls the custom wait method with default time of 20 seconds
    }
    // 4. Custom Visibility Wait - For the slow elements
    /**
     * Waits for an element to be visible with a custom timeout.
     * Use this for extra-slow pages or reports.
     * @param element The WebElement to wait for.
     * @param time The maximum time to wait in seconds.
     * @return The WebElement once it becomes visible.
     */
    public static WebElement waitForElement(WebElement element, int time) {
        return getWait(time).until(ExpectedConditions.visibilityOf(element)); // Calls the base wait method with the custom time and waits for the element to be visible
    }
    // 5. Clickable Wait
    /**
     * Checks if an element is ready to be clicked.
     * * @param element The WebElement to check.
     * @return The WebElement once it is clickable.
     */
    public static WebElement waitForElementToBeClickable(WebElement element) {
        return getWait().until(ExpectedConditions.elementToBeClickable(element)); // Calls the base wait method and waits for the element to be clickable
    }
    public static WebElement waitForElementToBeClickable(By locator) {
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }
    // wait for visibility of
    // Version 1: For when you have the 'By' address
    public static WebElement waitForVisibility(By locator) {
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Version 2: For when you already have the 'WebElement' object
    public static WebElement waitForVisibility(WebElement element) {
        return getWait().until(ExpectedConditions.visibilityOf(element));
    }

    // --- JAVASCRIPT & ACTIONS ---
    public static JavascriptExecutor getJSExecutor() {
        return (JavascriptExecutor) driver;
    }

    public static void jsClick(WebElement element, String elementName) {
        try {
             getJSExecutor().executeScript("arguments[0].click();", element);
             System.out.println("Clicked on: " + elementName + " using JavaScript.");
        } catch (Exception e) {
            System.out.println("Failed to click on: " + elementName + " using JavaScript. Attempting regular click as fallback.");
             click(element, elementName); // Fallback to regular click
        }
    }

    public static Actions getActions() {
        return new Actions(driver);
    }
    public static void mouseHover(WebElement element) {
        System.out.println("Hovering over: " + element.getText());
        getActions().moveToElement(element).perform();
    }

    //hover action
    public static void hover(WebElement element) {
        // Use the method to get a valid Actions object
        getActions().moveToElement(element).perform();
    }

    // GENERIC METHOD TO RETRIEVE PAGE TITLE
    /**
     * Retrieves the text from the non-visible <title> tag for any page.
     * @return The page title as a String.
     */
    public static String getPageTitle() {
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized. Cannot get title.");
        }
        getWait().until(driver -> driver.getTitle() != null && !driver.getTitle().isEmpty());
        return driver.getTitle().trim();
    }
    /**
     * Retrieves the current page title and asserts that it matches the expected title.
     * If titles do not match, the test will fail immediately.
     * @param expectedTitle The title string expected to be displayed on the browser tab.
     */
    public static void validatePageTitle(String expectedTitle){
        // 1. Wait until the browser title is exactly what is expected.(optional, but good for synchronization)
        //getWait().until(ExpectedConditions.titleIs(expectedTitle));// titleIs(): (Strict) used when providing exact match of String expected title to the actual page title
        getWait().until(ExpectedConditions.titleContains(expectedTitle));// titleContains(): (Flexible) used when providing partial match of the expected title to the actual page title
        // 2. Get the actual title from the driver after the wait confirms the title is correct.
        String actualTitle = getPageTitle();
        if (actualTitle.equals(expectedTitle)) {
            System.out.println("Page title validation PASSED. Title: " + actualTitle);
        } else {
            System.out.println("Page title validation FAILED. Expected: '" + expectedTitle + "' but got: '" + actualTitle + "'");
            throw new AssertionError("Expected page title: '" + expectedTitle + "' but found: '" + actualTitle + "'");
        }
    }

}

