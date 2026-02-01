package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class FindTransactionsPage {
    WebDriver driver;
    By accountDropdown = By.id("accountId");
    By findByAmountButton = By.xpath("//input[@value='Find Transactions']");

    public FindTransactionsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectAccount(String accountId) {
        new Select(driver.findElement(accountDropdown)).selectByValue(accountId);
    }

    public void clickFindTransactions() {
        driver.findElement(findByAmountButton).click();
    }

    public boolean areTransactionsDisplayed() {
        return driver.getPageSource().contains("Transaction Results");
    }
}
