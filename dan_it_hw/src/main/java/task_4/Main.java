package task_4;

public class Main {
    public static void main(String[] args) {
        Car car = new Car.Builder().
                setModel("Tesla")
                .setPrice(39999)
                .setMaxSpeed(230)
                .setCountOfWheels(4)
                .build();
        System.out.println(car);
    }
}
