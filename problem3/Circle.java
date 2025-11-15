/**
 * Description: Represents a circle, which is a special case of an ellipse.
 * Author: Brandon Maloney
 * Date: 2025-11-11
 */
public class Circle extends Ellipse {

    public Circle(double radius) {
        super(radius, radius);
        if (radius <= 0) {
            throw new IllegalArgumentException("Circle radius must be positive.");
        }
    }

    @Override
    public String toString() {
        return "Circle | " + super.toString();
    }
}
