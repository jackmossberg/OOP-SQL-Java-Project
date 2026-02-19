import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {
    private final String URL = "jdbc:postgresql://localhost:5432/finance_db";
    private final String USER = "postgres";
    private final String PASS = "001272360";

    public void update(int id, String new_desc, double new_amount) {
        String sql = "UPDATE transactions SET description = ?, amount = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, new_desc);
            stmt.setDouble(2, new_amount);
            stmt.setInt(3, id);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0)
                System.out.println("transaction was updated successfully.");
            else
                System.out.println("no transaction found with specified ID: " + id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void create(Transaction t) {
        String sql =
                "INSERT INTO transactions (description, amount, category, is_income) VALUES (?, ?, ?, ?)";
        try (
                Connection conn = DriverManager.getConnection(URL, USER, PASS);
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, t.getDescription());
            stmt.setDouble(2, t.getAmount());
            stmt.setString(3, t.getCategory());
            stmt.setBoolean(4, t.getIsIncome());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Transaction> readAll() {
        List<Transaction> list = new ArrayList<>();

        String sql =
                "SELECT * FROM transactions ORDER BY id DESC";

        try (
                Connection conn = DriverManager.getConnection(URL, USER, PASS);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {
            while (rs.next()) {
                Transaction t = new Transaction(rs.getString("description"),
                        rs.getDouble("amount"), rs.getString("category"),
                        rs.getBoolean("is_income"));
                t.setId(rs.getInt("id"));
                list.add(t);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void delete(int id) {
        String sql = "DELETE FROM transactions WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
