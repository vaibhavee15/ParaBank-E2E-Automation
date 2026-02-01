package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class RequestLoanPage {
    WebDriver driver;
    By loanAmountField = By.id("amount");
    By downPaymentField = By.id("downPayment");
    By fromAccountDropdown = By.id("fromAccountId");
    By applyButton = By.xpath("//input[@value='Apply Now']");

    public RequestLoanPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterLoanDetails(String amount, String downPayment, String accountId) {
        driver.findElement(loanAmountField).sendKeys(amount);
        driver.findElement(downPaymentField).sendKeys(downPayment);
        new Select(driver.findElement(fromAccountDropdown)).selectByValue(accountId);
    }

    public void clickApply() {
        driver.findElement(applyButton).click();
    }

    public boolean isLoanApproved() {
        return driver.getPageSource().contains("Approved");
    }
}
