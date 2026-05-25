package basics;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SeleniumDemo {
    public static void main(String[] args){
        ChromeOptions cp=new ChromeOptions();
        cp.addArguments("C:\\Users\\HP\\Desktop\\Edso Services\\chrome-win32\\chrome.exe");

        WebDriver driver = new ChromeDriver(cp);
driver.get("https://www.flipkart.com/");
driver.manage().window().maximize();
driver.getCurrentUrl();
driver.getTitle();

    }
}
