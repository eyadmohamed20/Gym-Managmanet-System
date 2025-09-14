package frontend;

import backend.TrainerRole;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import static frontend.GUI.createButton;
import static frontend.GUI.createLabel;

public class AddMemberFrame extends JFrame {

    TrainerRolePage trainerRolePage;
    TrainerRole trainerRole;
    JTextField idField;
    JTextField nameField;
    JTextField emailField;
    JTextField membershipTypeField;
    JTextField phoneField;
    JTextField statusField;
    private JButton addMemberButton;

    public AddMemberFrame(TrainerRolePage trainerRolePage, TrainerRole trainerRole) {

        this.trainerRolePage = trainerRolePage;
        this.trainerRole = trainerRole;

        setTitle("Add Member");
        setSize(450,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ImageIcon icon = new ImageIcon("logo.jpg");
        setIconImage(icon.getImage());

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(200, 0, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,20,10,20);

        JLabel idLabel = createLabel("Id");
        idField = new JTextField(15);

        JLabel nameLabel = createLabel("Name");
        nameField = new JTextField(15);

        JLabel emailLabel = createLabel("Email");
        emailField = new JTextField(15);

        JLabel membershipTypeLabel = createLabel("Membership Type");
        membershipTypeField = new JTextField(15);

        JLabel phoneLabel = createLabel("Phone Number");
        phoneField = new JTextField(15);

        JLabel statusLabel = createLabel("Status");
        statusField = new JTextField(15);

        addMemberButton = createButton("Add",200,50);
        addMemberButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getMemberData();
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
        panel.add(membershipTypeLabel, gbc);

        gbc.gridx = 1;
        panel.add(membershipTypeField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(phoneLabel, gbc);

        gbc.gridx = 1;
        panel.add(phoneField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(statusLabel, gbc);

        gbc.gridx = 1;
        panel.add(statusField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(addMemberButton, gbc);

        add(panel);
        setVisible(true);
    }

    private void getMemberData() {
        String memberId = idField.getText();
        String memberName = nameField.getText();
        String memberEmail = emailField.getText();
        String memberMembershipType = membershipTypeField.getText();
        String memberPhone = phoneField.getText();
        String memberStatus = statusField.getText();
        if(memberId.isEmpty() || memberName.isEmpty() || memberEmail.isEmpty() || memberMembershipType.isEmpty() || memberPhone.isEmpty() || memberStatus.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Some fields are empty!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else{
            trainerRole.addMember(memberId, memberName, memberEmail, memberMembershipType, memberPhone, memberStatus);
            trainerRolePage.setVisible(true);
            dispose();
        }
    }
}
