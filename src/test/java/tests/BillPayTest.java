package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import utils.BaseTest;
import pages.AccountsOverviewPage;
import pages.BillPayPage;

public class BillPayTest extends BaseTest {
    @Test
    public void testBillPay() {
        // Login
        HomePage homePage = new HomePage(driver);
        homePage.enterUsername("john");
        homePage.enterPassword("demo");
        homePage.clickLogin();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        // Navigate to Bill Pay (assume link exists)
        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);
        billPayPage.fillBillPayForm("Payee", "123 Payee St", "PayeeCity", "PA", "67890", "555-5678", "123456789", "50");
        billPayPage.clickSendPayment();
        Assert.assertTrue(billPayPage.isPaymentSuccessful(), "Bill pay failed");
    }
}
