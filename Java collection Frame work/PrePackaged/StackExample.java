import java.util.Stack;

public class StackExample {

    public static void main(String[] args) {

        Stack<Integer> numbers = new Stack<>();

        // Push elements
        numbers.push(10);
        numbers.push(20);
        numbers.push(30);
        numbers.push(40);

        System.out.println("Stack: " + numbers);

        // View the top element
        System.out.println("Top element: " + numbers.peek());

        // Remove the top element
        System.out.println("Removed: " + numbers.pop());

        // Search element
        System.out.println("Position of 20: " + numbers.search(20));

        System.out.println("Final Stack: " + numbers);
    }
}