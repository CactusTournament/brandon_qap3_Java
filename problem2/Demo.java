/**
 * Description: Demonstrates the Point and MovablePoint classes.
 * Author: Brandon Maloney
 * Date: 2025-11-08
 */
public class Demo {

    public static void main(String[] args) {

        // Basic Point usage
        Point p1 = new Point(2.5f, 3.5f);
        System.out.println("Point p1: " + p1);

        // MovablePoint using all parameters
        MovablePoint mp1 = new MovablePoint(1.0f, 2.0f, 0.5f, 1.5f);
        System.out.println("MovablePoint mp1: " + mp1);

        // Move mp1 twice
        mp1.move();
        System.out.println("After 1 move: " + mp1);
        mp1.move();
        System.out.println("After 2 moves: " + mp1);

        // MovablePoint using speed-only constructor
        MovablePoint mp2 = new MovablePoint(0.2f, 0.2f);
        System.out.println("MovablePoint mp2 (speed only): " + mp2);

        // Copy constructor tests
        System.out.println("\nCopy Constructor Tests:");
        System.out.println(new Point(p1));
        System.out.println(new MovablePoint(mp1));
    }
}
