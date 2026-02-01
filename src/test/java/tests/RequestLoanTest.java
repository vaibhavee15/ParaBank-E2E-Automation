package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.AccountsOverviewPage;
import pages.RequestLoanPage;
import utils.BaseTest;

public class RequestLoanTest extends BaseTest {
    @Test
    public void testRequestLoan() {
        // Login
        HomePage homePage = new HomePage(driver);
        homePage.enterUsername("john");
        homePage.enterPassword("demo");
        homePage.clickLogin();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        // Navigate to Request Loan
        driver.findElement(By.linkText("Request Loan")).click();
        RequestLoanPage loanPage = new RequestLoanPage(driver);
        loanPage.enterLoanDetails("1000", "100", "12345");
        loanPage.clickApply();
        Assert.assertTrue(loanPage.isLoanApproved(), "Loan request failed");
    }
}
