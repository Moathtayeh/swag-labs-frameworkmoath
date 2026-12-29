package tests;
import base.BaseTest;
import data.TestData;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Description;
import io.qameta.allure.Step;

import java.util.List;

import java.util.List;
public class CartTest extends BaseTest {
    @Test(groups = {"regression"})
    @Feature("Shopping Cart")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify adding and removing products from the shopping cart")
    @Step("Verify shopping cart operations")
    public void cartOperations() {

        // Login
        LoginPage loginPage = new LoginPage(getDriver());

        ProductsPage productsPage =
                loginPage.open().loginAs(TestData.STANDARD_USER);

        // Add three products
        productsPage.addToCart(TestData.BACKPACK);
        productsPage.addToCart(TestData.BIKE_LIGHT);
        productsPage.addToCart(TestData.ONESIE);

        // Verify cart badge = 3
        Assert.assertEquals(
                productsPage.getCartBadgeCount(),
                TestData.EXPECTED_CART_COUNT_BEFORE_REMOVE,
                "Cart badge should show 3 products"
        );

        // Open cart
        CartPage cartPage = productsPage.openCart();

        // Remove Bike Light
        cartPage.remove(TestData.BIKE_LIGHT);

        // Read cart products
        List<String> cartProducts = cartPage.getItemNames();

        // Soft assertions
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(
                cartProducts.size(),
                TestData.EXPECTED_CART_ITEMS_AFTER_REMOVE,
                "Cart should contain exactly 2 products"
        );

        softAssert.assertFalse(
                cartProducts.contains(TestData.BIKE_LIGHT),
                "Bike Light should be removed from cart"
        );

        softAssert.assertTrue(
                cartProducts.contains(TestData.BACKPACK),
                "Backpack should remain in cart"
        );

        softAssert.assertTrue(
                cartProducts.contains(TestData.ONESIE),
                "Onesie should remain in cart"
        );

        softAssert.assertAll();

        // Return to products page
        productsPage = cartPage.continueShopping();

        // Verify cart badge = 2
        Assert.assertEquals(
                productsPage.getCartBadgeCount(),
                TestData.EXPECTED_CART_COUNT_AFTER_REMOVE,
                "Cart badge should show 2 products after removal"
        );
    }
}


