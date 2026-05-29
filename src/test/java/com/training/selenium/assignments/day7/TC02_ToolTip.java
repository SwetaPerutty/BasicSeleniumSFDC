package com.training.selenium.assignments.day7;

import com.training.base.Base_FireBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC02_ToolTip extends Base_FireBase {
    public static void main(String[] args) {
        openBrowser("firefox");
        goToUrl("https://qa-tekarch.firebaseapp.com/");
        logInToFireBase();
        WebElement interactionsTab = driver.findElement(By.xpath("//button[contains(text(),'Intractions')]"));
        mouseHover(interactionsTab);
        WebElement toolTip = driver.findElement(By.xpath("//a[contains(text(),'Tool Tip')]"));
        mouseHover(toolTip);
        click(toolTip,"Tool Tip");
        WebElement toolTipRight = waitForElement(driver.findElement(By.className("tooltipr")));
        mouseHover(toolTipRight);
        if (toolTipRight.isDisplayed()) {
            System.out.println("Tool tip is displayed");
        }  else {
            System.out.println("Tool tip is not displayed");
        }
        WebElement toolTipLeft = waitForElement(driver.findElement(By.className("tooltipl")));
        mouseHover(toolTipLeft);
        if (toolTipRight.isDisplayed()) {
            System.out.println("Tool tip is displayed");
        }  else {
            System.out.println("Tool tip is not displayed");
        }
        WebElement toolTipTop = waitForElement(driver.findElement(By.className("tooltipt")));
        mouseHover(toolTipTop);
        if (toolTipRight.isDisplayed()) {
            System.out.println("Tool tip is displayed");
        }  else {
            System.out.println("Tool tip is not displayed");
        }
        WebElement toolTipBottom = waitForElement(driver.findElement(By.className("tooltipb")));
        mouseHover(toolTipBottom);
        if (toolTipRight.isDisplayed()) {
            System.out.println("Tool tip is displayed");
        }  else {
            System.out.println("Tool tip is not displayed");
        }
        closeBrowser();
    }
}
