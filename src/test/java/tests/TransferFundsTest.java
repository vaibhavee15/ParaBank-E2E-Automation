package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.AccountsOverviewPage;
import pages.TransferFundsPage;
import utils.BaseTest;

public class TransferFundsTest extends BaseTest {
    @Test
    public void testTransferFunds() {
        // Login first
        HomePage homePage = new HomePage(driver);
        homePage.enterUsername("john");
        homePage.enterPassword("demo");
        homePage.clickLogin();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        accountsPage.clickTransferFunds();
        TransferFundsPage transferPage = new TransferFundsPage(driver);
        transferPage.enterAmount("100");
        transferPage.selectFromAccount("12345"); // Assume account IDs
        transferPage.selectToAccount("54321");
        transferPage.clickTransfer();
        Assert.assertTrue(transferPage.isTransferSuccessful(), "Transfer failed");
    }
}
