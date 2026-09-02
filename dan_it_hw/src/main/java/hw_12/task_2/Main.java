package hw_12.task_2;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle("Car", 200, 3000, 4);
        Vehicle vehicle1 = null;

        Optional<Vehicle> optionalVehicle = Optional.of(vehicle);


        System.out.println("isPresent: " + optionalVehicle.isPresent());


        System.out.println("isEmpty: " + optionalVehicle.isEmpty());


        System.out.println("get: " + optionalVehicle.get());


        optionalVehicle.ifPresent(v ->
                System.out.println("ifPresent: " + v)
        );


        Vehicle defaultVehicle = new Vehicle(
                "BMW",
                300,
                10000,
                4
        );

        System.out.println("orElse: " +
                optionalVehicle.orElse(defaultVehicle)
        );


        System.out.println("orElseGet: " +
                optionalVehicle.orElseGet(() ->
                        new Vehicle("BMW", 300, 15000, 4)
                )
        );


        System.out.println("orElseThrow: " +
                optionalVehicle.orElseThrow()
        );

        Optional<Vehicle> optionalNullVehicle =
                Optional.ofNullable(vehicle1);


        System.out.println("isPresent: " +
                optionalNullVehicle.isPresent());


        System.out.println("isEmpty: " +
                optionalNullVehicle.isEmpty());


        optionalNullVehicle.ifPresent(v ->
                System.out.println("ifPresent: " + v)
        );


        System.out.println("orElse: " +
                optionalNullVehicle.orElse(defaultVehicle)
        );


        System.out.println("orElseGet: " +
                optionalNullVehicle.orElseGet(() ->
                        new Vehicle("BMW", 300, 15000, 4)
                )
        );


        try {
            System.out.println("orElseThrow: " +
                    optionalNullVehicle.orElseThrow()
            );
        } catch (Exception e) {
            System.out.println("orElseThrow: " +
                    e.getClass().getSimpleName()
            );
        }
    }

}
