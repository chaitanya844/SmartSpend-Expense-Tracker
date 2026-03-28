/**
 * ============================================================
 * Smart Expense Tracker — DateUtils Utility
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package utils;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

/**
 * Date-related helper methods used across the application.
 */
public final class DateUtils {

    public static final DateTimeFormatter MONTH_FMT = DateTimeFormatter.ofPattern("MMMM yyyy");
    public static final DateTimeFormatter DATE_FMT  = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private DateUtils() { /* utility class */ }

    /** Returns true if the date falls within the given year-month. */
    public static boolean isInMonth(LocalDate date, YearMonth ym) {
        return YearMonth.from(date).equals(ym);
    }

    /** Returns a pretty month-year label, e.g. "March 2026". */
    public static String monthLabel(YearMonth ym) {
        return ym.atDay(1).format(MONTH_FMT);
    }

    /** Returns the current year-month. */
    public static YearMonth currentMonth() {
        return YearMonth.now();
    }
}
