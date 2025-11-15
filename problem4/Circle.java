/**
 * Description: Represents a circle as a special case of an ellipse (a = b = r). Supports scaling using the Scalable interface.
 * Author: Brandon Maloney
 * Date: 2025-11-14
 */
public class Circle extends Ellipse {

    public Circle(double radius) {
        super(radius, radius);
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive.");
        }
    }

    @Override
    public String toString() {
        return "Circle | " + super.toString();
    }
}
