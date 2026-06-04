package hw_4;

import java.util.Scanner;

public class task_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] names = { "Петя", "Маша", "Олена", "Федя", "Саша", "Антон", "Гліб"};
        int[] hours = { 10, 12, 14, 16, 18, 20 };
        String [] places = { "школи", "магазину", "церкви", "тренажерного залу", "кіно", "поліклініки"};

        System.out.println("Enter number (0-6): ");
        int a = scanner.nextInt();

        System.out.println("Enter number (0-5): ");
        int b = scanner.nextInt();

        System.out.println("Enter number (0-5): ");
        int c = scanner.nextInt();

        System.out.println( names[a] + " буде йти до " + places[c] + " o " + hours[b] + ":00");





    }
}
