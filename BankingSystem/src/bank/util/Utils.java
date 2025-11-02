package bank.util;

/**
 * Utility class for generating sequential IDs.
 */
public class Utils {
    private static int accCounter = 1;
    private static int custCounter = 1;

    // Generate sequential Account ID
    public static String generateAccountId() {
        return String.format("A%03d", accCounter++); // e.g., A001, A002
    }

    // Generate sequential Customer ID
    public static String generateCustomerId() {
        return String.format("C%03d", custCounter++); // e.g., C001, C002
    }
}
