package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SF_TC12_Accounts_EditView extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);
        WebElement accounts = driver.findElement(By.id("Account_Tab"));
        click(accounts,"Accounts Tab");
        String expectedAccPage = "Accounts: Home ~ Salesforce - Developer Edition";
        validatePageTitle(expectedAccPage);
        WebElement view = waitForElement(driver.findElement(By.id("fcf")));
        click(view,"View Dropdown");
        Select dropDown = new Select(view);
        WebElement selectedViewName = dropDown.getFirstSelectedOption();
        //String viewName = selectedViewName.getText();
        WebElement edit = driver.findElement(By.xpath("//a[contains(text(),'Edit')]"));
        click(edit,"Edit Link");
        String editViewPage = "Accounts: Edit View ~ Salesforce - Developer Edition";
        validatePageTitle(editViewPage);
        WebElement viewName = waitForElement(driver.findElement(By.id("fname")));
        //String actualNameDisplayed = displayedName.getAttribute("value");
        viewName.clear();
        String viewNameText = "newViewName";
        sendText(viewName,viewNameText,"View Name field");
        WebElement field = driver.findElement(By.id("fcol1"));
        click(field,"Field Dropdown");
        selectFromDropDown(field,"Account Name", "Fields dropdown");
        WebElement operator = driver.findElement(By.id("fop1"));
        click(operator,"Operator Dropdown");
        selectFromDropDown(operator,"equals","Operator Dropdown Field");
        WebElement value = driver.findElement(By.id("fval1"));
        value.clear();
        sendText(value,"<a>","Value");
        WebElement availableFields = driver.findElement(By.id("colselector_select_0"));
        Select select = new Select(availableFields);
        select.selectByVisibleText("Last Activity");
        WebElement add = driver.findElement(By.id("colselector_select_0_right"));
        click(add,"Add Button");
        WebElement save = driver.findElement(By.xpath("//input[@name='save' and @data-uidsfdc='5']"));
        click(save,"Save Button");
        //verify
        WebElement viewAfterSave = waitForElement(driver.findElement(By.name("fcf")));
        Select viewSelectAfterSave = new Select(viewAfterSave);
        String actualNewViewName = viewSelectAfterSave.getFirstSelectedOption().getText();
        if (actualNewViewName.equals(viewNameText)){
            System.out.println("Test Case Passed: Updated view is displayed in the dropdown");
        }else {
            System.out.println("Test Case Failed: Updated view is not displayed in the dropdown");
        }
        WebElement lastActivityCol = waitForElement(driver.findElement(By.xpath("//div[@title='Last Activity']")));
        if (lastActivityCol.isDisplayed()){
            System.out.println("Test Case Passed: Last Activity column is added in the view.");
        } else {
            System.out.println("Test Case Failed: Last Activity column is not added in the view.");
        }
        closeBrowser();
    }
}
