package backend;

public class TrainerDatabase extends Database<Trainer> {

    public TrainerDatabase(String fileName) {
        super(fileName);
    }

    @Override
    public Trainer createRecordFrom(String line){
        String[] fields = line.split(",");
        Trainer t = new Trainer(fields[0],fields[1],fields[2],fields[3],fields[4]);
        return t;
    }

}
