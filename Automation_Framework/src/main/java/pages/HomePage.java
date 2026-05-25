package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ActionsUtility;
import utils.WaitUtils;
import utils.WebElementUtils;

import java.util.List;

public class HomePage {

    public WebDriver driver;

    @FindBy(id = "onetrust-accept-btn-handler")
    WebElement AllCookies;

    @FindBy(xpath = "//img[@alt='user avatar']")
    WebElement UserLogo;

    @FindBy(xpath = "//div[text()='Subscriptions']")
    WebElement SubscriptionMenu;

    @FindBy(xpath = "//ul[@class='sub-menu]//child::li")
    List<WebElement> allShopOptions;

    @FindBy(xpath = "//div[text()= 'Shop']")
    WebElement shopOptions;


    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void closeAd() throws InterruptedException {
        Thread.sleep(2000);
        WebElement ShadowHost = driver.findElement(By.cssSelector("#mcforms-171596-204896")) ;
        Thread.sleep(2000);
        SearchContext sc = ShadowHost.getShadowRoot();
        WebElement adBButton=sc.findElement(By.cssSelector("#el_10HCLG25lX"));
        WaitUtils.waitUntilElementToBeClick(driver, adBButton);

    }

    public void acceptAllCookies() {

        WaitUtils.waitUntilElementToBeClick(driver, AllCookies);
    }

    public void clickOnUserLogo(){
        // Refind element dynamically to avoid stale element reference
        WaitUtils.waitUntilElementToBeClick(driver, UserLogo);
    }
    public void selectShopOption(String option){
        ActionsUtility.moveToElementAndClick(driver , shopOptions );
        WebElementUtils.selectOptionFromList(driver , allShopOptions , option);
        WaitUtils.waitUntilElementToBeVisible(driver , shopOptions);



    }
}


