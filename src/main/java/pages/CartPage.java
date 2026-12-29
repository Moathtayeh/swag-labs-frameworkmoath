package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import io.qameta.allure.Step;
import pages.ProductsPage;

public class CartPage extends BasePage {
    private final By cartItems = By.className("cart_item");
    private final By itemName = By.className("inventory_item_name");
    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        super(driver);
    }
    @Step("Get all item names in cart")
    public List<String> getItemNames() {

        List<WebElement> items = driver.findElements(cartItems);
        List<String> names = new ArrayList<>();

        for (WebElement item : items) {

            String name = item.findElement(itemName).getText();
            names.add(name);
        }

        return names;
    }
    @Step("Remove product from cart: {name}")
    public CartPage remove(String name) {

        List<WebElement> items = driver.findElements(cartItems);

        for (WebElement item : items) {

            String currentName = item.findElement(itemName).getText();

            if (currentName.equals(name)) {

                item.findElement(
                        By.cssSelector("button.cart_button")
                ).click();

                return this;
            }
        }

        throw new IllegalArgumentException(
                "Product not found in cart: " + name
        );
    }
    @Step("Proceed to checkout")
    public CheckoutInfoPage checkout() {

        click(checkoutButton);

        return new CheckoutInfoPage(driver);
    }
    @Step("Continue shopping")
    public ProductsPage continueShopping() {
        click(continueShoppingButton);
        return new ProductsPage(driver);
    }
}


