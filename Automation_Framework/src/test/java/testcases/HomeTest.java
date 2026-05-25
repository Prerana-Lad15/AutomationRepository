package testcases;

import base.BaseTest;
import org.testng.annotations.Test;
import utils.PropertyReaderutils;

public class HomeTest extends BaseTest {

    @Test
            public void verifyShopOption() throws InterruptedException {
        homePage.acceptAllCookies();
        homePage.closeAd();
        Thread.sleep(3000);
        homePage.selectShopOption(PropertyReaderutils.getPropertyvalue(("shopOption")));



    }
}
