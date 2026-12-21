import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {

    public static void main(String[] args) {

        Map<Integer, String> students = new LinkedHashMap<>();

        students.put(101, "Abel");
        students.put(102, "Sara");
        students.put(103, "Daniel");

        System.out.println("Students: " + students);

        students.put(104, "John");

        System.out.println("After adding: " + students);

        students.remove(102);

        System.out.println("After removing: " + students);
    }
}