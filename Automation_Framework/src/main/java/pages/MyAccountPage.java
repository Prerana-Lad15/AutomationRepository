package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

import static utils.WaitUtils.wait;

public class MyAccountPage {

    public WebDriver driver;

    @FindBy(xpath="//h2[contains(text(),'My Profile')]")
    WebElement myProfileElement;

    public MyAccountPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver , this);
    }
    public String getTextOfMyProfile(){
        WebElement myProfileElement = driver.findElement(By.xpath("//h2[contains(text(),'My Profile')]"));
        WaitUtils.waitUntilElementToBeVisible(driver, myProfileElement);
        return myProfileElement.getText();
    }
}
