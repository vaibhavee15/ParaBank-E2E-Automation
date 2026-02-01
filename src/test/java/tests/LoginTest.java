package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import utils.BaseTest;

public class LoginTest extends BaseTest {
    @Test
    public void testLogin() {
        HomePage homePage = new HomePage(driver);
        homePage.enterUsername("john");
        homePage.enterPassword("demo");
        homePage.clickLogin();
        Assert.assertTrue(homePage.isLoginSuccessful(), "Login failed");
    }
}
