# JDBC + MySQL setup

1. Install/start MySQL Server and make sure it is listening on localhost:3306.
2. Run `schema.sql` in MySQL Workbench (or MySQL CLI). It creates `smart_expense_analyzer`, `expenses`, and `monthly_budgets`.
3. Set the connection credentials before launching:
   - Windows CMD: `set EXPENSE_DB_USER=root` and `set EXPENSE_DB_PASSWORD=your_mysql_password`
   - PowerShell: `$env:EXPENSE_DB_USER="root"` and `$env:EXPENSE_DB_PASSWORD="your_mysql_password"`
   - Optional URL override: `EXPENSE_DB_URL` (default: localhost:3306/smart_expense_analyzer)
4. Open this folder as a Maven project in IntelliJ and allow Maven to download MySQL Connector/J. Or run `mvn package`.
5. Run `Main`. On startup it creates the tables if needed and loads expenses from MySQL.

The project now uses JDBC (`Connection`, `PreparedStatement`, and `ResultSet`) for expense and monthly-budget persistence. Existing `expenses.dat` / `budgets.dat` files are not automatically imported; use the old version once to view/export their data, or add a migration step if required.
