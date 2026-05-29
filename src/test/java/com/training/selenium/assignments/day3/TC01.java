package com.training.selenium.assignments.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TC01 {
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
        password.sendKeys("admin123"); //enter the password

        WebElement loginBtn = driver.findElement(By.tagName("button"));
        loginBtn.click();//click on the login button
        Thread.sleep(5000);

        //fill the form Dropdowns handled by using Select class
        WebElement cityDD = driver.findElement(By.id("city")); // find dropdown element
        Select selectCityDD = new Select(cityDD);              // create and object of select class and pass the webElement as argument
        selectCityDD.selectByValue("goa");                     // using selectByValue() of the select object

        WebElement courseDD = driver.findElement(By.id("course"));
        Select selCourseDD = new Select(courseDD);
        selCourseDD.selectByIndex(2);                           // using selectByIndex() of the select object

        WebElement districtDD = driver.findElement(By.id("district"));
        Select selDistrictDD = new Select(districtDD);
        selDistrictDD.selectByVisibleText("GOA");               // using selectByVisibleText() of the select object

        WebElement stateDD = driver.findElement(By.id("state"));
        Select selStateDD = new Select(stateDD);
        selStateDD.selectByVisibleText("GOA");

        Thread.sleep(2000);//added for observation purpose.

        WebElement submitBtn = driver.findElement(By.xpath("//button[text()='Submit']"));
        submitBtn.click();

        System.out.println("Form submitted successfully");

        Thread.sleep(4000);
        driver.quit(); //close the browser and end the session
    }
}
