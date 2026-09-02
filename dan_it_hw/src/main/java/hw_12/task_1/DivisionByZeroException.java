package hw_12.task_1;

public class DivisionByZeroException extends  Exception {

    public DivisionByZeroException() {
        super("Error: Division by zero is impossible!");
    }
}
