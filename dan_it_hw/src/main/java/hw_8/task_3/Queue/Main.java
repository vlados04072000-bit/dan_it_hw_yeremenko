package hw_8.task_3.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {

        Queue<String> queue = new LinkedList<>();
        queue.offer("Day");
        queue.offer("Month");
        queue.offer("Week");
        queue.offer("Video");
        queue.offer("Musik");
        queue.offer("Book");
        queue.offer("Game");

        System.out.println(queue);
        System.out.println("Getting the first element");
        System.out.println(queue.element());

        System.out.println(queue);
        System.out.println("Getting the first element");
        System.out.println(queue.peek());

        System.out.println(queue);
        System.out.println("Getting the first element and removing it");
        System.out.println(queue.poll());

        System.out.println(queue);
        System.out.println("Getting the first element and removing it");
        System.out.println(queue.remove());

        System.out.println(queue);

        System.out.println("Getting the number of elements");
        System.out.println(queue.size());

        System.out.println("Loop to output all elements one by one");
        for(String val : queue) {
            System.out.println(val);
        }






    }
}
