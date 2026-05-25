package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class WebElementUtils {
    public static void click(WebDriver driver, WebElement element ,String text){
        if (text.equalsIgnoreCase("clickable")){
            WaitUtils.waitUntilElementToBeClick(driver,element);
        }else {
            element.click();
        }

    }
        public static void sendKeys(WebDriver driver, WebElement element ,String text ,String value){
                WaitUtils.waitUntilElementToBeClick(driver,element);
                element.sendKeys(value);
        }
        public static void clear(WebDriver driver, WebElement element){
        WaitUtils.waitUntilElementToBeClick(driver,element);
                element.clear();
    }
    public static void isDisplayed(WebDriver driver, WebElement element){
        WaitUtils.waitUntilElementToBeVisible(driver,element);
        element.isDisplayed();
    }
    public static void isEnabled(WebDriver driver, WebElement element){
        WaitUtils.waitUntilElementToBeVisible(driver,element);
        element.isEnabled();
    }
    public static void isSelected(WebDriver driver , WebElement element , String text){
        WaitUtils.waitUntilElementToBeVisible   (driver , element);
        element.isSelected();
    }
    public static void getText(WebDriver driver ,WebElement element ,String text){
        WaitUtils.waitUntilElementToBeVisible(driver,element);
        element.getText();
    }
    public static void submit(WebDriver driver, WebElement element ,String text){
        WaitUtils.waitUntilElementToBeVisible(driver , element);
        element.submit();
    }
    public static void selectOptionFromList(WebDriver driver , List<WebElement> allOption , String option){
        for (WebElement e : allOption){
            if(e.getText().equalsIgnoreCase("option")){
                WaitUtils.waitUntilElementToBeClick(driver,e);
            }

            }

        }

    }


