package task_2;

public class RestVehicle {

    private static RestVehicle instance;

    private RestVehicle() {

    }

    public static RestVehicle getInstance() {
        if(instance == null) {
            instance = new RestVehicle();
        }
        return instance;
    }

    public static void setInstance(RestVehicle instance) {
        RestVehicle.instance = instance;
    }

    public void launchVehicle() {

    }

    public void exitFromVehicle() {

    }

    public void turnOnTheAlarm() {

    }
}
