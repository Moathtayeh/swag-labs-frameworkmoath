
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


## Technologies Used

- Java 17+
- Selenium WebDriver 4.54.0
- TestNG 7.12.0
- Maven
- Allure Reports 2.29.1
- Jenkins
- Google Chrome

## Test Coverage

The framework covers the following functionalities:

- User Login and Authentication
- Product Listing and Sorting
- Add and Remove Products from Cart
- Shopping Cart Validation
- Checkout Process
- Order Completion

## CI/CD Integration

Jenkins is used to automate test execution through a CI/CD pipeline.

The pipeline supports:
- Automated test execution.
- TestNG suite execution.
- Allure report generation.
- Build status monitoring.

## Test Reports

Allure Reports are integrated into the project to provide detailed test execution results, including passed, failed, and skipped tests.

## Project Structure

The project follows the Maven standard directory structure, with separate packages for configuration, models, utilities, pages, test data, listeners, and test classes.

## Screenshots

### Jenkins Pipeline
![Jenkins Pipeline](docs/screenshots/jenkins-pipeline.png)

### Allure Report
![Allure Report](docs/screenshots/allure-report.png)



