package com.training.selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommonActions {

    public static WebDriver driver;

    public static void waitForElement(WebElement element,int time){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static void loginToApplication(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://selenium-prd.firebaseapp.com");

        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //adding implicit wait for element to be found

        WebElement userName = driver.findElement(By.id("email_field"));
        waitForElement(userName,10);
        userName.sendKeys("admin123@gmail.com");

        WebElement password = driver.findElement(By.id("password_field"));
        password.sendKeys("admin123");

        WebElement loginBtn = driver.findElement(By.xpath("//button[text()='Login to Account']"));
        loginBtn.click();
    }

    public static void homeTab(){
        WebElement home = driver.findElement(By.xpath("//a[text()='Home']"));
        waitForElement(home,10); //using the method for explicit wait
        home.click();
    }

    public static void calc(){
        WebElement calc = driver.findElement(By.xpath("//a[text()='Calculator']"));//find the element
        Actions actions = new Actions(driver); //create object of Actions class passing 'driver' as argument
        actions.moveToElement(calc).build().perform();  //using moveToElement() and passing the element we want to hover to. Note: always requires .build() and .perform() to be executed
    }

    public static void switchToTab() {
        WebElement switchTo = driver.findElement(By.xpath("//button[contains(text(),'Switch To')]"));//find the element
        //Mouse Hover
        Actions actions = new Actions(driver); //create object of Actions class passing 'driver' as argument
        actions.moveToElement(switchTo).build().perform();
    }

    public static void Windows() {
        WebElement winTab = driver.findElement(By.xpath("//a[contains(text(),'Windows')]"));
        winTab.click();

        WebElement newWindow = driver.findElement(By.xpath("//button[contains(text(),'Window')]"));
        newWindow.click();



/*        //Mouse Hover
        Actions actions = new Actions(driver); //create object of Actions class passing 'driver' as argument
        actions.moveToElement(winTab).build().perform();*/
    }

    public static void alertTab(){
        WebElement alert1 = driver.findElement(By.xpath("//a[contains(text(),'Alert')]"));
        alert1.click();

        //WebElement winAlert = driver.findElement(By.xpath("//button[contains(text(),'Window Alert')]"));
        //winAlert.click();
        //driver.switchTo().alert().accept();
    }

    public static void windowAlert() throws InterruptedException {
        WebElement winAlert = driver.findElement(By.xpath("//button[contains(text(),'Window Alert')]"));
        Thread.sleep(2000);
        winAlert.click();
        Thread.sleep(1000);
        driver.switchTo().alert().accept();
    }

    public static void promptAlert() throws InterruptedException {
        WebElement prompAlert = driver.findElement(By.xpath("//button[contains(text(),'Promt Alert')]"));
        Thread.sleep(2000);
        prompAlert.click();
        driver.switchTo().alert().sendKeys("hello");
        //driver.switchTo().alert().accept();
        driver.switchTo().alert().dismiss();
    }

    public static void interactionsTab(){
        WebElement interActions = driver.findElement(By.xpath("//button[contains(text(),'Intractions')]"));
        Actions act = new Actions(driver);
        act.moveToElement(interActions).build().perform();
    }

    public static void doubleClick(){
        WebElement doubleClick = driver.findElement(By.xpath("//a[contains(text(),'Double Click')]"));
        doubleClick.click();

        WebElement btDoubleClick = driver.findElement(By.xpath("//button[contains(text(),'Double Click')]"));
        Actions actn = new Actions(driver);
        actn.doubleClick(btDoubleClick).build().perform();
    }

    public static void toolTip() {
        WebElement toolTip1 = driver.findElement(By.xpath("//a[contains(text(),'Tool Tip')]"));
        toolTip1.click();
        WebElement right = driver.findElement(By.xpath("//div[contains(text(),'Right')]"));
        Actions actions = new Actions(driver);
        actions.moveToElement(right).build().perform();
        //to confirm that the tool tip displays the expected text
        WebElement rightToolTip = driver.findElement(By.xpath("//span[contains(text(),'Right')]"));
        String toolTipRight = rightToolTip.getText();
        System.out.println(toolTipRight);
        String expectedToolTip = "Right";
        if (expectedToolTip.equalsIgnoreCase(toolTipRight)){
            System.out.println("Tool tip matched");
        }else {
            System.out.println("Tool tip mismatch");
        }
    }

}
