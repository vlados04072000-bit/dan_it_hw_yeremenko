package hw_8.task_3.Dequeue;

import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {

        Deque<String> dequeue = new ArrayDeque<>();
        dequeue.addFirst("Book");
        dequeue.addFirst("Game");
        dequeue.addFirst("Telephone");
        dequeue.addFirst("PC");
        dequeue.addLast("PS 5");
        dequeue.addLast("X-box");
        dequeue.addLast("Scissors");
        dequeue.addLast("Plane");
        System.out.println(dequeue);

        System.out.println(dequeue.getFirst());
        System.out.println(dequeue.getLast());
        System.out.println(dequeue);
        System.out.println(dequeue.peekFirst());
        System.out.println(dequeue.peekLast());
        System.out.println(dequeue.pollFirst());
        System.out.println(dequeue);
        System.out.println(dequeue.pollLast());
        System.out.println(dequeue);
        System.out.println(dequeue.pop());
        System.out.println(dequeue);
        System.out.println(dequeue.removeFirst());
        System.out.println(dequeue);
        System.out.println(dequeue.removeLast());
        System.out.println(dequeue);
        System.out.println(dequeue.removeFirstOccurrence("Game"));
        System.out.println(dequeue);
        System.out.println(dequeue.removeLastOccurrence("PS"));
        System.out.println(dequeue);
    }

    public static String getSpecificValue(Deque<String> deque, int index) {
        String result = " ";
        int currentIndex = 0;
        for (String value : deque) {
            if(currentIndex == index) {
                result = value;
                break;
            }
            currentIndex++;
        }
        return result;

    }
}
