package com.training.selenium.assignments.day5;

import com.training.base.GlobalBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC01_Iframes extends GlobalBase {
    public static void main(String[] args) {
        openBrowser("chrome");
        goToUrl("https://demoqa.com/nestedframes");
        WebElement parentFrame = driver.findElement(By.id("frame1"));
        driver.switchTo().frame(parentFrame);
        String parentFrameText = driver.findElement(By.tagName("body")).getText();
        System.out.println("Parent Frame ID: " + parentFrameText);
        driver.switchTo().frame(0);
        String nestedFrame = driver.findElement(By.tagName("body")).getText();
        System.out.println("Child Frame ID: " + nestedFrame);
        driver.switchTo().defaultContent();
        driver.switchTo().frame(parentFrame);
        System.out.println("Switched back to Parent Frame: " + parentFrameText);
        closeBrowser();
    }
}
