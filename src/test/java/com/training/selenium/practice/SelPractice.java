package com.training.selenium.practice;  //Selenium Day4  / creating methods for common actions
// and extending the commonActions class to access the methods in this class

//Selenium practice using https://selenium-prd.firebaseapp.com website.
// Topics: mouse hover using Actions Class method called moveToElement()

public class SelPractice extends CommonActions {
    public static void main(String[] args) throws InterruptedException {

        loginToApplication();
        homeTab();
        //calc();
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        switchToTab();
        //alertTab();
        //windowAlert();
        //promptAlert();
        //interactionsTab();
        //doubleClick();
        //toolTip();
        Windows();
        //windowAlert();
    }
}
