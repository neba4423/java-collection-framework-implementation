import java.util.Vector;

public class VectorExample {

    public static void main(String[] args) {

        Vector<String> students = new Vector<>();

        students.add("Abel");
        students.add("Sara");
        students.add("Daniel");

        System.out.println("Students: " + students);

        students.addElement("John");

        System.out.println("After adding: " + students);

        students.remove("Sara");

        System.out.println("After removing: " + students);

        System.out.println("Capacity: " + students.capacity());

        System.out.println("Size: " + students.size());
    }
}