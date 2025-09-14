package frontend;

import backend.TrainerRole;
import constants.FileNames;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static frontend.GUI.createButton;

public class TrainerRolePage extends JFrame implements ActionListener{

    private JButton b1,b2,b3,b4,b5,b6,b7,b8;
    private TrainerRole trainerRole;

    public TrainerRolePage() {

        trainerRole = new TrainerRole(FileNames.MEMBER_FILENAME,FileNames.CLASS_FILENAME,FileNames.REGISTRATION_FILENAME);
        setTitle("Trainer Role");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 700);
        setLocationRelativeTo(null);
        ImageIcon icon = new ImageIcon("logo.jpg");
        setIconImage(icon.getImage());
        getContentPane().setBackground(new Color(200, 0, 0));

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(200, 0, 0));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(Box.createVerticalGlue());

        b1 = createButton("Add Member");
        b1.addActionListener(this);
        panel.add(b1);
        panel.add(Box.createRigidArea(new Dimension(0, 25)));

        b2 = createButton("View Members");
        b2.addActionListener(this);
        panel.add(b2);
        panel.add(Box.createRigidArea(new Dimension(0, 25)));

        b3 = createButton("Add Class");
        b3.addActionListener(this);
        panel.add(b3);
        panel.add(Box.createRigidArea(new Dimension(0, 25)));

        b4 = createButton("View Classes");
        b4.addActionListener(this);
        panel.add(b4);
        panel.add(Box.createRigidArea(new Dimension(0, 25)));

        b5 = createButton("Register Member for Class");
        b5.addActionListener(this);
        panel.add(b5);
        panel.add(Box.createRigidArea(new Dimension(0, 25)));

        b6 = createButton(" Cancel Registration");
        b6.addActionListener(this);
        panel.add(b6);
        panel.add(Box.createRigidArea(new Dimension(0, 25)));

        b7 = createButton("View Registrations");
        b7.addActionListener(this);
        panel.add(b7);
        panel.add(Box.createRigidArea(new Dimension(0, 25)));

        b8 = createButton("Logout");
        b8.addActionListener(this);
        panel.add(b8);

        panel.add(Box.createVerticalGlue());
        add(panel);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == b1) {
            new AddMemberFrame(this,trainerRole);
            setVisible(false);
        }

        else if (e.getSource() == b2){
            new ViewMembersFrame(trainerRole);
        }

        else if (e.getSource() == b3){
            new AddClassFrame(this,trainerRole);
            setVisible(false);
        }

        else if (e.getSource()==b4) {
            new ViewClassFrame(trainerRole);
        }

        else if(e.getSource() == b5){
            new RegisterMemberForClassFrame(this,trainerRole);
            setVisible(false);
        }

        else if(e.getSource() == b6){
            new CancelRegistrationFrame(this,trainerRole);
            setVisible(false);
        }

        else if (e.getSource() == b7) {
            new ViewRegistrationFrame(trainerRole);
        }

        else if(e.getSource() == b8){
            trainerRole.logout();
            System.exit(0);
        }

    }
}
