# 💸 Smart Expense Tracker

> A feature-rich, menu-driven CLI application for tracking personal income and expenses with real-time analytics, budget management, and data persistence.

---

## 👤 Student Details

| Field               | Value                    |
|---------------------|--------------------------|
| **Name**            | Chaitanya Raj            |
| **Registration No** | 24BHI10090               |
| **Faculty**         | Kamlesh Chandravanshi    |
| **Course**          | Java Programming (BYOP)  |

---

## 📖 About

Smart Expense Tracker is a Java-based personal finance management tool designed for students and young professionals. It goes beyond simple CRUD operations by offering **analytics dashboards, budget alerts with visual progress bars, multi-criteria search, and CSV export** — making it a practical, real-world application.

---

## ✨ Features

### Core Functionality
- ✅ **Add Expenses & Income** — Track every rupee with category tagging
- ✅ **View Transactions** — Sortable tables with colour-coded output
- ✅ **Delete Transactions** — Safe deletion with confirmation prompts
- ✅ **Search & Filter** — By keyword, category, type, or date range

### Analytics & Reports
- 📊 **Monthly Summary** — Income, expenses, net balance, savings rate
- 📈 **Category-wise Report** — Visual bar charts in the terminal
- 🏆 **Largest Expense Tracking** — Know where your money goes
- 📉 **Average Daily Spending** — 30-day rolling average

### Budget Management
- 💰 **Set Monthly Budgets** — Per-category spending limits
- ⚠️ **Over-budget Alerts** — Real-time warnings with progress bars
- 📊 **Budget Progress Bars** — Visual `[████░░░░░░]` indicators

### Data & Persistence
- 💾 **Auto-save** — Data saved automatically after every operation
- 📂 **CSV Storage** — Human-readable transaction file
- 📤 **CSV Export** — Export reports for use in Excel/Sheets
- 🧪 **Sample Data Loader** — 15 realistic transactions for demo

### Quality & UX
- 🎨 **ANSI Coloured Output** — Professional terminal aesthetics
- ✔️ **Input Validation** — Amount, date, and description checks
- ⚡ **Custom Exceptions** — `InvalidAmountException`, `DuplicateTransactionException`, `DataPersistenceException`
- 🧹 **Clean Architecture** — Models / Services / Utils / Exceptions separation

---

## 🏗️ Project Structure

```
SmartExpenseTracker/
├── src/
│   ├── main/
│   │   └── ExpenseTrackerApp.java       # Entry point & CLI controller
│   ├── models/
│   │   ├── Transaction.java             # Abstract base class
│   │   ├── Expense.java                 # Expense subclass
│   │   ├── Income.java                  # Income subclass
│   │   ├── Category.java                # Enum with emoji labels
│   │   └── Budget.java                  # Budget model with progress bar
│   ├── services/
│   │   ├── TransactionService.java      # CRUD + analytics logic
│   │   ├── BudgetService.java           # Budget management
│   │   ├── FileStorageService.java      # CSV & serialization I/O
│   │   └── SampleDataLoader.java        # Demo data generator
│   ├── utils/
│   │   ├── ConsoleUI.java               # ANSI formatting, menus, tables
│   │   ├── InputValidator.java          # Centralised input validation
│   │   └── DateUtils.java               # Date helper methods
│   └── exceptions/
│       ├── InvalidAmountException.java  # Custom: bad amounts
│       ├── DuplicateTransactionException.java  # Custom: duplicate IDs
│       └── DataPersistenceException.java       # Custom: file I/O errors
├── data/                                # Auto-created at runtime
│   ├── transactions.csv                 # Persisted transactions
│   └── budgets.dat                      # Serialized budget data
└── README.md
```

---

## 🚀 How to Run

### Prerequisites
- Java JDK 17 or higher
- Terminal with UTF-8 and ANSI colour support (Windows Terminal, VS Code terminal, etc.)

### Compile
```bash
cd SmartExpenseTracker
javac -d out src/exceptions/*.java src/models/*.java src/utils/*.java src/services/*.java src/main/*.java
```

### Run
```bash
java -cp out main.ExpenseTrackerApp
```

### Quick Start
1. Choose **Option 10** to load sample data
2. Choose **Option 3** to view all transactions
3. Choose **Option 6** to see monthly analytics
4. Choose **Option 8** to set budgets
5. Choose **Option 7** to see category-wise report with budget bars

---

## 🖥️ Example Usage

```
╔══════════════════════════════════════════════════════════════╗
║              💸  SMART EXPENSE TRACKER  💸                 ║
║          Track · Analyse · Save · Stay in Budget           ║
╚══════════════════════════════════════════════════════════════╝

┌──────────────── MAIN MENU ────────────────────┐
│   1.  Add Expense                             │
│   2.  Add Income                              │
│   3.  View All Transactions                   │
│   ...                                         │
│   0.  Exit                                    │
└───────────────────────────────────────────────┘

  ▶ Enter your choice: 6

────────────────────────────────────────────────
  📅 March 2026

  💵 Total Income:    ₹31,500.00
  💸 Total Expenses:  ₹15,649.00
  ────────────────────────
  📊 Net Balance:     ₹15,851.00

  🏆 Largest expense: [A1B2C3D4] EXPENSE | ₹8,000.00 | 🏠 Rent
  📈 Avg daily spending (30d): ₹521.63
  💰 Savings rate: 50.3%
```

---

## 🔮 Future Improvements

- 🗄️ **Database Integration** — Migrate from CSV to SQLite or MySQL
- 🌐 **GUI / Web Interface** — JavaFX or Spring Boot web frontend
- 📱 **Multi-user Support** — Login and per-user data isolation
- 📊 **Graphical Charts** — JFreeChart for visual analytics
- 🔐 **Data Encryption** — Secure sensitive financial data at rest
- 🔄 **Recurring Transactions** — Auto-add monthly rent, subscriptions
- ☁️ **Cloud Sync** — Backup and sync across devices

---

## 📄 License

This project was developed as an academic assignment (BYOP — Bring Your Own Project) for Java Programming coursework.

**© 2026 Chaitanya Raj (24BHI10090)**
