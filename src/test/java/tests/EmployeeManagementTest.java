package tests;
import org.testng.annotations.*;
public class EmployeeManagementTest {
    @Test(priority = 1,groups={"Regression"})
    public void loginTest(){
        System.out.println("Login successful");
    }
    @Test(dependsOnMethods = "loginTest",groups={"Regression"})
    public void createEmployeeTest(){
        System.out.println("Create Employee successful");
    }
    @Test(dependsOnMethods = "createEmployeeTest",groups={"Regression"})
    public void updateEmployeeTest(){
        System.out.println("Update Employee successful");
    }
    @Test(dependsOnMethods = "updateEmployeeTest",groups={"Regression"})
    public void deleteEmployeeTest(){
        System.out.println("Delete Employee successful");
    }
    @Test(enabled = false,groups={"Regression"})
    public void salaryTest(){
        System.out.println("Salary successful");
    }
    @Test(invocationCount = 3,groups={"Regression"})
    public void profileTest(){
        System.out.println("Profile successful");
    }
    @Test(timeOut = 5000,groups={"Regression"})
    public void reportTest(){
        System.out.println("Report successful");
    }
}
