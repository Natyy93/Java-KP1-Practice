
package utils;

// Utility class for reusable String operations
public class StringUtils {

    // Private constructor prevents object creation
    private StringUtils() {
    }

    // Checks whether a String is null or empty
    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    // Reverses a String
    public static String reverse(String value) {
        if (value == null) {
            return null;
        }

        return new StringBuilder(value).reverse().toString();
    }

    // Converts the first letter to uppercase
    public static String capitalize(String value) {
        if (isEmpty(value)) {
            return value;
        }

        return value.substring(0, 1).toUpperCase()
                + value.substring(1);
    }

    // Compares two Strings, ignoring uppercase/lowercase differences
    public static boolean equalsIgnoreCase(String first, String second) {
        if (first == null) {
            return second == null;
        }

        return first.equalsIgnoreCase(second);
    }
}
