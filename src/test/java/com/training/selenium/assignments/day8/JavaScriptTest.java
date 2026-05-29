package com.training.selenium.assignments.day8;

import com.training.base.GlobalBase;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class JavaScriptTest extends GlobalBase {
    public static void main(String[] args) throws InterruptedException {
        openBrowser("firefox");
        goToUrl("https://www.google.com/");
        JavascriptExecutor js = (JavascriptExecutor) driver;

        String title = js.executeScript("return document.title").toString();
        System.out.println("Page Title: " + title);

        String url = js.executeScript("return document.URL").toString();
        System.out.println("Page URL: " + url);

        By ob1 = By.name("q");
        WebElement searchBox = driver.findElement(ob1);
        //searchBox.sendKeys("selenium");
        js.executeScript("arguments[0].value='selenium'", searchBox); //document.getElementById('element id').value='xyz';"
        By ob2 = By.className("plR5qb");
        WebElement searchButton = driver.findElement(ob2);
        //searchButton.click();
        js.executeScript("arguments[0].click();", searchButton);
        Thread.sleep(3000);//for observation
        js.executeScript("window.scrollBy(0,500);");
        closeBrowser();
    }
}
