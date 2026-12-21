import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueExample {

    public static void main(String[] args) {

        Queue<Integer> numbers = new PriorityQueue<>();

        numbers.offer(40);
        numbers.offer(10);
        numbers.offer(30);
        numbers.offer(20);

        System.out.println("Priority Queue: " + numbers);

        System.out.println("Head: " + numbers.peek());

        System.out.println("Removed: " + numbers.poll());

        System.out.println("After removal: " + numbers);
    }
}