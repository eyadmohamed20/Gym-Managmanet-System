package backend;
public class ClassDatabase extends Database<Class> {

    public ClassDatabase(String fileName) {
        super(fileName);
    }

    @Override
    public Class createRecordFrom(String line) {
        String[] fields = line.split(",");
        Class c=new Class(fields[0],fields[1],fields[2],Integer.parseInt(fields[3]),Integer.parseInt(fields[4]));
        return c;
    }

}
