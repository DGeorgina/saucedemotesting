package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import static org.testng.Assert.assertTrue;

import pages.Login;
import pages.Products;
import pages.Cart;
import pages.Checkout;
import pages.Logout;
import utils.WebDriverFactory;

public class SauceDemoTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.getDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void testFullSauceDemoFlow() {

        Login loginPage = new Login(driver);
        Products productsPage = new Products(driver);
        Cart cartPage = new Cart(driver);
        Checkout checkoutPage = new Checkout(driver);
        Logout logoutPage = new Logout(driver);

        loginPage.login("standard_user", "secret_sauce");

        productsPage.addProductToCart();
        productsPage.goToCart();

        assertTrue(cartPage.isProductInCart(), "Product should be present in the cart.");

        cartPage.proceedToCheckout();
        checkoutPage.fillInformation("Jordan", "Chase", "10000");
        checkoutPage.finishCheckout();
        assertTrue(checkoutPage.isOrderComplete(), "Order should be completed.");

        logoutPage.logout();

        assertTrue(driver.getCurrentUrl().contains("saucedemo.com"), "Logout failed.");
    }

    @AfterMethod
    public void tearDown() {
        WebDriverFactory.quitDriver();
    }
}
