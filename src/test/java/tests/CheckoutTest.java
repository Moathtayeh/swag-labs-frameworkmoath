package tests;
import base.BaseTest;
import config.config;
import data.TestData;

import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckoutInfoPage;
import pages.CheckoutOverviewPage;
import pages.CheckoutCompletePage;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Description;
import io.qameta.allure.Step;

import java.util.List;

public class CheckoutTest extends BaseTest{
    @DataProvider(name = "checkoutErrors", parallel = true)
    public Object[][] checkoutErrorsData() {

        return new Object[][]{
                {"", "", "", TestData.FIRST_NAME_REQUIRED},
                {TestData.FIRST_NAME, "", "", TestData.LAST_NAME_REQUIRED},
                {TestData.FIRST_NAME, TestData.LAST_NAME, "", TestData.POSTAL_CODE_REQUIRED}
        };
    }

    // Test 4a: Checkout form errors
    @Test(
            dataProvider = "checkoutErrors",
            groups = {"regression"}
    )
    @Feature("Checkout")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify checkout form validation error messages")
    @Step("Verify checkout form validation errors")
    public void checkoutFormErrors(
            String firstName,
            String lastName,
            String postalCode,
            String expectedError
    ) {

        LoginPage loginPage = new LoginPage(getDriver());

        ProductsPage productsPage =
                loginPage.open().loginAs(TestData.STANDARD_USER);

        CartPage cartPage = productsPage.openCart();

        CheckoutInfoPage checkoutInfoPage = cartPage.checkout();

        checkoutInfoPage.fill(firstName, lastName, postalCode);

        String actualError = checkoutInfoPage.continueExpectingError();

        Assert.assertEquals(
                actualError,
                expectedError,
                "Checkout validation message is incorrect"
        );
    }


    // Test 4b: Full order with automatic math verification
    @Test(groups = {"smoke"})
    @Feature("Checkout")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Complete an order and verify item total, tax and final total")
    @Step("Complete order and verify checkout calculations")
    public void fullOrder() {

        // Login
        LoginPage loginPage = new LoginPage(getDriver());

        ProductsPage productsPage =
                loginPage.open().loginAs(TestData.STANDARD_USER);

        // Add products
        productsPage.addToCart(TestData.BACKPACK);
        productsPage.addToCart(TestData.BIKE_LIGHT);

        // Open cart and checkout
        CartPage cartPage = productsPage.openCart();

        CheckoutInfoPage checkoutInfoPage = cartPage.checkout();

        checkoutInfoPage.fill(
                TestData.FIRST_NAME,
                TestData.LAST_NAME,
                TestData.POSTAL_CODE
        );

        CheckoutOverviewPage overviewPage =
                checkoutInfoPage.continueToOverview();

        // Read product prices from the page
        List<Double> itemPrices = overviewPage.getItemPrices();

        double calculatedItemTotal = 0;

        for (double price : itemPrices) {
            calculatedItemTotal += price;
        }

        // Calculate expected tax and total
        double calculatedTax =
                Math.round(calculatedItemTotal * config.TAX_RATE * 100.0) / 100.0;

        double calculatedTotal =
                Math.round((calculatedItemTotal + calculatedTax) * 100.0) / 100.0;

        // Read actual values from the page
        double actualItemTotal = overviewPage.getItemTotal();
        double actualTax = overviewPage.getTax();
        double actualTotal = overviewPage.getTotal();

        // One SoftAssert for all calculations
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(
                actualItemTotal,
                calculatedItemTotal,
                0.01,
                "Item total calculation is incorrect"
        );

        softAssert.assertEquals(
                actualTax,
                calculatedTax,
                0.01,
                "Tax calculation is incorrect"
        );

        softAssert.assertEquals(
                actualTotal,
                calculatedTotal,
                0.01,
                "Final total calculation is incorrect"
        );

        softAssert.assertAll();

        // Finish order
        CheckoutCompletePage completePage = overviewPage.finish();

        // Verify successful order
        Assert.assertEquals(
                completePage.getHeader(),
                TestData.ORDER_COMPLETE_HEADER,
                "Order completion message is incorrect"
        );
    }
}


