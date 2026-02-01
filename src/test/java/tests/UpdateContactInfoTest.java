package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.AccountsOverviewPage;
import pages.UpdateContactInfoPage;
import utils.BaseTest;

public class UpdateContactInfoTest extends BaseTest {
    @Test
    public void testUpdateContactInfo() {
        // Login
        HomePage homePage = new HomePage(driver);
        homePage.enterUsername("john");
        homePage.enterPassword("demo");
        homePage.clickLogin();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();
        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);
        updatePage.updateFirstName("Jane");
        updatePage.clickUpdate();
        Assert.assertTrue(updatePage.isUpdateSuccessful(), "Update failed");
    }
}
