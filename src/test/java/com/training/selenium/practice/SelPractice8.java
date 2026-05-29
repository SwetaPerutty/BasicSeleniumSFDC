package com.training.selenium.practice;  //Selenium Day10 (TA portal day10)  / topics: waits
//Implicit , Explicit, Fluent wait
// Explicit wait is added inside the homeTab() as it is applied to the WebElement and not the driver

//Note: the methods have been written in the same class in here.

//Selenium practice using https://selenium-prd.firebaseapp.com website.

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SelPractice8 {

    static WebDriver driver;

    public static void main(String[] args) throws InterruptedException {

        loginToApplication();
        homeTab();

    }

    public static void waitForElement(WebElement element, int time){
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(time));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static void loginToApplication(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        //Implicit wait
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //implicit wait

        driver.get("https://selenium-prd.firebaseapp.com");

        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //adding implicit wait for element to be found

        WebElement userName = driver.findElement(By.id("email_field"));
        waitForElement(userName,15); //calling the method to explicit wait for the element
        userName.sendKeys("admin123@gmail.com");

        WebElement password = driver.findElement(By.id("password_field"));
        password.sendKeys("admin123");

        WebElement loginBtn = driver.findElement(By.xpath("//button[text()='Login to Account']"));
        loginBtn.click();
    }

    public static void homeTab(){
        WebElement home = driver.findElement(By.xpath("//a[text()='Home']"));
        waitForElement(home,10); //explicit wait
        home.click();
    }

    public static void fluentWaitMethod(WebElement element, int time){
        FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
        wait.withTimeout(Duration.ofSeconds(time));
        wait.pollingEvery(Duration.ofMillis(200));
        wait.until(ExpectedConditions.visibilityOf(element));

    }
}
