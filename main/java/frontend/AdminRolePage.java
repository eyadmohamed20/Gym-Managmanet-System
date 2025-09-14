package frontend;
import backend.AdminRole;
import constants.FileNames;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static frontend.GUI.createButton;

public class AdminRolePage extends JFrame implements ActionListener, FileNames {

    private JButton b1,b2,b3,b4;
    private AdminRole adminRole;

    public AdminRolePage() {

        adminRole = new AdminRole(FileNames.TRAINER_FILENAME);
        setTitle("Admin Role");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(550, 500);
        setLocationRelativeTo(null);
        ImageIcon icon = new ImageIcon("logo.jpg");
        setIconImage(icon.getImage());
        getContentPane().setBackground(new Color(200, 0, 0));

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(200, 0, 0));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(Box.createVerticalGlue());

        b1 = createButton("Add Trainer");
        b1.addActionListener(this);
        panel.add(b1);
        panel.add(Box.createRigidArea(new Dimension(0, 25)));

        b2 = createButton("Remove Trainer");
        b2.addActionListener(this);
        panel.add(b2);
        panel.add(Box.createRigidArea(new Dimension(0, 25)));

        b3 = createButton("View Trainers");
        b3.addActionListener(this);
        panel.add(b3);
        panel.add(Box.createRigidArea(new Dimension(0, 25)));

        b4 = createButton("Logout");
        b4.addActionListener(this);
        panel.add(b4);

        panel.add(Box.createVerticalGlue());
        add(panel);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == b1) {
            new AddTrainerFrame(this,adminRole);
            setVisible(false);
        }

        else if(e.getSource() == b2) {
            new RemoveTrainerFrame(this,adminRole);
            setVisible(false);
        }

        else if(e.getSource() == b3) {
            new ViewTrainersFrame(adminRole);
        }

        else if (e.getSource() == b4) {
            adminRole.logout();
            System.exit(0);
        }

    }
}
