/**
 * ============================================================
 * Smart Expense Tracker — InvalidAmountException
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package exceptions;

/**
 * Custom exception thrown when a monetary amount is invalid
 * (zero, negative, or exceeds a sane limit).
 */
public class InvalidAmountException extends Exception {

    public InvalidAmountException(String message) {
        super(message);
    }

    public InvalidAmountException(double amount) {
        super(String.format("Invalid amount: ₹%.2f — must be a positive number ≤ ₹99,99,999.", amount));
    }
}
