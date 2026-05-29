package com.training.selenium.practice;  //selenium Day 1

//salesForce login page. launch browser using WebDriverManager dependency. Instantiate WebDriver driver of ChromeDriver.
//find the webElement username and password field and send keys and perform click on webElement login button.

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstSelenium {
    public static void main(String[] args) throws IllegalStateException, InterruptedException {

        //launch the browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //get the url
        driver.get("https://login.salesforce.com");

        WebElement userName = driver.findElement(By.id("username"));    //username
        userName.sendKeys("swetaperutty182@agentforce.com");
        WebElement password = driver.findElement(By.id("password"));    //pass
        password.sendKeys("S@lesforce@1");
        WebElement loginBtn = driver.findElement(By.id("Login"));       //login
        loginBtn.click();

        Thread.sleep(25000);

        WebElement verify = driver.findElement(By.id("save"));
        verify.click();

        Thread.sleep(10000);
        WebElement setUp = driver.findElement(By.id("setupLink"));
        setUp.click();
    }
}
