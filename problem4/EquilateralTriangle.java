/**
 * Description: Represents an equilateral triangle. All sides are equal. Inherits scaling behavior from Triangle.
 * Author: Brandon Maloney
 * Date: 2025-11-14
 */
public class EquilateralTriangle extends Triangle {

    public EquilateralTriangle(double side) {
        super(side, side, side);
        if (side <= 0) {
            throw new IllegalArgumentException("Side length must be positive.");
        }
    }

    @Override
    public String toString() {
        return "EquilateralTriangle | " + super.toString();
    }
}
