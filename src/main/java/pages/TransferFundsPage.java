package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class TransferFundsPage {
    WebDriver driver;
    By amountField = By.id("amount");
    By fromAccountDropdown = By.id("fromAccountId");
    By toAccountDropdown = By.id("toAccountId");
    By transferButton = By.xpath("//input[@value='Transfer']");

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterAmount(String amount) {
        driver.findElement(amountField).sendKeys(amount);
    }

    public void selectFromAccount(String accountId) {
        new Select(driver.findElement(fromAccountDropdown)).selectByValue(accountId);
    }

    public void selectToAccount(String accountId) {
        new Select(driver.findElement(toAccountDropdown)).selectByValue(accountId);
    }

    public void clickTransfer() {
        driver.findElement(transferButton).click();
    }

    public boolean isTransferSuccessful() {
        return driver.getPageSource().contains("Transfer Complete");
    }
}