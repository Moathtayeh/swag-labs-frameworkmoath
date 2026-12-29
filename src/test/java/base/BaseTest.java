package base;
import config.config;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;


public class BaseTest {
    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    public WebDriver getDriver() {
        return driver.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        String browser = config.browser().toLowerCase();

        switch (browser) {

            case "chrome":

                ChromeOptions chromeOptions = new ChromeOptions();

                if (config.headless()) {
                    chromeOptions.addArguments("--headless=new");
                    chromeOptions.addArguments("--headless=new");
                    chromeOptions.addArguments("--window-size=1920,1080");
                }

                driver.set(new ChromeDriver(chromeOptions));


                break;

            case "edge":

                EdgeOptions edgeOptions = new EdgeOptions();

                if (config.headless()) {
                    edgeOptions.addArguments("--headless=new");
                    edgeOptions.addArguments("--headless=new");
                    edgeOptions.addArguments("--window-size=1920,1080");
                }

                driver.set(new EdgeDriver(edgeOptions));

                break;

            default:

                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser
                );
        }

        getDriver().manage().window().setSize(
                new Dimension(1920, 1080)
        );

        getDriver().get(config.BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        WebDriver currentDriver = driver.get();

        if (currentDriver != null) {
            try {
                currentDriver.quit();
            } finally {
                driver.remove();
            }
        }
    }
}


