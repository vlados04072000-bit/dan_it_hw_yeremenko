package hw_4;

import java.util.Scanner;

public class task_5 {
    public static void main(String[] args) {
        int[] array = new int[10];

        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (Math.random() * 100);
        }


        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number (0-99):");
        int value = scanner.nextInt();

        boolean found = false;

        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("This number is present in the array");
        } else {
            System.out.println("This number is not present in the array");
        }
    }
}

