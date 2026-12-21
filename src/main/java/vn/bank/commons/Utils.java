package vn.bank.commons;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * This class defines utility methods
 */

public class Utils {

    /**
     * Gets the current date & time, converts it to a String.
     *
     * @return String of current date & time
     */

    public static String formatDate() {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        return LocalDateTime.now().format(formatter);
    }

    /**
     * Format a number
     *
     * @param amount Number needs to be reformatted
     * @return String
     */

    public static String formatAmount(BigDecimal amount) {

        DecimalFormat df = new DecimalFormat("#,###.00");
        return df.format(amount);

    }

    /**
     * Create a unique ID for each transaction
     *
     * @return String represents ID
     */
    public static String generateTransactionId() {
        return UUID.randomUUID().toString();
    }

}

