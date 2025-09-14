package frontend;

import backend.TrainerRole;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static frontend.GUI.createButton;
import static frontend.GUI.createLabel;

public class AddClassFrame extends JFrame {

    private TrainerRolePage trainerRolePage;
    private TrainerRole trainer;
    private JButton addClassButton;
    private JTextField classIdTextField;
    private JTextField classNameTextField;
    private JTextField trainerIdTextField;
    private JTextField durationTextField;
    private JTextField maxParticipantsTextField;

    public AddClassFrame(TrainerRolePage trainerRolePage, TrainerRole trainer) {

        this.trainerRolePage = trainerRolePage;
        this.trainer = trainer;

        setTitle("Add Class");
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

        JLabel idLabel = createLabel("Class Id");
        classIdTextField = new JTextField(15);

        JLabel nameLabel = createLabel("Class Name");
        classNameTextField = new JTextField(15);

        JLabel trainerIdLabel = createLabel("Trainer Id");
        trainerIdTextField = new JTextField(15);

        JLabel durationLabel = createLabel("Duration");
        durationTextField = new JTextField(15);

        JLabel maxParticipantsLabel = createLabel("Max Participants");
        maxParticipantsTextField = new JTextField(15);


        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(idLabel, gbc);
        gbc.gridx = 1;
        panel.add(classIdTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(nameLabel, gbc);
        gbc.gridx = 1;
        panel.add(classNameTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(trainerIdLabel, gbc);
        gbc.gridx = 1;
        panel.add(trainerIdTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(durationLabel, gbc);
        gbc.gridx = 1;
        panel.add(durationTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(maxParticipantsLabel, gbc);
        gbc.gridx = 1;
        panel.add(maxParticipantsTextField, gbc);

        addClassButton = createButton("Add Class",200,50);
        addClassButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getClassData();
            }
        });

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        panel.add(addClassButton, gbc);

        add(panel);
        setVisible(true);
    }

    private void getClassData() {
        String classId = classIdTextField.getText();
        String className = classNameTextField.getText();
        String trainerId = trainerIdTextField.getText();
        String duration = durationTextField.getText();
        String maxParticipants = maxParticipantsTextField.getText();

        if (classId.isEmpty() || className.isEmpty() || trainerId.isEmpty() || duration.isEmpty() || maxParticipants.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Some fields are empty!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else {
            trainer.addClass(classId, className, trainerId, Integer.parseInt(duration), Integer.parseInt(maxParticipants));
            trainerRolePage.setVisible(true);
            dispose();
        }
    }
}
