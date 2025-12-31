package auth;

import java.sql.Connection;

public class UserDAO {
    private Connection connection;

    public User findByUsername(String username) {
        return null; // DB logic later
    }

    public boolean saveUser(User user) {
        return true;
    }

    public boolean updatePassword(int userId, String newPassword) {
        return true;
    }

    public boolean deleteUser(int userId) {
        return true;
    }
}