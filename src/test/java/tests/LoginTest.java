package tests;
import base. BaseTest;
import data.TestData;
import pages.LoginPage;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Description;

public class LoginTest  extends BaseTest{
    @DataProvider(name = "loginData", parallel = true)
    public Object[][] loginData() {

        return new Object[][] {

                {
                        "",
                        "",
                        TestData.USERNAME_REQUIRED
                },

                {
                        TestData.STANDARD_USER,
                        "",
                        TestData.PASSWORD_REQUIRED
                },

                {
                        TestData.STANDARD_USER,
                        TestData.WRONG_PASSWORD,
                        TestData.INVALID_CREDENTIALS
                },

                {
                        TestData.LOCKED_OUT_USER,
                        TestData.PASSWORD,
                        TestData.LOCKED_OUT_ERROR
                }
        };
    }

    @Test(
            dataProvider = "loginData",
            groups = {"regression"}
    )
    @Feature("Login")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify login error messages for invalid credentials")
    public void loginErrors(
            String username,
            String password,
            String expectedError
    ) {

        LoginPage loginPage = new LoginPage(getDriver());

        String actualError = loginPage
                .loginExpectingError(username, password);

        Assert.assertEquals(
                actualError,
                expectedError,
                "Login error message does not match"
        );
    }

    @Test(groups = {"smoke"})
    @Feature("Login")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify successful login with standard user")
    public void validLogin() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage
                .open()
                .loginAs(TestData.STANDARD_USER);

        Assert.assertTrue(
                getDriver().getCurrentUrl().contains(
                        TestData.INVENTORY_URL
                ),
                "User was not redirected to the inventory page"
        );
    }
}


