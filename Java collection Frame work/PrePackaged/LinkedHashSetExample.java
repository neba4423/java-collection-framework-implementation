import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetExample {

    public static void main(String[] args) {

        Set<String> students = new LinkedHashSet<>();

        students.add("Abel");
        students.add("Sara");
        students.add("Daniel");
        students.add("Abel");

        System.out.println("Students: " + students);

        students.remove("Sara");

        System.out.println("After removal: " + students);
    }
}
