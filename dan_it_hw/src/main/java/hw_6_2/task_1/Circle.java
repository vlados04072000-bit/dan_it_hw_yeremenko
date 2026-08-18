package hw_6_2.task_1;

public class Circle extends Figure {

    double radius;

    public static final double PI = 3.14;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + radius +
                '}';
    }

    @Override
    public double getPerimeter() {
        return (this.radius * PI * 2);
    }

    @Override
    public double getArea() {
        return (PI * this.radius * this.radius);
    }
}
