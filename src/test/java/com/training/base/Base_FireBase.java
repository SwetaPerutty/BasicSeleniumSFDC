package com.training.base;
import com.training.utils.SeleniumUtils;
import org.openqa.selenium.*;

public class Base_FireBase extends SeleniumUtils {

    public static void logInToFireBase() {
        WebElement userName = driver.findElement(By.id("email_field"));
        sendText(userName,"admin123@gmail.com","Username field");
        WebElement password = driver.findElement(By.id("password_field"));
        sendText(password,"admin123","Password field");
        WebElement loginBtn = driver.findElement(By.tagName("button"));
        click(loginBtn,"Login Button");
        waitForElement(driver.findElement(By.id("user_div")));
    }
    public static void inValidLogin_Firebase() throws InterruptedException {
        Thread.sleep(4000);
        WebElement userName = driver.findElement(By.id("email_field"));
        sendText(userName, "admin123@gmail.com", "username filed");
        WebElement password = driver.findElement(By.id("password_field"));
        sendText(password, "admin12345", "password filed");
        WebElement loginButton = driver.findElement(By.tagName("button"));
        click(loginButton, "Login Button");
    }
}
