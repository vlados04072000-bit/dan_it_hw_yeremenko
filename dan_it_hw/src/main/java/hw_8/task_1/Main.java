package hw_8.task_1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Map<String, Person> map = new HashMap<>();
        Scanner scanner = new Scanner(System.in);


        while (true) {

            System.out.println("\nEnter command: addPerson, getPerson or exit");
            String command = scanner.nextLine();

            switch (command) {

                case "addPerson":

                    System.out.println("Enter surname:");
                    String surname = scanner.nextLine();

                    String key = surname.toUpperCase();

                    if (map.containsKey(key)) {

                        System.out.println("A person with this surname already exists.");
                        System.out.println("Do you want to replace the information? (yes/no)");

                        String answer = scanner.nextLine();

                        if (!answer.equalsIgnoreCase("yes")) {
                            System.out.println("Information was not changed.");
                            break;
                        }
                    }

                    System.out.println("Enter name:");
                    String name = scanner.nextLine();

                    int age;

                    while (true) {

                        System.out.println("Enter age:");

                        String ageInput = scanner.nextLine();

                        try {
                            age = Integer.parseInt(ageInput);
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Error! Age must be a number.");
                        }
                    }

                    Person person = new Person(name, age);

                    map.put(key, person);

                    System.out.println("Person was successfully added.");

                    break;


                case "getPerson":

                    System.out.println("Enter surname:");
                    String searchSurname = scanner.nextLine();

                    String searchKey = searchSurname.toUpperCase();

                    if (map.containsKey(searchKey)) {

                        Person foundPerson = map.get(searchKey);

                        System.out.println("Person found:");
                        System.out.println("Surname: " + searchKey);
                        System.out.println(foundPerson);

                    } else {

                        if (map.isEmpty()) {

                            System.out.println("The list of people is empty.");

                        } else {

                            System.out.println(
                                    "There is no person with surname " +
                                            searchSurname +
                                            " in the list."
                            );

                            System.out.println("Available surnames:");

                            for (String surnameKey : map.keySet()) {
                                System.out.println(surnameKey);
                            }
                        }
                    }

                    break;


                case "exit":

                    System.out.println("Program has been terminated.");
                    scanner.close();
                    return;


                default:

                    System.out.println(
                            "Unknown operation. Please try again."
                    );
            }
        }






    }
}
