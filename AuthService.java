package auth;

public class AuthService {

    public boolean authenticate(String username, String password) {
        return username.equals("admin") && password.equals("admin");
    }

    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        return true;
    }
}