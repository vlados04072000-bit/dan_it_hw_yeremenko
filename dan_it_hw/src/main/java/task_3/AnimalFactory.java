package task_3;

public class AnimalFactory {
    public static Animal getcreateAnimal(String createAnimal) {
        switch (createAnimal) {
            case "Dog":
                return new Dog();
            case "Cat":
                return new Cat();
            case "Bird":
                return new Bird();
            default:
                System.out.println("There is no such animals: " + createAnimal);
                return null;
        }


    }

}
