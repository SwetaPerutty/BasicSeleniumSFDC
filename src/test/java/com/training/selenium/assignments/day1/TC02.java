package com.training.selenium.assignments.day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC02 {

    public static WebDriver driver;

    public static void main(String[] args) throws InterruptedException {

        driver = new ChromeDriver(); //launch the Chrome browser
        driver.manage().window().maximize();   //maximize the window
        driver.get("https://qa-tekarch.firebaseapp.com/"); //navigate to the url
        Thread.sleep(4000);

        //login to application
        WebElement userName = driver.findElement(By.id("email_field"));
        userName.sendKeys("admin123@gmail.com"); //enter the username

        WebElement password = driver.findElement(By.id("password_field"));
        password.sendKeys("abc123"); //enter WRONG the password

        WebElement loginBtn = driver.findElement(By.tagName("button"));
        loginBtn.click();//click on the login button
        Thread.sleep(5000);

        Thread.sleep(4000); //wait for 4 seconds before closing the browser
        driver.quit(); //close the browser and end the session
    }
}
