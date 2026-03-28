/**
 * ============================================================
 * Smart Expense Tracker — Category Enum
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package models;

/**
 * Enumeration of expense categories with emoji labels
 * for a polished console-UI experience.
 */
public enum Category {

    FOOD("🍔 Food"),
    TRANSPORT("🚗 Transport"),
    ENTERTAINMENT("🎬 Entertainment"),
    UTILITIES("💡 Utilities"),
    HEALTH("🏥 Health"),
    EDUCATION("📚 Education"),
    SHOPPING("🛒 Shopping"),
    RENT("🏠 Rent"),
    SAVINGS("💰 Savings"),
    OTHER("📦 Other");

    private final String label;

    Category(String label) {
        this.label = label;
    }

    /** Pretty label for console output. */
    public String getLabel() {
        return label;
    }

    /**
     * Parses a category from its ordinal (1-based index shown in menus).
     *
     * @param index 1-based index
     * @return matching Category
     * @throws IllegalArgumentException if index is out of range
     */
    public static Category fromIndex(int index) {
        Category[] values = values();
        if (index < 1 || index > values.length) {
            throw new IllegalArgumentException("Invalid category index: " + index);
        }
        return values[index - 1];
    }

    /** Prints a numbered menu of all categories. */
    public static void printMenu() {
        Category[] values = values();
        for (int i = 0; i < values.length; i++) {
            System.out.printf("  [%2d] %s%n", i + 1, values[i].label);
        }
    }
}
