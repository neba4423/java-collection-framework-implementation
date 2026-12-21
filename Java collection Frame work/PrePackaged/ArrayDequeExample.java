import java.util.ArrayDeque;
import java.util.Queue;

public class ArrayDequeExample {

    public static void main(String[] args) {

        Queue<String> tasks = new ArrayDeque<>();

        tasks.offer("Task A");
        tasks.offer("Task B");
        tasks.offer("Task C");

        System.out.println("Queue: " + tasks);

        System.out.println("Head: " + tasks.peek());

        tasks.poll();

        System.out.println("After removal: " + tasks);
    }
}