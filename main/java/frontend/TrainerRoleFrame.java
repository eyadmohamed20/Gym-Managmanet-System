package frontend;
import constants.LoginCredentials;

public class TrainerRoleFrame extends MainFrame implements LoginCredentials {

    public TrainerRoleFrame() {
        super("Trainer Login");
    }

    @Override
    public void openRolePage() {
        new TrainerRolePage();
    }

    @Override
    public boolean validateLogin(String username, String password) {
        return LoginCredentials.TRAINER_USERNAME.equals(username) && LoginCredentials.TRAINER_PASSWORD.equals(password);
    }
}
