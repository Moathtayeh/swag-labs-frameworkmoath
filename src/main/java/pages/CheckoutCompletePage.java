package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;


public class CheckoutCompletePage  extends BasePage{
    private final By completeHeader = By.className("complete-header");
    private final By backHomeButton = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }
    @Step("Get order completion header")
    public String getHeader() {
        return text(completeHeader);
    }
    @Step("Return to products page")
    public ProductsPage backHome() {

        click(backHomeButton);

        return new ProductsPage(driver);
    }
}

