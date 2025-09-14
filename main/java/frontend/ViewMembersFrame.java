package frontend;

import backend.Member;
import backend.TrainerRole;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ViewMembersFrame extends JFrame {
    private TrainerRole trainerRole;
    public ViewMembersFrame(TrainerRole trainerRole) {
        this.trainerRole = trainerRole;
        setTitle("View members");
        setSize(600, 300);
        ImageIcon icon = new ImageIcon("logo.jpg");
        setIconImage(icon.getImage());
        ArrayList<Member> members = trainerRole.getListOfMembers();
        String membersData [][]=new String[members.size()][6];
        for(int i=0; i<members.size(); i++){
            Member m = members.get(i);
            String line =m.lineRepresentation();
            String[] data=line.split(",");
            membersData[i][0]=data[0];
            membersData[i][1]=data[1];
            membersData[i][2]=data[2];
            membersData[i][3]=data[3];
            membersData[i][4]=data[4];
            membersData[i][5]=data[5];
        }
        String[] columnNames = {"Id", "Name", "MemberShip Type","Email", "Phone Number", "status"};
        JTable table = new JTable(membersData, columnNames);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        setVisible(true);
    }
}
