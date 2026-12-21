import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetExample {

    public static void main(String[] args) {

        SortedSet<Integer> numbers = new TreeSet<>();

        numbers.add(80);
        numbers.add(20);
        numbers.add(50);
        numbers.add(10);
        numbers.add(30);

        System.out.println("Sorted Set: " + numbers);

        System.out.println("First: " + numbers.first());

        System.out.println("Last: " + numbers.last());

        System.out.println("Head Set: " + numbers.headSet(50));

        System.out.println("Tail Set: " + numbers.tailSet(30));

        System.out.println("Sub Set: " + numbers.subSet(20, 80));
    }
}