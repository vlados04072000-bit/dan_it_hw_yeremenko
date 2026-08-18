package hw_6_1.task_1;

public class Main {

    public static void main(String[] args) {

        Bird bird = new Bird();
        Fish fish = new Fish();
        Dog dog = new Dog();

        System.out.println("Bird:");
        bird.eat();
        bird.sleep();
        bird.fly();

        System.out.println();

        System.out.println("Fish:");
        fish.eat();
        fish.sleep();
        fish.swim();

        System.out.println();

        System.out.println("Dog:");
        dog.eat();
        dog.sleep();
        dog.bark();
    }
}

