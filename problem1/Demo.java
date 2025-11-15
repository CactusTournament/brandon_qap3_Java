/**
 * Description: Demo class to test Person, Student, Teacher, and CollegeStudent.
 * Author: Brandon Maloney
 * Date: 2025-11-08
 */
public class Demo {

    public static void main(String[] args) {

        Person bob = new Person("Coach Bob", 27, "M");
        System.out.println(bob);

        Student lynne = new Student("Lynne Brooke", 16, "F", "HS95129", 3.5);
        System.out.println(lynne);

        Teacher mrJava = new Teacher("Duke Java", 34, "M", "Computer Science", 50000);
        System.out.println(mrJava);

        CollegeStudent ima = new CollegeStudent("Ima Frosh", 18, "F", "UCB123", 4.0, 1, "English");
        System.out.println(ima);

        // Testing copy constructors (grade-5 bonus)
        System.out.println("\nCopy Constructor Tests:");
        System.out.println(new Person(bob));
        System.out.println(new Student(lynne));
        System.out.println(new Teacher(mrJava));
        System.out.println(new CollegeStudent(ima));
    }
}
