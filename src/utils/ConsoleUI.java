/**
 * ============================================================
 * Smart Expense Tracker — ConsoleUI Utility
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package utils;

/**
 * Pretty-printing helpers for the console interface.
 * Provides banners, dividers, colour codes, and table formatting.
 */
public final class ConsoleUI {

    // ── ANSI colour codes (works in most modern terminals) ──
    public static final String RESET   = "\u001B[0m";
    public static final String BOLD    = "\u001B[1m";
    public static final String RED     = "\u001B[31m";
    public static final String GREEN   = "\u001B[32m";
    public static final String YELLOW  = "\u001B[33m";
    public static final String BLUE    = "\u001B[34m";
    public static final String CYAN    = "\u001B[36m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String WHITE   = "\u001B[37m";
    public static final String BG_BLUE = "\u001B[44m";

    private ConsoleUI() { /* utility class */ }

    /** Prints the application banner at startup. */
    public static void printBanner() {
        System.out.println();
        System.out.println(CYAN + BOLD +
            "╔══════════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(CYAN + BOLD +
            "║              💸  SMART EXPENSE TRACKER  💸                 ║" + RESET);
        System.out.println(CYAN + BOLD +
            "║          Track · Analyse · Save · Stay in Budget           ║" + RESET);
        System.out.println(CYAN + BOLD +
            "╚══════════════════════════════════════════════════════════════╝" + RESET);
        System.out.println(YELLOW +
            "  Developed by Chaitanya Raj (24BHI10090)" + RESET);
        System.out.println(YELLOW +
            "  Faculty: Kamlesh Chandravanshi" + RESET);
        System.out.println();
    }

    /** Prints the main menu. */
    public static void printMainMenu() {
        System.out.println();
        System.out.println(BOLD + BLUE +
            "┌──────────────────── MAIN MENU ────────────────────┐" + RESET);
        System.out.println(BLUE +
            "│                                                   │" + RESET);
        System.out.println(BLUE + "│   " + GREEN + " 1." + RESET + "  Add Expense" +
            "                                " + BLUE + "│" + RESET);
        System.out.println(BLUE + "│   " + GREEN + " 2." + RESET + "  Add Income" +
            "                                 " + BLUE + "│" + RESET);
        System.out.println(BLUE + "│   " + GREEN + " 3." + RESET + "  View All Transactions" +
            "                  " + BLUE + "│" + RESET);
        System.out.println(BLUE + "│   " + GREEN + " 4." + RESET + "  Search Transactions" +
            "                    " + BLUE + "│" + RESET);
        System.out.println(BLUE + "│   " + GREEN + " 5." + RESET + "  Delete Transaction" +
            "                    " + BLUE + "│" + RESET);
        System.out.println(BLUE + "│   " + GREEN + " 6." + RESET + "  Monthly Summary & Analytics" +
            "           " + BLUE + "│" + RESET);
        System.out.println(BLUE + "│   " + GREEN + " 7." + RESET + "  Category-wise Report" +
            "                  " + BLUE + "│" + RESET);
        System.out.println(BLUE + "│   " + GREEN + " 8." + RESET + "  Set / View Budgets" +
            "                    " + BLUE + "│" + RESET);
        System.out.println(BLUE + "│   " + GREEN + " 9." + RESET + "  Export to CSV" +
            "                         " + BLUE + "│" + RESET);
        System.out.println(BLUE + "│   " + GREEN + "10." + RESET + "  Load Sample Data" +
            "                      " + BLUE + "│" + RESET);
        System.out.println(BLUE + "│   " + RED   + " 0." + RESET + "  Exit" +
            "                                  " + BLUE + "│" + RESET);
        System.out.println(BLUE +
            "│                                                   │" + RESET);
        System.out.println(BOLD + BLUE +
            "└───────────────────────────────────────────────────┘" + RESET);
    }

    /** Prints a horizontal divider. */
    public static void divider() {
        System.out.println(CYAN +
            "────────────────────────────────────────────────────────────────" + RESET);
    }

    /** Prints a section header. */
    public static void sectionHeader(String title) {
        System.out.println();
        divider();
        System.out.println(BOLD + MAGENTA + "  " + title + RESET);
        divider();
    }

    /** Prints the table header for transaction listings. */
    public static void printTableHeader() {
        System.out.println(BOLD +
            "┌──────────┬─────────┬────────────┬────────────────┬────────────┬────────────────────────┐" + RESET);
        System.out.printf(BOLD +
            "│ %-8s │ %-7s │ %10s │ %-14s │ %-10s │ %-22s │%n" + RESET,
            "ID", "Type", "Amount(₹)", "Category", "Date", "Description");
        System.out.println(BOLD +
            "├──────────┼─────────┼────────────┼────────────────┼────────────┼────────────────────────┤" + RESET);
    }

    /** Prints the table footer. */
    public static void printTableFooter() {
        System.out.println(BOLD +
            "└──────────┴─────────┴────────────┴────────────────┴────────────┴────────────────────────┘" + RESET);
    }

    /** Prints a success message. */
    public static void success(String msg) {
        System.out.println(GREEN + "  ✔ " + msg + RESET);
    }

    /** Prints an error message. */
    public static void error(String msg) {
        System.out.println(RED + "  ✖ " + msg + RESET);
    }

    /** Prints a warning message. */
    public static void warn(String msg) {
        System.out.println(YELLOW + "  ⚠ " + msg + RESET);
    }

    /** Prints an info message. */
    public static void info(String msg) {
        System.out.println(CYAN + "  ℹ " + msg + RESET);
    }
}
