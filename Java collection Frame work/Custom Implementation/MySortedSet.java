package custom;

import java.util.AbstractSet;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;
import java.util.TreeSet;

public class MySortedSet<E> extends AbstractSet<E>
        implements SortedSet<E> {

    private SortedSet<E> data = new TreeSet<>();

    @Override
    public Comparator<? super E> comparator() {
        return data.comparator();
    }

    @Override
    public SortedSet<E> subSet(E from, E to) {
        return data.subSet(from, to);
    }

    @Override
    public SortedSet<E> headSet(E to) {
        return data.headSet(to);
    }

    @Override
    public SortedSet<E> tailSet(E from) {
        return data.tailSet(from);
    }

    @Override
    public E first() {
        return data.first();
    }

    @Override
    public E last() {
        return data.last();
    }

    @Override
    public Iterator<E> iterator() {
        return data.iterator();
    }

    @Override
    public int size() {
        return data.size();
    }

    @Override
    public boolean add(E element) {
        return data.add(element);
    }

    @Override
    public boolean remove(Object element) {
        return data.remove(element);
    }

    @Override
    public void clear() {
        data.clear();
    }

    public static void main(String[] args) {

        MySortedSet<Integer> numbers = new MySortedSet<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);
        numbers.add(30);
        numbers.add(10);

        System.out.println("=== MY SORTED SET ===");
        System.out.println("Numbers: " + numbers);

        System.out.println("First element: " + numbers.first());
        System.out.println("Last element: " + numbers.last());

        System.out.println("Head Set: " + numbers.headSet(40));
        System.out.println("Tail Set: " + numbers.tailSet(30));

        numbers.remove(20);

        System.out.println("After removal: " + numbers);
    }
}