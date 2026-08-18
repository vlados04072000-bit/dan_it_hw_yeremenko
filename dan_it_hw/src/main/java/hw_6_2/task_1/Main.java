package hw_6_2.task_1;

public class Main {

    public static void main(String[] args) {
        Figure square = new Square(5);
        Figure triangle = new Triangle(4,3,3,5);
        Figure circle = new Circle(6);

        System.out.println("Perimeter of a square: "+ square.getPerimeter());
        System.out.println("Area of a square: " + square.getArea());

        System.out.println("Perimeter of a triangle: "+ triangle.getPerimeter());
        System.out.println("Area of a triangle: "+ triangle.getArea());

        System.out.println("Perimeter of a circle: "+ circle.getPerimeter());
        System.out.println("Area of a circle: "+ circle.getArea());




    }



}
