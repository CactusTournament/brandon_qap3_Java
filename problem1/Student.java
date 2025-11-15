/**
 * Description: Student class extends Person and adds ID number and GPA.
 * Author: Brandon Maloney
 * Date: 2025-11-08
 */
import java.util.Objects;

public class Student extends Person {

    protected String myIdNum;   // student ID
    protected double myGPA;     // grade point average

    // Main constructor with validation
    public Student(String name, int age, String gender, String idNum, double gpa) {
        super(name, age, gender);
        setIdNum(idNum);
        setGPA(gpa);
    }

    // Copy constructor
    public Student(Student other) {
        this(other.myName, other.myAge, other.myGender, other.myIdNum, other.myGPA);
    }

    // Getters
    public String getIdNum() {
        return myIdNum;
    }

    public double getGPA() {
        return myGPA;
    }

    // Setters with validation
    public void setIdNum(String idNum) {
        if (idNum == null || idNum.trim().isEmpty()) {
            throw new IllegalArgumentException("ID number cannot be null or empty.");
        }
        myIdNum = idNum.trim();
    }

    public void setGPA(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
        }
        myGPA = gpa;
    }

    @Override
    public String toString() {
        return super.toString() + ", ID: " + myIdNum + ", GPA: " + myGPA;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (!(obj instanceof Student)) return false;

        Student other = (Student) obj;
        return myIdNum.equals(other.myIdNum) &&
               Double.compare(myGPA, other.myGPA) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), myIdNum, myGPA);
    }
}
