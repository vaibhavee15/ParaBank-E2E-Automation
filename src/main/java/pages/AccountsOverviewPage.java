package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountsOverviewPage {
    WebDriver driver;
    By accountsTable = By.id("accountTable");
    By transferFundsLink = By.linkText("Transfer Funds");

    public AccountsOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isAccountsVisible() {
        return driver.findElement(accountsTable).isDisplayed();
    }

    public void clickTransferFunds() {
        driver.findElement(transferFundsLink).click();
    }
}