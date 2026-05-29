package com.training.selenium.practice;  //Selenium Day4  / topics: Actions class to perform mouse hover and 'Alerts'

//Selenium practice using https://selenium-prd.firebaseapp.com website.
// Topics: mouse hover using Actions Class method called moveToElement()

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class SelPractice4 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize(); // maximize the window
        driver.get("https://selenium-prd.firebaseapp.com"); //get the url

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //adding implicit wait for element to be found

        //login
        WebElement userName = driver.findElement(By.id("email_field"));
        userName.sendKeys("admin123@gmail.com");

        WebElement password = driver.findElement(By.id("password_field"));
        password.sendKeys("admin123");

        WebElement loginBtn = driver.findElement(By.xpath("//button[text()='Login to Account']"));
        loginBtn.click();

        WebElement home = driver.findElement(By.xpath("//a[text()='Home']"));
        home.click();

        //mouse hover on 'Calculator'
        WebElement calc = driver.findElement(By.xpath("//a[text()='Calculator']"));//find the element
        Actions actions = new Actions(driver); //create object of Actions class passing 'driver' as argument
        actions.moveToElement(calc).build().perform();  //using moveToElement() and passing the element we want to hover to. Note: always requires .build() and .perform() to be executed

        //Alerts (mouse hover to 'SwitchTo' tab and click on 'Windows' from the options)

    }
}
