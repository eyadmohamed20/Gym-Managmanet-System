package frontend;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static frontend.GUI.createButton;
import static frontend.GUI.createLabel;

public abstract class MainFrame extends JFrame implements ActionListener {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public MainFrame(String title) {

        setTitle(title);
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        ImageIcon icon = new ImageIcon("logo.jpg");
        setIconImage(icon.getImage());
        setLayout(new GridBagLayout());
        getContentPane().setBackground(new Color(200, 0, 0));

        usernameField = new JTextField(15);
        passwordField = new JPasswordField(15);

        loginButton = createButton("Login",100,30);
        loginButton.addActionListener(this);

        JLabel usernameLabel = createLabel("Username");

        JLabel passwordLabel = createLabel("Password");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(usernameLabel, gbc);

        gbc.gridx = 1;
        add(usernameField, gbc);


        gbc.gridx = 0;
        gbc.gridy = 1;
        add(passwordLabel, gbc);

        gbc.gridx = 1;
        add(passwordField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.CENTER;
        add(loginButton, gbc);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (validateLogin(username, password)) {
            JOptionPane.showMessageDialog(this, "Login successful!");
            openRolePage();
            dispose();
        }
        else if(username.isEmpty() || password.isEmpty()){
            JOptionPane.showMessageDialog(this, "Some fields are empty!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else {
            JOptionPane.showMessageDialog(this, "Wrong username or password!", "Message", JOptionPane.ERROR_MESSAGE);
        }
    }

    public abstract void openRolePage();
    public abstract boolean validateLogin(String username, String password);
}
