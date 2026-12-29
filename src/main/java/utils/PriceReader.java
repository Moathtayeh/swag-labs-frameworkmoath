package utils;

public class PriceReader {
    public static double read(String text) {

        int dollarIndex = text.indexOf('$');

        if (dollarIndex == -1) {
            throw new IllegalArgumentException("Price does not contain $");
        }

        String price = text.substring(dollarIndex + 1).trim();

        return Double.parseDouble(price);
    }

    public static double round2(double value) {

        return Math.round(value * 100) / 100.0;
    }
}


