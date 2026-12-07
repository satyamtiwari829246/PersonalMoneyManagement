
package dao;

import database.DBConnection;
import model.Transaction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    // Add new transaction
    public static boolean addTransaction(Transaction transaction) {

        String sql = "INSERT INTO transactions " +
                "(user_id, type, amount, category, description, transaction_date) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, transaction.getUserId());
            statement.setString(2, transaction.getType());
            statement.setBigDecimal(3, transaction.getAmount());
            statement.setString(4, transaction.getCategory());
            statement.setString(5, transaction.getDescription());
            statement.setDate(6, java.sql.Date.valueOf(
                    transaction.getTransactionDate()));

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get transactions for a particular user
    public static List<Transaction> getTransactionsByUserId(int userId) {

        List<Transaction> transactions = new ArrayList<>();

        String sql = "SELECT * FROM transactions " +
                "WHERE user_id = ? ORDER BY transaction_date DESC";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet rs = statement.executeQuery()) {

                while (rs.next()) {

                    Transaction transaction = new Transaction();

                    transaction.setId(rs.getInt("id"));
                    transaction.setUserId(rs.getInt("user_id"));
                    transaction.setType(rs.getString("type"));
                    transaction.setAmount(rs.getBigDecimal("amount"));
                    transaction.setCategory(rs.getString("category"));
                    transaction.setDescription(rs.getString("description"));
                    transaction.setTransactionDate(
                            rs.getDate("transaction_date").toLocalDate());

                    transactions.add(transaction);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return transactions;
    }

    // Update transaction belonging to a particular user
    public static boolean updateTransaction(Transaction transaction) {

        String sql = "UPDATE transactions SET " +
                "type = ?, amount = ?, category = ?, " +
                "description = ?, transaction_date = ? " +
                "WHERE id = ? AND user_id = ?";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, transaction.getType());
            statement.setBigDecimal(2, transaction.getAmount());
            statement.setString(3, transaction.getCategory());
            statement.setString(4, transaction.getDescription());
            statement.setDate(5, java.sql.Date.valueOf(
                    transaction.getTransactionDate()));
            statement.setInt(6, transaction.getId());
            statement.setInt(7, transaction.getUserId());

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete transaction belonging to a particular user
    public static boolean deleteTransaction(int transactionId, int userId) {

        String sql = "DELETE FROM transactions WHERE id = ? AND user_id = ?";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, transactionId);
            statement.setInt(2, userId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    // Get one transaction belonging to a particular user
    public static Transaction getTransactionByIdAndUserId(
            int transactionId, int userId) {

        String sql = "SELECT * FROM transactions WHERE id = ? AND user_id = ?";

        try (Connection connection = DBConnection.con();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, transactionId);
            statement.setInt(2, userId);

            try (ResultSet rs = statement.executeQuery()) {

                if (rs.next()) {
                    Transaction transaction = new Transaction();

                    transaction.setId(rs.getInt("id"));
                    transaction.setUserId(rs.getInt("user_id"));
                    transaction.setType(rs.getString("type"));
                    transaction.setAmount(rs.getBigDecimal("amount"));
                    transaction.setCategory(rs.getString("category"));
                    transaction.setDescription(rs.getString("description"));
                    transaction.setTransactionDate(
                            rs.getDate("transaction_date").toLocalDate());

                    return transaction;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
