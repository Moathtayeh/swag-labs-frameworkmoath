package pages;
import model.Product;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;
import io.qameta.allure.Step;

public class ProductsPage extends BasePage {
    private final By productCards = By.className("inventory_item");
    private final By productName = By.className("inventory_item_name");
    private final By productPrice = By.className("inventory_item_price");
    private final By sortDropdown = By.className("product_sort_container");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartButton = By.className("shopping_cart_link");
    private final By productImages = By.cssSelector(".inventory_item_img img");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }
    @Step("Get all products from catalog")
    public List<Product> getProducts() {

        wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions
                        .visibilityOfAllElementsLocatedBy(productCards)
        );

        List<WebElement> cards = driver.findElements(productCards);
        List<Product> products = new ArrayList<>();

        for (WebElement card : cards) {

            String name = card.findElement(productName).getText();
            String priceText = card.findElement(productPrice).getText();

            double price = Double.parseDouble(
                    priceText.replace("$", "").trim()
            );

            products.add(new Product(name, price));
        }

        return products;
    }
    @Step("Sort products by {visibleText}")
    public ProductsPage sortBy(String visibleText) {

        WebElement dropdown = wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions
                        .elementToBeClickable(sortDropdown)
        );

        Select select = new Select(dropdown);
        select.selectByVisibleText(visibleText);

        return this;
    }
    @Step("Add product to cart: {name}")
    public ProductsPage addToCart(String name) {

        List<WebElement> cards = driver.findElements(productCards);

        for (WebElement card : cards) {

            String currentName = card.findElement(productName).getText();

            if (currentName.equals(name)) {

                card.findElement(
                        By.cssSelector("button.btn_inventory")
                ).click();

                return this;
            }
        }

        throw new IllegalArgumentException(
                "Product not found: " + name
        );
    }
    @Step("Get cart badge count")
    public int getCartBadgeCount() {

        List<WebElement> badges = driver.findElements(cartBadge);

        if (badges.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(badges.get(0).getText());
    }
    @Step("Get all product image sources")
    public List<String> getImageSources() {

        List<WebElement> images = driver.findElements(productImages);
        List<String> sources = new ArrayList<>();

        for (WebElement image : images) {
            sources.add(image.getAttribute("src"));
        }

        return sources;
    }
    @Step("Open shopping cart")
    public CartPage openCart() {

        click(cartButton);

        return new CartPage(driver);
    }
}


