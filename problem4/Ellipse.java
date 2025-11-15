/**
 * Description: Represents an ellipse with major axis a and minor axis b. Supports scaling using the Scalable interface.
 * Author: Brandon Maloney
 * Date: 2025-11-14
 */
public class Ellipse extends Shape {

    protected double a; // major axis
    protected double b; // minor axis

    public Ellipse(double axis1, double axis2) {
        super("Ellipse");

        if (axis1 <= 0 || axis2 <= 0) {
            throw new IllegalArgumentException("Axes must be positive numbers.");
        }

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

        double term = Math.pow(a - b, 2) / 2.0;
        return Math.PI * Math.sqrt(2.0 * (a * a + b * b) - term);
    }

    @Override
    public void scale(double factor) {
        if (factor <= 0) {
            throw new IllegalArgumentException("Scale factor must be positive.");
        }
        a *= factor;
        b *= factor;
    }

    @Override
    public String toString() {
        return super.toString() + " (a=" + a + ", b=" + b + ")";
    }
}
