package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SauceDemoHardAssertTest {

    @Test
    public void verifyPageTitle() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.saucedemo.com/");

            String actualTitle = driver.getTitle();
            String expectedTitle = "Swag Labs";

            Assert.assertEquals(actualTitle, expectedTitle);

            System.out.println("Page title is correct");

        } finally {
            driver.quit();
        }
    }
}