package task_2;

public class Main {
    public static void main(String[] args) {

        RestVehicle restVehicle = RestVehicle.getInstance();
        RestVehicle restVehicle1 = RestVehicle.getInstance();
        RestVehicle restVehicle2 = RestVehicle.getInstance();
        RestVehicle restVehicle3 = RestVehicle.getInstance();

        System.out.println(restVehicle);
        System.out.println(restVehicle1);
        System.out.println(restVehicle2);
        System.out.println(restVehicle3);
    }
}
