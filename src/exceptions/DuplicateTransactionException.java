/**
 * ============================================================
 * Smart Expense Tracker — DuplicateTransactionException
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package exceptions;

/**
 * Custom exception thrown when a duplicate transaction ID is detected.
 */
public class DuplicateTransactionException extends Exception {

    public DuplicateTransactionException(String id) {
        super("A transaction with ID '" + id + "' already exists.");
    }
}
