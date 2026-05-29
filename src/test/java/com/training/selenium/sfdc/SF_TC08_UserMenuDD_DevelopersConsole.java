package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Set;

public class SF_TC08_UserMenuDD_DevelopersConsole extends Base_SFBase {
    public static void main(String[] args) {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);

        WebElement userMenu = waitForElement(driver.findElement(By.xpath("//div[@id='userNav']")));
        click(userMenu,"User Menu");
        WebElement developerConsole = waitForElementToBeClickable(driver.findElement(By.xpath("//*[@id='userNav-menuItems']/a[3]")));
        click(developerConsole,"Developer Console");

        // 1. Wait for the number of windows to be exactly 2 (Main window + Developer Console)
        getWait().until(ExpectedConditions.numberOfWindowsToBe(2));

        // 2. Now that there are 2 windows, get the handles
        Set<String> getAllWindows=driver.getWindowHandles(); // get window handles and store them in a Set of Strings.
        String[] window=getAllWindows.toArray(new String[getAllWindows.size()]); // convert the Set of String into an array of strings with the browser handles. The first window will be at index 0 and the second window will be at index 1.

        // 3. Switch to the new window (index 1) and close it
        driver.switchTo().window(window[1]);

        //validate page
        String expectedDevConsolePageTitle = "Developer Console";
        validatePageTitle(expectedDevConsolePageTitle);

        driver.switchTo().window(window[1]).close(); //to close the developer console window add the .close() method
        System.out.println("Developer Console Closed");

        driver.switchTo().window(window[0]);

        //validate back on home page: parent window
        validatePageTitle(expectedPageTitle);
        closeBrowser();
        System.out.println("End of Test Case");
    }
}
