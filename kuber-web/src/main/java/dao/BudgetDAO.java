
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
}
