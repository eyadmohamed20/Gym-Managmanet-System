package frontend;
import backend.AdminRole;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import static frontend.GUI.createButton;
import static frontend.GUI.createLabel;
public class RemoveTrainerFrame extends JFrame {
    private AdminRole adminRole;
    private JButton removeButton;
    private JTextField trainerIdTextField;
    private AdminRolePage adminRolePage;

    public RemoveTrainerFrame(AdminRolePage adminRolePage, AdminRole adminRole) {

        this.adminRole = adminRole;
        this.adminRolePage = adminRolePage;

        setTitle("Remove Trainer");
        setSize(550, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        ImageIcon icon = new ImageIcon("logo.jpg");
        setIconImage(icon.getImage());

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(200, 0, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel trainerIdLabel = createLabel("Trainer Id");
        trainerIdTextField = new JTextField(15);

        removeButton = createButton("Remove", 120, 30);
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getRemovedData();
            }
        });

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(trainerIdLabel, gbc);
        gbc.gridx = 1;
        panel.add(trainerIdTextField, gbc);

        gbc.gridx = 2;

        panel.add(removeButton, gbc);

        add(panel);
        setVisible(true);
    }

    public void getRemovedData() {
        String trainerId = trainerIdTextField.getText();
        if (trainerId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Trainer ID.", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            adminRole.removeTrainer(trainerId);
            adminRolePage.setVisible(true);
            dispose();
        }
    }
}

