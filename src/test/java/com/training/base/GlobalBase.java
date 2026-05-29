package com.training.base;

import com.training.utils.ConfigReader;
import com.training.utils.Constants;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.*;

import java.io.IOException;

public class GlobalBase {

    public static WebDriver driver;

    /// open browser method
    public static void openBrowser() {
        if (driver == null) {
            try {
                String browser = ConfigReader.read(Constants.CONFIG_FILE_PATH, "browser");
                openBrowser(browser);
            } catch (IOException e) {
                throw new RuntimeException("Could not read browser type from config file.", e);
            }
        }
    }
    /// open browser method (overloaded to allow direct browser name input)
    public static void openBrowser(String browserName) {
        if (driver == null) {
            switch (browserName.toLowerCase()) {
                case "chrome":
                    driver = new org.openqa.selenium.chrome.ChromeDriver();
                    break;
                case "firefox":
                    driver = new org.openqa.selenium.firefox.FirefoxDriver();
                    break;
                case "edge":
                    driver = new org.openqa.selenium.edge.EdgeDriver();
                    break;
                case "safari":
                    driver = new org.openqa.selenium.safari.SafariDriver();
                    break;
                default:
                    throw new RuntimeException("Invalid Browser Name: " + browserName);
            }
            driver.manage().window().maximize();
        }
    }

    public static void goToUrl(String url) {
        driver.get(url);
    }

    /// close browser methods
    public static void closeBrowser() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully.");
            driver = null;
        }
    }
}
