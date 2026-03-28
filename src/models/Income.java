/**
 * ============================================================
 * Smart Expense Tracker — Income (Concrete Subclass)
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package models;

import java.time.LocalDate;

/**
 * Represents a money-in transaction.
 * Demonstrates inheritance and method overriding (polymorphism).
 */
public class Income extends Transaction {

    private static final long serialVersionUID = 1L;

    public Income(double amount, String description, LocalDate date, Category category) {
        super(amount, description, date, category);
    }

    @Override
    public String getType() {
        return "INCOME";
    }

    @Override
    public double getSignedAmount() {
        return getAmount();  // income adds to balance
    }
}
