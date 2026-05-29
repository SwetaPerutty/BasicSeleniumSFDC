package com.training.selenium.practice;  //Selenium Day3&4 (continued from day2 'home' page/ topics: Select Class for DropDowns

//Selenium practice using https://selenium-prd.firebaseapp.com website.
//clicking on 'home' and filling out the form that includes :
// - RadioButtons : find element and click()
// - DropDowns : handled by creating and object of Select class and passing the driver as argument to it.
//                   - select object provides the following methods : selectByIndex, selectByValue, selectByVisibleText.
//              SelfNote: additionally there is also getOptions, using this we can get all the options and assign it to
//                        List<webElements> and then traverse it using a forEach loop. further using 'if' condition we
//                        can check for a desired value and select it accordingly

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class SelPractice3 {
    public static void main(String[] args) throws InterruptedException {

//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--incognito");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize(); // maximize the window

        driver.get("https://selenium-prd.firebaseapp.com");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //adding implicit wait for element to be found

        WebElement userName = driver.findElement(By.id("email_field"));
        userName.sendKeys("admin123@gmail.com");

        WebElement password = driver.findElement(By.id("password_field"));
        password.sendKeys("admin123");

        WebElement loginBtn = driver.findElement(By.xpath("//button[text()='Login to Account']"));
        loginBtn.click();

        WebElement home = driver.findElement(By.xpath("//a[text()='Home']"));
        home.click();

        WebElement name = driver.findElement(By.id("name"));
        name.sendKeys("Jane");

        WebElement fatherName = driver.findElement(By.name("lastname"));
        fatherName.sendKeys("Doe");

        WebElement postalAdd = driver.findElement(By.id("postaladdress"));
        postalAdd.sendKeys("123 abc street");

        WebElement personalAdd = driver.findElement(By.id("personaladdress"));
        personalAdd.sendKeys("456 xyz street");

        WebElement femaleRB = driver.findElement(By.xpath("//input[@value='female']"));
        femaleRB.click();

        //Dropdowns handled by using Select class
        WebElement cityDD = driver.findElement(By.id("city")); // find dropdown element
        Select selectCityDD = new Select(cityDD);              // create and object of select class and pass the webElement as argument
        selectCityDD.selectByValue("goa");                     // using selectByValue() of the select object

        WebElement courseDD = driver.findElement(By.id("course"));
        Select selCourseDD = new Select(courseDD);
        selCourseDD.selectByIndex(1);                           // using selectByIndex() of the select object

        WebElement districtDD = driver.findElement(By.id("district"));
        Select selDistrictDD = new Select(districtDD);
        selDistrictDD.selectByVisibleText("GOA");               // using selectByVisibleText() of the select object

        WebElement stateDD = driver.findElement(By.id("state"));
        Select selStateDD = new Select(stateDD);
        selStateDD.selectByVisibleText("GOA");

        WebElement pincode = driver.findElement(By.id("pincode"));
        pincode.sendKeys("54321");

        WebElement emailId = driver.findElement(By.id("emailid"));
        emailId.sendKeys("janedoe@gmail.com");

        Thread.sleep(2000);//added for observation purpose only.

        WebElement submitBtn = driver.findElement(By.xpath("//button[text()='Submit']"));
        submitBtn.click();
    }
}
