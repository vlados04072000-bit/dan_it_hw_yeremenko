package hw_8.task_2;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Person person1 = new Person("Mukola", "Chmara", 22);
        Person person2 = new Person("Anatoliy", "Buk", 45);
        Person person3 = new Person("Olga", "Vus`", 36);
        Person person4 = new Person("Anatoliy", "Buk", 45);
        Person person5 = new Person("Anatoliy", "Buk", 20);
        Person person6 = new Person("Olga", "Vus`", 36);
        Person person7 = new Person("Olga", "Vus`", 36);

        Set<Person> personSet = new HashSet<>();
        personSet.add(person1);
        personSet.add(person2);
        personSet.add(person3);
        personSet.add(person4);
        personSet.add(person5);
        personSet.add(person6);
        personSet.add(person7);
        System.out.println(personSet);

        System.out.println(personSet.size());
        System.out.println(personSet.remove(person5));
        System.out.println(personSet);
        System.out.println(personSet.contains(person3));









    }




}
