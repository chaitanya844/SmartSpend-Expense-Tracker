/**
 * ============================================================
 * Smart Expense Tracker — BudgetService
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package services;

import models.Budget;
import models.Category;

import java.util.Map;

/**
 * Manages budget limits per category.
 * Works alongside TransactionService for over-budget alerts.
 */
public class BudgetService {

    private final Map<Category, Budget> budgets;

    public BudgetService(Map<Category, Budget> budgets) {
        this.budgets = budgets;
    }

    public Map<Category, Budget> getAll() {
        return budgets;
    }

    /**
     * Sets (or updates) the monthly budget for a category.
     *
     * @param category target category
     * @param limit    monthly spending limit
     */
    public void setBudget(Category category, double limit) {
        budgets.put(category, new Budget(category, limit));
    }

    /**
     * Returns the Budget for a category, or null if unset.
     */
    public Budget getBudget(Category category) {
        return budgets.get(category);
    }

    /**
     * Checks whether spending in a category has exceeded the budget.
     *
     * @param category category to check
     * @param spent    actual spending so far
     * @return true if over budget
     */
    public boolean isOverBudget(Category category, double spent) {
        Budget b = budgets.get(category);
        return b != null && spent > b.getLimit();
    }
}
