package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SF_TC11_Accounts_CreateNewView extends Base_SFBase {
    public static void main(String[] args) throws InterruptedException {
        openBrowser();
        goToSFUrl();
        //logInToSalesForce();
        Thread.sleep(4000);
        WebElement pageBody = driver.findElement(By.id("AppBodyHeader"));
        if (pageBody.isDisplayed()) {
            System.out.println("Login successful.");
        } else {
            System.out.println("User is not logged in.");
        }
        WebElement accounts = driver.findElement(By.id("Account_Tab"));
        click(accounts,"Accounts Tab");
        Thread.sleep(2000);
        String expectedAccPage = "Accounts: Home ~ Salesforce - Developer Edition";
        if (driver.getTitle().equals(expectedAccPage)) {
            System.out.println("Accounts page is displayed.");
        } else {
            System.out.println("Accounts page is not displayed.");
        }
        WebElement createNewView = driver.findElement(By.xpath("//a[contains(text(),'Create New View')]"));
        click(createNewView,"Create New View Link");
        WebElement viewName = driver.findElement(By.id("fname"));
        String viewNameText = "TestView" + System.currentTimeMillis();
        sendText(viewName,viewNameText,"View Name");
        viewName.sendKeys("\t");
        WebElement viewUniqueName = driver.findElement(By.id("devname"));
        //viewUniqueName.clear();
        //sendText(viewUniqueName,viewNameText,"View Unique Name");
        WebElement saveBtn = driver.findElement(By.xpath("//input[@data-uidsfdc='4']"));
        click(saveBtn,"Save Button");
        Thread.sleep(2000);
        WebElement viewList = driver.findElement(By.className("title"));
        //click(viewList,"View List Dropdown");
        if (viewList.getText().equals(viewNameText)) {
            System.out.println("Created view is displayed in the view list dropdown");
        } else {
            System.out.println("Created view is not displayed in the view list dropdown");
        }

        closeBrowser();
        System.out.println("Test case execution completed.");
    }
}
