package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class LoginPage {

    public WebDriver driver;

    @FindBy(xpath = "//input[@data-id='inputUsername']")
    WebElement userNameTextBox;

    @FindBy(xpath = "//input[@data-id='inputPassword']")
    WebElement PasswordTextBox;

    @FindBy(xpath = "//Button[@class='login-button slds-button']")
    WebElement LoginButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void setLogin(String userName, String password) {
        WaitUtils.waitUntilElementToBeClick(driver, userNameTextBox);
        userNameTextBox.sendKeys(userName);
        WaitUtils.waitUntilElementToBeClick(driver, PasswordTextBox);
        PasswordTextBox.sendKeys(password);
        WaitUtils.waitUntilElementToBeClick(driver, LoginButton);
        LoginButton.click();
    }
}