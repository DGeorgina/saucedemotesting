package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Cart {
    private WebDriver driver;

    private By cartItem = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");

    public Cart(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isProductInCart() {
        return driver.findElement(cartItem).isDisplayed();
    }

    public void proceedToCheckout() {
        driver.findElement(checkoutButton).click();
    }
}
