package frontend;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import backend.*;
import static frontend.GUI.createButton;
import static frontend.GUI.createLabel;

public class AddTrainerFrame extends JFrame {
    private AdminRolePage adminRolePage;
    private AdminRole admin;
    private JTextField idField;
    private JTextField nameField;
    private JTextField emailField;
    private JTextField specialtyField;
    private JTextField phoneField;

    public AddTrainerFrame(AdminRolePage adminRolePage,AdminRole admin) {
        this.adminRolePage = adminRolePage;
        this.admin = admin;

        setTitle("Add Trainer");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        ImageIcon icon = new ImageIcon("logo.jpg");
        setIconImage(icon.getImage());

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(200, 0, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);

        JLabel idLabel = createLabel("Id");
        idField = new JTextField(15);

        JLabel nameLabel = createLabel("Name");
        nameField = new JTextField(15);

        JLabel emailLabel = createLabel("Email");
        emailField = new JTextField(15);

        JLabel specialtyLabel = createLabel("Specialty");
        specialtyField = new JTextField(15);

        JLabel phoneLabel = createLabel("Phone Number");
        phoneField = new JTextField(15);

        JButton addTrainerButton = createButton("Add",200,50);
        addTrainerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getData();
            }
        });

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(idLabel, gbc);
        gbc.gridx = 1;
        panel.add(idField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(nameLabel, gbc);
        gbc.gridx = 1;
        panel.add(nameField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(emailLabel, gbc);
        gbc.gridx = 1;
        panel.add(emailField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(specialtyLabel, gbc);
        gbc.gridx = 1;
        panel.add(specialtyField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(phoneLabel, gbc);
        gbc.gridx = 1;
        panel.add(phoneField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(addTrainerButton, gbc);

        add(panel);
        setVisible(true);
    }
    public void getData() {
        String id = idField.getText();
        String name = nameField.getText();
        String email = emailField.getText();
        String specialty = specialtyField.getText();
        String phone = phoneField.getText();
        if (id.isEmpty() || name.isEmpty() || email.isEmpty() || specialty.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Some fields are empty!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else {
            admin.addTrainer(id, name, email, specialty, phone);
            adminRolePage.setVisible(true);
            dispose();
        }
    }
}
