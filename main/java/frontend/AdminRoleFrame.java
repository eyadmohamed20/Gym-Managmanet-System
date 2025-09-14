package frontend;
import constants.LoginCredentials;

public class AdminRoleFrame extends MainFrame {

    public AdminRoleFrame() {
        super("Admin Login");
    }

    @Override
    public void openRolePage() {
        new AdminRolePage();
    }

    @Override
    public boolean validateLogin(String username, String password) {
        return LoginCredentials.ADMIN_USERNAME.equals(username) && LoginCredentials.ADMIN_PASSWORD.equals(password);
    }
}
