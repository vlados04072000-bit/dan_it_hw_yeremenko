package hw_10.task_5;

import java.time.Duration;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {

        LocalDateTime start = LocalDateTime.of(2025, 10, 25, 20, 40);
        LocalDateTime end = LocalDateTime.of(2026, 8, 27, 14, 55);

        System.out.println(calculateDifference(start, end));


    }
    public static String calculateDifference(LocalDateTime start, LocalDateTime end){
        Duration duration = Duration.between(start, end);
        long days = duration.toDays();
        long hours = duration.toHours() % 24;
        long minutes = duration.toMinutes() % 60;
        return days + " days, " + hours + " hours, " + minutes + " minutes";

    }

}
