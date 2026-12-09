
package dao;

import database.DBConnection;
import model.Budget;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BudgetDAO {

    // Add Budget
    public static boolean addBudget(Budget budget) {

        String sql = "INSERT INTO budgets " +
                "(user_id, category, amount, duration) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, budget.getUserId());
            statement.setString(2, budget.getCategory());
            statement.setDouble(3, budget.getAmount());
            statement.setString(4, budget.getDuration());

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get Budgets for a particular user
    public static List<Budget> getBudgetsByUserId(int userId) {

        List<Budget> budgets = new ArrayList<>();

        String sql = "SELECT * FROM budgets WHERE user_id = ? ORDER BY id DESC";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet rs = statement.executeQuery()) {

                while (rs.next()) {

                    Budget budget = new Budget();

                    budget.setId(rs.getInt("id"));
                    budget.setUserId(rs.getInt("user_id"));
                    budget.setCategory(rs.getString("category"));
                    budget.setAmount(rs.getDouble("amount"));
                    budget.setDuration(rs.getString("duration"));

                    budgets.add(budget);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return budgets;
    }


    // Calculate expenses according to budget duration
    public static double getTotalSpent(
            int userId, String category, String duration) {

        String sql = "SELECT COALESCE(SUM(amount), 0) " +
                "FROM transactions " +
                "WHERE user_id = ? " +
                "AND category = ? " +
                "AND type = 'Expense' ";

        if ("Weekly".equalsIgnoreCase(duration)) {
            sql += "AND YEARWEEK(transaction_date, 1) = YEARWEEK(CURDATE(), 1)";
        }
        else if ("Monthly".equalsIgnoreCase(duration)) {
            sql += "AND YEAR(transaction_date) = YEAR(CURDATE()) " +
                    "AND MONTH(transaction_date) = MONTH(CURDATE())";
        }
        else if ("Yearly".equalsIgnoreCase(duration)) {
            sql += "AND YEAR(transaction_date) = YEAR(CURDATE())";
        }

        try (Connection connection = DBConnection.con();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);
            statement.setString(2, category);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
    // Update Budget
    public static boolean updateBudget(Budget budget) {

        String sql = "UPDATE budgets SET category = ?, amount = ?, duration = ? " +
                "WHERE id = ? AND user_id = ?";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, budget.getCategory());
            statement.setDouble(2, budget.getAmount());
            statement.setString(3, budget.getDuration());
            statement.setInt(4, budget.getId());
            statement.setInt(5, budget.getUserId());

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // Delete Budget
    public static boolean deleteBudget(int budgetId, int userId) {

        String sql = "DELETE FROM budgets WHERE id = ? AND user_id = ?";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, budgetId);
            statement.setInt(2, userId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
