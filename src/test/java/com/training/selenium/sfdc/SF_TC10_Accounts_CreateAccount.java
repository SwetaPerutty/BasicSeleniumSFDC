package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SF_TC10_Accounts_CreateAccount extends Base_SFBase {
    public static void main(String[] args) throws InterruptedException {
        openBrowser();
        goToSFUrl();
        //logInToSalesForce();
        Thread.sleep(5000);
        WebElement userMenu = driver.findElement(By.id("userNavLabel"));
        if (userMenu.isDisplayed()) {
            System.out.println("User logged in successfully.");
        }
        Thread.sleep(1000);
        WebElement accounts = driver.findElement(By.id("Account_Tab"));
        click(accounts,"Accounts Tab");
        String expectedAccPage = "Accounts: Home ~ Salesforce - Developer Edition";
        if (driver.getTitle().equals(expectedAccPage)) {
            System.out.println("Accounts page is displayed.");
        } else {
            System.out.println("Accounts page is not displayed.");
        }
        WebElement newBtn = driver.findElement(By.xpath("//input[@name='new']"));
        click(newBtn,"New Button");
        String expectedNewAccPage = "Account Edit: New Account ~ Salesforce - Developer Edition";
        if (driver.getTitle().equals(expectedNewAccPage)) {
            System.out.println("New Account edit page is displayed.");
        } else {
            System.out.println("New Account edit page is not displayed.");
        }
        WebElement accName = driver.findElement(By.id("acc2"));
        sendText(accName,"TestAccount","Account Name");
        Thread.sleep(2000);
        String accNameText = accName.getAttribute("value");
        WebElement selectType = driver.findElement(By.id("acc6"));
        selectFromDDByValue(selectType, "Technology Partner", "Type");
        WebElement customPriority = driver.findElement(By.id("00NgK00002KaKWt"));
        selectFromDDByValue(customPriority, "High", "Custom Priority");
        Thread.sleep(2000);
        WebElement saveBtn = driver.findElement(By.xpath("//input[@value=' Save ' and @tabindex='36']"));
        click(saveBtn,"Save Button");

        Thread.sleep(2000);
        String expectedPage = "Account: " + accNameText + " ~ Salesforce - Developer Edition";
        if (driver.getTitle().equals(expectedPage)) {
            System.out.println("New account page is displayed with account details.");
        } else {
            System.out.println("New account page is not displayed with account details.");
        }
        closeBrowser();
        System.out.println("Test case execution completed.");
    }
}
