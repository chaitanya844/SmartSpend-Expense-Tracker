/**
 * ============================================================
 * Smart Expense Tracker — DataPersistenceException
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package exceptions;

/**
 * Custom exception wrapping I/O errors during data save/load operations.
 */
public class DataPersistenceException extends Exception {

    public DataPersistenceException(String message, Throwable cause) {
        super(message, cause);
    }
}
