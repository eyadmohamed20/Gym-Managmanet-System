package backend;
import java.time.LocalDate;

public class MemberClassRegistration implements General{

    private String memberID;
    private String classID;
    private String status;
    private LocalDate registrationDate;

    public MemberClassRegistration(String memberID, String classID, LocalDate registrationDate, String status) {
        this.memberID = memberID;
        this.classID = classID;
        this.registrationDate = registrationDate;
        this.status = status;
    }

    public String getMemberID() {
        return memberID;
    }

    public String getClassID() {
        return classID;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String lineRepresentation (){
        return memberID + "," + classID + "," + registrationDate + "," + status ;
    }

    @Override
    public String getSearchKey(){
        return memberID + classID;
    }

}
