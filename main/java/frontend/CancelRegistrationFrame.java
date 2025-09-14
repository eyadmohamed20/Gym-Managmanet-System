package frontend;

import backend.TrainerRole;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static frontend.GUI.createButton;
import static frontend.GUI.createLabel;

public class CancelRegistrationFrame extends JFrame {

    TrainerRolePage trainerRolePage;
    TrainerRole trainerRole;
    JButton cancelButton;
    JTextField memberIdField;
    JTextField classIdField;

    public CancelRegistrationFrame(TrainerRolePage trainerRolePage, TrainerRole trainerRole) {
        this.trainerRolePage = trainerRolePage;
        this.trainerRole = trainerRole;

        setTitle("Cancel Registration");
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
        memberIdField = new JTextField(15);

        JLabel classIdLabel = createLabel("Class Id");
        classIdField = new JTextField(15);

        cancelButton = createButton("Cancel Registration",200,50);
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getCancellationData();
            }
        });

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(memberIdLabel, gbc);

        gbc.gridx = 1;
        panel.add(memberIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(classIdLabel, gbc);

        gbc.gridx = 1;
        panel.add(classIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(cancelButton, gbc);

        add(panel);
        setVisible(true);

    }

    private void getCancellationData() {
        String memberId = memberIdField.getText();
        String classId = classIdField.getText();

        if (memberId.isEmpty() || classId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Some fields are empty!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else {
            trainerRole.cancelRegistration(memberId, classId);
            trainerRolePage.setVisible(true);
            dispose();
        }
    }
}
