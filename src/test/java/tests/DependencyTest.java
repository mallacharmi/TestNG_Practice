package tests;

import org.testng.annotations.Test;

public class DependencyTest {

    @Test
    public void loginTest() {
        System.out.println("Login successful");
    }

    @Test(dependsOnMethods = "loginTest")
    public void addToCartTest() {
        System.out.println("Product added to cart");
    }

    @Test(dependsOnMethods = "addToCartTest")
    public void checkoutTest() {
        System.out.println("Checkout successful");
    }

    @Test(dependsOnMethods = "checkoutTest")
    public void logoutTest() {
        System.out.println("Logout successful");
    }
}