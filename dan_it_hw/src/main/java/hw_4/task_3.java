package hw_4;

import java.util.Scanner;

public class task_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Capacity that can be stored in the warehouse: ");
        int capacity = scanner.nextInt();

        int current = 0;

        while (current < capacity) {

            int remaining = capacity - current;
            System.out.println("Space left: " + remaining + "kg");

            System.out.println("Enter the weight of metal to be delivered: ");
            int weight = scanner.nextInt();

            if (weight < 5) {
                System.out.println("Cannot accept: minimum weight 5 kg!");
                continue;
            }

            if (weight > remaining) {
                System.out.println("Unable to accept: not enough storage space!");
                continue;
            }

            current += weight;
            System.out.println("Accept " + weight + "kg of metal");
        }

        System.out.println("The warehouse is completely full!");
        scanner.close();


    }
}
