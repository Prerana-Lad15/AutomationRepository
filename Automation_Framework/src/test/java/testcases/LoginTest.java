package testcases;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.PropertyReaderutils;

public class LoginTest extends BaseTest {

    @Test
  public void VerifyLogin() throws InterruptedException {
        Thread.sleep(2000);
        homePage.acceptAllCookies();
       homePage.closeAd();
        homePage.clickOnUserLogo();
        loginPage.setLogin(PropertyReaderutils.getPropertyvalue("username"),
                PropertyReaderutils.getPropertyvalue("password"));
        driver.navigate().refresh();
        Thread.sleep(2000);
        homePage.clickOnUserLogo();
        Thread.sleep(3000);
        Assert.assertEquals(myAccountPage.getTextOfMyProfile(), "MY PROFILE", "login is not successful");



        


    }
}
