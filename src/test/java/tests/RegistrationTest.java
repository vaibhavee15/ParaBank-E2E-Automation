package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;
import utils.BaseTest;

public class RegistrationTest extends BaseTest {
    @Test
    public void testRegistration() {
        HomePage homePage = new HomePage(driver);
        homePage.clickRegister();
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.fillRegistrationForm("John", "Doe", "123 Main St", "Anytown", "CA", "12345", "555-1234", "123-45-6789", "johndoe", "password");
        registerPage.clickRegister();
        Assert.assertTrue(registerPage.isRegistrationSuccessful(), "Registration failed");
    }
}