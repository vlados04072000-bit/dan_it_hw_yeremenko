package hw_6_2.task_1;

public class Triangle extends Figure {

    double base;
    double height;
    double sade1;
    double side2;

    public Triangle(double base, double height, double sade1, double side2) {
        this.base = base;
        this.height = height;
        this.sade1 = sade1;
        this.side2 = side2;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getSade1() {
        return sade1;
    }

    public void setSade1(double sade1) {
        this.sade1 = sade1;
    }

    public double getSide2() {
        return side2;
    }

    public void setSide2(double side2) {
        this.side2 = side2;
    }

    @Override
    public String toString() {
        return "Triangle{" +
                "base=" + base +
                ", height=" + height +
                ", sade1=" + sade1 +
                ", side2=" + side2 +
                '}';
    }

    @Override
    public double getPerimeter() {
        return (this.base + this.sade1 + this.side2);
    }

    @Override
    public double getArea() {
        return ((this.base / 2) * this.height);
    }
}
