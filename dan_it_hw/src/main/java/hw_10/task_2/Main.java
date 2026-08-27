package hw_10.task_2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formattedData = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String formattingData = currentDateTime.format(formattedData);
        System.out.println("Available date " + formattingData);

        System.out.print("Enter number of days: ");
        int days = scanner.nextInt();

        System.out.print("Enter number of hours: ");
        int hours = scanner.nextInt();

        LocalDateTime result =
                calculateFutureDateTime(currentDateTime, days, hours);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        System.out.println("Current date and time: "
                + currentDateTime.format(formatter));

        System.out.println("Result: "
                + result.format(formatter));

        scanner.close();


    }

    public static LocalDateTime calculateFutureDateTime(LocalDateTime dateTime, int days, int hours){
        dateTime = dateTime.plusDays(days);
        dateTime = dateTime.plusHours(hours);
        return dateTime;
    }


}
