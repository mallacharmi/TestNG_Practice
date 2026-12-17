package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SauceDemoLoginTest {

    @Test
    public void validLoginTest() {

        WebDriver driver = new ChromeDriver();

        try {

            // Open website
            driver.get("https://www.saucedemo.com/");

            // Enter username
            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");

            // Enter password
            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");

            // Click login
            driver.findElement(By.id("login-button"))
                    .click();

            // Get current URL
            String actualUrl = driver.getCurrentUrl();

            // Expected URL
            String expectedUrl =
                    "https://www.saucedemo.com/inventory.html";

            // Verify result
            Assert.assertEquals(actualUrl, expectedUrl);

            System.out.println("Login successful!");

        } finally {

            driver.quit();

        }
    }
}