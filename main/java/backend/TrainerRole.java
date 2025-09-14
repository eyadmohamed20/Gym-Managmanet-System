package backend;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TrainerRole {

    private MemberDatabase memberDatabase;
    private ClassDatabase classDatabase;
    private MemberClassRegistrationDatabase registrationDatabase;
    private Component AddMemberFrame;
    private Component AddClassFrame;
    private Component registerMemberForClassFrame;
    private Component cancelRegistrationFrame;

    public TrainerRole(String membersFileName, String classesFileName, String registrationFileName) {
        memberDatabase = new MemberDatabase(membersFileName);
        classDatabase = new ClassDatabase(classesFileName);
        registrationDatabase = new MemberClassRegistrationDatabase(registrationFileName);
        memberDatabase.readFromFile();
        classDatabase.readFromFile();
        registrationDatabase.readFromFile();
    }

    public void addMember (String memberID, String name, String membershipType, String email, String phoneNumber, String status){
        Member member = new Member(memberID, name, membershipType, email, phoneNumber, status);
        if(!memberDatabase.insertRecord(member)){
            JOptionPane.showMessageDialog(AddMemberFrame, "The Member with Id "+memberID+" already exists!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else{
            JOptionPane.showMessageDialog(AddMemberFrame, "The TRAINER with ID "+memberID+" has successfully added");
        }
    }

    public ArrayList<Member> getListOfMembers(){
        return memberDatabase.returnAllRecords();
    }

    public void addClass (String classID, String className, String trainerID, int duration, int maxParticipants){
        Class clazz = new Class(classID, className, trainerID, duration, maxParticipants);
        if(!classDatabase.insertRecord(clazz)){
            JOptionPane.showMessageDialog(AddClassFrame, "The Class with Id "+classID+" already exists!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else{
            JOptionPane.showMessageDialog(AddClassFrame, "The Class with Id "+classID+" has successfully added");
        }
    }

    public ArrayList<Class> getListOfClasses(){
        return classDatabase.returnAllRecords();
    }

    public boolean registerMemberForClass (String memberID, String classID, LocalDate registrationDate){
        Class clazz = classDatabase.getRecord(classID);
        Member member = memberDatabase.getRecord(memberID);

        if (clazz == null) {
            JOptionPane.showMessageDialog(registerMemberForClassFrame, "The Class with Id "+classID+" doesn't exist!", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (member == null) {
            JOptionPane.showMessageDialog(registerMemberForClassFrame, "The Member with Id "+memberID+" doesn't exist!", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (clazz.getAvailableSeats() == 0) {
            JOptionPane.showMessageDialog(AddClassFrame, "The Class has no available seats", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        MemberClassRegistration newRegistration = new MemberClassRegistration(memberID,classID,registrationDate,"Active");
        if(!registrationDatabase.insertRecord(newRegistration)){
            MemberClassRegistration r = registrationDatabase.getRecord(newRegistration.getSearchKey());
            if(r!=null && r.getStatus().equals("Active")) {
                JOptionPane.showMessageDialog(registerMemberForClassFrame, "The Member with Id = " + memberID + " already registered to this Class", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            if(r!=null && r.getStatus().equals("Cancelled")) {
                r.setStatus("Active");
                JOptionPane.showMessageDialog(registerMemberForClassFrame, "The Member with Id = "+memberID+" has successfully added");
                return true;
            }
        }
        clazz.setAvailableSeats(clazz.getAvailableSeats() - 1);
        JOptionPane.showMessageDialog(registerMemberForClassFrame, "The Member with Id = "+memberID+" has successfully added");

        return true;
    }

    public boolean cancelRegistration (String memberID, String classID){

        Class clazz = classDatabase.getRecord(classID);
        Member member = memberDatabase.getRecord(memberID);
        if (clazz == null) {
            JOptionPane.showMessageDialog(cancelRegistrationFrame, "The Class with Id = "+classID+" doesn't exist!", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (member == null) {
            JOptionPane.showMessageDialog(cancelRegistrationFrame, "The Member with Id = "+memberID+" doesn't exist!", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        MemberClassRegistration registration = registrationDatabase.getRecord(memberID+classID);
        if (registration == null) {
            JOptionPane.showMessageDialog(cancelRegistrationFrame, "The Member with Id = "+memberID+" isn't registered in this Class", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (registration.getStatus().equals("Cancelled")) {
            JOptionPane.showMessageDialog(cancelRegistrationFrame, "The Member with Id = "+memberID+" already cancelled his registration to this Class", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        LocalDate now = LocalDate.now();
        LocalDate dateToCheck = registration.getRegistrationDate().plusDays(3);
        if (now.isBefore(dateToCheck) || now.isEqual(dateToCheck)) {

            JOptionPane.showMessageDialog(cancelRegistrationFrame, "The Member with Id = "+memberID+" has been unregistered from Class "+classID);
            registration.setStatus("Cancelled");
            return true;
        }
        JOptionPane.showMessageDialog(cancelRegistrationFrame, "Cant cancel registration (Registration was done before more than 3 days)", "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }

    public ArrayList<MemberClassRegistration> getListOfRegistrations (){
        return registrationDatabase.returnAllRecords();
    }

    public void logout (){
        memberDatabase.saveToFile();
        classDatabase.saveToFile();
        registrationDatabase.saveToFile();
    }
}
