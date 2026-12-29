package tests;
import base.BaseTest;
import data.TestData;
import model.Product;
import pages.LoginPage;
import pages.ProductsPage;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Description;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ProductsTest extends BaseTest{
    @Test(groups = {"smoke"})
    @Feature("Products")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify all product names and prices match the approved catalog")
    public void catalogMatches() {

        LoginPage loginPage = new LoginPage(getDriver());

        ProductsPage productsPage = loginPage
                .open()
                .loginAs(TestData.STANDARD_USER);

        List<Product> actualProducts = productsPage.getProducts();

        List<Product> expectedProducts = new ArrayList<>();

        expectedProducts.add(
                new Product(TestData.BACKPACK, TestData.BACKPACK_PRICE)
        );

        expectedProducts.add(
                new Product(TestData.BIKE_LIGHT, TestData.BIKE_LIGHT_PRICE)
        );

        expectedProducts.add(
                new Product(TestData.BOLT_T_SHIRT, TestData.BOLT_T_SHIRT_PRICE)
        );

        expectedProducts.add(
                new Product(TestData.FLEECE_JACKET, TestData.FLEECE_JACKET_PRICE)
        );

        expectedProducts.add(
                new Product(TestData.ONESIE, TestData.ONESIE_PRICE)
        );

        expectedProducts.add(
                new Product(TestData.RED_T_SHIRT, TestData.RED_T_SHIRT_PRICE)
        );

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(
                actualProducts.size(),
                TestData.EXPECTED_PRODUCT_COUNT,
                "Product count is incorrect"
        );

        for (Product expected : expectedProducts) {

            Product foundProduct = null;

            for (Product actual : actualProducts) {

                if (actual.getName().equals(expected.getName())) {
                    foundProduct = actual;
                    break;
                }
            }

            softAssert.assertNotNull(
                    foundProduct,
                    "Missing product: " + expected.getName()
            );

            if (foundProduct != null) {

                softAssert.assertEquals(
                        foundProduct.getPrice(),
                        expected.getPrice(),
                        0.001,
                        "Incorrect price for: " + expected.getName()
                );
            }
        }

        softAssert.assertAll();
    }


    // 2b. Sorting DataProvider

    @DataProvider(name = "sortingData", parallel = true)
    public Object[][] sortingData() {

        return new Object[][] {

                {
                        TestData.SORT_NAME_AZ,
                        Comparator.comparing(Product::getName)
                },

                {
                        TestData.SORT_NAME_ZA,
                        Comparator.comparing(Product::getName).reversed()
                },

                {
                        TestData.SORT_PRICE_LOW_HIGH,
                        Comparator.comparingDouble(Product::getPrice)
                },

                {
                        TestData.SORT_PRICE_HIGH_LOW,
                        Comparator.comparingDouble(Product::getPrice).reversed()
                }
        };
    }

    @Test(
            dataProvider = "sortingData",
            groups = {"regression"}
    )
    @Feature("Products")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify product sorting using Java Comparator")
    public void sorting(
            String sortOption,
            Comparator<Product> comparator
    ) {

        LoginPage loginPage = new LoginPage(getDriver());

        ProductsPage productsPage = loginPage
                .open()
                .loginAs(TestData.STANDARD_USER);

        productsPage.sortBy(sortOption);

        List<Product> actualProducts = productsPage.getProducts();

        List<Product> expectedProducts =
                new ArrayList<>(actualProducts);

        expectedProducts.sort(comparator);

        Assert.assertEquals(
                actualProducts,
                expectedProducts,
                "Products are not correctly sorted by: " + sortOption
        );
    }


    // 2c. Product images DataProvider

    @DataProvider(name = "imageUsers", parallel = true)
    public Object[][] imageUsers() {

        return new Object[][] {

                {TestData.STANDARD_USER},
                {TestData.PROBLEM_USER}
        };
    }

    @Test(
            dataProvider = "imageUsers",
            groups = {"regression"}
    )
    @Feature("Products")
    @Severity(SeverityLevel.MINOR)
    @Description("Verify every product has a unique image source")
    public void productImages(String username) {

        LoginPage loginPage = new LoginPage(getDriver());

        ProductsPage productsPage = loginPage
                .open()
                .loginAs(username);

        List<String> imageSources =
                productsPage.getImageSources();

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(
                imageSources.size(),
                TestData.EXPECTED_PRODUCT_COUNT,
                "Incorrect image count for user: " + username
        );

        Set<String> uniqueSources = new HashSet<>();

        for (String source : imageSources) {

            if (!uniqueSources.add(source)) {

                softAssert.fail(
                        "User: " + username
                                + " has a repeated image source: " + source
                );
            }
        }

        softAssert.assertEquals(
                uniqueSources.size(),
                imageSources.size(),
                "Duplicate product images found for user: " + username
        );

        softAssert.assertAll();
    }
}



