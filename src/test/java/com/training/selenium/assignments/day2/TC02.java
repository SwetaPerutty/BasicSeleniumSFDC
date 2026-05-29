package com.training.selenium.assignments.day2;

import com.training.base.GlobalBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC02 extends GlobalBase {


    public static void main(String[] args) throws InterruptedException {

        /*
        driver = new ChromeDriver(); //launch the Chrome browser
        driver.manage().window().maximize();   //maximize the window
        driver.get("https://demoqa.com/checkbox"); //navigate to the url*/

        openBrowser();
        goToUrl("https://demoqa.com/checkbox");
        Thread.sleep(2000);

        //String isExpanded = driver.findElement(By)
        WebElement homeCB = driver.findElement(By.className("rc-tree-checkbox")); //find the checkbox element for 'Home' and store it in a WebElement variable
        if (!homeCB.isSelected()) {
            homeCB.click();
        }

    }
}
