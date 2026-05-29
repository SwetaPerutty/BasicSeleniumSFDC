package com.training.selenium.assignments.day7;

import com.training.base.GlobalBase;
import com.training.utils.SeleniumUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;


import java.util.List;

public class TC01_AutoComplete extends SeleniumUtils {

    public static void autoComplete(String text) throws InterruptedException {
        WebElement searchBox = driver.findElement(By.name("q"));

        sendText(searchBox, text.substring(0, 3), "Google Search Box");
        //By suggestionsLocator = By.xpath("//ul[@role='listbox']//li");
        By suggestionsLocator = By.xpath("//ul[@role='listbox']//li//div[@role='option']");
        getWait().until(ExpectedConditions.visibilityOfElementLocated(suggestionsLocator));
        List<WebElement> options = driver.findElements(suggestionsLocator);
        System.out.println("Found " + options.size() + " suggestions.");
        for (WebElement option : options) {
            String currentText = option.getText();
            if (currentText.toLowerCase().trim().contains(text.toLowerCase())) {
                click(option, currentText);
                break;
            }
        }
        Thread.sleep(2000);
        getWait(30).until(ExpectedConditions.titleContains(text));
        if (driver.getTitle().contains(text)) {
            System.out.println("Successfully navigated to results for: " + text);
        } else {
            System.out.println("Failed to navigate. Current Title: " + driver.getTitle());
        }
        /* //the below does not work as the page changes to the selection clicked and no longer on search box.
        WebElement searchBoxSelection = driver.findElement(By.name("q"));
        String currentText = searchBoxSelection.getAttribute("value");
        if (currentText.equals(text)) {
            System.out.println("Successfully selected the suggestion: " + text);
        } else {
            System.out.println("Failed to select the suggestion. Current text: " + currentText);
        }*/

    }

        public static void main (String[]args) throws InterruptedException {
            openBrowser("chrome");
            goToUrl("https://www.google.com/");
            autoComplete("selenium");
            closeBrowser();
        }
    }
