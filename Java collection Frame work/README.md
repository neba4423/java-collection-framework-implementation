# Java Collections Framework — Code Explanations

This Assignment demonstrates 15 pre-packaged Java collection examples and 5 custom collection implementations. Each example is intended to help you understand how the related Java collection works.

---

## 1. Pre-Packaged Implementations

Pre-packaged implementations are ready-made classes provided by Java, mainly in the `java.util` package.

### 1. ArrayListExample
Demonstrates the `ArrayList` class, which stores elements in a resizable array.
- Maintains insertion order.
- Allows duplicate elements.
- Supports accessing elements by index.
- Useful when frequent reading and index-based access are needed.

### 2. LinkedListExample
Demonstrates the `LinkedList` class.
- Maintains the order in which elements are inserted.
- Allows duplicate elements.
- Supports adding and removing elements at both ends.
- Can be used as a `List`, `Queue`, or `Deque`.

### 3. VectorExample
Demonstrates the `Vector` class, a resizable-array implementation of `List`.
- Maintains insertion order.
- Allows duplicate elements.
- Its individual methods are synchronized.
- Similar to `ArrayList`, but is a legacy synchronized collection.

### 4. StackExample
Demonstrates the `Stack` class.
- Follows Last-In, First-Out (LIFO) behavior.
- `push()` adds an element to the top.
- `pop()` removes the top element.
- `peek()` reads the top element without removing it.

### 5. HashSetExample
Demonstrates the `HashSet` class.
- Stores unique elements.
- Does not guarantee insertion or sorted order.
- Does not allow duplicate elements.
- Useful when uniqueness and fast average membership checks are important.

### 6. LinkedHashSetExample
Demonstrates the `LinkedHashSet` class.
- Stores unique elements.
- Maintains insertion order during iteration.
- Does not allow duplicate elements.
- Useful when both uniqueness and predictable iteration order are required.

### 7. TreeSetExample
Demonstrates the `TreeSet` class.
- Stores unique elements.
- Keeps elements sorted according to their natural order or a supplied comparator.
- Does not allow duplicates.
- Useful when sorted data is required.

### 8. PriorityQueueExample
Demonstrates the `PriorityQueue` class.
- Processes elements according to priority.
- By default, the smallest element has the highest priority.
- `offer()` inserts an element; `poll()` removes the head.
- It is priority-based, not a normal first-in, first-out (FIFO) queue.

### 9. LinkedListQueueExample
Demonstrates using a `LinkedList` object through the `Queue` interface.
- Commonly follows First-In, First-Out (FIFO) behavior.
- `offer()` adds an element at the end.
- `poll()` removes the element at the front.
- `peek()` reads the front element without removing it.

### 10. ArrayDequeExample
Demonstrates the `ArrayDeque` class, a resizable double-ended queue.
- Supports adding and removing elements at both ends.
- Can be used as a queue (FIFO) or stack (LIFO).
- Does not allow `null` elements.
- Often useful for queue and stack operations.

### 11. SortedSetExample
Demonstrates the `SortedSet` interface, commonly implemented by `TreeSet`.
- Stores unique elements in sorted order.
- `first()` returns the smallest element.
- `last()` returns the largest element.
- `headSet()`, `tailSet()`, and `subSet()` provide sorted range views.

### 12. HashMapExample
Demonstrates the `HashMap` class.
- Stores data as key-value pairs.
- Keys must be unique; values can be duplicated.
- Does not guarantee iteration order.
- `put()` adds or updates a mapping; `get()` retrieves a value by key.

### 13. LinkedHashMapExample
Demonstrates the `LinkedHashMap` class.
- Stores key-value pairs.
- Maintains insertion order by default.
- Keys are unique, but values may be duplicated.
- Useful when map entries need predictable iteration order.

### 14. TreeMapExample
Demonstrates the `TreeMap` class.
- Stores key-value pairs sorted by key.
- Keys are unique.
- Supports operations such as `firstKey()`, `lastKey()`, and range views.
- Useful when entries must be accessed in key order.

### 15. CollectionsUtilityExample
Demonstrates utility methods provided by the `Collections` class.
- `Collections.sort()` sorts a list.
- `Collections.reverse()` reverses a list.
- `Collections.shuffle()` randomly rearranges a list.
- `Collections.max()` and `Collections.min()` find the largest and smallest elements.
- These are utility operations on collections, not a separate collection data structure.

---

## 2. Custom Implementations

A custom implementation is a class written by the programmer to implement a Java collection interface. The five classes below demonstrate the required interface methods and include their own `main()` methods for testing.

### 1. MyList
Implements the `List` interface.
- Stores elements in a sequence.
- Allows duplicate elements.
- Supports index-based operations.
- Demonstrates methods such as `add()`, `get()`, `set()`, `remove()`, and `size()`.

### 2. MySet
Implements the `Set` interface.
- Stores unique elements.
- Does not allow duplicate values.
- The provided version uses `LinkedHashSet` internally, preserving insertion order during iteration.
- Demonstrates adding, removing, checking, and iterating over elements.

### 3. MyQueue
Implements the `Queue` interface.
- Demonstrates FIFO queue behavior.
- `offer()` inserts an element.
- `poll()` removes and returns the head element.
- `peek()` returns the head without removing it.

### 4. MySortedSet
Implements the `SortedSet` interface.
- Stores unique elements in sorted order.
- `first()` and `last()` access the boundary elements.
- `headSet()`, `tailSet()`, and `subSet()` provide range views.
- The provided version uses `TreeSet` internally.

### 5. MyMap
Implements the `Map` interface.
- Stores key-value pairs.
- Keys are unique; values can be duplicated.
- `put()` adds or updates a mapping.
- `get()` retrieves a value, and `remove()` deletes a mapping.
- The provided version uses `LinkedHashMap` internally.

---

## 3. Important Java Collections Notes

- `List` is ordered and allows duplicate elements.
- `Set` does not allow duplicate elements.
- `Queue` commonly follows FIFO behavior, although `PriorityQueue` uses priority ordering.
- `SortedSet` is a `Set` that maintains sorted order.
- `Map` stores key-value pairs and does not extend the `Collection` interface.
- `ArrayList`, `LinkedList`, `HashSet`, `TreeSet`, `HashMap`, and the other built-in classes are ready-made Java implementations.

## 4. Note About the Custom Classes

The five custom classes in this project implement the relevant interfaces, but they use built-in Java collections internally:

- `MyList` uses `ArrayList`.
- `MySet` uses `LinkedHashSet`.
- `MyQueue` uses `ArrayDeque`.
- `MySortedSet` uses `TreeSet`.
- `MyMap` uses `LinkedHashMap`.

This approach is called **delegation**: the custom class provides its own interface implementation and delegates the underlying storage operations to another collection. Therefore, these examples are custom interface implementations, but they do not build the underlying data structures completely from scratch.
