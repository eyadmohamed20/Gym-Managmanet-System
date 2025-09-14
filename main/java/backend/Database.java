package backend;
import java.util.*;
import java.io.*;
import java.nio.file.*;
public abstract class Database<T extends General>  {

    private String fileName;
    private ArrayList<T> records;

    public Database(String fileName) {
        this.fileName = fileName;
        records = new ArrayList<>();
    }

    public void readFromFile(){
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(fileName))){
            String line;

            while ((line = reader.readLine()) != null) {
                insertRecord(createRecordFrom(line.trim()));
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public abstract T createRecordFrom(String line);

    public ArrayList<T> returnAllRecords() {
        return records;
    }

    public boolean contains(String key) {
        for (T record : records) {
            if (record.getSearchKey().equals(key)) {
                return true;
            }
        }
        return false;
    }

    public T getRecord(String key) {
        for (T record : records) {
            if (record.getSearchKey().equals(key)) {
                return record;
            }
        }
        return null;
    }

    public boolean insertRecord(T record) {
        if (contains(record.getSearchKey())) {
            return false;
        }
        records.add(record);
        return true;
    }

    public void deleteRecord(String key) {
        for (T record : records) {
            if (record.getSearchKey().equals(key)) {
                records.remove(record);
                return;
            }
        }
    }

    public void saveToFile(){
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName))) {
            for (T record : records) {
                writer.write(record.lineRepresentation());
                writer.newLine();
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

}
