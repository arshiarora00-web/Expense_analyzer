import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/** Central JDBC connection and schema initialization for MySQL. */
public final class DatabaseConnection {
    private static final String URL = System.getenv().getOrDefault(
            "EXPENSE_DB_URL", "jdbc:mysql://localhost:3306/smart_expense_analyzer?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC");
    private static final String USER = System.getenv().getOrDefault("EXPENSE_DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("EXPENSE_DB_PASSWORD", "Sakshi@25800");

    private DatabaseConnection() { }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initializeDatabase() throws SQLException {
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS expenses (" +
                    "id INT PRIMARY KEY, description VARCHAR(255) NOT NULL, " +
                    "amount DECIMAL(12,2) NOT NULL, expense_date DATE NOT NULL, " +
                    "category VARCHAR(100) NOT NULL)");
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS monthly_budgets (" +
                    "budget_month CHAR(7) PRIMARY KEY, amount DECIMAL(12,2) NOT NULL)");
        }
    }
}
