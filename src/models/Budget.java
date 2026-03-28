/**
 * ============================================================
 * Smart Expense Tracker — Budget Model
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package models;

import java.io.Serializable;

/**
 * Represents a monthly spending budget for a specific category.
 * Used by the analytics engine to flag over-spending.
 */
public class Budget implements Serializable {

    private static final long serialVersionUID = 1L;

    private final Category category;
    private double limit;

    public Budget(Category category, double limit) {
        this.category = category;
        this.limit = limit;
    }

    // ── Getters & Setters ───────────────────────────────────

    public Category getCategory() { return category; }
    public double   getLimit()    { return limit; }

    public void setLimit(double limit) {
        this.limit = limit;
    }

    /**
     * Returns a formatted progress bar showing how much of
     * the budget has been consumed.
     *
     * @param spent amount already spent in this category
     * @return formatted string with bar and percentage
     */
    public String progressBar(double spent) {
        double pct = (limit == 0) ? 0 : (spent / limit) * 100;
        int filled = (int) Math.min(pct / 5, 20);  // 20-char bar
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < 20; i++) {
            bar.append(i < filled ? "█" : "░");
        }
        bar.append("]");

        String status;
        if (pct > 100)      status = " ⚠ OVER BUDGET!";
        else if (pct > 80)  status = " ⚡ Warning";
        else                status = "";

        return String.format("%s %6.1f%% (₹%.2f / ₹%.2f)%s",
                bar, pct, spent, limit, status);
    }

    @Override
    public String toString() {
        return String.format("%s → ₹%.2f", category.getLabel(), limit);
    }
}
