/**
 * Description: Represents an ellipse shape characterized by major and minor axes.
 * Author: Brandon Maloney
 * Date: 2025-11-11
 */
public class Ellipse extends Shape {

    private double a; // major axis
    private double b; // minor axis

    public Ellipse(double axis1, double axis2) {
        super("Ellipse");

        if (axis1 <= 0 || axis2 <= 0) {
            throw new IllegalArgumentException("Ellipse axes must be positive values.");
        }

        // Ensure a >= b
        this.a = Math.max(axis1, axis2);
        this.b = Math.min(axis1, axis2);
    }

    @Override
    public double getArea() {
        return Math.PI * a * b;
    }

    @Override
    public double getPerimeter() {
        if (a == b) {
            return 2 * Math.PI * a; // circle case
        }

        // Ramanujan approximation
        double term = Math.pow(a - b, 2) / (2);
        return Math.PI * Math.sqrt(2 * (a * a + b * b) - term);
    }

    @Override
    public String toString() {
        return super.toString() + " (a=" + a + ", b=" + b + ")";
    }
}
