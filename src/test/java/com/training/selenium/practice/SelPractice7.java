package com.training.selenium.practice;  //Selenium Day7 (day8)  / topics: Selenium tables & autocomplete
//***** work on table *****

//Note: the methods have been written in the same class in here.

//Selenium practice using https://selenium-prd.firebaseapp.com website.

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class SelPractice7 {

    static WebDriver driver;

    public static void main(String[] args) throws InterruptedException {

        loginToApplication();
        homeTab();
        Widget();
        autoComplete("U","United States of America");

    }

    private static void autoComplete(String input1, String countryName) {
        WebElement autocomplete = driver.findElement(By.xpath("//a[contains(text(),'AutoComplete')]"));
        autocomplete.click();

        WebElement input = driver.findElement(By.id("myInput")); // input field
        input.sendKeys(input1);                       //typing 'In' in the input field
        List<WebElement> countries = driver.findElements(By.xpath("//div[@id='myInputautocomplete-list']/div"));//gives list of elements starting with the letters 'In'
        for (WebElement country : countries){ //traversing through the loop
            System.out.println(country.getText()); //printing the elements from the loop in console
            if (country.getText().equalsIgnoreCase(countryName)){
                country.click();
                break;
            }
        }
    }

    private static void Widget() {
        WebElement widget = driver.findElement(By.xpath("//button[contains(text(),'Widget')]"));
        Actions actions = new Actions(driver);
        actions.moveToElement(widget).build().perform();
    }


    public static void loginToApplication(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://selenium-prd.firebaseapp.com");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //adding implicit wait for element to be found

        WebElement userName = driver.findElement(By.id("email_field"));
        userName.sendKeys("admin123@gmail.com");

        WebElement password = driver.findElement(By.id("password_field"));
        password.sendKeys("admin123");

        WebElement loginBtn = driver.findElement(By.xpath("//button[text()='Login to Account']"));
        loginBtn.click();
    }

    public static void homeTab(){
        WebElement home = driver.findElement(By.xpath("//a[text()='Home']"));
        home.click();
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

        String parentWindow = driver.getWindowHandle();

        //System.out.println(parentWindow);

/*         //HashSet<String> windows = (HashSet<String>) driver.getWindowHandles();
       for (String window : windows){
            System.out.println(window);
        }*/
        //instead of the above we are directly getting the window handles in the loop itself and
        // switching focus to the child window and sending keys to it.

        for (String window : driver.getWindowHandles()){
            System.out.println(window);
            driver.switchTo().window(window);
        }

        System.out.println(driver.getTitle());
        driver.findElement(By.name("q")).sendKeys("selenium");

        driver.switchTo().window(parentWindow);

        System.out.println(driver.getTitle());
    }
}
