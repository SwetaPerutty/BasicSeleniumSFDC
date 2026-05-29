package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SF_TC04B_ForgotPassword extends Base_SFBase {
    public static void main(String[] args) throws InterruptedException {
        openBrowser();
        goToUrl("https://login.salesforce.com/"); //Launch SFDC application

        //confirm SFDC login page is opened
        String expectedTitle = "Login | Salesforce";
        if (driver.getTitle().equals(expectedTitle)) {
            System.out.println("Login page is displayed.");
        } else {
            System.out.println("Login page is not displayed.");
        }

        //Step2:Enter Wrong UserName
        WebElement userName = driver.findElement(By.id("username"));    //username
        String userNameText = "123"; //enter wrong userName
        sendText(userName,userNameText, "Username Field");

        String userNameCheck = userName.getAttribute("value");
        if (userNameCheck.equals(userNameText)) {
            System.out.println("Entered value matches the input.");
        } else  {
            System.out.println("Entered value does not match the input.");
        }

        //Step3: Enter Wrong password
        WebElement password = driver.findElement(By.id("password"));    //password
        String passwordText = "22131"; //enter wrong password
        sendText(password,passwordText, "Password Field");

        String passwordCheck = password.getAttribute("value");
        if (passwordCheck.equals(passwordText)) {
            System.out.println("Entered value matches the input");
        } else {
            System.out.println("Entered value does not match the input.");
        }

        //Step4: Click Login
        WebElement loginBtn = driver.findElement(By.id("Login"));       //login
        click(loginBtn, "Login Button");

        Thread.sleep(2000);

        //validate.
        String expectedErrMsg = "Error: Please check your username and password. If you still can't log in, contact your Salesforce administrator.";
        WebElement error = driver.findElement(By.id("error"));

        if (error.getText().equals(expectedErrMsg)) {
            System.out.println("Test PASSED: Error messages displayed as expected.");
        } else {
            System.out.println("Test FAILED: Error message is NOT displayed as expected.");
        }
    }
}
