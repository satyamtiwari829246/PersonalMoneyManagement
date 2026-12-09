
package dao;

import database.DBConnection;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class userDAO {

    // REGISTER USER
    // Password is hashed before saving.
    public static boolean createUser(User user) {

        String sql = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";

        String hashedPassword =
                PasswordUtil.hashPassword(user.getPassword());

        try (Connection connection = DBConnection.con()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, user.getName());
                statement.setString(2, user.getEmail());
                statement.setString(3, hashedPassword);

                return statement.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // AUTHENTICATE USER AND UPGRADE OLD PASSWORDS
    private static AuthResult authenticateUser(
            String email, String password) {

        String sql = "SELECT id, password, role FROM users " +
                "WHERE email = ? AND status <> 'BLOCKED'";

        try (Connection connection = DBConnection.con()) {

            if (connection == null) {
                return null;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, email);

                try (ResultSet result = statement.executeQuery()) {

                    if (!result.next()) {
                        return null;
                    }

                    int userId = result.getInt("id");
                    String storedPassword = result.getString("password");
                    String role = result.getString("role");

                    boolean validPassword;

                    // Check whether password is already BCrypt hashed.
                    if (storedPassword.startsWith("$2")) {

                        validPassword =
                                PasswordUtil.checkPassword(
                                        password, storedPassword);

                    } else {

                        // Support old plain-text passwords temporarily.
                        validPassword =
                                storedPassword.equals(password);

                        // Upgrade old password to BCrypt.
                        if (validPassword) {

                            String newHash =
                                    PasswordUtil.hashPassword(password);

                            String updateSql =
                                    "UPDATE users SET password = ? WHERE id = ?";

                            try (PreparedStatement updateStatement =
                                         connection.prepareStatement(updateSql)) {

                                updateStatement.setString(1, newHash);
                                updateStatement.setInt(2, userId);

                                updateStatement.executeUpdate();
                            }
                        }
                    }

                    if (!validPassword) {
                        return null;
                    }

                    return new AuthResult(userId, role);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    // LOGIN
    public boolean loginuser(String email, String password) {

        return authenticateUser(email, password) != null;
    }


    // GET USER ID
    public int getUserId(String email, String password) {

        AuthResult result = authenticateUser(email, password);

        if (result != null) {
            return result.userId;
        }

        return -1;
    }


    // GET USER ROLE
    public String getUserRole(String email, String password) {

        AuthResult result = authenticateUser(email, password);

        if (result != null) {
            return result.role;
        }

        return null;
    }


    // ADMIN REGISTRATION
    public boolean registerAdmin(
            String name,
            String email,
            String password,
            String verificationCode) {

        final String ADMIN_SECRET_CODE = "829246";

        if (verificationCode == null ||
                !ADMIN_SECRET_CODE.equals(verificationCode)) {
            return false;
        }

        String sql = "INSERT INTO users (name, email, password, role) " +
                "VALUES (?, ?, ?, 'Admin')";

        String hashedPassword =
                PasswordUtil.hashPassword(password);

        try (Connection connection = DBConnection.con()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, name);
                statement.setString(2, email);
                statement.setString(3, hashedPassword);

                return statement.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // FETCH USERS FOR ADMIN SECURITY SCREEN
    public List<Map<String, Object>> getAllUsers() {

        List<Map<String, Object>> users = new ArrayList<>();

        String sql = "SELECT id, name, email, role, status " +
                "FROM users ORDER BY id";

        try (Connection connection = DBConnection.con()) {

            if (connection == null) {
                return users;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql);
                 ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Map<String, Object> user = new HashMap<>();

                    user.put("id", result.getInt("id"));
                    user.put("name", result.getString("name"));
                    user.put("email", result.getString("email"));
                    user.put("role", result.getString("role"));
                    user.put("status", result.getString("status"));

                    users.add(user);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }


    // RESTRICT, BLOCK, OR UNBLOCK A NORMAL USER
    public boolean updateUserStatus(int userId, String newStatus) {

        if (newStatus == null ||
                !(newStatus.equals("ACTIVE") ||
                        newStatus.equals("RESTRICTED") ||
                        newStatus.equals("BLOCKED"))) {

            return false;
        }

        String sql = "UPDATE users SET status = ? " +
                "WHERE id = ? AND role = 'User'";

        try (Connection connection = DBConnection.con()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, newStatus);
                statement.setInt(2, userId);

                return statement.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // INTERNAL AUTHENTICATION RESULT
    private static class AuthResult {

        int userId;
        String role;

        AuthResult(int userId, String role) {
            this.userId = userId;
            this.role = role;
        }
    }
}
