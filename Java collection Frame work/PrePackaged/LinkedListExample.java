import java.util.LinkedList;
import java.util.List;

public class LinkedListExample {

    public static void main(String[] args) {

        List<String> students = new LinkedList<>();

        students.add("Abel");
        students.add("Sara");
        students.add("Daniel");

        // Add at the beginning
        ((LinkedList<String>) students).addFirst("John");

        // Add at the end
        ((LinkedList<String>) students).addLast("Mary");

        System.out.println("Students: " + students);

        // Remove first element
        ((LinkedList<String>) students).removeFirst();

        // Remove last element
        ((LinkedList<String>) students).removeLast();

        System.out.println("After removal: " + students);
    }
}