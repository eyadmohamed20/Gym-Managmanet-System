package frontend;

import backend.TrainerRole;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import static frontend.GUI.createButton;
import static frontend.GUI.createLabel;

public class RegisterMemberForClassFrame extends JFrame {
    TrainerRolePage trainerRolePage;
    TrainerRole trainerRole;
    JButton registerButton;
    private JTextField classIdTextField;
    private JTextField memberIdTextField;
    private JTextField dateTextField;
    private JDateChooser registrationDateChooser;

    public RegisterMemberForClassFrame(TrainerRolePage trainerRolePage, TrainerRole trainerRole) {
        this.trainerRolePage = trainerRolePage;
        this.trainerRole = trainerRole;

        setTitle("Register Member");
        setSize(450,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ImageIcon icon = new ImageIcon("logo.jpg");
        setIconImage(icon.getImage());

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(200, 0, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,20,10,20);

        JLabel memberIdLabel = createLabel("Member Id");
        memberIdTextField = new JTextField(15);

        JLabel classIdLabel = createLabel("Class Id");
        classIdTextField = new JTextField(15);

        JLabel registrationDateLabel = createLabel("Registration Date");
        registrationDateChooser = new JDateChooser();
        registrationDateChooser.setPreferredSize(new Dimension(150, 30));
        registrationDateChooser.setDateFormatString("yyyy-MM-dd");

        registerButton = createButton("Register",200,50);
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getRegistrationData();
            }
        });

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(memberIdLabel, gbc);
        gbc.gridx = 1;
        panel.add(memberIdTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(classIdLabel, gbc);
        gbc.gridx = 1;
        panel.add(classIdTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(registrationDateLabel, gbc);
        gbc.gridx = 1;
        panel.add(registrationDateChooser, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(registerButton, gbc);

        add(panel);
        setVisible(true);
    }

    private void getRegistrationData() {
        String memberId = memberIdTextField.getText();
        String classId = classIdTextField.getText();

        Date date = registrationDateChooser.getDate(); // Get the date as java.util.Date
        LocalDate registrationDate = null;
        if (date != null) {
            registrationDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        }

        if (memberId.isEmpty() || classId.isEmpty() || registrationDate == null) {
            JOptionPane.showMessageDialog(this, "Some fields are empty!", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            trainerRole.registerMemberForClass(memberId, classId, registrationDate);
            trainerRolePage.setVisible(true);
            dispose();
        }
}
}
