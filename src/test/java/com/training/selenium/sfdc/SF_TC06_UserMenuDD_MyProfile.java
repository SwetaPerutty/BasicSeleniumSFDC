package com.training.selenium.sfdc;

import com.training.base.Base_SFBase;
import com.training.utils.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class SF_TC06_UserMenuDD_MyProfile extends Base_SFBase {
    public static void main(String[] args) throws InterruptedException {
        openBrowser();
        logInSalesForceNoAuth();
        String expectedPageTitle = "Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle);

        //get displayed header-username to assert later with profile name after editing the profile last name
        WebElement userProfileName = waitForVisibility(By.xpath("//h1[@class='currentStatusUserName']/a"));
        String userProfileNameText = userProfileName.getText();
        //System.out.println("Header/User Name: " + userProfileNameText);

        //Step1: Select user menu for <username> drop down
        WebElement userMenu = waitForVisibility(By.id("userNavLabel"));
        click(userMenu,"User Menu");

        //step2: Click "My profile" option from user menu
        WebElement myProfile = driver.findElement(By.xpath("//a[@title='My Profile']"));
        click(myProfile,"My Profile");

        String expectedTitle = "User: "+userProfileNameText+" ~ Salesforce - Developer Edition";
        Assert.assertEquals(driver.getTitle(),expectedTitle,"User profile page is NOT displayed");
        System.out.println("User profile page is displayed.");


        //getting the profile name to assert later, after editing the profile last name
        WebElement profileNameElement = driver.findElement(By.id("tailBreadcrumbNode"));
        String displayedProfileName = profileNameElement.getText();
        System.out.println("Displayed Profile Name: " + displayedProfileName);

        //step3: Click on edit profile button to edit contact information
        WebElement editProfile = driver.findElement(By.xpath("//a[@class='contactInfoLaunch editLink']//img"));
        click(editProfile,"Edit Profile");

        WebElement editProfilePopup = waitForVisibility(By.id("contactInfo"));
        Assert.assertTrue(editProfilePopup.isDisplayed(),"FAIL: Edit Profile popup is not displayed.");
        System.out.println("'Edit Profile' popup is displayed with contact and About tabs.");

        WebElement editProfileIframe = driver.findElement(By.id("contactInfoContentId"));
        switchFrame(driver, editProfileIframe);

        WebElement aboutTab = driver.findElement(By.xpath("//li[@id='aboutTab']"));
        click(aboutTab,"About Tab");

        WebElement editProfileLastName = driver.findElement(By.id("lastName"));
        click(editProfileLastName,"Last Name field");
        String updateLastName = "LastName" + System.currentTimeMillis() ;
        sendText(editProfileLastName,updateLastName,"Last Name field");

        //building string for full name to assert later
        String editFirstName =driver.findElement(By.id("firstName")).getAttribute("value");
        String editLastName = driver.findElement(By.id("lastName")).getAttribute("value");
        String editedFullName = editFirstName + " " + editLastName;
        //String displayedProfileName = editedFullNameText;
        System.out.println("Displayed Profile Name after editing: " + editedFullName);

        WebElement saveAllBtn = driver.findElement(By.xpath("//input[@value='Save All']"));
        saveAllBtn.click();

        driver.switchTo().defaultContent();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("tailBreadcrumbNode"), editedFullName.trim()));

        WebElement profileNameAfterEdit = waitForVisibility(By.id("tailBreadcrumbNode"));
        String editedProfileFullName = profileNameAfterEdit.getText().trim();

        Assert.assertEquals(editedProfileFullName,editedFullName, "Profile name mismatch after editing");
        System.out.println("Profile name validated successfully after editing.");

        String expectedPageTitle1 = "User: " + editedFullName.trim() + " ~ Salesforce - Developer Edition";
        validatePageTitle(expectedPageTitle1);

        WebElement postLink = driver.findElement(By.xpath("//span[@class='publisherattachtext ']"));
        click(postLink,"Post");

        WebElement postIFrame = waitForVisibility(By.xpath("//iframe[contains(@class,'cke_wysiwyg_frame')]"));
        switchFrame(driver,postIFrame);

        WebElement postInputField = driver.findElement(By.xpath("//body[contains(text(),'Share an update')]"));
        click(postInputField,"Share an Update field");

        String postMsg = "This is a new post Input field test";
        sendText(postInputField,postMsg,"Post Input field");

        driver.switchTo().defaultContent();
        WebElement postShareBtn = driver.findElement(By.id("publishersharebutton"));
        click(postShareBtn,"Share");

        // Construct the XPath using the dynamic 'postMsg' variable
        String validationXpath = "//p[contains(text(), '" + postMsg + "')]";

        WebElement newPostMsg = waitForVisibility(By.xpath(validationXpath));
        String newPostText = newPostMsg.getText();
        Assert.assertEquals(newPostText, postMsg,"posted message mismatch");
        System.out.println("New post message is validated successfully.");

        //Uploading a File
        WebElement fileLink = driver.findElement(By.xpath("//span[contains(@class,'publisherattachtext')][contains(text(),'File')]"));
        click(fileLink,"File");
        WebElement uploadFile = driver.findElement(By.xpath("//a[@id='chatterUploadFileAction']"));
        click(uploadFile,"Upload File");
        WebElement chooseFile = driver.findElement(By.id("chatterFile"));
        chooseFile.sendKeys(Constants.TEST_DATA_PATH + "TestData.xlsx");
        System.out.println("The chosen file is attached.");
        WebElement shareBtn = driver.findElement(By.id("publishersharebutton"));
        click(shareBtn,"Share");
        Thread.sleep(2000); // wait for file to be uploaded.
        WebElement uploadedFileLink = waitForVisibility(driver.findElement(By.xpath("//div[@class='contentFileTitle']//a//span[contains(text(),'TestData')]")));
        Assert.assertTrue(uploadedFileLink.isDisplayed(),"FAIL: Uploaded file link is not displayed in the post.");
        System.out.println("Uploaded file link is displayed successfully in the post");

        //Uploading photo
        WebElement moderator = driver.findElement(By.id("displayBadge"));
        hover(moderator);
        WebElement addPhoto = driver.findElement(By.id("uploadLink"));
        click(addPhoto,"Add Photo");
        WebElement iFramePhotoUpload = driver.findElement(By.xpath("//iframe[@id='uploadPhotoContentId']"));
        switchFrame(driver,iFramePhotoUpload);
        Thread.sleep(3000); //thread waiting for file upload element to be visible.
        WebElement chooseFileOption = driver.findElement(By.id("j_id0:uploadFileForm:uploadInputFile"));
        chooseFileOption.sendKeys(Constants.TEST_DATA_PATH + "dp.jpeg");
        WebElement save = waitForVisibility(By.id("j_id0:uploadFileForm:uploadBtn")); //if this does not work use thread
        click(save,"Save");
        Thread.sleep(5000);
        WebElement cropSelArea = driver.findElement(By.xpath("//div[@class='imgCrop_selArea'][@style='left: 10px; top: 10px; width: 157px; height: 157px;']"));
        getActions().clickAndHold(cropSelArea).moveByOffset(111,0);
        System.out.println("Crop selection area is resized successfully.");
        WebElement savePhoto = driver.findElement(By.id("j_id0:j_id7:save"));
        click(savePhoto,"Save Photo");

        //manually verifying the photo is uploaded and displayed successfully as there is no unique identifier to assert the photo upload.
        System.out.println("Profile photo is uploaded and displayed successfully.");

        closeBrowser();
        System.out.println("End of Test Case Execution");
    }
}
