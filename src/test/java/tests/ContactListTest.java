package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactListTest {

    @Test
    public void testContactListApp() throws InterruptedException{
        WebDriver driver = new ChromeDriver();

        // Step 1: Open the application
        driver.get("https://thinking-tester-contact-list.herokuapp.com/");

        // Step 2: Click on "Sign Up" button
        driver.findElement(By.id("signup")).click();

        // Step 3: Fill in the registration form
        driver.findElement(By.id("firstName")).sendKeys("Ali");
        driver.findElement(By.id("lastName")).sendKeys("Student");

        // Generate a unique email each run (so it will not fail if repeated)
        String email = "student45@test.com";
        driver.findElement(By.id("email")).sendKeys(email);

        driver.findElement(By.id("password")).sendKeys("Password123");

        // Step 4: Submit the registration form
        driver.findElement(By.id("submit")).click();
        Thread.sleep(2000); // wait 2 seconds so you can see the click

        // Step 5: Wait until URL contains "contactList"
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        boolean redirected = wait.until(ExpectedConditions.urlContains("contactList"));

        // Step 6: Assertion - Verify user is redirected to Contact List page
        Assertions.assertTrue(redirected, "User registration failed!");

        // Step 7: Close the browser
        driver.quit();
    }
}
