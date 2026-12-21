package custom;

import java.util.AbstractQueue;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;

public class MyQueue<E> extends AbstractQueue<E> implements Queue<E> {

    private Queue<E> data = new ArrayDeque<>();

    @Override
    public boolean offer(E element) {
        return data.offer(element);
    }

    @Override
    public E poll() {
        return data.poll();
    }

    @Override
    public E peek() {
        return data.peek();
    }

    @Override
    public Iterator<E> iterator() {
        return data.iterator();
    }

    @Override
    public int size() {
        return data.size();
    }

    public static void main(String[] args) {

        MyQueue<String> tasks = new MyQueue<>();

        tasks.offer("Task 1");
        tasks.offer("Task 2");
        tasks.offer("Task 3");

        System.out.println("=== MY QUEUE ===");
        System.out.println("Tasks: " + tasks);

        System.out.println("First task: " + tasks.peek());

        System.out.println("Removed task: " + tasks.poll());

        System.out.println("Remaining tasks: " + tasks);
        System.out.println("Size: " + tasks.size());
    }
}