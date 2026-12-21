package custom;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class MySet<E> extends AbstractSet<E> implements Set<E> {

    private Set<E> data = new LinkedHashSet<>();

    @Override
    public boolean add(E element) {
        return data.add(element);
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
    public boolean remove(Object element) {
        return data.remove(element);
    }

    @Override
    public void clear() {
        data.clear();
    }

    public static void main(String[] args) {

        MySet<String> students = new MySet<>();

        students.add("Abel");
        students.add("Sara");
        students.add("Daniel");
        students.add("Abel");

        System.out.println("=== MY SET ===");
        System.out.println("Students: " + students);

        students.remove("Sara");

        System.out.println("After removal: " + students);
        System.out.println("Contains Abel: "
                + students.contains("Abel"));

        System.out.println("Size: " + students.size());
    }
}