package backend;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class AdminRole{
    private  TrainerDatabase dataBase;
    private Component AddTrainerFrame;
    private Component RemoveTrainerFrame;

    public AdminRole(String fileName) {
        dataBase = new TrainerDatabase(fileName);
        dataBase.readFromFile();
    }
    public void addTrainer (String trainerId, String name, String email, String specialty, String phoneNumber){
        if (dataBase.contains(trainerId)){
            JOptionPane.showMessageDialog(AddTrainerFrame, "The TRAINER with ID "+trainerId+" already exists!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else {
            JOptionPane.showMessageDialog(AddTrainerFrame, "The TRAINER with ID "+trainerId+" has been successfully added");
            Trainer trainer = new Trainer(trainerId, name, email, specialty, phoneNumber);
            dataBase.insertRecord(trainer);
        }
    }
    public void removeTrainer (String key){
        if (dataBase.getRecord(key) == null){
            JOptionPane.showMessageDialog(RemoveTrainerFrame, "The TRAINER with ID "+key+" doesn't exist!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else{
            JOptionPane.showMessageDialog(RemoveTrainerFrame, "The TRAINER with ID "+key+" has been successfully removed");
            dataBase.deleteRecord(key);
        }

    }

    public ArrayList<Trainer> getListOfTrainers (){
        return dataBase.returnAllRecords();
    }

    public void logout(){
        dataBase.saveToFile();
    }

}