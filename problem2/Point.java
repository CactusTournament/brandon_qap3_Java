/**
 * Description: Represents a 2D point with x and y coordinates.
 * Author: Brandon Maloney
 * Date: 2025-11-08
 */
import java.util.Objects;

public class Point {

    private float x = 0.0f;
    private float y = 0.0f;

    public Point() {}

    public Point(float x, float y) {
        setXY(x, y);
    }

    // Copy constructor
    public Point(Point other) {
        this(other.x, other.y);
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public void setXY(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public float[] getXY() {
        return new float[]{x, y};
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Point)) return false;

        Point other = (Point) obj;
        return Float.compare(x, other.x) == 0 &&
               Float.compare(y, other.y) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
