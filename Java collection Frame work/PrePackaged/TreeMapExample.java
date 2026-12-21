import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {

    public static void main(String[] args) {

        Map<Integer, String> students = new TreeMap<>();

        students.put(103, "Daniel");
        students.put(101, "Abel");
        students.put(102, "Sara");

        System.out.println("Students: " + students);

        System.out.println("Student 101: "
                + students.get(101));

        students.remove(102);

        System.out.println("After removal: " + students);
    }
}