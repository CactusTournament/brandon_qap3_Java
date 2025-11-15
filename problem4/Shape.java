/**
 * Description: Abstract base class for geometric shapes. 
 * Implements the Scalable interface but leaves scale() abstract for subclasses. 
 * Provides name handling and formatted output for area/perimeter.
             
 * Author: Brandon Maloney
 * Date: 2025-11-14
 */
public abstract class Shape implements Scalable {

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
