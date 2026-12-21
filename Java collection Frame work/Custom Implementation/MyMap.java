package custom;

import java.util.AbstractMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class MyMap<K, V> extends AbstractMap<K, V>
        implements Map<K, V> {

    private Map<K, V> data = new LinkedHashMap<>();

    @Override
    public V put(K key, V value) {
        return data.put(key, value);
    }

    @Override
    public V get(Object key) {
        return data.get(key);
    }

    @Override
    public V remove(Object key) {
        return data.remove(key);
    }

    @Override
    public boolean containsKey(Object key) {
        return data.containsKey(key);
    }

    @Override
    public Set<Entry<K, V>> entrySet() {
        return data.entrySet();
    }

    @Override
    public void clear() {
        data.clear();
    }

    public static void main(String[] args) {

        MyMap<Integer, String> students = new MyMap<>();

        students.put(101, "Abel");
        students.put(102, "Sara");
        students.put(103, "Daniel");

        System.out.println("=== MY MAP ===");
        System.out.println("Students: " + students);

        System.out.println("Student with ID 101: "
                + students.get(101));

        students.put(101, "John");

        System.out.println("After updating ID 101: " + students);

        students.remove(102);

        System.out.println("After removal: " + students);

        System.out.println("Contains key 103: "
                + students.containsKey(103));

        System.out.println("Size: " + students.size());
    }
}