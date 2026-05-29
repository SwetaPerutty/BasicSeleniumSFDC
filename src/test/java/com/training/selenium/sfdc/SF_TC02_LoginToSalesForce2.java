package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;

public class SF_TC02_LoginToSalesForce2 extends Base_SFBase {
    public static void main(String[] args) throws InterruptedException {
        openBrowser();
        logInToSalesForce();
        Thread.sleep(30000);

        //Home page should be displayed
        String actualTitle = driver.getTitle();
        String expectedTitle = "Home Page ~ Salesforce - Developer Edition";
        if(actualTitle.equalsIgnoreCase(expectedTitle)) {
            System.out.println("Test case pass: User is on home page");
        } else {
            System.out.println("Test case failed: Home page is not Lunched");
        }
        driver.quit(); //close the browser and end the session
    }
}
