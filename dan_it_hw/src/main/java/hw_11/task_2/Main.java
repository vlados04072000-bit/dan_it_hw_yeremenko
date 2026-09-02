package hw_11.task_2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Person anatoliy = new Person("Anatoliy", "Anatoliyovich", 45, 5000);
        Person igor = new Person("Igor", "Igorevich", 34, 3000);
        Person bogdan = new Person("Bogdan", "Bogdanovich", 56, 2500);
        Person olga = new Person("Olga", "Olegivna", 71, 6300);
        Person oksana = new Person("Oksana", "Oleksandrivna", 76, 4000);

        List<Person> personList = new ArrayList<>();
        personList.add(anatoliy);
        personList.add(igor);
        personList.add(bogdan);
        personList.add(olga);
        personList.add(oksana);

        System.out.println(personList);
        List<String> firstList = personList.stream().filter(person -> person.getAge() < 70).map(person -> person.getName()).toList();
       System.out.println(firstList);


    }
}
