package com.training.selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/demo-site/draganddrop/");

        WebElement iframe = driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[1]"));
        driver.switchTo().frame(iframe);
        WebElement fromElement = driver.findElement(By.xpath("//img[@alt='Planning the ascent']"));
        WebElement toElement = driver.findElement(By.id("trash"));

        Actions actions = new Actions(driver);
        actions.dragAndDrop(fromElement,toElement).build().perform();

        driver.switchTo().defaultContent();//switch the focus back to the main page
    }
}
