package pages;
import utils.PriceReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import io.qameta.allure.Step;

public class CheckoutOverviewPage  extends BasePage{
    private final By itemTotal = By.className("summary_subtotal_label");
    private final By tax = By.className("summary_tax_label");
    private final By total = By.className("summary_total_label");
    private final By itemPrices = By.className("inventory_item_price");
    private final By finishButton = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }
    @Step("Get item total")
    public double getItemTotal() {
        return PriceReader.read(text(itemTotal));
    }
    @Step("Get tax amount")
    public double getTax() {
        return PriceReader.read(text(tax));
    }
    @Step("Get order total")
    public double getTotal() {
        return PriceReader.read(text(total));
    }
    @Step("Get individual product prices")
    public List<Double> getItemPrices() {

        List<WebElement> elements = driver.findElements(itemPrices);
        List<Double> prices = new ArrayList<>();

        for (WebElement element : elements) {
            prices.add(PriceReader.read(element.getText()));
        }

        return prices;
    }
    @Step("Finish the order")
    public CheckoutCompletePage finish() {

        click(finishButton);

        return new CheckoutCompletePage(driver);
    }
}


