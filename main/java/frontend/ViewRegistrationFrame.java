package frontend;

import backend.MemberClassRegistration;
import backend.TrainerRole;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ViewRegistrationFrame extends javax.swing.JFrame {
    private TrainerRole trainerRole;
    public ViewRegistrationFrame(TrainerRole trainerRole) {
        this.trainerRole = trainerRole;
        setTitle("View Registration");
        setSize(600, 300);
        ImageIcon icon = new ImageIcon("logo.jpg");
        setIconImage(icon.getImage());
        ArrayList<MemberClassRegistration>registrations=trainerRole.getListOfRegistrations();
        String classData[][]=new String[registrations.size()][4];
        for(int i=0;i<registrations.size();i++){
            MemberClassRegistration mcr=registrations.get(i);
            String line= mcr.lineRepresentation();
            String[] parts=line.split(",");
            classData[i][0]=parts[0];
            classData[i][1]=parts[1];
            classData[i][2]=parts[2];
            classData[i][3]=parts[3];
        }
        String[] columnNames = {"Member ID","Class Id","Registration Date","Status"};
        JTable table = new JTable(classData, columnNames);
        table.setFillsViewportHeight(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        setVisible(true);
    }
}
