# 💸 Smart Expense Pattern Analyzer

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-Modular%20OOP-2E7D32?style=for-the-badge)
<<<<<<< HEAD
![Storage](https://img.shields.io/badge/Persistence-MySQL%20%2B%20JDBC-0288D1?style=for-the-badge)
![Institution](https://img.shields.io/badge/Chitkara%20University-B.E.%20CSE-6A1B9A?style=for-the-badge)

> **A robust, console-driven personal finance and expense intelligence engine built in Java.**  
> Designed to capture daily transactions, infer spending categories automatically from natural descriptions, enforce monthly budget thresholds with proactive multi-tier alerts, and persist structured financial state across sessions with MySQL database persistence through JDBC.
=======
![Storage](https://img.shields.io/badge/Persistence-Binary%20Serialization-0288D1?style=for-the-badge)
![Institution](https://img.shields.io/badge/Chitkara%20University-B.E.%20CSE-6A1B9A?style=for-the-badge)

> **A robust, console-driven personal finance and expense intelligence engine built in Java.**  
> Designed to capture daily transactions, infer spending categories automatically from natural descriptions, enforce monthly budget thresholds with proactive multi-tier alerts, and persist structured financial state across sessions without external database dependencies.
>>>>>>> 515776be0bd31af92ede389fb498957b1595d918

---

## 📋 Table of Contents

1. [Project Overview & Academic Context](#-project-overview--academic-context)
2. [Core Capabilities & Functional Breakdown](#-core-capabilities--functional-breakdown)
3. [System Architecture & Module Responsibilities](#-system-architecture--module-responsibilities)
<<<<<<< HEAD
4. [Data Persistence & MySQL/JDBC Storage Mechanism](#-data-persistence--file-storage-mechanism)
=======
4. [Data Persistence & File Storage Mechanism](#-data-persistence--file-storage-mechanism)
>>>>>>> 515776be0bd31af92ede389fb498957b1595d918
5. [Installation & Execution Guide](#-installation--execution-guide)
6. [Complete CLI Command Reference](#-complete-cli-command-reference)
7. [End-to-End Walkthrough & Sample Outputs](#-end-to-end-walkthrough--sample-outputs)
8. [Core Java Concepts & Design Patterns](#-core-java-concepts--design-patterns)
9. [Project Contributors](#-project-contributors)
10. [Future Enhancements Roadmap](#-future-enhancements-roadmap)

---

## 🎯 Project Overview & Academic Context

Managing personal finances manually often leads to untracked micro-expenses, delayed awareness of overspending, and fragmented records. **Smart Expense Pattern Analyzer** solves this through a self-contained Command-Line Interface (CLI) application that combines deterministic rule-based categorization with real-time budget governance.

- **Course:** Programming in Java (`25CSE0202`)
- **Program:** Bachelor of Engineering in Computer Science & Engineering (B.E. CSE — 3rd Semester)
- **Institution:** Chitkara University, Punjab
<<<<<<< HEAD
- **Language & Runtime:** 100% Core Java (`JDK 17+`, MySQL Connector/J runtime dependency)
=======
- **Language & Runtime:** 100% Core Java (`JDK 17+`, zero third-party runtime libraries required)
>>>>>>> 515776be0bd31af92ede389fb498957b1595d918

---

## ✨ Core Capabilities & Functional Breakdown

### 1. Full Lifecycle Expense Management (CRUD)
- **Create:** Log new expenses with automatic unique ID tracking, amount, date (`YYYY-MM-DD`), and free-text description.
- **Read:** Inspect the complete ledger of recorded transactions formatted cleanly in the console.
- **Update:** Modify existing expense fields (amount, category, date, or description) directly by targeting an Expense ID.
- **Delete:** Remove erroneous or duplicate entries safely while maintaining data consistency.

### 2. Intelligent Rule-Based Auto-Categorization
- Eliminates manual tagging overhead by parsing the user's expense description through `CategoryManager`.
- Maps keywords automatically into structured spending buckets (such as Food, Travel/Transport, Utilities, Shopping, Entertainment, Education, Healthcare, and Miscellaneous).

### 3. Multi-Dimensional Spending Analytics
- **Category-Wise Breakdown:** Aggregates total expenditure per category so users can immediately see where the majority of their funds go.
- **Extremes Detection:** Computes and isolates the single **Highest** and **Lowest** recorded expenses across the dataset.
- **Custom Date-Range Filtering:** Calculates exact cumulative spending between any user-defined start date and end date (`YYYY-MM-DD` to `YYYY-MM-DD`).

### 4. Flexible Sorting & Targeted Search
- **Chronological & Value Sorting:** Reorders records dynamically either by **Date** or by **Amount** using Java comparators/streams.
- **Instant Lookup:** Supports exact lookup by **Expense ID** as well as filtered multi-result queries by **Category**.

### 5. Periodic Financial Reporting
- **Monthly Reports:** Consolidates all transactions within a specific `YYYY-MM` period to evaluate month-over-month spending habits.
- **Yearly Reports:** Provides a macro-level annual expenditure overview across all recorded months.

### 6. Two-Tier Proactive Budget Governance
- Users can configure custom spending caps for any calendar month (`YYYY-MM`).
- **Soft Threshold Warning (≥ 80% & ≤ 100%):** Triggers an early heads-up alert when monthly spending crosses 80% of the allocated limit, giving the user time to course-correct.
- **Hard Over-Budget Alert (> 100%):** Fires a prominent `WARNING` displaying exact budget, actual spent, negative remaining balance, and the exact overage amount — evaluated both during **Budget Report** generation and **immediately upon adding a new expense**.

---

## 🏗️ System Architecture & Module Responsibilities

The codebase follows a **Separation of Concerns (SoC)** design, dividing data models, domain services, exception handling, and CLI presentation into 10 dedicated classes inside `src/`:

    Expense_analyzer/
    ├── src/
    │   ├── Main.java                     # Application entry point, interactive 17-option CLI loop & input validation
    │   ├── Expense.java                  # Serializable entity class representing a single expense record
    │   ├── CategoryManager.java          # Keyword-matching engine for automatic category inference
    │   ├── CategoryAnalysis.java         # Aggregation service computing category-level totals & distributions
    │   ├── ExpenseAnalyzer.java          # Statistical helper identifying minimum & maximum expense records
    │   ├── SortingSearching.java         # Comparator-based sorting (date/amount) & ID/category search utilities
    │   ├── MonthlyYearlyReports.java     # Temporal grouping engine for monthly (YYYY-MM) and yearly summaries
    │   ├── BudgetService.java            # Monthly budget registry, 80%/100% threshold evaluator & alert engine
    │   ├── DateFilterService.java        # Inclusive date-boundary filtering & range summation logic
    │   └── BudgetExceededException.java  # Custom domain exception representing monthly budget limit breaches
<<<<<<< HEAD
    ├── MySQL expenses table               # Persistent expense records
    ├── MySQL monthly_budgets table        # Persistent monthly budget records
=======
    ├── expenses.dat                      # Auto-generated binary store for serialized Expense objects
    ├── budgets.dat                       # Auto-generated binary store for monthly budget mappings
>>>>>>> 515776be0bd31af92ede389fb498957b1595d918
    └── SmartExpensePatternAnalyzer.iml   # IntelliJ IDEA module configuration file

### Detailed Class Specifications

| Class Name | Layer | Primary Responsibility |
| :--- | :--- | :--- |
| **`Main`** | Presentation / Controller | Renders the 17-option interactive menu, parses `Scanner` inputs, enforces date/month formats, and delegates operations to service classes. |
| **`Expense`** | Domain Model | Implements `Serializable`; encapsulates `id`, `amount`, `category`, `date` (`LocalDate`), and `description` with getters, setters, and formatted `toString()`. |
| **`CategoryManager`** | Business Logic | Evaluates lowercase tokens in expense descriptions against predefined keyword rules to assign accurate categories automatically. |
| **`CategoryAnalysis`** | Analytics Service | Iterates/streams over the expense collection to sum amounts grouped by category. |
| **`ExpenseAnalyzer`** | Analytics Service | Performs min/max comparisons across recorded expenses to surface peak and minimal spending events. |
| **`SortingSearching`** | Query Service | Handles chronological sorting, amount-based sorting, unique ID lookup, and case-insensitive category filtering. |
| **`MonthlyYearlyReports`** | Reporting Service | Filters transactions by `YearMonth` and `Year` using `java.time` to produce structured periodic summaries. |
| **`BudgetService`** | Governance Service | Manages `Map<String, Double>` budgets per `YYYY-MM`, computes utilization percentages, and triggers 80% / 100% alerts. |
| **`DateFilterService`** | Query Service | Validates inclusive start/end `LocalDate` bounds and sums all qualifying expenses within the window. |
| **`BudgetExceededException`** | Exception Handling | Custom `Exception` subclass thrown or handled when monthly expenditures surpass configured budget thresholds. |

---

<<<<<<< HEAD
## 💾 Data Persistence & MySQL/JDBC Storage Mechanism
=======
## 💾 Data Persistence & File Storage Mechanism
>>>>>>> 515776be0bd31af92ede389fb498957b1595d918

Instead of requiring a heavy external SQL database setup, the application uses **Java Object Serialization** (`ObjectOutputStream` & `ObjectInputStream`) for seamless local state persistence:

1. **`expenses.dat`:** Stores the serialized `List<Expense>` containing every transaction ever added or modified.
2. **`budgets.dat`:** Stores the serialized `Map<String, Double>` mapping `YYYY-MM` keys to user-defined budget limits.
3. **Lifecycle Behavior:**
   - On startup, the application automatically checks for `expenses.dat` and `budgets.dat` in the current working directory and loads prior state into memory.
   - Whenever expenses or budgets are added, updated, or deleted, changes are flushed back to disk so zero data is lost upon exiting.

---

## 🚀 Installation & Execution Guide

### Prerequisites
- **Java Development Kit (JDK):** Version **17** or higher (`java -version` to verify).
- **Terminal / Command Prompt** or any Java IDE (IntelliJ IDEA, Eclipse, VS Code).

### Step-by-Step Setup

1. **Clone the Repository**

       git clone https://github.com/arshiarora00-web/Expense_analyzer.git
       cd Expense_analyzer

2. **Compile All Source Files**
   Compile the `.java` files inside `src/` into a dedicated `out/` directory:

       javac -d out src/*.java

3. **Run the Application**
   Execute the compiled `Main` class from the root directory:

       java -cp out Main

> **Important Note:** Always run `java -cp out Main` from the project root directory (`Expense_analyzer/`) so that `expenses.dat` and `budgets.dat` are read from and written to a consistent location.

---

## 🖥️ Complete CLI Command Reference

*Input Formatting Rules:*
- **Full Dates:** Must follow ISO format `YYYY-MM-DD` (e.g., `2026-11-15`).
- **Budget / Report Months:** Must follow `YYYY-MM` (e.g., `2026-11`).

| Option | Command Name | Description & Behavior |
| :---: | :--- | :--- |
| **`1`** | **Add New Expense** | Prompts for amount, date, and description; auto-assigns category, saves to disk, and checks monthly budget thresholds immediately. |
| **`2`** | **View All Expenses** | Displays a complete tabular/formatted list of all persisted expenses. |
| **`3`** | **Update Expense** | Looks up a transaction by Expense ID and allows updating its details. |
| **`4`** | **Delete Expense** | Removes an expense permanently by Expense ID and updates `expenses.dat`. |
| **`5`** | **Category-wise Spending Analysis** | Displays total expenditure broken down by every active category. |
| **`6`** | **Highest Expense** | Identifies and prints full details of the single largest expense recorded. |
| **`7`** | **Lowest Expense** | Identifies and prints full details of the single smallest expense recorded. |
| **`8`** | **Sort Expenses by Date** | Displays expenses ordered chronologically by transaction date. |
| **`9`** | **Sort Expenses by Amount** | Displays expenses ordered by monetary value. |
| **`10`** | **Monthly Report** | Prompts for `YYYY-MM` and prints all expenses and total spending for that month. |
| **`11`** | **Search Expense by ID** | Retrieves and displays a single expense matching the entered numeric ID. |
| **`12`** | **Search Expenses by Category** | Filters and lists all expenses belonging to a specified category name. |
| **`13`** | **Yearly Report** | Prompts for a 4-digit year (`YYYY`) and summarizes annual spending. |
| **`14`** | **Set Monthly Budget** | Assigns or updates the spending cap for a specific `YYYY-MM` month in `budgets.dat`. |
| **`15`** | **Budget Report** | Evaluates total spent vs. budget for `YYYY-MM`, showing remaining balance, % used, and threshold warnings. |
| **`16`** | **Total Expenses for Date Range** | Prompts for start date and end date (`YYYY-MM-DD`) and computes total expenditure in that window. |
| **`17`** | **Exit** | Safely terminates the CLI session after ensuring all records are persisted. |

---

## 💡 End-to-End Walkthrough & Sample Outputs

### Scenario A: Budget Exceeded Alert (`> 100%`)

    Enter your choice: 15
    Enter month (YYYY-MM): 2026-11

    ===== Budget Report: 2026-11 =====
    Budget    : 5000.00
    Spent     : 6000.00 (120.0%)
    Remaining : -1000.00
    WARNING: Budget exceeded! Budget: 5000.00, Spent: 6000.00, Over by: 1000.00

### Scenario B: Proactive Soft Heads-Up (`80% – 100%`)
When monthly expenses reach between **80%** and **100%** of the defined monthly budget (for example, ₹4,250 spent out of a ₹5,000 budget = `85.0%`), the system triggers a gentler early warning instead of a breach error—helping users adjust spending before crossing the limit.

---

## 🛠️ Core Java Concepts & Design Patterns

- **Object-Oriented Design & Encapsulation:** Clean separation between entity state (`Expense`) and stateless/stateful service components (`BudgetService`, `CategoryAnalysis`, `DateFilterService`).
- **Java Collections & Streams API:** Uses `ArrayList`, `HashMap`, and functional Stream pipelines (`filter`, `mapToDouble`, `groupingBy`, `sorted`) for concise data aggregation.
- **`java.time` Modern Date/Time API:** Uses `LocalDate`, `YearMonth`, and `DateTimeParseException` for safe, timezone-independent date arithmetic and validation.
- **Binary I/O & Object Serialization:** Implements `java.io.Serializable` with `ObjectInputStream`/`ObjectOutputStream` for lightweight zero-config persistence.
- **Custom Exception Architecture:** Defines `BudgetExceededException` to model domain-specific financial constraint violations cleanly alongside input validation handlers.

---

## 👥 Project Contributors

| Team Member | University Roll No. | GitHub Profile |
| :--- | :---: | :--- |
| **Arshia Arora** | `2510990441` | [@arshiarora00-web](https://github.com/arshiarora00-web) |
| **Sanchi** | `2510990450` | [@sanchig711-ship-it](https://github.com/sanchig711-ship-it) |
| **Sakshi** | `2510990133` | [@sakshi0133](https://github.com/sakshi0133) |
| **Vrinda** | `2510990187` | [@vrinda8331-prog](https://github.com/vrinda8331-prog) |

---

## 🔮 Future Enhancements Roadmap

- [ ] **Desktop Graphical Interface:** Migrate from CLI to a rich desktop UI using **JavaFX** or **Swing**.
- [ ] **Data Visualization & Charts:** Integrate bar charts and pie charts for category distributions and monthly spending trends.
- [ ] **CSV / PDF Statement Export:** Allow users to export monthly and yearly financial reports into shareable `.csv` or `.pdf` files.
- [ ] **Predictive Spend Forecasting:** Implement moving-average or regression-based estimation to predict next month's expected expenditure.
- [ ] **Multi-User Authentication:** Add password-protected user profiles with isolated `.dat` storage per user.

---

<p align="center">
  <i>Developed for Academic Evaluation — Department of Computer Science & Engineering, Chitkara University.</i>
</p>
