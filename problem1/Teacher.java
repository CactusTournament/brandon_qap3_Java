/**
 * Description: Teacher class extends Person and adds subject and salary.
 * Author: Brandon Maloney
 * Date: 2025-11-08
 */
import java.util.Objects;

public class Teacher extends Person {

    private String mySubject;  // subject taught
    private double mySalary;   // annual salary

    // Main constructor
    public Teacher(String name, int age, String gender, String subject, double salary) {
        super(name, age, gender);
        setSubject(subject);
        setSalary(salary);
    }

    // Copy constructor
    public Teacher(Teacher other) {
        this(other.myName, other.myAge, other.myGender, other.mySubject, other.mySalary);
    }

    // Getters
    public String getSubject() {
        return mySubject;
    }

    public double getSalary() {
        return mySalary;
    }

    // Setters with validation
    public void setSubject(String subject) {
        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject cannot be null or empty.");
        }
        mySubject = subject.trim();
    }

    public void setSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
        mySalary = salary;
    }

    @Override
    public String toString() {
        return super.toString() + ", subject: " + mySubject + ", salary: " + mySalary;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (!(obj instanceof Teacher)) return false;

        Teacher other = (Teacher) obj;
        return mySubject.equals(other.mySubject) &&
               Double.compare(mySalary, other.mySalary) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), mySubject, mySalary);
    }
}
