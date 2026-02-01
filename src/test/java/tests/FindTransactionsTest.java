package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import utils.BaseTest;
import pages.AccountsOverviewPage;
import pages.FindTransactionsPage;

public class FindTransactionsTest extends BaseTest {
    @Test
    public void testFindTransactions() {
        // Login
        HomePage homePage = new HomePage(driver);
        homePage.enterUsername("john");
        homePage.enterPassword("demo");
        homePage.clickLogin();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        // Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectAccount("12345");
        findPage.clickFindTransactions();
        Assert.assertTrue(findPage.areTransactionsDisplayed(), "Transaction search failed");
    }
}
