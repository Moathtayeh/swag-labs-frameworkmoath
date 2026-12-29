package pages;
import config.config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;


public class LoginPage extends BasePage {
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }
    @Step("Open Swag Labs login page")
    public LoginPage open() {
        driver.get(config.BASE_URL);
        return this;
    }
    @Step("Log in as {user}")
    public ProductsPage loginAs(String user) {
        type(usernameField, user);
        type(passwordField, config.PASSWORD);
        click(loginButton);

        return new ProductsPage(driver);
    }
    @Step("Log in expecting error for user: {user}")
    public String loginExpectingError(String user, String password) {
        type(usernameField, user);
        type(passwordField, password);
        click(loginButton);

        return text(errorMessage);
    }
}


