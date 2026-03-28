/**
 * ============================================================
 * Smart Expense Tracker — FileStorageService
 * ============================================================
 * Student : Chaitanya Raj
 * Reg. No : 24BHI10090
 * Faculty : Kamlesh Chandravanshi
 * ============================================================
 */
package services;

import exceptions.DataPersistenceException;
import models.*;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

/**
 * Handles all file I/O for transactions and budgets.
 * Uses CSV format for human-readable persistence and
 * Java serialization for budget objects.
 *
 * Separation of concerns: the rest of the app never touches
 * file I/O directly.
 */
public class FileStorageService {

    private static final String DATA_DIR           = "data";
    private static final String TRANSACTIONS_FILE  = DATA_DIR + File.separator + "transactions.csv";
    private static final String BUDGETS_FILE       = DATA_DIR + File.separator + "budgets.dat";
    private static final String CSV_HEADER         = "ID,Type,Amount,Category,Date,Description";

    public FileStorageService() {
        // Ensure data directory exists
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
        } catch (IOException e) {
            System.err.println("Warning: Could not create data directory — " + e.getMessage());
        }
    }

    // ═══════════════════════════════════════════════════════
    //  TRANSACTIONS (CSV)
    // ═══════════════════════════════════════════════════════

    /**
     * Saves all transactions to CSV.
     *
     * @param transactions list to persist
     * @throws DataPersistenceException on I/O failure
     */
    public void saveTransactions(List<Transaction> transactions) throws DataPersistenceException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(TRANSACTIONS_FILE))) {
            pw.println(CSV_HEADER);
            for (Transaction t : transactions) {
                pw.println(t.toCsv());
            }
        } catch (IOException e) {
            throw new DataPersistenceException("Failed to save transactions.", e);
        }
    }

    /**
     * Loads transactions from CSV.
     *
     * @return list of Transaction objects (may be empty)
     * @throws DataPersistenceException on I/O or parse failure
     */
    public List<Transaction> loadTransactions() throws DataPersistenceException {
        List<Transaction> list = new ArrayList<>();
        Path path = Paths.get(TRANSACTIONS_FILE);
        if (!Files.exists(path)) {
            return list; // first run — no data yet
        }

        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                try {
                    list.add(parseCsvLine(line));
                } catch (Exception e) {
                    System.err.println("Skipping malformed line: " + line);
                }
            }
        } catch (IOException e) {
            throw new DataPersistenceException("Failed to load transactions.", e);
        }
        return list;
    }

    /**
     * Parses a single CSV line into a Transaction object.
     * Format: ID,TYPE,AMOUNT,CATEGORY,DATE,DESCRIPTION
     */
    private Transaction parseCsvLine(String line) {
        String[] parts = line.split(",", 6);
        if (parts.length < 6) {
            throw new IllegalArgumentException("Incomplete CSV record.");
        }

        String   type     = parts[1].trim();
        double   amount   = Double.parseDouble(parts[2].trim());
        Category category = Category.valueOf(parts[3].trim());
        LocalDate date    = LocalDate.parse(parts[4].trim());
        String   desc     = parts[5].trim();

        if ("INCOME".equalsIgnoreCase(type)) {
            return new Income(amount, desc, date, category);
        } else {
            return new Expense(amount, desc, date, category);
        }
    }

    // ═══════════════════════════════════════════════════════
    //  BUDGETS (Java Serialization)
    // ═══════════════════════════════════════════════════════

    /**
     * Saves budget map to a binary file using Java serialization.
     *
     * @param budgets map of category → budget
     * @throws DataPersistenceException on I/O failure
     */
    @SuppressWarnings("unchecked")
    public void saveBudgets(Map<Category, Budget> budgets) throws DataPersistenceException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(BUDGETS_FILE))) {
            oos.writeObject(new HashMap<>(budgets));
        } catch (IOException e) {
            throw new DataPersistenceException("Failed to save budgets.", e);
        }
    }

    /**
     * Loads budget map from binary file.
     *
     * @return map of category → budget (may be empty)
     * @throws DataPersistenceException on I/O failure
     */
    @SuppressWarnings("unchecked")
    public Map<Category, Budget> loadBudgets() throws DataPersistenceException {
        Path path = Paths.get(BUDGETS_FILE);
        if (!Files.exists(path)) {
            return new HashMap<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(BUDGETS_FILE))) {
            return (Map<Category, Budget>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new DataPersistenceException("Failed to load budgets.", e);
        }
    }

    // ═══════════════════════════════════════════════════════
    //  CSV EXPORT
    // ═══════════════════════════════════════════════════════

    /**
     * Exports transactions to a user-specified CSV file.
     *
     * @param transactions list to export
     * @param filePath     target file path
     * @throws DataPersistenceException on I/O failure
     */
    public void exportToCsv(List<Transaction> transactions, String filePath)
            throws DataPersistenceException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            pw.println(CSV_HEADER);
            for (Transaction t : transactions) {
                pw.println(t.toCsv());
            }
        } catch (IOException e) {
            throw new DataPersistenceException("Failed to export CSV.", e);
        }
    }
}
