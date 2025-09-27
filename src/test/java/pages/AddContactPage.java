package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddContactPage {
    WebDriver driver;

    public AddContactPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators for contact form
    By firstNameInput = By.id("firstName");
    By lastNameInput = By.id("lastName");
    By emailInput = By.id("email");
    By phoneInput = By.id("phone");
    By addressInput = By.id("address1");
    By submitButton = By.id("submit");

    // Action: fill and submit the contact form
    public void addContact(String firstName, String lastName, String email, String phone, String address) {
        driver.findElement(firstNameInput).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(phoneInput).sendKeys(phone);
        driver.findElement(addressInput).sendKeys(address);
        driver.findElement(submitButton).click();
    }
}



