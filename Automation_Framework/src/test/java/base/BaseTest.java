package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.ForgotPasswordPage;
import pages.HomePage;
import pages.LoginPage;
import pages.MyAccountPage;
import testbase.WebTestBase;

public class BaseTest extends WebTestBase {

    public HomePage homePage;
    public MyAccountPage myAccountPage;
    public LoginPage  loginPage;
    public ForgotPasswordPage forgotPasswordPage;

    @BeforeMethod
    public void setUp(){
        Initialization();
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        myAccountPage = new MyAccountPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
    }
    @AfterMethod
    public void tearDown(){
        driver.close();
    }


}
