package com.training.selenium.assignments.day2;

import com.training.base.Base_FireBase;
import org.openqa.selenium.*;

public class TC01 extends Base_FireBase {

    public static void main(String[] args) throws InterruptedException {

        openBrowser();
        goToUrl("https://qa-tekarch.firebaseapp.com/");
        logInToFireBase();

/*        driver = new ChromeDriver(); //launch the Chrome browser
        driver.manage().window().maximize();   //maximize the window
        driver.get("https://qa-tekarch.firebaseapp.com/"); //navigate to the url
        Thread.sleep(4000);
        //login to application
        WebElement userName = driver.findElement(By.id("email_field"));
        //userName.sendKeys("admin123@gmail.com"); //enter the username
        sendText(userName,"admin123@gmail.com","Username field");

        WebElement password = driver.findElement(By.id("password_field"));
        //password.sendKeys("admin123"); //enter the password
        sendText(password,"admin123","Password field");

        WebElement loginBtn = driver.findElement(By.tagName("button"));
        click(loginBtn,"Login Button");
        //loginBtn.click();//click on the login button
        Thread.sleep(5000);*/


        //fill the form
        WebElement name = driver.findElement(By.id("name"));
        name.sendKeys("Jane");

        WebElement fatherName = driver.findElement(By.name("lastname"));
        fatherName.sendKeys("Doe");

        WebElement postalAdd = driver.findElement(By.id("postaladdress"));
        postalAdd.sendKeys("123 abc street");

        WebElement personalAdd = driver.findElement(By.id("personaladdress"));
        personalAdd.sendKeys("456 xyz street");

        WebElement femaleRB = driver.findElement(By.xpath("//input[@value='female']"));
        selectCheckBox(femaleRB, "Female Radio Button");

        /*if (!femaleRB.isSelected()){
            femaleRB.click();
        }*/


        WebElement pincode = driver.findElement(By.id("pincode"));
        pincode.sendKeys("54321");

        WebElement emailId = driver.findElement(By.id("emailid"));
        emailId.sendKeys("janedoe@gmail.com");

        Thread.sleep(2000);//added for observation purpose.

        WebElement submitBtn = driver.findElement(By.xpath("//button[text()='Submit']"));
        submitBtn.click();

        System.out.println("Form submitted successfully");

        Thread.sleep(4000);
        driver.quit(); //close the browser and end the session
    }
}
