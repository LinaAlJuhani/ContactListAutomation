package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class ContactListPage {
    WebDriver driver;

    public ContactListPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By addContactButton = By.id("add-contact");
    By contactRows = By.cssSelector(".contact-item");

    // Action: click "Add Contact" button
    public void clickAddContact() {
        driver.findElement(addContactButton).click();
    }

    // Action: get the total number of contacts
    public int getContactsCount() {
        List<WebElement> contacts = driver.findElements(contactRows);
        return contacts.size();
    }

    // Action: verify if a specific contact name is displayed
    public boolean isContactDisplayed(String name) {
        List<WebElement> contacts = driver.findElements(contactRows);
        return contacts.stream().anyMatch(c -> c.getText().contains(name));
    }
}

