package backend;
import java.time.LocalDate;
public class MemberClassRegistrationDatabase extends Database<MemberClassRegistration> {

    public MemberClassRegistrationDatabase(String fileName) {
        super(fileName);
    }

    @Override
    public MemberClassRegistration createRecordFrom(String line) {
        String[] fields = line.split(",");
        MemberClassRegistration m=new MemberClassRegistration(fields[0],fields[1], LocalDate.parse(fields[2]),fields[3]);
        return m;
    }

}
