
# Swag Labs Test Automation Framework

Automation testing framework using Java, Selenium, TestNG, Maven, and Jenkins.



## Page Object Model

The framework uses the Page Object Model (POM) design pattern to separate page elements and actions from test cases.

The following page classes are included:

- BasePage: Contains common Selenium actions and reusable methods.
- LoginPage: Handles login operations.
- ProductsPage: Handles product listing and product selection.
- CartPage: Handles shopping cart operations.
- CheckoutInfoPage: Handles checkout information.
- CheckoutOverviewPage: Handles order overview.
- CheckoutCompletePage: Handles checkout completion.



## TestNG Test Suites

The framework includes three TestNG suite files:

- testng.xml: Runs the complete test suite.
- testng-smoke.xml: Runs the smoke tests to verify the critical application functionality.
- testng-parallel.xml: Runs tests in parallel to validate the framework's parallel execution capability.

The test automation covers login, products, shopping cart, and checkout functionality.

