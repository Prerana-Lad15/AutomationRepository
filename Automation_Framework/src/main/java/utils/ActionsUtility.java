package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsUtility {

    public static void mouseHover(WebDriver driver , WebElement element){
        Actions actions=new Actions(driver);
        actions.moveToElement(element).perform();
    }
    public static void rightClick(WebDriver driver ,WebElement element){
        Actions actions=new Actions(driver);
        actions.contextClick().perform();
    }
    public static void doubleClick(WebDriver driver , WebElement element){
        Actions actions=new Actions(driver);
        actions.doubleClick().perform();
    }
    public static void moveToElement(WebDriver driver , WebElement element){
        Actions actions=new Actions(driver);
        actions.moveToElement(element).perform();

    }
    public static void moveToElementAndClick(WebDriver driver , WebElement element){
        Actions actions=new Actions(driver);
        actions.moveToElement(element).click().perform();
    }

}
