/**
 * Description: Abstract base class representing a geometric shape. Provides name handling and enforces area/perimeter methods.
 * Author: Brandon Maloney
 * Date: 2025-11-11
 */
public abstract class Shape {

    private final String name;

    public Shape(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Shape name cannot be null or empty.");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    @Override
    public String toString() {
        return name + " | Area: " + String.format("%.4f", getArea()) +
               ", Perimeter: " + String.format("%.4f", getPerimeter());
    }
}
