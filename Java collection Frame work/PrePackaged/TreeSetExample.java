import java.util.TreeSet;
import java.util.SortedSet;

public class TreeSetExample {

    public static void main(String[] args) {

        SortedSet<Integer> numbers = new TreeSet<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);
        numbers.add(30);

        System.out.println("Sorted numbers: " + numbers);

        System.out.println("First: " + numbers.first());

        System.out.println("Last: " + numbers.last());

        numbers.remove(30);

        System.out.println("After removal: " + numbers);
    }
}