package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropDownUtils {

    public static Select select;

    public static void selectDropdown(WebElement element, String text ,String option) {
        if (text.equalsIgnoreCase("value")) {
            select = new Select(element);
            select.selectByValue(option);
        } else {
            select.selectByVisibleText(option);
        }
    }
    public static void selectDropdown(WebElement element,int index){
        select = new Select(element);
        select.selectByIndex(index);
    }

}



