package com.training.selenium.practice;

//launch chrome without using WebDriverManager dependency


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelPractice1 {
    public static void main(String[] args) {

        //WebDriverManager.chromedriver().setup();

        System.setProperty("webdriver.chrome.driver", "/Users/sperutty/drivers/chromedriver");

        WebDriver driver = new ChromeDriver();

        driver.get("https://login.salesforce.com");

    }
}
