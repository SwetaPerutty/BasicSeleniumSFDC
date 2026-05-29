package com.training.selenium.assignments.day5;

import com.training.base.Base_SFBase;
import com.training.base.GlobalBase;
import com.training.utils.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class TC02 extends SeleniumUtils {
    public static void main(String[] args) {
        openBrowser("chrome");
        goToUrl("https://www.guru99.com/");
        //WebElement testingMenu = driver.findElement(By.xpath(("//nav[@id='site-navigation']//span[contains(text(),'Testing')]")));
        List<WebElement> primaryMenu = driver.findElements(By.xpath("//ul[@id='primary-menu']/*/a"));
        for (WebElement menu : primaryMenu) {
            String item =  menu.getText();
            if (item.equals("Testing")) {
                click(menu,"Testing Menu");
                break;
            }
        }
        By subMenuLocator = By.xpath("//ul[contains(@class, 'clicked')]");
        getWait().until(ExpectedConditions.visibilityOfElementLocated(subMenuLocator));
        List<WebElement> testingSubMenu = driver.findElements(By.xpath("//ul[@class='sub-menu clicked']//a"));
        System.out.println("Items found: " + testingSubMenu.size());
        for (WebElement subMenu : testingSubMenu) {
            String item =  subMenu.getText();
            System.out.println("Item: " + item);
        }
        closeBrowser();
    }
}
