import java.sql.*;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

public class BudgetService {
    private static final double WARNING_THRESHOLD = 0.80;

    public BudgetService() { }

    public void setMonthlyBudget(YearMonth month, double amount) {
        if (month == null) throw new IllegalArgumentException("Month cannot be empty.");
        if (amount <= 0 || !Double.isFinite(amount)) throw new IllegalArgumentException("Budget must be a valid positive amount.");
        String sql = "INSERT INTO monthly_budgets(budget_month, amount) VALUES(?,?) " +
                "ON DUPLICATE KEY UPDATE amount=VALUES(amount)";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, month.toString());
            ps.setDouble(2, amount);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Could not save budget: " + ex.getMessage());
        }
    }

    public Optional<Double> getBudget(YearMonth month) {
        String sql = "SELECT amount FROM monthly_budgets WHERE budget_month=?";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, month.toString());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(rs.getDouble("amount"));
            }
        } catch (SQLException ex) {
            System.out.println("Could not read budget: " + ex.getMessage());
        }
        return Optional.empty();
    }

    public double getMonthlySpending(List<Expense> expenses, YearMonth month) {
        if (expenses == null || month == null) return 0;
        return expenses.stream().filter(e -> e != null && e.date != null && YearMonth.from(e.date).equals(month))
                .mapToDouble(e -> e.amount).sum();
    }

    public double getRemainingBudget(List<Expense> expenses, YearMonth month) {
        return getBudget(month).orElse(0.0) - getMonthlySpending(expenses, month);
    }

    public void checkBudget(List<Expense> expenses, YearMonth month) throws BudgetExceededException {
        Optional<Double> budget = getBudget(month);
        if (budget.isEmpty()) return;
        double spent = getMonthlySpending(expenses, month);
        if (spent > budget.get()) throw new BudgetExceededException(budget.get(), spent);
    }

    public void printBudgetReport(List<Expense> expenses, YearMonth month) {
        Optional<Double> found = getBudget(month);
        if (found.isEmpty()) {
            System.out.println("No budget set for " + month);
            System.out.println("Please set a budget first.");
            return;
        }
        double budget = found.get();
        double spent = getMonthlySpending(expenses, month);
        double remaining = budget - spent;
        System.out.println("\n===== Budget Report: " + month + " =====");
        System.out.printf("Budget    : Rs. %.2f%n", budget);
        System.out.printf("Spent     : Rs. %.2f (%.1f%%)%n", spent, (spent / budget) * 100);
        System.out.printf("Remaining : Rs. %.2f%n", remaining);
        try {
            checkBudget(expenses, month);
            System.out.println(spent >= budget * WARNING_THRESHOLD
                    ? "WARNING: You have used more than 80% of your budget!" : "Status: Within budget.");
        } catch (BudgetExceededException ex) {
            System.out.println("WARNING: " + ex.getMessage());
        }
    }
}
