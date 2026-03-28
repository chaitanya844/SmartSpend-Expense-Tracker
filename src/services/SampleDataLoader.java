/**
 * ============================================================
 * Smart Expense Tracker — SampleDataLoader
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package services;

import models.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Generates a realistic sample dataset for demonstration and testing.
 * The data spans the current month with a variety of categories.
 */
public class SampleDataLoader {

    private SampleDataLoader() { /* utility class */ }

    /**
     * Creates 15 sample transactions (12 expenses + 3 incomes)
     * with dates in the current month.
     *
     * @return list of sample transactions
     */
    public static List<Transaction> generate() {
        List<Transaction> samples = new ArrayList<>();
        LocalDate today = LocalDate.now();
        int year = today.getYear();
        int month = today.getMonthValue();

        // ── Expenses ────────────────────────────────────────
        samples.add(new Expense(450.00,  "Grocery shopping at DMart",
                LocalDate.of(year, month, 1),  Category.FOOD));
        samples.add(new Expense(120.00,  "Auto rickshaw to campus",
                LocalDate.of(year, month, 2),  Category.TRANSPORT));
        samples.add(new Expense(299.00,  "Netflix monthly subscription",
                LocalDate.of(year, month, 3),  Category.ENTERTAINMENT));
        samples.add(new Expense(1500.00, "Electricity bill March",
                LocalDate.of(year, month, 4),  Category.UTILITIES));
        samples.add(new Expense(800.00,  "Pharmacy medicines",
                LocalDate.of(year, month, 5),  Category.HEALTH));
        samples.add(new Expense(350.00,  "Java programming book",
                LocalDate.of(year, month, 6),  Category.EDUCATION));
        samples.add(new Expense(1200.00, "New headphones Amazon",
                LocalDate.of(year, month, 7),  Category.SHOPPING));
        samples.add(new Expense(8000.00, "Room rent March",
                LocalDate.of(year, month, 8),  Category.RENT));
        samples.add(new Expense(250.00,  "Coffee and snacks",
                LocalDate.of(year, month, 9),  Category.FOOD));
        samples.add(new Expense(500.00,  "Uber to railway station",
                LocalDate.of(year, month, 10), Category.TRANSPORT));
        samples.add(new Expense(180.00,  "Movie tickets PVR",
                LocalDate.of(year, month, 11), Category.ENTERTAINMENT));
        samples.add(new Expense(2000.00, "Monthly savings transfer",
                LocalDate.of(year, month, 12), Category.SAVINGS));

        // ── Incomes ─────────────────────────────────────────
        samples.add(new Income(25000.00, "Monthly stipend",
                LocalDate.of(year, month, 1),  Category.OTHER));
        samples.add(new Income(5000.00,  "Freelance web project",
                LocalDate.of(year, month, 10), Category.OTHER));
        samples.add(new Income(1500.00,  "Sold old textbooks",
                LocalDate.of(year, month, 15 > today.getDayOfMonth() ? today.getDayOfMonth() : 15),
                Category.EDUCATION));

        return samples;
    }
}
