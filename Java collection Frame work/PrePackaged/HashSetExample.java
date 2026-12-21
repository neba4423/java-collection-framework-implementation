import java.util.HashSet;
import java.util.Set;

public class HashSetExample {

    public static void main(String[] args) {

        Set<String> students = new HashSet<>();

        students.add("Abel");
        students.add("Sara");
        students.add("Daniel");
        students.add("Abel");

        System.out.println("Students: " + students);

        students.remove("Sara");

        System.out.println("After removal: " + students);

        System.out.println("Contains Abel: "
                + students.contains("Abel"));

        System.out.println("Size: " + students.size());
    }
}
