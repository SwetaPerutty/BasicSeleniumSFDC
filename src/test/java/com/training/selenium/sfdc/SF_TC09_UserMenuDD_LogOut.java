package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SF_TC09_UserMenuDD_LogOut extends Base_SFBase {
    public static void main(String[] args) throws InterruptedException {
        openBrowser();
        logInToSalesForce();
        Thread.sleep(30000);

        WebElement userMenu = driver.findElement(By.id("userNavLabel"));
        if (userMenu.isDisplayed()) {
            System.out.println("User logged in successfully.");
        }

        click(userMenu,"User Menu");
        WebElement userMenuDD = driver.findElement(By.id("userNavMenu"));
        if (userMenuDD.isDisplayed()) {
            System.out.println("User menu dropdown is displayed.");
        } else {
            System.out.println("User menu dropdown is not displayed.");
        }

        Thread.sleep(10000);
        WebElement logOut = driver.findElement(By.xpath("//a[text()='Logout']"));
        click(logOut,"Logout");

        Thread.sleep(2000);
        String expectedTitle = "Login | Salesforce";
        if (driver.getTitle().equals(expectedTitle)) {
            System.out.println("User is logged out and login page is displayed.");
        } else {
            System.out.println("User is not logged out or login page is not displayed.");
        }
        closeBrowser();
        System.out.println("Test case execution completed.");
    }
}
