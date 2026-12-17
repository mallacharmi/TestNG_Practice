package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SauceDemoSoftAssertTest {

    @Test
    public void verifyLoginPage() {

        WebDriver driver = new ChromeDriver();
        SoftAssert softAssert = new SoftAssert();

        try {
            driver.get("https://www.saucedemo.com/");

            softAssert.assertEquals(
                    driver.getTitle(),
                    "Swag Labs"
            );

            softAssert.assertTrue(
                    driver.getCurrentUrl().contains("saucedemo.com")
            );

            softAssert.assertTrue(
                    driver.getPageSource().contains("Login")
            );

            System.out.println("All page validations executed");

            softAssert.assertAll();

        } finally {
            driver.quit();
        }
    }
}