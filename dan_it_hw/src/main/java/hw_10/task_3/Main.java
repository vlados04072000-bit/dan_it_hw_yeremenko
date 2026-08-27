package hw_10.task_3;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.time.DayOfWeek;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd.MM.yyyy");

        System.out.print("Enter date (dd.MM.yyyy): ");

        String input = scanner.nextLine();

        LocalDate date = LocalDate.parse(input, formatter);

        LocalDateTime dateTime = date.atStartOfDay();

        boolean result = isWeekend(dateTime);

        System.out.println("Is weekend: " + result);

        scanner.close();


    }
    public static boolean isWeekend(LocalDateTime dateTime) {

        DayOfWeek day = dateTime.getDayOfWeek();

        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }
}
