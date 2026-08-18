package task_1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Car car1 = new Car("BMW", 250);
        Car car2 = new Car("Lada", 180);
        Car car3 = new Car("Mersedes", 240);
        Car car4 = new Car("Lanos", 200);
        Car car5 = new Car("Matis", 140);

        CarComparator carComparator = new CarComparator();

        List<Car> carList = new ArrayList<>();
        carList.add(car1);
        carList.add(car2);
        carList.add(car3);
        carList.add(car4);
        carList.add(car5);

        System.out.println(carList);

        carList.sort(carComparator);
        System.out.println(carList);


    }
}
