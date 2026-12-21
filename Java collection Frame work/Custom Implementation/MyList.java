package custom;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

public class MyList<E> extends AbstractList<E> implements List<E> {

    private List<E> data = new ArrayList<>();

    @Override
    public E get(int index) {
        return data.get(index);
    }

    @Override
    public int size() {
        return data.size();
    }

    @Override
    public void add(int index, E element) {
        data.add(index, element);
    }

    @Override
    public E set(int index, E element) {
        return data.set(index, element);
    }

    @Override
    public E remove(int index) {
        return data.remove(index);
    }

    public static void main(String[] args) {

        MyList<String> students = new MyList<>();

        students.add("Nebiyu");
        students.add("Sara");
        students.add("Daniel");
        students.add("John");

        System.out.println("=== MY LIST ===");
        System.out.println("Students: " + students);

        System.out.println("Element at index 1: "
                + students.get(1));

        students.remove("Nebiyu");

        System.out.println("After removal: " + students);
        System.out.println("Size: " + students.size());
    }
}