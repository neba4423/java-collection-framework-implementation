import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {

    public static void main(String[] args) {

        List<String> students = new ArrayList<>();

        // Adding elements
        students.add("Abel");
        students.add("Sara");
        students.add("Daniel");
        students.add("Abel");

        // Display elements
        System.out.println("Students: " + students);

        // Access element
        System.out.println("Student at index 1: "
                + students.get(1));

        // Remove element
        students.remove("Sara");

        // Check element
        System.out.println("Contains Abel: "
                + students.contains("Abel"));

        // Display size
        System.out.println("Size: " + students.size());

        // Display using loop
        for (String student : students) {
            System.out.println(student);
        }
    }
}