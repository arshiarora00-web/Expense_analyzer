import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

/** Data Access Object: all expense persistence is performed with JDBC. */
public class ExpenseDAO {
    public ArrayList<Expense> findAll() throws SQLException {
        ArrayList<Expense> result = new ArrayList<>();
        String sql = "SELECT id, description, amount, expense_date, category FROM expenses ORDER BY id";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(new Expense(rs.getInt("id"), rs.getString("description"),
                        rs.getDouble("amount"), rs.getDate("expense_date").toLocalDate(),
                        rs.getString("category")));
            }
        }
        return result;
    }

    /** Replaces the ledger atomically, preserving the existing Main class workflow. */
    public void replaceAll(ArrayList<Expense> expenses) throws SQLException {
        String deleteSql = "DELETE FROM expenses";
        String insertSql = "INSERT INTO expenses(id, description, amount, expense_date, category) VALUES(?,?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection()) {
            c.setAutoCommit(false);
            try (Statement delete = c.createStatement(); PreparedStatement insert = c.prepareStatement(insertSql)) {
                delete.executeUpdate(deleteSql);
                for (Expense e : expenses) {
                    insert.setInt(1, e.id);
                    insert.setString(2, e.description);
                    insert.setDouble(3, e.amount);
                    insert.setDate(4, Date.valueOf(e.date));
                    insert.setString(5, e.category);
                    insert.addBatch();
                }
                insert.executeBatch();
                c.commit();
            } catch (SQLException ex) {
                c.rollback();
                throw ex;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }
}
