import java.util.LinkedList;
import java.util.Queue;

public class LinkedListQueueExample {

    public static void main(String[] args) {

        Queue<String> tasks = new LinkedList<>();

        tasks.offer("Task 1");
        tasks.offer("Task 2");
        tasks.offer("Task 3");

        System.out.println("Tasks: " + tasks);

        System.out.println("First task: " + tasks.peek());

        System.out.println("Completed: " + tasks.poll());

        System.out.println("Remaining tasks: " + tasks);
    }
}