/**
 * Description: Demonstrates the Scalable interface and shape scaling.
 * Author: Brandon Maloney
 * Date: 2025-11-14
 */
public class Demo {

    public static void scaleAll(Scalable[] items, double factor) {
        System.out.println("\n--- Scaling All Items by " + factor + " ---");

        for (Scalable item : items) {
            System.out.println("Before: " + item);
            item.scale(factor);
            System.out.println("After:  " + item + "\n");
        }
    }

    public static void main(String[] args) {

        Scalable[] shapes = {
            new Ellipse(5, 3),
            new Circle(4),
            new Triangle(3, 4, 5),
            new EquilateralTriangle(6)
        };

        scaleAll(shapes, 2.0); // double the size of every shape
    }
}
