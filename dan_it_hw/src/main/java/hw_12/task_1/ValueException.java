package hw_12.task_1;

public class ValueException extends Exception {

    public ValueException() {
        super("Error: You entered a non-numeric value. Please try again.");
    }
}
