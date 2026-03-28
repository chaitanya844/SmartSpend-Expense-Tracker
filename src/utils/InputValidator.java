/**
 * ============================================================
 * Smart Expense Tracker — InputValidator Utility
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package utils;

import exceptions.InvalidAmountException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Centralised input-validation utility.
 * Keeps validation logic out of the UI layer for clean separation of concerns.
 */
public final class InputValidator {

    /** Maximum acceptable single-transaction amount. */
    private static final double MAX_AMOUNT = 9_999_999.0;

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private InputValidator() { /* utility class */ }

    /**
     * Validates and returns a positive, sane monetary amount.
     *
     * @param amount raw input amount
     * @return validated amount
     * @throws InvalidAmountException if amount is invalid
     */
    public static double validateAmount(double amount) throws InvalidAmountException {
        if (Double.isNaN(amount) || Double.isInfinite(amount)) {
            throw new InvalidAmountException("Amount must be a valid number.");
        }
        if (amount <= 0 || amount > MAX_AMOUNT) {
            throw new InvalidAmountException(amount);
        }
        return Math.round(amount * 100.0) / 100.0; // round to 2 decimal places
    }

    /**
     * Validates a non-empty, non-blank description.
     *
     * @param desc raw description
     * @return trimmed description
     * @throws IllegalArgumentException if blank
     */
    public static String validateDescription(String desc) {
        if (desc == null || desc.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty.");
        }
        String trimmed = desc.trim();
        if (trimmed.length() > 100) {
            throw new IllegalArgumentException("Description must be ≤ 100 characters.");
        }
        // Sanitise commas so they don't break CSV storage
        return trimmed.replace(",", ";");
    }

    /**
     * Parses and validates a date string (yyyy-MM-dd).
     * Also rejects future dates.
     *
     * @param input date string
     * @return parsed LocalDate
     * @throws IllegalArgumentException if invalid or in the future
     */
    public static LocalDate validateDate(String input) {
        try {
            LocalDate date = LocalDate.parse(input.trim(), DATE_FMT);
            if (date.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("Date cannot be in the future.");
            }
            return date;
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format. Use yyyy-MM-dd.");
        }
    }

    /**
     * Validates a menu-choice integer within bounds.
     *
     * @param input raw string
     * @param min   minimum (inclusive)
     * @param max   maximum (inclusive)
     * @return parsed integer
     * @throws IllegalArgumentException if out of range
     */
    public static int validateMenuChoice(String input, int min, int max) {
        try {
            int choice = Integer.parseInt(input.trim());
            if (choice < min || choice > max) {
                throw new IllegalArgumentException(
                        String.format("Enter a number between %d and %d.", min, max));
            }
            return choice;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid number.");
        }
    }
}
