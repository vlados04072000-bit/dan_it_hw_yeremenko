package hw_4;

import java.util.Scanner;

public class task_1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String word = "";
        String text = "";


        while (!word.equals("STOP")) {
            System.out.println("Enter some word:  ");
            word = scanner.nextLine();

            if (!word.equals("STOP")) {
                text += word + " ";

            }

        }
        System.out.println(text);







    }

}
