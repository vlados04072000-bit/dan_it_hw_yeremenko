package hw_4;

import java.util.Scanner;

public class task_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter some number:  ");
        int a = scanner.nextInt();

        String numb = String.valueOf(a);

        String numbreversed = new StringBuilder(numb)
                .reverse()
                .toString();


        if (numb.equals(numbreversed)) {
            System.out.println("The number is a palindrome");
        }else {
            System.out.println("the number is not a palindrome");
        }



    }

}
