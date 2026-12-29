package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;



public class CheckoutInfoPage  extends BasePage{
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutInfoPage(WebDriver driver) {
        super(driver);
    }
    @Step("Fill checkout information: {first} {last}, ZIP: {zip}")
    public CheckoutInfoPage fill(String first, String last, String zip) {

        type(firstNameField, first);
        type(lastNameField, last);
        type(postalCodeField, zip);

        return this;
    }
    @Step("Continue to checkout overview")
    public CheckoutOverviewPage continueToOverview() {

        click(continueButton);

        return new CheckoutOverviewPage(driver);
    }
    @Step("Continue expecting checkout validation error")
    public String continueExpectingError() {

        click(continueButton);

        return text(errorMessage);
    }
}

