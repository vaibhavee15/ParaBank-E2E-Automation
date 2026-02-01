package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UpdateContactInfoPage {
    WebDriver driver;
    By firstNameField = By.id("customer.firstName");
    By updateButton = By.xpath("//input[@value='Update Profile']");

    public UpdateContactInfoPage(WebDriver driver) {
        this.driver = driver;
    }

    public void updateFirstName(String newName) {
        driver.findElement(firstNameField).clear();
        driver.findElement(firstNameField).sendKeys(newName);
    }

    public void clickUpdate() {
        driver.findElement(updateButton).click();
    }

    public boolean isUpdateSuccessful() {
        return driver.getPageSource().contains("Profile Updated");
    }
}
