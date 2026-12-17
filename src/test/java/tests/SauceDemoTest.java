package tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
public class SauceDemoTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();

        System.out.println("Browser opened");
    }

    @Test(priority = 1)
    public void loginTest() {

        System.out.println("Executing login test");

    }

    @Test(priority = 0)
    public void searchTest() {

        System.out.println("Executing search test");

    }

    @Test(priority = 2)
    public void logoutTest() {

        System.out.println("Executing logout test");

    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }

        System.out.println("Browser closed");
    }
}