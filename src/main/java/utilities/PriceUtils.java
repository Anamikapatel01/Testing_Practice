package utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PriceUtils {

    private static final Logger logger = LogManager.getLogger(PriceUtils.class);

    /**
     * Extracts numerical value from price strings like "₹ 1,299.00"
     * @param priceString
     * @return Double value of the price
     */
    public static double extractPrice(String priceString) {
        try {
            if (priceString == null || priceString.isEmpty()) return 0.0;
            String cleanedString = priceString.replaceAll("[^\\d.]", ""); // Remove anything that is not digit or dot
            return Double.parseDouble(cleanedString);
        } catch (NumberFormatException e) {
            logger.error("Failed to parse price: " + priceString);
            return 0.0;
        }
    }

    /**
     * Validates if total amount equals the product of unit price and quantity
     * @param unitPrice The unit price of the item
     * @param quantity The quantity of the item
     * @param totalAmount The total amount shown
     * @return True if matched, false otherwise
     */
    public static boolean validateTotalCalculation(double unitPrice, int quantity, double totalAmount) {
        double expectedTotal = unitPrice * quantity;
        boolean result = Math.abs(expectedTotal - totalAmount) < 0.01; // Handle floating point precision
        if (!result) {
            logger.error("Total mismatch! Expected: " + expectedTotal + ", Actual: " + totalAmount);
        }
        return result;
    }
}
