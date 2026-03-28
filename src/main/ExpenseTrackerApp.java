/**
 * ============================================================
 * Smart Expense Tracker — Main Application
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 *
 * A menu-driven CLI application for tracking personal income
 * and expenses with analytics, budgets, search, and persistence.
 *
 * Key OOP concepts demonstrated:
 *   • Encapsulation   — private fields, getter methods
 *   • Inheritance      — Transaction → Expense / Income
 *   • Polymorphism     — getType(), getSignedAmount() overrides
 *   • Abstraction      — Transaction is abstract
 *   • Interfaces       — Serializable, Comparable
 *   • Custom Exceptions
 *   • Collections      — ArrayList, HashMap, LinkedHashMap
 *   • File I/O         — CSV & Java Serialization
 * ============================================================
 */
package main;

import exceptions.*;
import models.*;
import services.*;
import utils.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;

/**
 * Entry point and CLI controller for the Smart Expense Tracker.
 */
public class ExpenseTrackerApp {

    private final Scanner scanner;
    private final TransactionService txService;
    private final BudgetService budgetService;
    private final FileStorageService fileService;

    /**
     * Initialises the application, loading persisted data from disk.
     */
    public ExpenseTrackerApp() {
        this.scanner     = new Scanner(System.in);
        this.fileService = new FileStorageService();

        // Load persisted data
        List<Transaction> loaded;
        Map<Category, Budget> budgets;
        try {
            loaded  = fileService.loadTransactions();
            budgets = fileService.loadBudgets();
        } catch (DataPersistenceException e) {
            ConsoleUI.warn("Could not load saved data: " + e.getMessage());
            loaded  = new ArrayList<>();
            budgets = new HashMap<>();
        }

        this.txService     = new TransactionService(loaded);
        this.budgetService = new BudgetService(budgets);
    }

    // ═══════════════════════════════════════════════════════
    //  MAIN LOOP
    // ═══════════════════════════════════════════════════════

    /** Runs the main menu loop until the user exits. */
    public void run() {
        ConsoleUI.printBanner();
        ConsoleUI.info("Loaded " + txService.count() + " transaction(s) from disk.");

        boolean running = true;
        while (running) {
            ConsoleUI.printMainMenu();
            System.out.print("\n  ▶ Enter your choice: ");
            String input = scanner.nextLine().trim();

            try {
                int choice = InputValidator.validateMenuChoice(input, 0, 10);
                switch (choice) {
                    case  1 -> addTransaction("EXPENSE");
                    case  2 -> addTransaction("INCOME");
                    case  3 -> viewAllTransactions();
                    case  4 -> searchTransactions();
                    case  5 -> deleteTransaction();
                    case  6 -> monthlySummary();
                    case  7 -> categoryReport();
                    case  8 -> manageBudgets();
                    case  9 -> exportCsv();
                    case 10 -> loadSampleData();
                    case  0 -> {
                        autoSave();
                        running = false;
                    }
                }
            } catch (IllegalArgumentException e) {
                ConsoleUI.error(e.getMessage());
            }
        }

        System.out.println();
        ConsoleUI.success("Thank you for using Smart Expense Tracker. Goodbye! 👋");
        System.out.println();
    }

    // ═══════════════════════════════════════════════════════
    //  1 & 2  — ADD EXPENSE / INCOME
    // ═══════════════════════════════════════════════════════

    private void addTransaction(String type) {
        ConsoleUI.sectionHeader("Add " + type);

        try {
            // Amount
            System.out.print("  Amount (₹): ");
            double amount = InputValidator.validateAmount(Double.parseDouble(scanner.nextLine().trim()));

            // Description
            System.out.print("  Description: ");
            String desc = InputValidator.validateDescription(scanner.nextLine());

            // Date
            System.out.print("  Date (yyyy-MM-dd) [Enter = today]: ");
            String dateInput = scanner.nextLine().trim();
            LocalDate date;
            if (dateInput.isEmpty()) {
                date = LocalDate.now();
            } else {
                date = InputValidator.validateDate(dateInput);
            }

            // Category
            System.out.println("  Select category:");
            Category.printMenu();
            System.out.print("  Category #: ");
            int catIdx = InputValidator.validateMenuChoice(scanner.nextLine(), 1, Category.values().length);
            Category category = Category.fromIndex(catIdx);

            // Create transaction (polymorphism)
            Transaction t;
            if ("INCOME".equalsIgnoreCase(type)) {
                t = new Income(amount, desc, date, category);
            } else {
                t = new Expense(amount, desc, date, category);
            }

            txService.add(t);
            autoSave();

            System.out.println();
            ConsoleUI.success(type + " added successfully!");
            System.out.println("  " + t);

            // Budget warning check
            if (t instanceof Expense) {
                checkBudgetWarning(category);
            }

        } catch (InvalidAmountException | IllegalArgumentException e) {
            ConsoleUI.error(e.getMessage());
        }
    }

    /** Shows a warning if spending in a category is approaching/exceeding budget. */
    private void checkBudgetWarning(Category category) {
        Budget budget = budgetService.getBudget(category);
        if (budget == null) return;

        double spent = txService.expensesByCategory().getOrDefault(category, 0.0);
        if (spent > budget.getLimit() * 0.8) {
            System.out.println();
            ConsoleUI.warn("Budget alert for " + category.getLabel() + ":");
            System.out.println("  " + budget.progressBar(spent));
        }
    }

    // ═══════════════════════════════════════════════════════
    //  3  — VIEW ALL TRANSACTIONS
    // ═══════════════════════════════════════════════════════

    private void viewAllTransactions() {
        ConsoleUI.sectionHeader("All Transactions");

        List<Transaction> all = txService.getAll();
        if (all.isEmpty()) {
            ConsoleUI.info("No transactions yet. Add one from the main menu!");
            return;
        }

        // Sort sub-menu
        System.out.println("  Sort by:");
        System.out.println("    [1] Date (newest first)");
        System.out.println("    [2] Amount (highest first)");
        System.out.print("  Choice [1]: ");
        String sortInput = scanner.nextLine().trim();

        List<Transaction> display;
        if ("2".equals(sortInput)) {
            display = txService.sortedByAmountDesc();
        } else {
            display = txService.sortedByDateDesc();
        }

        printTransactionTable(display);

        // Quick stats
        System.out.println();
        System.out.printf("  📊 Total: %d transactions | Income: ₹%.2f | Expenses: ₹%.2f | Balance: ₹%.2f%n",
                display.size(), txService.totalIncome(), txService.totalExpenses(), txService.netBalance());
    }

    // ═══════════════════════════════════════════════════════
    //  4  — SEARCH TRANSACTIONS
    // ═══════════════════════════════════════════════════════

    private void searchTransactions() {
        ConsoleUI.sectionHeader("Search Transactions");

        System.out.println("  Search by:");
        System.out.println("    [1] Keyword in description");
        System.out.println("    [2] Category");
        System.out.println("    [3] Type (Expense / Income)");
        System.out.println("    [4] Date range");
        System.out.print("  Choice: ");

        try {
            int choice = InputValidator.validateMenuChoice(scanner.nextLine(), 1, 4);
            List<Transaction> results;

            switch (choice) {
                case 1 -> {
                    System.out.print("  Enter keyword: ");
                    String kw = scanner.nextLine().trim();
                    results = txService.searchByKeyword(kw);
                }
                case 2 -> {
                    System.out.println("  Select category:");
                    Category.printMenu();
                    System.out.print("  Category #: ");
                    int idx = InputValidator.validateMenuChoice(scanner.nextLine(), 1, Category.values().length);
                    results = txService.filterByCategory(Category.fromIndex(idx));
                }
                case 3 -> {
                    System.out.print("  Type (expense/income): ");
                    String type = scanner.nextLine().trim();
                    results = txService.filterByType(type);
                }
                case 4 -> {
                    System.out.print("  From date (yyyy-MM-dd): ");
                    LocalDate from = InputValidator.validateDate(scanner.nextLine());
                    System.out.print("  To date   (yyyy-MM-dd): ");
                    LocalDate to = InputValidator.validateDate(scanner.nextLine());
                    results = txService.filterByDateRange(from, to);
                }
                default -> results = new ArrayList<>();
            }

            if (results.isEmpty()) {
                ConsoleUI.info("No matching transactions found.");
            } else {
                printTransactionTable(results);
                ConsoleUI.info("Found " + results.size() + " result(s).");
            }

        } catch (IllegalArgumentException e) {
            ConsoleUI.error(e.getMessage());
        }
    }

    // ═══════════════════════════════════════════════════════
    //  5  — DELETE TRANSACTION
    // ═══════════════════════════════════════════════════════

    private void deleteTransaction() {
        ConsoleUI.sectionHeader("Delete Transaction");

        System.out.print("  Enter Transaction ID: ");
        String id = scanner.nextLine().trim().toUpperCase();

        if (id.isEmpty()) {
            ConsoleUI.error("ID cannot be empty.");
            return;
        }

        // Confirm
        System.out.print("  Are you sure you want to delete " + id + "? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        if (!"y".equals(confirm)) {
            ConsoleUI.info("Deletion cancelled.");
            return;
        }

        if (txService.delete(id)) {
            autoSave();
            ConsoleUI.success("Transaction " + id + " deleted.");
        } else {
            ConsoleUI.error("Transaction not found with ID: " + id);
        }
    }

    // ═══════════════════════════════════════════════════════
    //  6  — MONTHLY SUMMARY & ANALYTICS
    // ═══════════════════════════════════════════════════════

    private void monthlySummary() {
        ConsoleUI.sectionHeader("Monthly Summary & Analytics");

        System.out.print("  Year-Month (yyyy-MM) [Enter = current]: ");
        String input = scanner.nextLine().trim();
        YearMonth ym;
        try {
            ym = input.isEmpty() ? YearMonth.now() : YearMonth.parse(input);
        } catch (Exception e) {
            ConsoleUI.error("Invalid format. Use yyyy-MM (e.g., 2026-03).");
            return;
        }

        Map<String, Double> summary = txService.monthlySummary(ym);

        System.out.println();
        System.out.println(ConsoleUI.BOLD + "  📅 " + DateUtils.monthLabel(ym) + ConsoleUI.RESET);
        System.out.println();
        System.out.printf("  %-18s ₹%,.2f%n", "💵 Total Income:",   summary.get("Income"));
        System.out.printf("  %-18s ₹%,.2f%n", "💸 Total Expenses:", summary.get("Expenses"));
        ConsoleUI.divider();
        double net = summary.get("Net");
        String netColor = net >= 0 ? ConsoleUI.GREEN : ConsoleUI.RED;
        System.out.printf("  %-18s %s₹%,.2f%s%n", "📊 Net Balance:", netColor, net, ConsoleUI.RESET);

        // Extra analytics
        Transaction largest = txService.largestExpense();
        if (largest != null) {
            System.out.println();
            System.out.println("  🏆 Largest expense: " + largest);
        }

        double avgDaily = txService.averageDailySpending(30);
        System.out.printf("  📈 Avg daily spending (30d): ₹%,.2f%n", avgDaily);

        // Savings rate
        double income = summary.get("Income");
        if (income > 0) {
            double savingsRate = (net / income) * 100;
            System.out.printf("  💰 Savings rate: %.1f%%%n", savingsRate);
        }
    }

    // ═══════════════════════════════════════════════════════
    //  7  — CATEGORY-WISE REPORT
    // ═══════════════════════════════════════════════════════

    private void categoryReport() {
        ConsoleUI.sectionHeader("Category-wise Expense Report");

        Map<Category, Double> byCategory = txService.expensesByCategory();
        if (byCategory.isEmpty()) {
            ConsoleUI.info("No expenses recorded yet.");
            return;
        }

        double totalExpenses = txService.totalExpenses();

        System.out.printf("  %-22s %12s %8s   %s%n", "Category", "Amount(₹)", "Share", "Visual");
        ConsoleUI.divider();

        for (Map.Entry<Category, Double> entry : byCategory.entrySet()) {
            Category cat = entry.getKey();
            double amount = entry.getValue();
            double pct = (amount / totalExpenses) * 100;
            int barLen = (int) (pct / 2.5); // scale to ~40 chars

            StringBuilder bar = new StringBuilder();
            for (int i = 0; i < barLen; i++) bar.append("▓");

            System.out.printf("  %-22s %,12.2f %6.1f%%   %s%s%s%n",
                    cat.getLabel(), amount, pct,
                    ConsoleUI.CYAN, bar, ConsoleUI.RESET);

            // Show budget status if set
            Budget budget = budgetService.getBudget(cat);
            if (budget != null) {
                System.out.println("       " + budget.progressBar(amount));
            }
        }

        ConsoleUI.divider();
        System.out.printf("  %-22s %,12.2f%n", "TOTAL EXPENSES", totalExpenses);
    }

    // ═══════════════════════════════════════════════════════
    //  8  — BUDGET MANAGEMENT
    // ═══════════════════════════════════════════════════════

    private void manageBudgets() {
        ConsoleUI.sectionHeader("Budget Management");

        // Show existing budgets
        Map<Category, Budget> all = budgetService.getAll();
        if (!all.isEmpty()) {
            System.out.println("  Current budgets:");
            Map<Category, Double> spending = txService.expensesByCategory();
            for (Budget b : all.values()) {
                double spent = spending.getOrDefault(b.getCategory(), 0.0);
                System.out.printf("    %s  %s%n", b.getCategory().getLabel(), b.progressBar(spent));
            }
            System.out.println();
        }

        System.out.println("  [1] Set / update a budget");
        System.out.println("  [2] Back to main menu");
        System.out.print("  Choice: ");

        try {
            int choice = InputValidator.validateMenuChoice(scanner.nextLine(), 1, 2);
            if (choice == 2) return;

            System.out.println("  Select category:");
            Category.printMenu();
            System.out.print("  Category #: ");
            int idx = InputValidator.validateMenuChoice(scanner.nextLine(), 1, Category.values().length);
            Category cat = Category.fromIndex(idx);

            System.out.print("  Monthly limit (₹): ");
            double limit = InputValidator.validateAmount(Double.parseDouble(scanner.nextLine().trim()));

            budgetService.setBudget(cat, limit);
            autoSave();
            ConsoleUI.success("Budget set: " + cat.getLabel() + " → ₹" + String.format("%.2f", limit));

        } catch (InvalidAmountException | IllegalArgumentException e) {
            ConsoleUI.error(e.getMessage());
        }
    }

    // ═══════════════════════════════════════════════════════
    //  9  — EXPORT TO CSV
    // ═══════════════════════════════════════════════════════

    private void exportCsv() {
        ConsoleUI.sectionHeader("Export to CSV");

        System.out.print("  File name (e.g., report.csv): ");
        String filename = scanner.nextLine().trim();
        if (filename.isEmpty()) {
            filename = "expense_report.csv";
        }
        if (!filename.endsWith(".csv")) {
            filename += ".csv";
        }

        try {
            fileService.exportToCsv(txService.getAll(), filename);
            ConsoleUI.success("Exported " + txService.count() + " transaction(s) to " + filename);
        } catch (DataPersistenceException e) {
            ConsoleUI.error("Export failed: " + e.getMessage());
        }
    }

    // ═══════════════════════════════════════════════════════
    //  10 — LOAD SAMPLE DATA
    // ═══════════════════════════════════════════════════════

    private void loadSampleData() {
        ConsoleUI.sectionHeader("Load Sample Data");

        if (txService.count() > 0) {
            System.out.print("  ⚠ This will ADD sample data to existing records. Continue? (y/n): ");
            String confirm = scanner.nextLine().trim().toLowerCase();
            if (!"y".equals(confirm)) {
                ConsoleUI.info("Cancelled.");
                return;
            }
        }

        List<Transaction> samples = SampleDataLoader.generate();
        for (Transaction t : samples) {
            txService.add(t);
        }
        autoSave();
        ConsoleUI.success("Loaded " + samples.size() + " sample transactions.");
    }

    // ═══════════════════════════════════════════════════════
    //  HELPERS
    // ═══════════════════════════════════════════════════════

    /** Auto-saves all data to disk. */
    private void autoSave() {
        try {
            fileService.saveTransactions(txService.getAll());
            fileService.saveBudgets(budgetService.getAll());
        } catch (DataPersistenceException e) {
            ConsoleUI.warn("Auto-save failed: " + e.getMessage());
        }
    }

    /** Prints a list of transactions in a formatted table. */
    private void printTransactionTable(List<Transaction> list) {
        System.out.println();
        ConsoleUI.printTableHeader();
        for (Transaction t : list) {
            // Colour code by type
            String colour = (t instanceof Income) ? ConsoleUI.GREEN : ConsoleUI.YELLOW;
            System.out.println(colour + t.toTableRow() + ConsoleUI.RESET);
        }
        ConsoleUI.printTableFooter();
    }

    // ═══════════════════════════════════════════════════════
    //  ENTRY POINT
    // ═══════════════════════════════════════════════════════

    public static void main(String[] args) {
        new ExpenseTrackerApp().run();
    }
}
