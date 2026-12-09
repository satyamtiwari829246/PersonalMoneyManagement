
package dao;

import database.DBConnection;
import model.FinancialGoal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FinancialGoalDAO {

    // ADD FINANCIAL GOAL
    public static boolean addGoal(FinancialGoal goal) {

        String sql = "INSERT INTO financial_goals " +
                "(user_id, goal_name, target_amount, saved_amount, target_date) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, goal.getUserId());
            statement.setString(2, goal.getGoalName());
            statement.setDouble(3, goal.getTargetAmount());
            statement.setDouble(4, goal.getSavedAmount());

            if (goal.getTargetDate() != null) {
                statement.setDate(5, goal.getTargetDate());
            } else {
                statement.setNull(5, java.sql.Types.DATE);
            }

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // GET GOALS BY USER ID
    public static List<FinancialGoal> getGoalsByUserId(int userId) {

        List<FinancialGoal> goals = new ArrayList<>();

        String sql = "SELECT * FROM financial_goals WHERE user_id = ?";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {

                FinancialGoal goal = new FinancialGoal();

                goal.setId(resultSet.getInt("id"));
                goal.setUserId(resultSet.getInt("user_id"));
                goal.setGoalName(resultSet.getString("goal_name"));
                goal.setTargetAmount(resultSet.getDouble("target_amount"));
                goal.setSavedAmount(resultSet.getDouble("saved_amount"));
                goal.setTargetDate(resultSet.getDate("target_date"));

                goals.add(goal);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return goals;
    }
    // UPDATE SAVED AMOUNT
    public static boolean updateSavedAmount(
            int goalId, int userId, double savedAmount) {

        String sql = "UPDATE financial_goals " +
                "SET saved_amount = ? " +
                "WHERE id = ? AND user_id = ?";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setDouble(1, savedAmount);
            statement.setInt(2, goalId);
            statement.setInt(3, userId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // EDIT FINANCIAL GOAL
    public static boolean updateGoal(FinancialGoal goal) {

        String sql = "UPDATE financial_goals SET " +
                "goal_name = ?, target_amount = ?, target_date = ? " +
                "WHERE id = ? AND user_id = ?";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, goal.getGoalName());
            statement.setDouble(2, goal.getTargetAmount());

            if (goal.getTargetDate() != null) {
                statement.setDate(3, goal.getTargetDate());
            } else {
                statement.setNull(3, java.sql.Types.DATE);
            }

            statement.setInt(4, goal.getId());
            statement.setInt(5, goal.getUserId());

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // DELETE FINANCIAL GOAL
    public static boolean deleteGoal(int goalId, int userId) {

        String sql = "DELETE FROM financial_goals " +
                "WHERE id = ? AND user_id = ?";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, goalId);
            statement.setInt(2, userId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

}
