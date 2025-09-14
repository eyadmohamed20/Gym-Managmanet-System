package frontend;

import backend.TrainerRole;
import backend.Class;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ViewClassFrame extends JFrame {
    private TrainerRole trainerRole;
    public ViewClassFrame(TrainerRole trainerRole) {
        this.trainerRole = trainerRole;
        this.setTitle("View Class");
        setSize(600, 300);
        ImageIcon icon = new ImageIcon("logo.jpg");
        setIconImage(icon.getImage());
        ArrayList<Class>classes=trainerRole.getListOfClasses();
        String classData[][]=new String[classes.size()][5];
        for(int i=0;i<classes.size();i++) {
            Class c=classes.get(i);
            String line=c.lineRepresentation();
            String data[]=line.split(",");
            classData[i][0]=data[0];
            classData[i][1]=data[1];
            classData[i][2]=data[2];
            classData[i][3]=data[3];
            classData[i][4]=data[4];
        }
        String[] columnNames = {"Class Id", "Class Name", "Trainer Id", "Duration", "Max Participants"};
        JTable table = new JTable(classData, columnNames);
        table.setFillsViewportHeight(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        setVisible(true);
    }
}
