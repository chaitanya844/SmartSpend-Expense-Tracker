/**
 * ============================================================
 * Smart Expense Tracker — TransactionService
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package services;

import models.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Core business-logic service for managing transactions.
 * Provides CRUD, search, filter, sort, and analytics operations.
 *
 * Uses ArrayList and HashMap (Collections framework) extensively.
 */
public class TransactionService {

    private final List<Transaction> transactions;

    public TransactionService(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public List<Transaction> getAll() {
        return Collections.unmodifiableList(transactions);
    }

    // ── CRUD ────────────────────────────────────────────────

    /** Adds a transaction and returns it. */
    public Transaction add(Transaction t) {
        transactions.add(t);
        Collections.sort(transactions); // maintain date order
        return t;
    }

    /**
     * Deletes a transaction by its ID.
     *
     * @param id 8-char hex ID
     * @return true if deleted
     */
    public boolean delete(String id) {
        return transactions.removeIf(t -> t.getId().equalsIgnoreCase(id));
    }

    // ── SEARCH ──────────────────────────────────────────────

    /**
     * Searches transactions by keyword in the description (case-insensitive).
     *
     * @param keyword search term
     * @return matching transactions
     */
    public List<Transaction> searchByKeyword(String keyword) {
        String lower = keyword.toLowerCase();
        return transactions.stream()
                .filter(t -> t.getDescription().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    /**
     * Filters transactions by category.
     *
     * @param category target category
     * @return filtered list
     */
    public List<Transaction> filterByCategory(Category category) {
        return transactions.stream()
                .filter(t -> t.getCategory() == category)
                .collect(Collectors.toList());
    }

    /**
     * Filters transactions by date range (inclusive).
     */
    public List<Transaction> filterByDateRange(LocalDate from, LocalDate to) {
        return transactions.stream()
                .filter(t -> !t.getDate().isBefore(from) && !t.getDate().isAfter(to))
                .collect(Collectors.toList());
    }

    /**
     * Filters transactions by type ("EXPENSE" or "INCOME").
     */
    public List<Transaction> filterByType(String type) {
        return transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    // ── SORTING ─────────────────────────────────────────────

    /** Returns transactions sorted by amount descending. */
    public List<Transaction> sortedByAmountDesc() {
        List<Transaction> sorted = new ArrayList<>(transactions);
        sorted.sort(Comparator.comparingDouble(Transaction::getAmount).reversed());
        return sorted;
    }

    /** Returns transactions sorted by date (newest first). */
    public List<Transaction> sortedByDateDesc() {
        List<Transaction> sorted = new ArrayList<>(transactions);
        Collections.sort(sorted); // natural ordering is date-desc
        return sorted;
    }

    // ── ANALYTICS ───────────────────────────────────────────

    /** Total income across all transactions. */
    public double totalIncome() {
        return transactions.stream()
                .filter(t -> t instanceof Income)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    /** Total expenses across all transactions. */
    public double totalExpenses() {
        return transactions.stream()
                .filter(t -> t instanceof Expense)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    /** Net balance (income - expenses). */
    public double netBalance() {
        return totalIncome() - totalExpenses();
    }

    /** Expenses grouped by Category → total amount. */
    public Map<Category, Double> expensesByCategory() {
        Map<Category, Double> map = new LinkedHashMap<>();
        for (Category c : Category.values()) {
            double sum = transactions.stream()
                    .filter(t -> t instanceof Expense && t.getCategory() == c)
                    .mapToDouble(Transaction::getAmount)
                    .sum();
            if (sum > 0) {
                map.put(c, sum);
            }
        }
        return map;
    }

    /** Monthly totals for a given year-month. */
    public Map<String, Double> monthlySummary(YearMonth ym) {
        double income = 0, expenses = 0;
        for (Transaction t : transactions) {
            if (YearMonth.from(t.getDate()).equals(ym)) {
                if (t instanceof Income)  income   += t.getAmount();
                if (t instanceof Expense) expenses += t.getAmount();
            }
        }
        Map<String, Double> summary = new LinkedHashMap<>();
        summary.put("Income",   income);
        summary.put("Expenses", expenses);
        summary.put("Net",      income - expenses);
        return summary;
    }

    /** Returns the single largest expense, or null if none exist. */
    public Transaction largestExpense() {
        return transactions.stream()
                .filter(t -> t instanceof Expense)
                .max(Comparator.comparingDouble(Transaction::getAmount))
                .orElse(null);
    }

    /** Average daily spending over the last N days. */
    public double averageDailySpending(int days) {
        LocalDate cutoff = LocalDate.now().minusDays(days);
        double total = transactions.stream()
                .filter(t -> t instanceof Expense && !t.getDate().isBefore(cutoff))
                .mapToDouble(Transaction::getAmount)
                .sum();
        return total / days;
    }

    /** Number of transactions. */
    public int count() {
        return transactions.size();
    }
}
