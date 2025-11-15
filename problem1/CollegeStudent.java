/**
 * Description: CollegeStudent extends Student and adds major and year.
 * Author: Brandon Maloney
 * Date: 2025-11-08
 */
import java.util.Objects;

public class CollegeStudent extends Student {

    private String myMajor; // field of study
    private int myYear;     // 1 = Frosh, 2 = Soph, etc.

    // Main constructor
    public CollegeStudent(String name, int age, String gender,
                          String idNum, double gpa, int year, String major) {
        super(name, age, gender, idNum, gpa);
        setYear(year);
        setMajor(major);
    }

    // Copy constructor
    public CollegeStudent(CollegeStudent other) {
        this(other.myName, other.myAge, other.myGender,
             other.myIdNum, other.myGPA, other.myYear, other.myMajor);
    }

    // Getters
    public int getYear() {
        return myYear;
    }

    public String getMajor() {
        return myMajor;
    }

    // Setters with validation
    public void setYear(int year) {
        if (year < 1 || year > 5) {  
            // 5 allows for super-senior / extra year cases (edge case consideration)
            throw new IllegalArgumentException("Year must be between 1 and 5.");
        }
        myYear = year;
    }

    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) {
            throw new IllegalArgumentException("Major cannot be null or empty.");
        }
        myMajor = major.trim();
    }

    @Override
    public String toString() {
        return super.toString() + ", year: " + myYear + ", major: " + myMajor;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (!(obj instanceof CollegeStudent)) return false;

        CollegeStudent other = (CollegeStudent) obj;
        return myYear == other.myYear &&
               myMajor.equals(other.myMajor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), myYear, myMajor);
    }
}
