/**
 * Description: Represents a triangle with three sides and supports scaling.
 * Author: Brandon Maloney
 * Date: 2025-11-14
 */
public class Triangle extends Shape {

    protected double side1;
    protected double side2;
    protected double side3;

    public Triangle(double s1, double s2, double s3) {
        super("Triangle");

        if (!isValidTriangle(s1, s2, s3)) {
            throw new IllegalArgumentException("Invalid triangle: triangle inequality violated.");
        }

        this.side1 = s1;
        this.side2 = s2;
        this.side3 = s3;
    }

    private boolean isValidTriangle(double s1, double s2, double s3) {
        return s1 > 0 && s2 > 0 && s3 > 0 &&
               s1 + s2 > s3 &&
               s2 + s3 > s1 &&
               s3 + s1 > s2;
    }

    @Override
    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    @Override
    public double getArea() {
        double s = getPerimeter() / 2.0;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    @Override
    public void scale(double factor) {
        if (factor <= 0) {
            throw new IllegalArgumentException("Scale factor must be positive.");
        }
        side1 *= factor;
        side2 *= factor;
        side3 *= factor;
    }

    @Override
    public String toString() {
        return super.toString() +
               " (sides: " + side1 + ", " + side2 + ", " + side3 + ")";
    }
}
