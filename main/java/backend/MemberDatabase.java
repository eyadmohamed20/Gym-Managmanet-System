package backend;

public class MemberDatabase extends Database<Member> {

    public MemberDatabase(String line) {
        super(line);
    }

    @Override
    public Member createRecordFrom(String line) {
        String[] fields = line.split(",");
        Member m = new Member(fields[0],fields[1],fields[2],fields[3],fields[4],fields[5]);
        return m;
    }
    
}
