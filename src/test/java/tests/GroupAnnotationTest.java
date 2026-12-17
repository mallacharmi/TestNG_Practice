package tests;
import org.testng.annotations.*;
public class GroupAnnotationTest {
    @BeforeGroups("Login")
    public void beforeLogin() {
        System.out.println("Before Login Group");
    }
    @Test(groups = "Login")
    public void validLoginTest() {
        System.out.println("Valid Login Test");
    }
    @Test(groups = "Login")
    public void invalidLoginTest() {
        System.out.println("Invalid Login Test");
    }
    @AfterGroups("Login")
    public void afterLogin() {
        System.out.println("After Login Group");
    }
    @Test(groups = "User")
    public void createUserTest() {
        System.out.println("Create User Test");
    }
}