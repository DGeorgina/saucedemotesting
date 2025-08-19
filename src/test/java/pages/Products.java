package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Products {
    private WebDriver driver;

    private By addToCartBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private By cartIcon = By.className("shopping_cart_link");

    public Products(WebDriver driver) {
        this.driver = driver;
    }

    public void addProductToCart() {
        driver.findElement(addToCartBackpackButton).click();
    }

    public void goToCart() {
        driver.findElement(cartIcon).click();
    }

}
