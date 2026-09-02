package hw_12.task_1;

public class Calculator {

    public double calculate(double a, double b, int operation)
            throws DivisionByZeroException, UnknownException {

        switch (operation) {
            case 1:
                return a + b;

            case 2:
                return a - b;

            case 3:
                if (b == 0) {
                    throw new DivisionByZeroException();
                }
                return a / b;

            case 4:
                return a * b;

            default:
                throw new UnknownException();
        }
    }
}
