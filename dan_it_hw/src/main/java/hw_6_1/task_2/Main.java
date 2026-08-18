package hw_6_1.task_2;

public class Main {

    public static void main(String[] args) {

        Vehicle vehicle = new Vehicle("Vehicle", 50);
        Car car = new Car("Toyota Camry", 120, 5);
        Truck truck = new Truck("Volvo FH16", 80, 20.5);

        vehicle.move();
        vehicle.stop();

        System.out.println();

        car.move();
        car.stop();

        System.out.println();

        truck.move();
        truck.stop();
    }
}
