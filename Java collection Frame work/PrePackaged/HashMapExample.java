import java.util.HashMap;
import java.util.Map;

public class HashMapExample {

    public static void main(String[] args) {

        Map<Integer, String> students = new HashMap<>();

        students.put(101, "Abel");
        students.put(102, "Sara");
        students.put(103, "Daniel");

        System.out.println("Students: " + students);

        System.out.println("Student 101: "
                + students.get(101));

        students.remove(102);

        System.out.println("After removal: " + students);

        System.out.println("Contains key 103: "
                + students.containsKey(103));

        System.out.println("Size: " + students.size());

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " = "
                    + entry.getValue());
        }
    }
}