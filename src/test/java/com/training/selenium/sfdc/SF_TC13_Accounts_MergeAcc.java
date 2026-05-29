package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SF_TC13_Accounts_MergeAcc extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        WebElement accounts = driver.findElement(By.id("Account_Tab"));
        click(accounts,"Accounts Tab");
        String expectedAccPage = "Accounts: Home ~ Salesforce - Developer Edition";
        validatePageTitle(expectedAccPage);
        WebElement mergeAcc = driver.findElement(By.xpath("//a[contains(text(),'Merge Accounts')]"));
        click(mergeAcc,"Merge Accounts Link");
        WebElement findAccField = driver.findElement(By.id("srch"));
        sendText(findAccField,"ABCAccount","Find Accounts Field");
        WebElement findAccBtn = driver.findElement(By.name("srchbutton"));
        click(findAccBtn,"Find Accounts Button");
        getWait().until(driver -> driver.findElement(By.xpath("//table[@class='list']")));
        List<WebElement> accountsList = driver.findElements(By.xpath("//table[@class='list']/tbody/tr[td]"));
        int selectionCount = 0;
        final int MAX_SELECTIONS = 2;
        for (WebElement acc : accountsList) {
            if (selectionCount >= MAX_SELECTIONS) {
                break; // Exit the loop immediately
            }
            WebElement checkbox = acc.findElement(By.xpath(".//input[@type='checkbox']"));
            if (checkbox.isSelected()) {
                selectionCount++;
            } else {
                checkbox.click();
                selectionCount++;
            }
        }
        WebElement nextBtn = driver.findElement(By.xpath("//div[@class='pbBottomButtons']//input[@title='Next']"));
        click(nextBtn,"Next Button");
        String mergeMyAccPage = "Merge My Accounts ~ Salesforce - Developer Edition";
        validatePageTitle(mergeMyAccPage);
        WebElement mergeBtn = driver.findElement(By.xpath("//div[@class='pbBottomButtons']//input[@value=' Merge ']"));
        click(mergeBtn,"Merge Button");
        driver.switchTo().alert().accept();
        closeBrowser();
        System.out.println("Test case passed");
    }
}
