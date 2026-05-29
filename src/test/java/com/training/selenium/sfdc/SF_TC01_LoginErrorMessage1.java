package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;

public class SF_TC01_LoginErrorMessage1 extends Base_SFBase {
    public static void main(String[] args) throws InterruptedException {

        openBrowser();
        logInToSalesForce();
        Thread.sleep(30000);

        System.out.println("Expected page title: Salesforce - Developer Edition");
        System.out.println("Page title found: " + driver.getTitle());

        if (driver.getTitle().equals("Salesforce - Developer Edition")) {
            System.out.println("Test case passed: page title matches expected value");
        } else {
            System.out.println("Test case failed: page title does not match expected value");
        }

        driver.quit(); //close the browser and end the session
    }
}
