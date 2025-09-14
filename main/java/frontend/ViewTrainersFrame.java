package frontend;
import backend.AdminRole;
import backend.Trainer;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ViewTrainersFrame extends JFrame {
    private AdminRole adminRole;
    public ViewTrainersFrame(AdminRole adminRole) {
        this.adminRole = adminRole;
        setTitle("View Trainers");
        setSize(600, 300);
        ImageIcon icon = new ImageIcon("logo.jpg");
        setIconImage(icon.getImage());
        setLocationRelativeTo(null);
        ArrayList<Trainer> trainers=adminRole.getListOfTrainers();
        String[][] trainerData = new String[trainers.size()][5];
        for (int i=0;i<trainers.size();i++) {
            Trainer t=trainers.get(i);
            String line=t.lineRepresentation();
            String[] data=line.split(",");
            trainerData[i][0] = data[0];
            trainerData[i][1] = data[1];
            trainerData[i][2] = data[2];
            trainerData[i][3] = data[3];
            trainerData[i][4] = data[4];
        }
        String[] columnNames = {"Id", "Name", "Email", "Speciality", "Phone Number"};
        JTable table = new JTable(trainerData, columnNames);
        table.setFillsViewportHeight(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        setVisible(true);
    }

}
