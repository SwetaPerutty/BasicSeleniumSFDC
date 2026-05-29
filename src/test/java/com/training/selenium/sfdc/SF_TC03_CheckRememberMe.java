package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import playground.utils.ConfigReader;
import playground.utils.Constants;

import java.io.IOException;

public class SF_TC03_CheckRememberMe extends Base_SFBase {
    public static void main(String[] args) throws IOException, InterruptedException {
        openBrowser();
        goToUrl(ConfigReader.read(Constants.CONFIG_FILE_PATH, "url"));
        //Step2: Login to SFDC with remember username check box checked
        WebElement userName = driver.findElement(By.id("username"));    //username
        String userId = ConfigReader.read(Constants.CONFIG_FILE_PATH, "userName");
        sendText(userName, userId,"username");
        WebElement password = driver.findElement(By.id("password"));    //pass
        String pass = ConfigReader.read(Constants.CONFIG_FILE_PATH, "password");
        sendText(password,pass,"password");
        //select 'Remember me' check box
        WebElement rememberMeCB = driver.findElement(By.id("rememberUn")); //remember me check box
        if (!rememberMeCB.isSelected()) {    //to confirm if it is unchecked
            rememberMeCB.click();}  // if not checked, then click to check
        WebElement loginBtn = driver.findElement(By.id("Login"));       //login
        click(loginBtn,"Login Button");

        Thread.sleep(30000);

        WebElement pageBody = driver.findElement(By.id("AppBodyHeader"));
        if (pageBody.isDisplayed()) {
            System.out.println("Login successful.");
        } else {
            System.out.println("User is not logged in.");
        }

        /*String expectedPageTitle = "Salesforce - Developer Edition";
        if (driver.getTitle().equals(expectedPageTitle)) {
            System.out.println("Login successful.");
        } else {
            System.out.println("User is not logged in.");
        }*/

        //Step3: Log out of SFDC
        WebElement userMenu = driver.findElement(By.id("userNavButton"));
        click(userMenu,"User Menu");
        WebElement logout = driver.findElement(By.xpath("//a[@title='Logout']"));
        click(logout,"Logout");

        Thread.sleep(2000);

        String expectedLoginPageTitle = "Login | Salesforce";
        if (driver.getTitle().equals(expectedLoginPageTitle)) {
            System.out.println("Logout successful, user is on the login page.");
        } else {
            System.out.println("Logout unsuccessful, user is not on the login page.");
        }

        WebElement userNameField = waitForElement(driver.findElement(By.xpath("//span[@id='idcard-identity']")));
        String actualTitle = userNameField.getText();
        String expectedTitle = ConfigReader.read(Constants.CONFIG_FILE_PATH, "userName");
        if (actualTitle.equalsIgnoreCase(expectedTitle)) {
            System.out.println("Username is correctly displayed in the username field after logout.");
        } else {
            System.out.println("Username is not displayed in the username field after logout.");
        }

        WebElement rememberMe = driver.findElement(By.name("rememberUn"));
        if (rememberMe.isSelected()) {
            System.out.println("Remember me checkbox is selected");
        } else {
            System.out.println("Remember me checkbox is not selected");
        }

        closeBrowser();
        System.out.println("Test Case pass: Check RemeberMe completed");
    }
}
