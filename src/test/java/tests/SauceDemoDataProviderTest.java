package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SauceDemoDataProviderTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        return new Object[][] {

                {"standard_user", "secret_sauce", true},

                {"locked_out_user", "secret_sauce", false},

                {"invalid_user", "wrong123", false},

                {"problem_user", "secret_sauce", true}

        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username,
                          String password,
                          boolean expectedResult) {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();

            driver.get("https://www.saucedemo.com/");

            driver.findElement(By.id("user-name"))
                    .sendKeys(username);

            driver.findElement(By.id("password"))
                    .sendKeys(password);

            driver.findElement(By.id("login-button"))
                    .click();

            boolean actualResult =
                    driver.getCurrentUrl().contains("inventory.html");

            Assert.assertEquals(
                    actualResult,
                    expectedResult,
                    "Login result mismatch for: " + username
            );

            System.out.println(
                    "Test passed for username: " + username
            );

        } finally {

            driver.quit();

        }
    }
}