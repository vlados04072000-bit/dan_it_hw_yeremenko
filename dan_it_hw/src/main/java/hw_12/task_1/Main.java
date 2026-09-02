package hw_12.task_1;
import java.util.InputMismatchException;
import java.util.Scanner;



public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        boolean running = true;

        while (running) {

            try {
                System.out.println("Choose operation:");
                System.out.println("1 - Addition");
                System.out.println("2 - Subtraction");
                System.out.println("3 - Division");
                System.out.println("4 - Multiplication");

                int operation;

                try {
                    operation = scanner.nextInt();
                } catch (InputMismatchException e) {
                    throw new ValueException();
                }

                System.out.println("Enter first number:");

                double firstNumber;

                try {
                    firstNumber = scanner.nextDouble();
                } catch (InputMismatchException e) {
                    throw new ValueException();
                }

                System.out.println("Enter second number:");

                double secondNumber;

                try {
                    secondNumber = scanner.nextDouble();
                } catch (InputMismatchException e) {
                    throw new ValueException();
                }

                double result = calculator.calculate(
                        firstNumber,
                        secondNumber,
                        operation
                );

                System.out.println("Result: " + result);

            } catch (DivisionByZeroException e) {

                System.out.println(e.getMessage());

            } catch (ValueException e) {

                System.out.println(e.getMessage());
                scanner.nextLine();

            } catch (UnknownException e) {

                System.out.println(e.getMessage());

            } catch (Exception e) {

                System.out.println("An unknown error occurred.");
            }

            System.out.println("Do you want to perform another operation?");
            System.out.println("Enter '+' to continue or '-' to exit:");

            String answer = scanner.next();

            if (answer.equalsIgnoreCase("-")) {
                running = false;
            }
        }

        System.out.println("Calculator closed.");

        scanner.close();

    }
}
