package tests;
import org.testng.annotations.*;
public class EcommerceTest {
    @Test(priority = 1,groups="Smoke")
    public void LoginTest()
    {
       System.out.println("Login Successfull");
    }
    @Test(dependsOnMethods = "LoginTest")
    public void addToCartTest(){
        System.out.println("Add To Cart Successfull");
    }
    @Test(dependsOnMethods = "addToCartTest",
    groups="Smoke")
    public void checkOutTest(){
        System.out.println("Check Out Successfull");
    }
    @Test(enabled = false)
    public void PaymentTest(){
        System.out.println("Payment Successfull");
    }
}
