package data;

public class TestData {
    public static final String STANDARD_USER = "standard_user";
    public static final String LOCKED_OUT_USER = "locked_out_user";
    public static final String PROBLEM_USER = "problem_user";
    public static final String WRONG_PASSWORD = "wrong_pass";
    public static final String PASSWORD = "secret_sauce";
    public static final String INVENTORY_URL = "inventory.html";
    public static final String SORT_NAME_AZ = "Name (A to Z)";
    public static final String SORT_NAME_ZA = "Name (Z to A)";
    public static final String SORT_PRICE_LOW_HIGH = "Price (low to high)";
    public static final String SORT_PRICE_HIGH_LOW = "Price (high to low)";
    public static final int EXPECTED_CART_COUNT_BEFORE_REMOVE = 3;
    public static final int EXPECTED_CART_COUNT_AFTER_REMOVE = 2;
    public static final int EXPECTED_CART_ITEMS_AFTER_REMOVE = 2;



    // Login expected errors
    public static final String USERNAME_REQUIRED =
            "Epic sadface: Username is required";

    public static final String PASSWORD_REQUIRED =
            "Epic sadface: Password is required";

    public static final String INVALID_CREDENTIALS =
            "Epic sadface: Username and password do not match any user in this service";

    public static final String LOCKED_OUT_ERROR =
            "Epic sadface: Sorry, this user has been locked out.";

    // Products
    public static final String BACKPACK = "Sauce Labs Backpack";
    public static final String BIKE_LIGHT = "Sauce Labs Bike Light";
    public static final String BOLT_T_SHIRT = "Sauce Labs Bolt T-Shirt";
    public static final String FLEECE_JACKET = "Sauce Labs Fleece Jacket";
    public static final String ONESIE = "Sauce Labs Onesie";
    public static final String RED_T_SHIRT =
            "Test.allTheThings() T-Shirt (Red)";
    public static final double PRICE_TOLERANCE = 0.001;

    // Product prices
    public static final double BACKPACK_PRICE = 29.99;
    public static final double BIKE_LIGHT_PRICE = 9.99;
    public static final double BOLT_T_SHIRT_PRICE = 15.99;
    public static final double FLEECE_JACKET_PRICE = 49.99;
    public static final double ONESIE_PRICE = 7.99;
    public static final double RED_T_SHIRT_PRICE = 15.99;

    public static final int EXPECTED_PRODUCT_COUNT = 6;

    // Checkout errors
    public static final String FIRST_NAME_REQUIRED =
            "Error: First Name is required";

    public static final String LAST_NAME_REQUIRED =
            "Error: Last Name is required";

    public static final String POSTAL_CODE_REQUIRED =
            "Error: Postal Code is required";

    // Checkout data
    public static final String FIRST_NAME = "Sara";
    public static final String LAST_NAME = "Ali";
    public static final String POSTAL_CODE = "11118";

    // Checkout expected confirmation
    public static final String ORDER_COMPLETE_HEADER =
            "Thank you for your order!";

    private TestData() {
        // Prevent object creation
    }
}


