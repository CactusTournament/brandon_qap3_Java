/**
 * Description: Demonstrates functionality of Shape hierarchy.
 * Author: Brandon Maloney
 * Date: 2025-11-11
 */
public class Demo {

    public static void main(String[] args) {

        Shape[] shapes = {
            new Ellipse(5, 3),
            new Circle(4),
            new Triangle(3, 4, 5),
            new EquilateralTriangle(6)
        };

        for (Shape s : shapes) {
            System.out.println(s);
        }
    }
}
