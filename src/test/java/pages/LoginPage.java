package pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators for registration and login
    By signupButton = By.id("signup");
    By nameInput = By.id("firstName");
    By emailInput = By.id("email");
    By passwordInput = By.id("password");
    By submitButton = By.id("submit");

    // Action: register a new user
    public void registerUser(String name, String email, String password) {
        driver.findElement(signupButton).click();
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(submitButton).click();
    }

    // Action: login with existing user
    public void login(String email, String password) {
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(submitButton).click();
    }
}

