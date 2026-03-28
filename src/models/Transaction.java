/**
 * ============================================================
 * Smart Expense Tracker — Transaction (Abstract Base)
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package models;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Abstract base class for every financial transaction.
 * Demonstrates:
 *   • Encapsulation  — private fields with getters
 *   • Inheritance     — subclassed by Expense & Income
 *   • Serializable    — for file persistence
 */
public abstract class Transaction implements Serializable, Comparable<Transaction> {

    private static final long serialVersionUID = 1L;

    private final String id;
    private final double amount;
    private final String description;
    private final LocalDate date;
    private final Category category;

    /**
     * Constructs a new Transaction.
     *
     * @param amount      monetary value (positive)
     * @param description short note
     * @param date        date of the transaction
     * @param category    expense category
     */
    protected Transaction(double amount, String description, LocalDate date, Category category) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.category = category;
    }

    // ── Getters (Encapsulation) ─────────────────────────────

    public String getId()          { return id; }
    public double getAmount()      { return amount; }
    public String getDescription() { return description; }
    public LocalDate getDate()     { return date; }
    public Category getCategory()  { return category; }

    // ── Abstract method — Polymorphism ──────────────────────

    /** Returns a display-friendly type label, e.g. "EXPENSE" or "INCOME". */
    public abstract String getType();

    /** Returns +amount for income, -amount for expense. */
    public abstract double getSignedAmount();

    // ── Comparable — natural ordering by date descending ────

    @Override
    public int compareTo(Transaction other) {
        return other.date.compareTo(this.date); // newest first
    }

    // ── Formatted row for table display ─────────────────────

    public String toTableRow() {
        return String.format("│ %-8s │ %-7s │ %10.2f │ %-14s │ %-10s │ %-22s │",
                id, getType(), amount, category.getLabel(), date, description);
    }

    // ── CSV serialisation ───────────────────────────────────

    /** Converts transaction to a CSV line for file storage. */
    public String toCsv() {
        return String.format("%s,%s,%.2f,%s,%s,%s",
                id, getType(), amount, category.name(), date, description);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | ₹%.2f | %s | %s | %s",
                id, getType(), amount, category.getLabel(), date, description);
    }
}
