# Smart Expense Tracker — Project Report

---

## Cover Page

| | |
|---|---|
| **Project Title** | Smart Expense Tracker with Analytics |
| **Student Name** | Chaitanya Raj |
| **Registration No.** | 24BHI10090 |
| **Faculty** | Kamlesh Chandravanshi |
| **Course** | Java Programming — Bring Your Own Project (BYOP) |
| **Date** | March 2026 |

---

## Abstract

The **Smart Expense Tracker** is a Java-based command-line application designed to help individuals—particularly students—track their daily income and expenses with precision. Unlike simplistic calculators, this application provides comprehensive analytics including monthly summaries, category-wise spending distributions with visual progress bars, budget management with over-spending alerts, and persistent data storage using CSV files. The project demonstrates mastery of Object-Oriented Programming principles including inheritance hierarchies, polymorphism through method overriding, encapsulation, and abstraction. It also showcases proficiency in Java Collections, file I/O, custom exception handling, and clean software architecture with proper separation of concerns across models, services, utilities, and exception layers.

---

## 1. Introduction

Personal finance management is a critical life skill, yet most individuals—especially students—lack access to simple, offline tools that help them understand their spending patterns. While mobile apps and web platforms exist, they often require internet connectivity, account creation, and come with privacy concerns.

This project addresses the gap by providing a **lightweight, offline, terminal-based expense tracker** that can run on any system with a Java Runtime Environment. The application combines the simplicity of a CLI interface with the analytical depth of a full-fledged finance tool.

The Smart Expense Tracker allows users to:
- Record income and expense transactions with categorisation
- View, search, filter, and sort their financial data
- Generate monthly summaries and category-wise reports
- Set and monitor monthly budgets per spending category
- Persist all data automatically between sessions
- Export data to CSV for external analysis

---

## 2. Problem Statement

Students and young professionals often struggle with tracking their expenses. Common challenges include:

1. **Lack of awareness** — Not knowing where money is being spent
2. **No budget discipline** — Overspending in discretionary categories without realising it
3. **Data fragmentation** — Expenses noted in different places (notes, messages, memory)
4. **Privacy concerns** — Reluctance to use cloud-based apps for financial data
5. **Complexity** — Existing tools are often over-engineered for simple use cases

There is a need for a **simple, offline, private, and insightful** expense tracking tool that works without dependencies and runs on any platform.

---

## 3. Objectives

The primary objectives of this project are:

1. **Build a functional expense tracker** with complete CRUD operations
2. **Demonstrate OOP mastery** using inheritance, polymorphism, encapsulation, and abstraction
3. **Implement data persistence** so data survives between application sessions
4. **Provide meaningful analytics** — monthly summaries, category breakdowns, budget tracking
5. **Create a professional CLI** with formatted tables, colour-coded output, and intuitive menus
6. **Handle errors gracefully** using custom exceptions and input validation
7. **Follow clean architecture** with clear separation between models, services, and utilities

---

## 4. Methodology

### 4.1 Development Approach
The project was developed using an **iterative, layered** approach:

1. **Requirements Analysis** — Identified core features and "wow factor" additions
2. **Architecture Design** — Defined package structure and class responsibilities
3. **Model Layer** — Built domain objects (Transaction, Expense, Income, Budget, Category)
4. **Service Layer** — Implemented business logic (CRUD, analytics, file I/O)
5. **Utility Layer** — Created reusable helpers (input validation, formatting, date utilities)
6. **UI Layer** — Built the menu-driven CLI controller
7. **Testing & Polish** — Added sample data, edge-case handling, and visual refinements

### 4.2 Technology Stack

| Component | Technology |
|-----------|-----------|
| Language | Java 17+ |
| Collections | ArrayList, HashMap, LinkedHashMap |
| File I/O | BufferedReader, PrintWriter, ObjectOutputStream |
| Date/Time | java.time (LocalDate, YearMonth) |
| UI | ANSI escape codes for terminal formatting |
| Build | javac (no external dependencies) |

### 4.3 OOP Concepts Applied

| Concept | Implementation |
|---------|---------------|
| **Encapsulation** | All model fields are `private` with `public` getters |
| **Inheritance** | `Transaction` (abstract) → `Expense`, `Income` |
| **Polymorphism** | `getType()` and `getSignedAmount()` overridden in subclasses |
| **Abstraction** | `Transaction` is abstract; cannot be instantiated directly |
| **Interfaces** | `Serializable` for persistence, `Comparable<Transaction>` for sorting |

---

## 5. System Design

### 5.1 Architecture Overview

The application follows a **layered architecture** with four distinct packages:

```
┌─────────────────────────────────────────────┐
│                  main/                       │
│           ExpenseTrackerApp                  │  ← UI / Controller
├─────────────────────────────────────────────┤
│               services/                      │
│  TransactionService  BudgetService           │  ← Business Logic
│  FileStorageService  SampleDataLoader        │
├─────────────────────────────────────────────┤
│                models/                       │
│  Transaction (abstract)  Expense  Income     │  ← Domain Objects
│  Category (enum)         Budget              │
├─────────────────────────────────────────────┤
│            utils/ + exceptions/              │
│  ConsoleUI  InputValidator  DateUtils        │  ← Cross-cutting
│  InvalidAmountException  DataPersistence...  │
└─────────────────────────────────────────────┘
```

### 5.2 Class Descriptions

#### Models Package

| Class | Role |
|-------|------|
| `Transaction` | Abstract base class with common fields (id, amount, description, date, category). Implements `Serializable` and `Comparable`. |
| `Expense` | Concrete subclass representing a money-out transaction. Overrides `getType()` → "EXPENSE" and `getSignedAmount()` → negative. |
| `Income` | Concrete subclass representing a money-in transaction. Overrides `getType()` → "INCOME" and `getSignedAmount()` → positive. |
| `Category` | Enum with 10 categories, each with an emoji label. Provides `fromIndex()` and `printMenu()` helpers. |
| `Budget` | Encapsulates a spending limit for a category. Provides a `progressBar()` method for visual feedback. |

#### Services Package

| Class | Role |
|-------|------|
| `TransactionService` | Core business logic: CRUD, search, filter, sort, and all analytics calculations. |
| `BudgetService` | Manages budget limits per category and over-budget detection. |
| `FileStorageService` | Handles all file I/O: CSV for transactions, Java serialization for budgets. |
| `SampleDataLoader` | Generates 15 realistic sample transactions for demonstration. |

#### Utils Package

| Class | Role |
|-------|------|
| `ConsoleUI` | ANSI colour codes, banner, menu, table formatting, success/error/warning message helpers. |
| `InputValidator` | Validates amounts, dates, descriptions, and menu choices. Throws appropriate exceptions. |
| `DateUtils` | Date formatting and month-based filtering utilities. |

#### Exceptions Package

| Class | Role |
|-------|------|
| `InvalidAmountException` | Thrown when a monetary amount is zero, negative, or unreasonably large. |
| `DuplicateTransactionException` | Thrown when a duplicate transaction ID is detected. |
| `DataPersistenceException` | Wraps I/O errors during save/load operations. |

### 5.3 Inheritance Hierarchy

```
                    «interface»           «interface»
                    Serializable          Comparable<Transaction>
                         │                      │
                         └──────┬────────────────┘
                                │
                       ┌────────┴────────┐
                       │   Transaction   │  (abstract)
                       │   ─ id          │
                       │   ─ amount      │
                       │   ─ description │
                       │   ─ date        │
                       │   ─ category    │
                       └────────┬────────┘
                                │
                    ┌───────────┼───────────┐
                    │                       │
             ┌──────┴──────┐        ┌───────┴─────┐
             │   Expense   │        │   Income    │
             │             │        │             │
             │ getType()   │        │ getType()   │
             │ → "EXPENSE" │        │ → "INCOME"  │
             │             │        │             │
             │ getSigned   │        │ getSigned   │
             │ Amount()    │        │ Amount()    │
             │ → -amount   │        │ → +amount   │
             └─────────────┘        └─────────────┘
```

---

## 6. Features

### 6.1 Transaction Management
- Add new expenses and income with amount, description, date, and category
- View all transactions in a formatted, colour-coded table
- Sort by date (newest first) or amount (highest first)
- Delete transactions with confirmation prompt

### 6.2 Search & Filter
- Search by keyword in description (case-insensitive)
- Filter by category, type (expense/income), or date range
- Results displayed in the same formatted table

### 6.3 Analytics & Reporting
- **Monthly Summary**: Total income, expenses, net balance, savings rate
- **Category-wise Report**: Visual bar chart with percentage distribution
- **Largest Expense**: Identifies the single biggest expense
- **Average Daily Spending**: 30-day rolling average

### 6.4 Budget Management
- Set monthly spending limits per category
- Visual progress bars: `[████████░░░░░░] 62.5%`
- Automatic warnings when spending approaches or exceeds budget
- Real-time budget status in category reports

### 6.5 Data Persistence
- **Auto-save**: Every modification is immediately saved to disk
- **CSV Format**: Human-readable `transactions.csv` file
- **Binary Budgets**: Java serialization for budget objects
- **CSV Export**: Export data for use in spreadsheet applications

### 6.6 User Experience
- ANSI coloured output with emojis
- Professional table formatting with box-drawing characters
- Clear success (✔), error (✖), warning (⚠), and info (ℹ) messages
- Input validation preventing crashes from bad data

---

## 7. Challenges Faced

1. **CSV Parsing with Commas** — Descriptions containing commas could break CSV parsing. Solved by sanitising commas in descriptions to semicolons during validation.

2. **ANSI Colour Compatibility** — Not all terminals support ANSI escape codes. Mitigated by using codes that work on modern terminals (Windows Terminal, VS Code, macOS Terminal, most Linux terminals).

3. **Date Validation** — Users could enter future dates or invalid formats. Implemented strict validation rejecting future dates and non-conforming formats.

4. **Data Integrity** — Ensuring auto-save never corrupts existing data. Implemented complete file rewrites (not appends) to maintain consistency.

5. **Budget Alerts Timing** — Deciding when to show budget alerts. Chose to show them immediately after adding an expense to the relevant category.

---

## 8. Learning Outcomes

Through this project, the following concepts were reinforced and deepened:

1. **Object-Oriented Design** — Understanding when to use inheritance vs. composition, and how polymorphism enables extensible code.

2. **Clean Architecture** — The importance of separating concerns into layers (Model, Service, Utility, UI) for maintainability and testability.

3. **Custom Exceptions** — Creating domain-specific exceptions provides more meaningful error messages than generic Java exceptions.

4. **Java Collections Framework** — Practical use of `ArrayList`, `HashMap`, `LinkedHashMap`, and the `Collections` utility class for sorting and unmodifiable views.

5. **File I/O** — Both text-based (CSV with `BufferedReader`/`PrintWriter`) and binary (Java Object Serialization with `ObjectOutputStream`/`ObjectInputStream`).

6. **Java Streams API** — Using `stream()`, `filter()`, `mapToDouble()`, and `collect()` for concise data processing.

7. **Input Validation** — Defensive programming to prevent crashes and ensure data quality.

8. **CLI Design** — Creating a user-friendly command-line interface with formatted output, colour coding, and intuitive navigation.

---

## 9. Future Scope

1. **Database Backend** — Replace CSV files with SQLite or MySQL for better query performance and data integrity.

2. **Graphical User Interface** — Build a JavaFX or Swing GUI for a richer visual experience.

3. **Web Application** — Create a Spring Boot REST API with a React/Angular frontend.

4. **Multi-user Support** — Implement user authentication and per-user data isolation.

5. **Recurring Transactions** — Automatically add monthly rent, subscriptions, etc.

6. **Data Encryption** — Encrypt stored financial data for privacy.

7. **Cloud Synchronisation** — Backup and sync data across multiple devices.

8. **Graphical Charts** — Integrate JFreeChart for pie charts, bar graphs, and trend lines.

9. **Mobile Application** — Port to Android using Java for on-the-go expense tracking.

10. **AI-powered Insights** — Machine learning-based spending pattern analysis and anomaly detection.

---

## 10. Conclusion

The Smart Expense Tracker project successfully demonstrates the practical application of Object-Oriented Programming concepts in building a real-world, useful application. The project goes beyond basic CRUD operations by incorporating analytics, budget management, and data persistence — features that make it genuinely usable as a personal finance tool.

The layered architecture ensures the codebase is maintainable and extensible. The use of custom exceptions, input validation, and defensive programming demonstrates attention to software quality. The formatted CLI output with colour coding and visual elements shows consideration for user experience even in a terminal environment.

This project has been a valuable exercise in applying theoretical Java concepts to solve a practical problem, resulting in a tool that is both educationally demonstrative and functionally useful.

---

**Submitted by:**
**Chaitanya Raj** | 24BHI10090
Faculty: **Kamlesh Chandravanshi**

---
