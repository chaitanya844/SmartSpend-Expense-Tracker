/**
 * ============================================================
 * Smart Expense Tracker — Expense (Concrete Subclass)
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package models;

import java.time.LocalDate;

/**
 * Represents a money-out transaction.
 * Demonstrates inheritance and method overriding (polymorphism).
 */
public class Expense extends Transaction {

    private static final long serialVersionUID = 1L;

    public Expense(double amount, String description, LocalDate date, Category category) {
        super(amount, description, date, category);
    }

    @Override
    public String getType() {
        return "EXPENSE";
    }

    @Override
    public double getSignedAmount() {
        return -getAmount();  // expenses reduce balance
    }
}
