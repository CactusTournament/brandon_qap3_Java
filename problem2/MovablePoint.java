/**
 * Description: MovablePoint extends Point and adds velocity components.
 * Author: Brandon Maloney
 * Date: 2025-11-08
 */
import java.util.Objects;

public class MovablePoint extends Point {

    private float xSpeed = 0.0f;
    private float ySpeed = 0.0f;

    public MovablePoint() {}

    public MovablePoint(float xSpeed, float ySpeed) {
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    public MovablePoint(float x, float y, float xSpeed, float ySpeed) {
        super(x, y);
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    // Copy constructor
    public MovablePoint(MovablePoint other) {
        super(other.getX(), other.getY());
        this.xSpeed = other.xSpeed;
        this.ySpeed = other.ySpeed;
    }

    public float getXSpeed() {
        return xSpeed;
    }

    public void setXSpeed(float xSpeed) {
        this.xSpeed = xSpeed;
    }

    public float getYSpeed() {
        return ySpeed;
    }

    public void setYSpeed(float ySpeed) {
        this.ySpeed = ySpeed;
    }

    public void setSpeed(float xSpeed, float ySpeed) {
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    public float[] getSpeed() {
        return new float[]{xSpeed, ySpeed};
    }

    @Override
    public String toString() {
        return super.toString() + ",speed=(" + xSpeed + "," + ySpeed + ")";
    }

    public MovablePoint move() {
        setX(getX() + xSpeed);  
        setY(getY() + ySpeed);
        return this;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (!(obj instanceof MovablePoint)) return false;

        MovablePoint other = (MovablePoint) obj;
        return Float.compare(xSpeed, other.xSpeed) == 0 &&
               Float.compare(ySpeed, other.ySpeed) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), xSpeed, ySpeed);
    }
}
