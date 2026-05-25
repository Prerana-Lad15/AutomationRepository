package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class ForgotPasswordPage {

    public WebDriver driver;

    public ForgotPasswordPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver , this);



    }
}
