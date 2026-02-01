package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BillPayPage {
    WebDriver driver;
    By payeeNameField = By.name("payee.name");
    By addressField = By.name("payee.address.street");
    By cityField = By.name("payee.address.city");
    By stateField = By.name("payee.address.state");
    By zipCodeField = By.name("payee.address.zipCode");
    By phoneField = By.name("payee.phoneNumber");
    By accountField = By.name("payee.accountNumber");
    By verifyAccountField = By.name("verifyAccount");
    By amountField = By.name("amount");
    By sendPaymentButton = By.xpath("//input[@value='Send Payment']");

    public BillPayPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillBillPayForm(String name, String address, String city, String state, String zip, String phone, String account, String amount) {
        driver.findElement(payeeNameField).sendKeys(name);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(stateField).sendKeys(state);
        driver.findElement(zipCodeField).sendKeys(zip);
        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(accountField).sendKeys(account);
        driver.findElement(verifyAccountField).sendKeys(account);
        driver.findElement(amountField).sendKeys(amount);
    }

    public void clickSendPayment() {
        driver.findElement(sendPaymentButton).click();
    }

    public boolean isPaymentSuccessful() {
        return driver.getPageSource().contains("Bill Payment Complete");
    }
}
