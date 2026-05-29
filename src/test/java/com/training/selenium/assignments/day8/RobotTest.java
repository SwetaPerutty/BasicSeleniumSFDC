package com.training.selenium.assignments.day8;
/*
 * Robot class is a part of java.awt package and it is used to generate native system input events for controlling the mouse and keyboard.
 * It is used to automate the tasks which are not possible with Selenium WebDriver, such as handling pop-ups, file upload/download dialogs, and other system-level interactions.
 * The Robot class provides methods to simulate keyboard and mouse events, such as key presses, mouse clicks, and mouse movements.
 * We need to create an object of the Robot class to sue its methods
 */

import com.training.base.GlobalBase;

import java.awt.*;
import java.awt.event.KeyEvent;

public class RobotTest extends GlobalBase {
    public static void main(String[] args) throws AWTException, InterruptedException {
        openBrowser("chrome");
        goToUrl("https://www.google.com/");

        //Task: Typing selenium and hitting enter in Google search
        Robot robot = new Robot(); // creating object of the Robot class
        robot.keyPress(KeyEvent.VK_S); // pressing S key on keyboard
        robot.keyRelease(KeyEvent.VK_S); // releasing S key on keyboard
        robot.keyPress(KeyEvent.VK_E);
        robot.keyRelease(KeyEvent.VK_E);
        robot.keyPress(KeyEvent.VK_L);
        robot.keyRelease(KeyEvent.VK_L);
        robot.keyPress(KeyEvent.VK_E);
        robot.keyRelease(KeyEvent.VK_E);
        robot.keyPress(KeyEvent.VK_N);
        robot.keyRelease(KeyEvent.VK_N);
        robot.keyPress(KeyEvent.VK_I);
        robot.keyRelease(KeyEvent.VK_I);
        robot.keyPress(KeyEvent.VK_U);
        robot.keyRelease(KeyEvent.VK_U);
        robot.keyPress(KeyEvent.VK_M);
        robot.keyRelease(KeyEvent.VK_M);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER); // pressing Enter key on keyboard
        robot.setAutoDelay(100); // setting a delay of millisecond between each key press
        Thread.sleep(2000); // adding a sleep of 2 seconds to see the result before closing the browser
        robot.mouseWheel(5); // scrolling down the page by 5 units
        Thread.sleep(2000); // adding a sleep of 2 seconds to see the result before closing the browser
        closeBrowser();

    }
}
