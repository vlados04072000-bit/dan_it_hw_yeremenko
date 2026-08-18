package task_3;

import static task_3.AnimalFactory.getcreateAnimal;

public class Main {
    public static void main(String[] args) {
        Animal dog = getcreateAnimal("Dog");
        Animal cat = getcreateAnimal("Cat");
        Animal bird = getcreateAnimal("Bird");
        Animal wrongAnimal = getcreateAnimal("Dino");

        System.out.println(dog);
        dog.speak();

        System.out.println(cat);
        cat.speak();

        System.out.println(bird);
        bird.speak();

        System.out.println(wrongAnimal);



    }
}
