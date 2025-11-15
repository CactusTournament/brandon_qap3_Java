/**
 * Description: Base class representing a person with name, age, and gender.
 * Author: Brandon Maloney
 * Date: 2025-11-08
 */
import java.util.Objects;

public class Person {

    protected String myName;     // person's name
    protected int myAge;         // person's age
    protected String myGender;   // "M" or "F"

    // Primary constructor
    public Person(String name, int age, String gender) {
        setName(name);
        setAge(age);
        setGender(gender);
    }

    // Copy constructor
    public Person(Person other) {
        this(other.myName, other.myAge, other.myGender);
    }

    // Getters
    public String getName() {
        return myName;
    }

    public int getAge() {
        return myAge;
    }

    public String getGender() {
        return myGender;
    }

    // Setters with validation
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
        myName = name.trim();
    }

    public void setAge(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120.");
        }
        myAge = age;
    }

    public void setGender(String gender) {
        if (gender == null || (!gender.equalsIgnoreCase("M") && !gender.equalsIgnoreCase("F"))) {
            throw new IllegalArgumentException("Gender must be 'M' or 'F'.");
        }
        myGender = gender.toUpperCase();
    }

    @Override
    public String toString() {
        return myName + ", age: " + myAge + ", gender: " + myGender;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Person)) return false;
        Person other = (Person) obj;
        return myAge == other.myAge &&
               myName.equals(other.myName) &&
               myGender.equals(other.myGender);
    }

    @Override
    public int hashCode() {
        return Objects.hash(myName, myAge, myGender);
    }
}
