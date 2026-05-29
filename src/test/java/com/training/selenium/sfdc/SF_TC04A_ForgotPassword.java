package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import playground.utils.ConfigReader;
import playground.utils.Constants;

import java.io.IOException;

public class SF_TC04A_ForgotPassword extends Base_SFBase {
    public static void main(String[] args) throws IOException, InterruptedException {
        openBrowser();  //Launch browser
        goToUrl("https://login.salesforce.com/"); //Launch SFDC application

        //confirm SFDC login page is opened
        String expectedTitle = "Login | Salesforce";
        if (driver.getTitle().equals(expectedTitle)) {
            System.out.println("Login page is displayed.");
        } else {
            System.out.println("Login page is not displayed.");
        }

        //Click on Forgot password
        WebElement forgotPassword = driver.findElement(By.xpath("//a[@id='forgot_password_link']"));
        click(forgotPassword, "Forgot Your Password");

        //'Reset Your Password' page is displayed
        String expectedTitle1 = "Reset Your Password | Salesforce";
        if (driver.getTitle().equals(expectedTitle1)) {
            System.out.println("Reset Your Password page is displayed.");
        } else {
            System.out.println("Reset Your Password page is not displayed.");
        }

        //Test Forgot password
        WebElement enterUserName = driver.findElement(By.id("un"));
        String userId = ConfigReader.read(Constants.CONFIG_FILE_PATH, "userName");
        sendText(enterUserName, userId, "Username Field");
        //enterUserName.sendKeys(userId);
        WebElement continueBtn = driver.findElement(By.id("continue"));
        click(continueBtn, "Continue Button");

        Thread.sleep(2000); // Wait for the page to load after clicking continue

        //'Password reset message' / 'Check Your Email | Salesforce' page is displayed.
        String expectedTitle2 = "Check Your Email | Salesforce";
        if (driver.getTitle().equals(expectedTitle2)) {
            System.out.println("Check Your Email page is displayed.");
        } else {
            System.out.println("Check Your Email page is not displayed.");
        }
        closeBrowser();
        System.out.println("Test case execution completed.");
    }
}
