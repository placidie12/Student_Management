package Model;
import java.sql.Date;

public class Student {

    private int id;
    private String FirstName;
    private String LastName;
    private String Email;
    private Date DateOfBirth;

    public Student(String firstName, String lastName, String email, Date dateOfBirth) {
        this.FirstName = firstName;
        this.LastName = lastName;
        this.Email = email;
        this.DateOfBirth = dateOfBirth;
    }

    public String getFirstName() {
        return FirstName;
    }
    public String getLastName() {
        return LastName;
    }
    public String getEmail() {
        return Email;
    }
    public Date getDateOfBirth() {
        return DateOfBirth;
    }
}