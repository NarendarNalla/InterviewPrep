# Java Collections Framework — Complete Interview Preparation Notes

**Target:** Java 17 | 5+ Years Experience | Java Full Stack Developer  
**Purpose:** Understand collection selection, internal implementation, performance, complexity, practical usage, concurrency, and interview questions.

---

# Table of Contents

1. Collections Framework Overview
2. Core Interfaces and Contracts
3. List Interface
4. ArrayList
5. LinkedList
6. Vector and Stack
7. Set Interface
8. HashSet and LinkedHashSet
9. TreeSet
10. Queue and Deque
11. PriorityQueue
12. Map Interface
13. HashMap Internals
14. LinkedHashMap and TreeMap
15. Hashtable and Properties
16. Iterator, ListIterator, and Spliterator
17. Sorting and Comparators
18. Collection Operations and Conversions
19. Copying, Views, and Immutability
20. Generics and Type Safety
21. Concurrent Collections
22. Additional Collection Implementations
23. Collection Utility Methods and Java 8+ Features
24. Time Complexity Cheat Sheet
25. Common Interview Traps
26. Scenario-Based Interview Questions
27. Additional Interview Questions and Answers
28. Revision Checklist

---

# 1. Collections Framework Overview

The Java Collections Framework provides a standard architecture to store, retrieve, manipulate, search, sort, and process groups of objects.

It provides:

- Interfaces defining collection behavior.
- Implementation classes providing data structures.
- Algorithms for sorting, searching, reversing, and manipulating data.
- Iterators for traversing collections.
- Generic types for compile-time type safety.
- Concurrent implementations for multithreaded applications.

## 1.1 Collections Framework Hierarchy

```text
Iterable
   |
   +-- Collection
   |     |
   |     +-- List
   |     |    |
   |     |    +-- ArrayList
   |     |    +-- LinkedList
   |     |    +-- Vector
   |     |         |
   |     |         +-- Stack
   |     |
   |     +-- Set
   |     |    |
   |     |    +-- HashSet
   |     |    |    |
   |     |    |    +-- LinkedHashSet
   |     |    |
   |     |    +-- SortedSet
   |     |          |
   |     |          +-- NavigableSet
   |     |                |
   |     |                +-- TreeSet
   |     |
   |     +-- Queue
   |           |
   |           +-- PriorityQueue
   |           +-- Deque
   |                 |
   |                 +-- ArrayDeque
   |                 +-- LinkedList
   |
   +-- Map (Separate from Collection)
         |
         +-- HashMap
         |     |
         |     +-- LinkedHashMap
         |
         +-- SortedMap
         |     |
         |     +-- NavigableMap
         |           |
         |           +-- TreeMap
         |
         +-- Hashtable
         |     |
         |     +-- Properties
         |
         +-- ConcurrentHashMap
```

**Important:** `Map` does not extend `Collection`. It stores key-value mappings rather than individual elements.

## 1.2 Collection Types at a Glance

| Interface | Purpose | Duplicates | Ordering |
|---|---|---|---|
| List | Positional sequence | Allowed | Insertion order |
| Set | Unique elements | Not allowed | Implementation-dependent |
| Queue | Processing elements | Allowed | Implementation-dependent |
| Deque | Add/remove at both ends | Allowed | Double-ended |
| Map | Key-value storage | Unique keys | Implementation-dependent |

## 1.3 Choosing the Right Collection

| Requirement | Recommended implementation |
|---|---|
| General-purpose list | ArrayList |
| Frequent index-based access | ArrayList |
| Unique elements | HashSet |
| Unique elements with insertion order | LinkedHashSet |
| Unique sorted elements | TreeSet |
| Key-value lookup | HashMap |
| Key-value lookup with insertion order | LinkedHashMap |
| Sorted keys | TreeMap |
| FIFO processing | ArrayDeque |
| Stack operations | ArrayDeque |
| Priority-based processing | PriorityQueue |
| Concurrent key-value access | ConcurrentHashMap |
| Producer-consumer processing | BlockingQueue |
| Read-heavy concurrent list | CopyOnWriteArrayList |

## 1.4 Programming to Interfaces

Prefer declaring variables using interfaces instead of concrete implementations.

```java
List<String> names = new ArrayList<>();

Set<Integer> numbers = new HashSet<>();

Map<Long, String> employees = new HashMap<>();

Queue<String> tasks = new ArrayDeque<>();
```

Benefits:

- Loose coupling.
- Easier implementation changes.
- Better maintainability.
- Easier testing and mocking.
- Better abstraction.

---

# 2. Core Interfaces and Contracts

## Q1. What is the difference between Collection and Collections?

**Answer:**

`Collection`:
- An interface.
- Represents a group of objects.
- Parent interface of List, Set, and Queue.

`Collections`:
- A utility class.
- Provides static methods to operate on collections.

```java
Collection<String> names = new ArrayList<>();

List<Integer> numbers = new ArrayList<>(
    List.of(30, 10, 20)
);

Collections.sort(numbers);

Collections.reverse(numbers);

Collections.shuffle(numbers);

Collections.min(numbers);

Collections.max(numbers);
```

## Q2. Is Map a subtype of Collection?

**Answer:** No.

Map is a separate interface because it stores key-value pairs.

However, Map provides collection views:

```java
Map<Integer, String> map = new HashMap<>();

map.put(1, "Java");
map.put(2, "Spring");

Set<Integer> keys = map.keySet();

Collection<String> values = map.values();

Set<Map.Entry<Integer, String>> entries =
        map.entrySet();
```

## Q3. What is the difference between ordered and sorted?

**Answer:**

- Ordered: Maintains a defined iteration sequence.
- Sorted: Maintains elements according to a comparison rule.

Examples:

```java
List<Integer> list = new ArrayList<>(
    List.of(30, 10, 20)
);
// [30, 10, 20]

Set<Integer> sorted = new TreeSet<>(
    List.of(30, 10, 20)
);
// [10, 20, 30]
```

ArrayList preserves insertion order but does not automatically sort elements.

## Q4. What is the equals() contract in collections?

**Answer:**

Different collections implement equality differently.

| Collection | Equality behavior |
|---|---|
| List | Same elements in the same order |
| Set | Same elements, irrespective of iteration order |
| Map | Same key-value mappings |

## Q5. Why are equals() and hashCode() important?

**Answer:**

Hash-based collections use:

- `hashCode()` to determine the bucket.
- `equals()` to identify whether two objects are equal.

Contract:

1. If two objects are equal according to equals(), they must have the same hash code.
2. Unequal objects may have the same hash code.
3. equals() must be reflexive, symmetric, transitive, and consistent.
4. hashCode() must remain consistent while equality-relevant state remains unchanged.

Example:

```java
class Employee {

    private final int id;
    private final String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Employee other)) {
            return false;
        }

        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
```

If equals() is overridden, hashCode() should also be overridden.

## Q6. What is the difference between fail-fast and fail-safe iterators?

**Answer:**

Fail-fast:
- Detects certain structural modifications during iteration.
- May throw ConcurrentModificationException.
- Examples: ArrayList and HashMap iterators.

Snapshot-based iterator:
- Traverses a snapshot of the collection.
- Does not reflect subsequent modifications to that snapshot.
- Example: CopyOnWriteArrayList.

Weakly consistent iterator:
- Supports concurrent modification without generally throwing ConcurrentModificationException.
- May reflect some concurrent changes.
- Example: ConcurrentHashMap.

Note: "Fail-safe" is an informal term, not an official Java Iterator category.

---

# 3. List Interface

List is an ordered collection that:

- Allows duplicates.
- Supports index-based access.
- Maintains insertion order.
- Allows multiple null elements in common implementations such as ArrayList.

## 3.1 Important List Methods

| Method | Purpose |
|---|---|
| add(e) | Append element |
| add(index, e) | Insert at index |
| get(index) | Retrieve element |
| set(index, e) | Replace element |
| remove(index) | Remove by index |
| remove(Object) | Remove first matching object |
| contains(e) | Check membership |
| indexOf(e) | Find first occurrence |
| lastIndexOf(e) | Find last occurrence |
| subList(from, to) | Obtain range view |
| listIterator() | Bidirectional iteration |
| replaceAll() | Transform elements |
| removeIf() | Remove matching elements |

## Q7. What is the difference between remove(int) and remove(Object)?

**Answer:**

`remove(int)` removes by index.

`remove(Object)` removes by value.

```java
List<Integer> numbers =
        new ArrayList<>(List.of(10, 20, 30));

numbers.remove(1);

System.out.println(numbers);
// [10, 30]

numbers.remove(Integer.valueOf(30));

System.out.println(numbers);
// [10]
```

Important interview trap:

```java
numbers.remove(1);
```

For `List<Integer>`, this calls index-based removal, not removal of the Integer value 1.

## Q8. What does subList() return?

**Answer:**

`subList()` returns a backed view of the original list.

It does not create an independent copy.

```java
List<String> names =
        new ArrayList<>(
            List.of("A", "B", "C", "D")
        );

List<String> view = names.subList(1, 3);

view.set(0, "X");

System.out.println(names);
// [A, X, C, D]
```

The end index is exclusive.

Create an independent shallow copy:

```java
List<String> copy =
        new ArrayList<>(names.subList(1, 3));
```

Structural modifications to the original list outside the view can invalidate the view and lead to ConcurrentModificationException.

## Q9. What is the difference between clear(), removeAll(), and retainAll()?

**Answer:**

- clear(): Removes every element.
- removeAll(): Removes elements also present in another collection.
- retainAll(): Retains only elements present in another collection.

```java
List<Integer> values =
        new ArrayList<>(List.of(1, 2, 3, 4));

values.removeAll(List.of(2, 4));

// [1, 3]
```

```java
List<Integer> values =
        new ArrayList<>(List.of(1, 2, 3, 4));

values.retainAll(List.of(2, 4, 6));

// [2, 4]
```

## Q10. What are replaceAll() and removeIf()?

**Answer:**

`replaceAll()` transforms existing elements.

`removeIf()` removes elements matching a condition.

```java
List<Integer> numbers =
        new ArrayList<>(List.of(1, 2, 3, 4));

numbers.replaceAll(n -> n * 10);

// [10, 20, 30, 40]

numbers.removeIf(n -> n > 20);

// [10, 20]
```

## Q11. Why does assigning a value inside forEach() not update the list?

**Answer:**

The lambda parameter is a local variable. Reassigning it does not replace the element stored in the collection.

```java
List<String> names =
        new ArrayList<>(List.of("JAVA", "SPRING"));

names.forEach(name ->
    name = name.toLowerCase()
);

System.out.println(names);
// [JAVA, SPRING]
```

Correct approach:

```java
names.replaceAll(String::toLowerCase);
```

## Q12. What is ConcurrentModificationException?

**Answer:**

It commonly occurs when a fail-fast iterator detects structural modification outside the iterator's supported modification methods.

Incorrect:

```java
List<Integer> values =
        new ArrayList<>(List.of(1, 2, 3));

for (Integer value : values) {

    if (value == 2) {
        values.remove(value);
    }
}
```

Correct using Iterator:

```java
Iterator<Integer> iterator = values.iterator();

while (iterator.hasNext()) {

    Integer value = iterator.next();

    if (value == 2) {
        iterator.remove();
    }
}
```

Alternative:

```java
values.removeIf(value -> value == 2);
```

Important:
- Fail-fast is best-effort.
- It does not guarantee detection of every concurrent modification.
- It does not make a collection thread-safe.

---

# 4. ArrayList

ArrayList is a resizable-array implementation of the List interface.

## 4.1 Internal Working

ArrayList internally uses an array to store object references.

```text
ArrayList
    |
    v
Object[] elementData

Index:  0      1      2      3      4
      +------+------+------+------+------+
      |  10  |  20  |  30  | null | null |
      +------+------+------+------+------+

Size     = 3
Capacity = 5
```

Characteristics:

- Dynamic resizing.
- Fast index-based access.
- Maintains insertion order.
- Allows duplicates.
- Allows null.
- Not synchronized.
- Insertion/removal in the middle requires shifting elements.

## Q13. How does ArrayList work internally?

**Answer:**

1. ArrayList stores elements in an internal array.
2. When adding an element, it checks available capacity.
3. If capacity is available, it inserts the element.
4. If the array is full, it creates a larger array.
5. Existing references are copied into the new array.
6. The new element is inserted.

In common OpenJDK implementations, growth is approximately 1.5 times the previous capacity.

This growth factor is an implementation detail, not a guaranteed API contract.

## Q14. What is the difference between size and capacity?

**Answer:**

- Size: Number of elements currently stored.
- Capacity: Number of elements the backing array can accommodate before resizing.

```java
ArrayList<Integer> numbers =
        new ArrayList<>(100);

System.out.println(numbers.size());
// 0
```

The initial capacity is 100, but the list contains zero elements.

## Q15. What is the time complexity of ArrayList?

| Operation | Complexity |
|---|---|
| get(index) | O(1) |
| set(index, value) | O(1) |
| add(value) at end | Amortized O(1) |
| add(index, value) | O(n) |
| remove(index) | O(n) |
| contains(value) | O(n) |
| indexOf(value) | O(n) |
| Resize | O(n) |

## Q16. Why is ArrayList append amortized O(1)?

**Answer:**

Most insertions take constant time because an available array slot already exists.

Occasionally, resizing requires:

- Allocating a new array.
- Copying existing references.
- Inserting the new element.

That particular operation takes O(n), but over many insertions the average cost per insertion is amortized O(1).

## Q17. What are ensureCapacity() and trimToSize()?

**Answer:**

`ensureCapacity()` reserves enough backing-array capacity.

```java
ArrayList<Integer> numbers = new ArrayList<>();

numbers.ensureCapacity(1000);
```

Useful when the expected number of elements is known.

`trimToSize()` reduces unused backing-array capacity.

```java
numbers.trimToSize();
```

It can save memory when the list is no longer expected to grow significantly.

## Q18. When should you use ArrayList?

**Answer:**

Use ArrayList when:

- Frequent random access is required.
- Iteration is common.
- Appending elements is frequent.
- Insertions/removals in the middle are relatively uncommon.

It is generally the default choice for general-purpose lists.

---

# 5. LinkedList

LinkedList is a doubly linked list implementation of List and Deque.

## 5.1 Internal Structure

Each node contains:

- Previous node reference.
- Element.
- Next node reference.

```text
null
  |
  v
+------+-------+------+
| null |  10   | next | ----+
+------+-------+------+     |
                            v
                       +------+-------+------+
                       | prev |  20   | next | ----+
                       +------+-------+------+     |
                                                    v
                                               +------+-------+------+
                                               | prev |  30   | null |
                                               +------+-------+------+
```

## Q19. How does LinkedList work internally?

**Answer:**

LinkedList maintains references to the first and last nodes.

Each node contains previous and next references.

It does not use a contiguous array.

## Q20. Is insertion in LinkedList always O(1)?

**Answer:**

No.

Insertion/removal is O(1) after reaching the required node.

However, finding the position may take O(n).

For example:

```java
list.add(500, "Java");
```

The implementation must first locate the position.

## Q21. Why is ArrayList usually faster than LinkedList?

**Answer:**

1. ArrayList provides better memory locality.
2. ArrayList has lower per-element memory overhead.
3. ArrayList supports constant-time indexed access.
4. LinkedList traversal requires following node references.
5. LinkedList may suffer from CPU cache misses.

## Q22. What are the complexities of LinkedList?

| Operation | Complexity |
|---|---|
| get(index) | O(n) |
| set(index, value) | O(n) |
| addFirst() | O(1) |
| addLast() | O(1) |
| removeFirst() | O(1) |
| removeLast() | O(1) |
| add(index, value) | O(n) |
| contains(value) | O(n) |

## Q23. When should you use LinkedList?

**Answer:**

Potential use cases:

- Frequent insertion/removal at both ends.
- Deque operations.
- Queue operations.

However, ArrayDeque is usually preferable for queue and stack use cases because it has lower memory overhead and better locality.

---

# 6. Vector and Stack

## Q24. What is Vector?

**Answer:**

Vector is a legacy resizable-array implementation.

Characteristics:

- Similar to ArrayList.
- Individual methods are synchronized.
- Maintains insertion order.
- Allows duplicates and null.
- Generally replaced by ArrayList in modern applications.

## Q25. What is Stack?

**Answer:**

Stack is a legacy class extending Vector.

It follows LIFO (Last In, First Out).

Important methods:

| Method | Purpose |
|---|---|
| push() | Insert element |
| pop() | Remove top element |
| peek() | Read top element |
| empty() | Check whether stack is empty |
| search() | Search for element |

## Q26. Why is ArrayDeque preferred over Stack?

**Answer:**

- Stack has legacy inheritance from Vector.
- Stack methods are synchronized.
- ArrayDeque generally provides better performance.
- ArrayDeque offers stack and queue operations.
- ArrayDeque is not synchronized.

```java
Deque<Integer> stack = new ArrayDeque<>();

stack.push(10);
stack.push(20);

System.out.println(stack.peek());
// 20

System.out.println(stack.pop());
// 20
```

Note: ArrayDeque does not permit null elements.

---

# 7. Set Interface

Set stores unique elements.

It does not permit duplicates according to its equality or comparison rules.

## Q27. How does Set determine uniqueness?

**Answer:**

| Implementation | Uniqueness mechanism |
|---|---|
| HashSet | hashCode() and equals() |
| LinkedHashSet | hashCode() and equals() |
| TreeSet | compareTo() or Comparator |

## Q28. Can Set contain null?

| Implementation | Null support |
|---|---|
| HashSet | One null |
| LinkedHashSet | One null |
| TreeSet | Generally no with natural ordering |
| ConcurrentHashMap-based set | No null |

A TreeSet using a custom comparator can support null only if that comparator handles null appropriately.

## Q29. What are common Set operations?

Union:

```java
Set<Integer> first =
        new HashSet<>(Set.of(1, 2, 3));

Set<Integer> second =
        new HashSet<>(Set.of(3, 4, 5));

Set<Integer> union = new HashSet<>(first);

union.addAll(second);

// [1, 2, 3, 4, 5]
```

Intersection:

```java
Set<Integer> intersection = new HashSet<>(first);

intersection.retainAll(second);

// [3]
```

Difference:

```java
Set<Integer> difference = new HashSet<>(first);

difference.removeAll(second);

// [1, 2]
```

---

# 8. HashSet and LinkedHashSet

## Q30. How does HashSet work internally?

**Answer:**

HashSet internally uses a HashMap.

Conceptually:

```java
private transient HashMap<E, Object> map;

private static final Object PRESENT = new Object();
```

When inserting:

```java
map.put(element, PRESENT);
```

The element is stored as the map key.

The value is a shared dummy object.

## Q31. What happens when adding a duplicate to HashSet?

**Answer:**

1. HashSet calculates the element's hash.
2. It locates the corresponding bucket.
3. It compares existing elements.
4. If an equal element exists, it does not insert the new element.
5. add() returns false.

```java
Set<Integer> numbers = new HashSet<>();

System.out.println(numbers.add(10));
// true

System.out.println(numbers.add(10));
// false
```

## Q32. What is the complexity of HashSet?

| Operation | Average | Worst case |
|---|---|---|
| add() | O(1) | Depends on collisions |
| remove() | O(1) | Depends on collisions |
| contains() | O(1) | Depends on collisions |

Modern OpenJDK implementations can convert heavily collided buckets into balanced trees under suitable conditions.

## Q33. What is LinkedHashSet?

**Answer:**

LinkedHashSet is a hash-based Set that maintains insertion order.

Internally, it uses linked entry structures to preserve iteration order.

```java
Set<Integer> numbers = new LinkedHashSet<>();

numbers.add(30);
numbers.add(10);
numbers.add(20);
numbers.add(10);

System.out.println(numbers);

// [30, 10, 20]
```

Use it when both uniqueness and insertion order are required.

---

# 9. TreeSet

TreeSet stores unique elements in sorted order.

It is backed by a tree-based map, specifically a NavigableMap implementation.

## Q34. What is the complexity of TreeSet?

| Operation | Complexity |
|---|---|
| add() | O(log n) |
| remove() | O(log n) |
| contains() | O(log n) |
| first() | O(log n) or implementation-dependent traversal cost |
| last() | O(log n) or implementation-dependent traversal cost |

## Q35. HashSet vs TreeSet

| Feature | HashSet | TreeSet |
|---|---|---|
| Internal structure | Hash table | Red-Black Tree |
| Ordering | No guarantee | Sorted |
| Average add | O(1) | O(log n) |
| Search | Average O(1) | O(log n) |
| Uniqueness | equals() | Comparison result |
| Null | One allowed | Generally unsupported with natural ordering |

## Q36. What is NavigableSet?

**Answer:**

NavigableSet provides navigation operations to find the closest matching elements.

```java
NavigableSet<Integer> numbers =
        new TreeSet<>(List.of(10, 20, 30, 40));

numbers.lower(25);    // 20
numbers.floor(20);    // 20
numbers.ceiling(25);  // 30
numbers.higher(30);   // 40

numbers.first();      // 10
numbers.last();       // 40
```

| Method | Meaning |
|---|---|
| lower(e) | Strictly less than e |
| floor(e) | Less than or equal to e |
| ceiling(e) | Greater than or equal to e |
| higher(e) | Strictly greater than e |
| pollFirst() | Remove smallest |
| pollLast() | Remove largest |

## Q37. What happens if Comparator is inconsistent with equals()?

**Answer:**

TreeSet determines duplicates using comparison.

If:

```java
comparator.compare(a, b) == 0
```

TreeSet considers the elements equivalent for membership, even if:

```java
!a.equals(b)
```

This can produce behavior different from the normal Set equality expectations.

---

# 10. Queue and Deque

## 10.1 Queue

Queue typically follows FIFO (First In, First Out).

However, PriorityQueue uses priority ordering rather than FIFO.

## Q38. What are the Queue method pairs?

| Exception-based method | Special-value method |
|---|---|
| add(e) | offer(e) |
| remove() | poll() |
| element() | peek() |

Explanation:

| Method | Behavior |
|---|---|
| add() | Inserts or throws exception |
| offer() | Inserts or returns false |
| remove() | Removes head or throws |
| poll() | Removes head or returns null |
| element() | Retrieves head or throws |
| peek() | Retrieves head or returns null |

## 10.2 Deque

Deque means Double Ended Queue.

It supports insertion and removal from both ends.

## Q39. How do you implement a stack using Deque?

```java
Deque<Integer> stack = new ArrayDeque<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack.peek());
// 30

System.out.println(stack.pop());
// 30
```

## Q40. How do you implement a queue using Deque?

```java
Deque<Integer> queue = new ArrayDeque<>();

queue.offerLast(10);
queue.offerLast(20);
queue.offerLast(30);

System.out.println(queue.pollFirst());
// 10
```

## Q41. ArrayDeque vs LinkedList

| Feature | ArrayDeque | LinkedList |
|---|---|---|
| Internal structure | Resizable circular array | Doubly linked list |
| Queue support | Yes | Yes |
| Stack support | Yes | Yes |
| Null elements | Not allowed | Allowed |
| Synchronization | No | No |
| Memory overhead | Lower | Higher |
| Random access | Not supported | O(n) |

ArrayDeque is generally the preferred implementation for stack and queue operations in single-threaded scenarios.

---

# 11. PriorityQueue

PriorityQueue is a heap-based queue.

By default, it uses a min-heap.

## Q42. How does PriorityQueue work internally?

**Answer:**

It uses a binary heap backed by an array.

In a min-heap:

- Parent is smaller than or equal to its children.
- Smallest element is at the root.
- Insertion uses heap-up operations.
- Removal of the head uses heap-down operations.

```text
          10
         /  \
        20   30
       / \
      40  50
```

## Q43. Does PriorityQueue preserve insertion order?

**Answer:** No.

It guarantees access to the head according to priority ordering.

Its iterator does not guarantee sorted traversal.

To retrieve elements in priority order, repeatedly call poll().

## Q44. How do you create a max-heap?

```java
Queue<Integer> maxHeap =
        new PriorityQueue<>(Comparator.reverseOrder());

maxHeap.offer(10);
maxHeap.offer(30);
maxHeap.offer(20);

System.out.println(maxHeap.poll());
// 30
```

## Q45. What is the complexity of PriorityQueue?

| Operation | Complexity |
|---|---|
| peek() | O(1) |
| offer() | O(log n) |
| poll() | O(log n) |
| contains() | O(n) |
| remove(Object) | O(n) |

## Q46. How do you use PriorityQueue with custom objects?

```java
record Task(String name, int priority) {}

Queue<Task> tasks = new PriorityQueue<>(
    Comparator.comparingInt(Task::priority)
);

tasks.offer(new Task("Email", 3));
tasks.offer(new Task("Payment", 1));
tasks.offer(new Task("Report", 2));

System.out.println(tasks.poll());
// Task[name=Payment, priority=1]
```

---

# 12. Map Interface

Map stores key-value pairs.

Characteristics:

- Keys are unique.
- Values can be duplicated.
- A key maps to at most one value.
- Ordering depends on the implementation.

## 12.1 Important Map Methods

```java
map.put(key, value);

map.get(key);

map.getOrDefault(key, defaultValue);

map.putIfAbsent(key, value);

map.containsKey(key);

map.containsValue(value);

map.remove(key);

map.remove(key, value);

map.replace(key, value);

map.computeIfAbsent(key, mappingFunction);

map.computeIfPresent(key, remappingFunction);

map.compute(key, remappingFunction);

map.merge(key, value, remappingFunction);
```

## Q47. What is the difference between containsKey() and containsValue()?

**Answer:**

- containsKey(): Checks whether a key exists.
- containsValue(): Checks whether a value exists.

For HashMap:

- containsKey(): Average O(1).
- containsValue(): O(n).

## Q48. What is getOrDefault()?

```java
Map<String, Integer> counts = new HashMap<>();

int count = counts.getOrDefault("Java", 0);
```

Returns the mapped value if the key exists; otherwise returns the supplied default.

It does not insert the default into the map.

## Q49. What is putIfAbsent()?

**Answer:**

Inserts a mapping only when the key is absent or mapped to null.

```java
Map<String, Integer> map = new HashMap<>();

map.putIfAbsent("Java", 10);
map.putIfAbsent("Java", 20);

System.out.println(map);
// {Java=10}
```

For ConcurrentHashMap, the operation is atomic.

## Q50. What is computeIfAbsent()?

**Answer:**

Computes a value only when the key is absent or currently mapped to null.

```java
Map<String, List<String>> grouped = new HashMap<>();

grouped.computeIfAbsent(
    "backend",
    key -> new ArrayList<>()
).add("Java");
```

Useful for:

- Grouping.
- Caching.
- Lazy initialization.
- Building nested collections.

## Q51. What is computeIfPresent()?

**Answer:**

Computes a new value only when a non-null value is currently associated with the key.

```java
Map<String, Integer> map = new HashMap<>();

map.put("Java", 10);

map.computeIfPresent(
    "Java",
    (key, value) -> value + 5
);

// {Java=15}
```

If the remapping function returns null, the mapping is removed.

## Q52. What is merge()?

**Answer:**

merge() is useful for combining or aggregating values.

```java
Map<String, Integer> counts = new HashMap<>();

for (String word : List.of("java", "sql", "java")) {

    counts.merge(word, 1, Integer::sum);
}

System.out.println(counts);
// {java=2, sql=1}
```

## Q53. What are keySet(), values(), and entrySet()?

**Answer:**

They return backed views of the map.

```java
Map<Integer, String> map = new HashMap<>();

map.put(1, "Java");
map.put(2, "Spring");

Set<Integer> keys = map.keySet();

Collection<String> values = map.values();

Set<Map.Entry<Integer, String>> entries =
        map.entrySet();
```

Changes through these views can affect the underlying map.

For efficient iteration, prefer entrySet():

```java
for (Map.Entry<Integer, String> entry :
        map.entrySet()) {

    System.out.println(
        entry.getKey() + " : " + entry.getValue()
    );
}
```

---

# 13. HashMap Internals

HashMap is one of the most important Java Collections interview topics.

It stores key-value pairs using hashing.

## 13.1 Internal Structure

HashMap internally maintains an array of buckets.

Each bucket may contain:

- No node.
- One node.
- A linked list of nodes.
- A balanced tree of nodes under suitable collision conditions.

```text
HashMap
   |
   v
Node[] table

Index 0  --> null

Index 1  --> Node(K1,V1) --> Node(K2,V2)

Index 2  --> null

Index 3  --> TreeNode(K3,V3)

Index 4  --> Node(K4,V4)
```

## Q54. How does HashMap work internally?

**Answer:**

When inserting:

```java
map.put(key, value);
```

The process is:

1. Calculate the key's hashCode().
2. Apply the internal hash spreading operation.
3. Calculate the bucket index.
4. Check whether the bucket is empty.
5. If empty, insert the node.
6. If occupied, compare hashes and keys.
7. If an equal key exists, replace its value.
8. Otherwise, add another node.
9. If the resize threshold is exceeded, resize the table.

In simplified form, the bucket index is:

```java
index = (capacity - 1) & hash;
```

Modern OpenJDK implementations use a spread hash based on the original hash:

```java
hash = h ^ (h >>> 16);
```

This is an implementation detail.

## 13.2 HashMap Node Structure

Conceptually:

```java
static class Node<K, V> {

    final int hash;

    final K key;

    V value;

    Node<K, V> next;
}
```

Each node stores:

- Hash.
- Key.
- Value.
- Next node reference.

## Q55. What is a hash collision?

**Answer:**

A hash collision occurs when different keys map to the same bucket.

Example:

```java
key1.hashCode() = 100;
key2.hashCode() = 100;
```

HashMap handles collisions by storing multiple entries in the same bucket.

It uses equals() to distinguish the keys.

## Q56. What happens when two keys have the same hashCode()?

**Answer:**

HashMap checks equals().

If the keys are equal, the existing mapping is updated.

If they are not equal, both keys can exist in the map.

```java
Map<String, Integer> map = new HashMap<>();

map.put("Aa", 10);
map.put("BB", 20);
```

These two strings have the same hash code in Java but are not equal.

Both mappings can exist.

## Q57. What are capacity and load factor?

**Answer:**

Capacity:
- Number of buckets in the HashMap table.

Load factor:
- Controls when the table should resize.

Default values in standard HashMap construction:

```text
Initial table capacity: 16 (when allocated)
Default load factor:    0.75
Resize threshold:       12
```

Threshold:

```text
threshold = capacity * loadFactor
```

When the number of entries exceeds the threshold, resizing occurs.

Note: A default-constructed HashMap can allocate its internal table lazily when the first insertion occurs.

## Q58. What happens during HashMap resizing?

**Answer:**

1. A larger bucket array is created.
2. Existing nodes are redistributed into the new table.
3. The new table becomes the active backing table.

In common OpenJDK implementations, capacity generally doubles during normal resizing.

Modern implementations can optimize redistribution using hash bits rather than recomputing everything from scratch.

## Q59. What is treeification in HashMap?

**Answer:**

When a bucket contains many collisions, HashMap can convert the bucket's linked list into a Red-Black Tree.

Common OpenJDK constants:

```text
TREEIFY_THRESHOLD      = 8
UNTREEIFY_THRESHOLD    = 6
MIN_TREEIFY_CAPACITY   = 64
```

These are implementation details.

Important:

- Treeification improves collision-heavy bucket operations.
- If table capacity is too small, resizing may happen instead of treeification.
- Do not assume every bucket with eight elements immediately becomes a tree.

## Q60. What is the time complexity of HashMap?

| Operation | Average | Worst-case discussion |
|---|---|---|
| put() | O(1) | Collision-dependent |
| get() | O(1) | Collision-dependent |
| remove() | O(1) | Collision-dependent |
| containsKey() | O(1) | Collision-dependent |
| containsValue() | O(n) | O(n) |

Tree bins can improve collision-heavy lookups, subject to key comparison and implementation conditions.

## Q61. What happens if a key is mutable?

**Answer:**

If fields used by equals() or hashCode() change after insertion, the key may become difficult to locate.

Example:

```java
class Employee {

    int id;

    Employee(int id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj) {

        if (!(obj instanceof Employee other)) {
            return false;
        }

        return id == other.id;
    }
}
```

Usage:

```java
Map<Employee, String> map = new HashMap<>();

Employee employee = new Employee(10);

map.put(employee, "Naren");

employee.id = 20;

System.out.println(map.get(employee));
```

The lookup may return null because the key's new hash may point to a different bucket.

**Best practice:** Use immutable objects as HashMap keys.

## Q62. Can HashMap contain null?

**Answer:**

Yes.

- One null key.
- Multiple null values.

```java
Map<String, String> map = new HashMap<>();

map.put(null, "Java");

map.put("A", null);

map.put("B", null);
```

ConcurrentHashMap does not allow null keys or values.

## Q63. Is HashMap thread-safe?

**Answer:** No.

Concurrent modification by multiple threads requires external synchronization or a concurrent implementation.

Use:

- ConcurrentHashMap.
- Collections.synchronizedMap().
- Explicit locking when compound operations require coordinated access.

## Q64. HashMap vs Hashtable?

**Answer:**

| HashMap | Hashtable |
|---|---|
| Not synchronized | Synchronized methods |
| Allows null key | Does not allow null key |
| Allows null values | Does not allow null values |
| Modern general-purpose map | Legacy implementation |
| Generally faster without synchronization | Coarse-grained synchronization |

## Q65. What happens when two different keys have the same hash but are not equal?

**Answer:**

They are stored as separate mappings in the same bucket.

HashMap uses equals() to determine whether an existing key should be updated.

---

# 14. LinkedHashMap and TreeMap

## Q66. What is LinkedHashMap?

**Answer:**

LinkedHashMap extends HashMap and maintains a linked ordering of entries.

By default, it preserves insertion order.

```java
Map<Integer, String> map = new LinkedHashMap<>();

map.put(3, "C");
map.put(1, "A");
map.put(2, "B");

System.out.println(map);

// {3=C, 1=A, 2=B}
```

It can also maintain access order.

## Q67. What is access-order LinkedHashMap?

**Answer:**

Access-order mode moves recently accessed entries toward the end.

Useful for implementing an LRU cache.

```java
Map<Integer, String> cache =
    new LinkedHashMap<>(16, 0.75f, true) {

        @Override
        protected boolean removeEldestEntry(
                Map.Entry<Integer, String> eldest) {

            return size() > 3;
        }
    };

cache.put(1, "A");
cache.put(2, "B");
cache.put(3, "C");

cache.get(1);

cache.put(4, "D");

System.out.println(cache);
```

Key 2 becomes the least recently accessed entry and can be removed.

This implementation is not thread-safe.

## Q68. What is TreeMap?

**Answer:**

TreeMap stores entries sorted by keys.

Internally, it uses a Red-Black Tree.

Characteristics:

- Sorted key ordering.
- Natural ordering or Comparator.
- No null keys with natural ordering.
- Basic get(), put(), and remove() operations are O(log n).

## Q69. HashMap vs LinkedHashMap vs TreeMap

| Feature | HashMap | LinkedHashMap | TreeMap |
|---|---|---|---|
| Internal structure | Hash table | Hash table + linked ordering | Red-Black Tree |
| Ordering | No guarantee | Insertion/access order | Sorted keys |
| get() | Average O(1) | Average O(1) | O(log n) |
| put() | Average O(1) | Average O(1) | O(log n) |
| Null key | One | One | Generally unsupported with natural ordering |
| Main use | Fast lookup | Predictable ordering | Sorted/range queries |

## Q70. What is NavigableMap?

**Answer:**

NavigableMap extends SortedMap and provides navigation methods.

```java
NavigableMap<Integer, String> map = new TreeMap<>();

map.put(10, "A");
map.put(20, "B");
map.put(30, "C");
map.put(40, "D");

map.lowerKey(25);   // 20

map.floorKey(20);   // 20

map.ceilingKey(25); // 30

map.higherKey(30);  // 40

map.firstKey();     // 10

map.lastKey();      // 40
```

---

# 15. Hashtable and Properties

## Q71. What is Hashtable?

**Answer:**

Hashtable is a legacy synchronized Map implementation.

Characteristics:

- Synchronized methods.
- Does not allow null keys.
- Does not allow null values.
- Does not guarantee ordering.
- Generally replaced by HashMap or ConcurrentHashMap.

## Q72. Hashtable vs ConcurrentHashMap?

**Answer:**

| Hashtable | ConcurrentHashMap |
|---|---|
| Legacy synchronized map | Modern concurrent map |
| Coarse-grained synchronization | Fine-grained concurrency mechanisms |
| Does not allow null | Does not allow null |
| Iterator behavior differs | Weakly consistent iterators |
| Less scalable under contention | Designed for concurrent access |

## Q73. What is Properties?

**Answer:**

Properties is a legacy class commonly used to store configuration data.

It extends Hashtable.

It is primarily intended for String keys and values.

```java
Properties properties = new Properties();

properties.setProperty(
    "app.name",
    "EmployeePortal"
);

String appName =
        properties.getProperty("app.name");
```

Useful methods:

```java
properties.getProperty("key");

properties.setProperty("key", "value");

properties.load(inputStream);

properties.store(outputStream, "Application Config");
```

---

# 16. Iterator, ListIterator, and Spliterator

## Q74. What is Iterator?

**Answer:**

Iterator is used to traverse a collection.

Important methods:

- hasNext()
- next()
- remove()

```java
Iterator<String> iterator = names.iterator();

while (iterator.hasNext()) {

    String name = iterator.next();

    System.out.println(name);
}
```

## Q75. What is ListIterator?

**Answer:**

ListIterator is specifically designed for List implementations.

It supports:

- Forward traversal.
- Backward traversal.
- Adding elements.
- Replacing elements.
- Removing elements.
- Index information.

```java
List<String> names =
        new ArrayList<>(List.of("A", "B", "C"));

ListIterator<String> iterator =
        names.listIterator();

while (iterator.hasNext()) {

    System.out.println(iterator.next());
}

while (iterator.hasPrevious()) {

    System.out.println(iterator.previous());
}
```

## Q76. Iterator vs ListIterator

| Iterator | ListIterator |
|---|---|
| Forward traversal | Forward and backward |
| Many collection types | List only |
| Supports optional removal | Supports add, set, remove |
| No index methods | Has nextIndex/previousIndex |

## Q77. What is Spliterator?

**Answer:**

Spliterator stands for Splitable Iterator.

It supports:

- Traversing elements.
- Splitting collections into parts.
- Sequential stream processing.
- Parallel stream processing.

Important methods:

```java
tryAdvance();

forEachRemaining();

trySplit();

estimateSize();

characteristics();
```

Important characteristics:

| Characteristic | Meaning |
|---|---|
| ORDERED | Has defined encounter order |
| DISTINCT | Elements are unique |
| SORTED | Elements are sorted |
| SIZED | Exact size is known |
| NONNULL | Elements are non-null |
| IMMUTABLE | Source cannot be structurally modified |
| CONCURRENT | Source supports concurrent modification |

---

# 17. Sorting and Comparators

## Q78. What is Comparable?

**Answer:**

Comparable defines natural ordering inside the class.

It uses:

```java
compareTo()
```

Example:

```java
class Employee implements Comparable<Employee> {

    private int id;

    Employee(int id) {
        this.id = id;
    }

    @Override
    public int compareTo(Employee other) {
        return Integer.compare(this.id, other.id);
    }
}
```

Usage:

```java
Collections.sort(employees);
```

## Q79. What is Comparator?

**Answer:**

Comparator defines external or alternative ordering.

It uses:

```java
compare(a, b)
```

Example:

```java
record Employee(String name, int age) {}

List<Employee> employees = new ArrayList<>();

employees.sort(
    Comparator.comparingInt(Employee::age)
);
```

## Q80. Comparable vs Comparator

| Comparable | Comparator |
|---|---|
| Natural ordering | Custom ordering |
| compareTo() | compare() |
| Implemented inside class | Defined externally |
| Usually one natural order | Multiple alternative orders |
| java.lang | java.util |

## Q81. How do you sort by multiple fields?

```java
employees.sort(
    Comparator.comparingInt(Employee::age)
              .thenComparing(Employee::name)
);
```

Descending:

```java
employees.sort(
    Comparator.comparingInt(Employee::age)
              .reversed()
);
```

Multiple fields:

```java
employees.sort(
    Comparator.comparing(Employee::department)
              .thenComparingInt(Employee::age)
              .thenComparing(Employee::name)
);
```

## Q82. What does Comparator return?

**Answer:**

- Negative: First element comes before second.
- Zero: Equal in the defined ordering.
- Positive: First element comes after second.

Avoid subtraction:

```java
(a, b) -> a.getAge() - b.getAge()
```

It can overflow.

Prefer:

```java
Comparator.comparingInt(Employee::getAge);
```

## Q83. How do you sort a Map by values?

**Answer:**

Convert the entry set to a List and sort it.

```java
Map<String, Integer> scores = Map.of(
    "A", 80,
    "B", 95,
    "C", 70
);

List<Map.Entry<String, Integer>> sorted =
        new ArrayList<>(scores.entrySet());

sorted.sort(Map.Entry.comparingByValue());

sorted.forEach(System.out::println);
```

---

# 18. Collection Operations and Conversions

## Q84. How do you convert an array to a List?

```java
String[] array = {"A", "B", "C"};

List<String> fixedSizeList =
        Arrays.asList(array);

List<String> mutableList =
        new ArrayList<>(Arrays.asList(array));

List<String> immutableList =
        List.of(array);
```

Important:

| Arrays.asList() | ArrayList copy | List.of() |
|---|---|---|
| Fixed size | Resizable | Unmodifiable |
| Array-backed | Independent structure | Independent structure |
| Allows null | Allows null | Rejects null |
| set() supported | set() supported | Mutation unsupported |

## Q85. How do you convert a List to an array?

```java
List<String> names = List.of("A", "B");

String[] array = names.toArray(new String[0]);
```

Modern Java:

```java
String[] array = names.toArray(String[]::new);
```

## Q86. How do you convert a List to a Set?

```java
List<Integer> values = List.of(1, 2, 2, 3);

Set<Integer> unique = new HashSet<>(values);
```

Preserve first-seen order:

```java
Set<Integer> unique =
        new LinkedHashSet<>(values);
```

## Q87. What is the difference between Arrays.asList() and List.of()?

| Arrays.asList() | List.of() |
|---|---|
| Fixed-size | Unmodifiable |
| Backed by supplied array | Not backed by supplied array |
| Allows null | Rejects null |
| set() supported | Modification unsupported |

## Q88. What is the difference between Collections.unmodifiableList() and List.of()?

**Answer:**

`Collections.unmodifiableList()` creates an unmodifiable view.

```java
List<String> backing =
        new ArrayList<>(List.of("A"));

List<String> view =
        Collections.unmodifiableList(backing);

backing.add("B");

System.out.println(view);
// [A, B]
```

`List.of()` creates an unmodifiable list.

```java
List<String> names = List.of("A", "B");
```

It rejects null elements.

Neither automatically makes mutable objects stored inside the list immutable.

---

# 19. Copying, Views, and Immutability

## Q89. What is a shallow copy?

**Answer:**

A shallow copy creates a new collection but copies references to the same element objects.

```java
List<StringBuilder> original =
        new ArrayList<>();

original.add(new StringBuilder("Java"));

List<StringBuilder> copy =
        new ArrayList<>(original);

copy.get(0).append(" 17");

System.out.println(original.get(0));
// Java 17
```

The collection structures are independent, but the contained objects are shared.

## Q90. What is a deep copy?

**Answer:**

A deep copy creates independent copies of both:

- The collection structure.
- The contained objects.

The implementation depends on the object model.

There is no universal safe deep-copy operation for arbitrary Java objects.

## Q91. What is the difference between clone() and a copy constructor?

**Answer:**

clone():
- Uses Object.clone().
- Requires Cloneable for the standard cloning mechanism.
- Commonly results in a shallow copy unless customized.

Copy constructor:
- Explicitly defines copying behavior.
- Easier to maintain.
- Makes shallow/deep copying decisions clearer.

## Q92. What is an immutable collection?

**Answer:**

An immutable collection cannot be structurally modified through its API.

```java
List<String> names = List.of("A", "B");
```

## Q93. What is the difference between immutable and unmodifiable?

**Answer:**

Unmodifiable view:

- Prevents modification through the returned reference.
- Backing collection can still change.

Immutable collection:

- Its collection state cannot be changed through any exposed mutable backing reference.

Also remember: an unmodifiable list can still contain mutable objects.

## Q94. What is List.copyOf()?

**Answer:**

List.copyOf() creates an unmodifiable list containing the elements of the supplied collection.

```java
List<String> original =
        new ArrayList<>(List.of("A", "B"));

List<String> copy = List.copyOf(original);
```

Differences:

| List.copyOf() | new ArrayList<>(list) |
|---|---|
| Unmodifiable | Mutable |
| Rejects null elements | Can contain null |
| Independent collection structure | Independent collection structure |
| Shallow copy | Shallow copy |

---

# 20. Generics and Type Safety

## Q95. Why use Generics in collections?

**Answer:**

Generics provide compile-time type safety.

Without generics:

```java
List list = new ArrayList();

list.add("Java");
list.add(100);
```

With generics:

```java
List<String> names = new ArrayList<>();

names.add("Java");
names.add("Spring");
```

Benefits:

- Compile-time type checking.
- Fewer runtime ClassCastExceptions.
- Less explicit casting.
- Better readability.

## Q96. What is Type Erasure?

**Answer:**

Java implements generics primarily through type erasure.

Generic type information is mostly removed or replaced with its bounds during compilation.

For example:

```java
List<String> names = new ArrayList<>();
```

At runtime, the collection implementation is generally an ArrayList, not a separate ArrayList<String> class.

## Q97. Why can't we use new T()?

**Answer:**

Because Java cannot directly instantiate an unknown generic type parameter after type erasure.

Alternative:

```java
class Factory<T> {

    private final Supplier<T> supplier;

    Factory(Supplier<T> supplier) {
        this.supplier = supplier;
    }

    T create() {
        return supplier.get();
    }
}
```

Usage:

```java
Factory<StringBuilder> factory =
        new Factory<>(StringBuilder::new);
```

## Q98. Why can't we create generic arrays?

**Answer:**

Java does not allow direct generic array creation:

```java
// Not allowed
// List<String>[] array = new List<String>[10];
```

Because arrays are reified while generic types are primarily erased.

## Q99. What is PECS?

**Answer:**

PECS = Producer Extends, Consumer Super.

Use:

- `? extends T` when reading/consuming values from a producer.
- `? super T` when adding T values to a consumer.

Producer:

```java
static double sum(List<? extends Number> numbers) {

    return numbers.stream()
            .mapToDouble(Number::doubleValue)
            .sum();
}
```

Consumer:

```java
static void addIntegers(
        List<? super Integer> destination) {

    destination.add(10);
}
```

---

# 21. Concurrent Collections

Concurrent collections support concurrent access from multiple threads with defined thread-safety behavior.

Important implementations:

- ConcurrentHashMap
- CopyOnWriteArrayList
- CopyOnWriteArraySet
- ConcurrentLinkedQueue
- BlockingQueue
- ConcurrentSkipListMap
- ConcurrentSkipListSet

## Q100. What is ConcurrentHashMap?

**Answer:**

ConcurrentHashMap is a thread-safe Map implementation designed for concurrent reads and updates.

Characteristics:

- Thread-safe.
- Does not permit null keys.
- Does not permit null values.
- Supports atomic operations.
- Uses weakly consistent iterators.
- Generally scales better than Hashtable under concurrent access.

## Q101. HashMap vs ConcurrentHashMap

| HashMap | ConcurrentHashMap |
|---|---|
| Not thread-safe | Thread-safe |
| Allows null key/value | Rejects null |
| Requires external coordination | Provides concurrent operations |
| Fail-fast iterator | Weakly consistent iterator |
| Not suitable for unsynchronized concurrent mutation | Designed for concurrent access |

## Q102. How does ConcurrentHashMap work internally?

**Answer:**

Modern Java implementations use mechanisms such as:

- CAS (Compare-And-Set).
- Fine-grained synchronization.
- Concurrent reads.
- Atomic update operations.
- Bin-level coordination where necessary.

It does not synchronize the entire map for every operation.

Important: Older Java versions used a segmented design. Java 8+ ConcurrentHashMap uses a different implementation and should not be described as using the old Segment architecture.

## Q103. What is CopyOnWriteArrayList?

**Answer:**

CopyOnWriteArrayList is a thread-safe list.

During mutation:

1. A new backing array is created.
2. The modification is applied to the new array.
3. The new array replaces the old one.

Characteristics:

- Thread-safe.
- Snapshot-based iterators.
- Reads are efficient.
- Writes are expensive.
- Does not throw ConcurrentModificationException during normal snapshot iteration.

Use cases:

- Event listeners.
- Configuration lists.
- Read-heavy shared lists.

Avoid it for write-heavy workloads.

## Q104. What is CopyOnWriteArraySet?

**Answer:**

CopyOnWriteArraySet is a Set implementation backed by CopyOnWriteArrayList.

It is suitable for:

- Small sets.
- Read-heavy workloads.
- Rare modifications.
- Listener registration.

It is generally not suitable for large or write-heavy sets.

## Q105. What is BlockingQueue?

**Answer:**

BlockingQueue supports operations that wait when:

- The queue is empty and a consumer attempts to retrieve an element.
- The queue is full and a producer attempts to insert an element.

Commonly used in producer-consumer systems.

Implementations:

| Implementation | Description |
|---|---|
| ArrayBlockingQueue | Bounded array-based queue |
| LinkedBlockingQueue | Linked-node queue, bounded or effectively unbounded |
| PriorityBlockingQueue | Priority-based blocking queue |
| SynchronousQueue | Direct handoff between producer and consumer |
| DelayQueue | Elements become available after a delay |

## Q106. ArrayBlockingQueue vs LinkedBlockingQueue

| ArrayBlockingQueue | LinkedBlockingQueue |
|---|---|
| Array-backed | Linked-node based |
| Always bounded | Bounded or effectively unbounded |
| Fixed capacity | Configurable capacity |
| Uses a lock-based design | Uses separate producer/consumer locks |
| Predictable memory allocation | Allocates nodes dynamically |

A bounded queue helps prevent unbounded memory growth and provides backpressure.

## Q107. What is ConcurrentLinkedQueue?

**Answer:**

ConcurrentLinkedQueue is a non-blocking, thread-safe FIFO queue.

Characteristics:

- Supports concurrent operations.
- Uses non-blocking algorithms.
- Does not wait for elements.
- Does not have a fixed capacity.
- Does not allow null elements.

Difference from BlockingQueue:

ConcurrentLinkedQueue does not block waiting for an element or available capacity.

## Q108. What is Collections.synchronizedList()?

**Answer:**

It creates a synchronized wrapper around an existing list.

```java
List<String> list =
        Collections.synchronizedList(
            new ArrayList<>()
        );
```

Important: Iteration requires external synchronization.

```java
synchronized (list) {

    for (String value : list) {
        System.out.println(value);
    }
}
```

## Q109. Synchronized collection vs Concurrent collection

**Answer:**

Synchronized wrapper:

- Uses synchronized method access.
- Iteration requires external synchronization.
- Often uses a common lock for operations.

Concurrent collection:

- Designed for concurrent access.
- Can provide specialized atomic operations.
- May provide snapshot or weakly consistent iteration.
- Often offers better scalability for suitable workloads.

---

# 22. Additional Collection Implementations

## Q110. What is EnumSet?

**Answer:**

EnumSet is a specialized Set implementation for enum types.

It is generally very efficient and compact.

```java
enum Role {
    ADMIN,
    USER,
    AUDITOR
}

EnumSet<Role> roles =
        EnumSet.of(Role.ADMIN, Role.AUDITOR);
```

Benefits:

- High performance.
- Memory-efficient.
- Type-safe.
- Supports enum-specific operations.

## Q111. What is EnumMap?

**Answer:**

EnumMap is a specialized Map implementation whose keys belong to a single enum type.

```java
enum Role {
    ADMIN,
    USER,
    AUDITOR
}

EnumMap<Role, String> descriptions =
        new EnumMap<>(Role.class);

descriptions.put(Role.ADMIN, "Administrator");

descriptions.put(Role.USER, "Normal User");
```

It is efficient and maintains enum declaration order.

## Q112. What is IdentityHashMap?

**Answer:**

IdentityHashMap compares keys using reference equality (`==`) instead of equals().

```java
Map<String, Integer> map =
        new IdentityHashMap<>();

String a = new String("Java");
String b = new String("Java");

map.put(a, 1);
map.put(b, 2);

System.out.println(map.size());
// 2
```

Because `a == b` is false.

Use cases:

- Object graph processing.
- Identity-based tracking.
- Specialized framework internals.

Not recommended for ordinary application mappings.

## Q113. What is WeakHashMap?

**Answer:**

WeakHashMap stores keys using weak references.

When a key is no longer strongly reachable elsewhere, its mapping may be removed during garbage collection.

Use cases:

- Certain metadata caches.
- Associating data with object lifecycles.

Important:

Garbage collection is nondeterministic. Do not depend on an entry disappearing at a specific time.

## Q114. What is ConcurrentSkipListMap?

**Answer:**

ConcurrentSkipListMap is a thread-safe, sorted NavigableMap.

Characteristics:

- Maintains sorted keys.
- Supports concurrent operations.
- Uses a skip-list-based structure.
- Typical basic operations are O(log n).
- Provides weakly consistent iterators.

Useful when both sorted ordering and concurrent access are required.

## Q115. What is ConcurrentSkipListSet?

**Answer:**

It is the concurrent sorted Set implementation backed by ConcurrentSkipListMap.

Useful for maintaining sorted unique elements with concurrent access.

---

# 23. Collection Utility Methods and Java 8+ Features

## Q116. What are important Collections utility methods?

**Answer:**

```java
Collections.sort(list);

Collections.reverse(list);

Collections.shuffle(list);

Collections.swap(list, 0, 1);

Collections.rotate(list, 2);

Collections.fill(list, "Java");

Collections.frequency(list, "Java");

Collections.min(list);

Collections.max(list);

Collections.binarySearch(list, "Java");

Collections.unmodifiableList(list);

Collections.synchronizedList(list);
```

Important:

`Collections.binarySearch()` requires the list to be sorted according to the same ordering used for the search.

## Q117. What is the difference between removeIf() and stream filter()?

**Answer:**

removeIf() modifies the original collection.

```java
List<Integer> numbers =
        new ArrayList<>(List.of(1, 2, 3, 4));

numbers.removeIf(n -> n % 2 == 0);
```

Stream filtering creates a new result.

```java
List<Integer> filtered =
        numbers.stream()
               .filter(n -> n % 2 == 0)
               .toList();
```

The source collection is not modified by filter().

## Q118. Does Stream.toList() return a mutable list?

**Answer:** No.

In Java 16+, Stream.toList() returns an unmodifiable list.

```java
List<String> names =
        List.of("Java", "Spring");

List<String> result =
        names.stream()
             .filter(name -> name.startsWith("J"))
             .toList();
```

For a mutable result:

```java
List<String> mutable =
        names.stream()
             .filter(name -> name.startsWith("J"))
             .collect(Collectors.toCollection(ArrayList::new));
```

## Q119. What is the difference between Arrays.stream() and Collection.stream()?

**Answer:**

Arrays:

```java
int[] numbers = {1, 2, 3};

IntStream stream = Arrays.stream(numbers);
```

Collections:

```java
List<Integer> numbers = List.of(1, 2, 3);

Stream<Integer> stream = numbers.stream();
```

Arrays also support object streams through:

```java
Arrays.stream(objectArray);
```

## Q120. What are groupingBy() and partitioningBy()?

**Answer:**

groupingBy() groups elements based on a classifier.

```java
Map<String, List<Employee>> grouped =
        employees.stream()
                 .collect(
                     Collectors.groupingBy(
                         Employee::getDepartment
                     )
                 );
```

partitioningBy() divides elements into two groups based on a predicate.

```java
Map<Boolean, List<Employee>> partitioned =
        employees.stream()
                 .collect(
                     Collectors.partitioningBy(
                         employee -> employee.getAge() >= 30
                     )
                 );
```

## Q121. What is toMap()?

**Answer:**

It converts a stream into a Map.

```java
Map<Long, Employee> employeeMap =
        employees.stream()
                 .collect(
                     Collectors.toMap(
                         Employee::getId,
                         Function.identity()
                     )
                 );
```

If duplicate keys are possible, provide a merge function:

```java
Map<String, Integer> scores =
        employees.stream()
                 .collect(
                     Collectors.toMap(
                         Employee::getDepartment,
                         Employee::getAge,
                         Integer::max
                     )
                 );
```

## Q122. What is the difference between forEach() and forEachOrdered()?

**Answer:**

- forEach() does not guarantee encounter order in parallel streams.
- forEachOrdered() preserves encounter order when the stream has one.

```java
numbers.parallelStream()
       .forEachOrdered(System.out::println);
```

---

# 24. Time Complexity Cheat Sheet

Typical complexities for common implementations.

| Collection | Search/Get | Add | Remove | Notes |
|---|---|---|---|---|
| ArrayList | Index O(1), search O(n) | Append amortized O(1) | O(n) | Resizable array |
| LinkedList | O(n) | Ends O(1) | Known node/ends O(1) | Doubly linked list |
| HashSet | Average O(1) | Average O(1) | Average O(1) | Hash-based |
| LinkedHashSet | Average O(1) | Average O(1) | Average O(1) | Maintains insertion order |
| TreeSet | O(log n) | O(log n) | O(log n) | Red-Black Tree |
| HashMap | Average O(1) | Average O(1) | Average O(1) | Hash-based |
| LinkedHashMap | Average O(1) | Average O(1) | Average O(1) | Ordered entries |
| TreeMap | O(log n) | O(log n) | O(log n) | Sorted keys |
| PriorityQueue | Peek O(1), search O(n) | O(log n) | Poll O(log n) | Binary heap |
| ArrayDeque | Ends O(1) amortized | Ends O(1) amortized | Ends O(1) amortized | Circular array |
| ConcurrentHashMap | Average O(1) | Average O(1) | Average O(1) | Concurrent hash map |
| ConcurrentSkipListMap | O(log n) | O(log n) | O(log n) | Concurrent sorted map |

---

# 25. Common Interview Traps

## Trap 1: Modifying a list while iterating

Incorrect:

```java
for (Integer value : list) {
    if (value == 2) {
        list.remove(value);
    }
}
```

Correct:

```java
list.removeIf(value -> value == 2);
```

## Trap 2: Confusing index removal and value removal

```java
list.remove(1);

list.remove(Integer.valueOf(1));
```

These are different operations.

## Trap 3: Assuming HashMap iteration order

HashMap does not guarantee iteration order.

Use LinkedHashMap for insertion order.

## Trap 4: Assuming PriorityQueue iteration is sorted

Only repeated poll() operations provide priority-ordered retrieval.

## Trap 5: Using mutable keys in HashMap

Avoid changing equality-relevant fields after insertion.

## Trap 6: Assuming synchronized methods make compound operations atomic

Multiple synchronized calls may require additional external coordination.

## Trap 7: Assuming unmodifiable means deeply immutable

The collection structure can be unmodifiable while contained objects remain mutable.

## Trap 8: Assuming fail-fast means thread-safe

Fail-fast behavior is best-effort detection, not synchronization.

## Trap 9: Assuming TreeSet uses equals() for uniqueness

TreeSet uses compareTo() or Comparator.

Comparison result zero means equivalent for membership.

## Trap 10: Assuming Arrays.asList() is a normal ArrayList

It is fixed-size and backed by the original array.

## Trap 11: Assuming ConcurrentHashMap allows null

It does not allow null keys or values.

## Trap 12: Using binarySearch() on an unsorted list

Binary search requires data sorted according to the search ordering.

## Trap 13: Assuming Stream.toList() is mutable

It returns an unmodifiable list.

## Trap 14: Assuming List.copyOf() creates a deep copy

It creates a new collection structure, but contained objects are shared.

## Trap 15: Assuming LinkedList indexed insertion is always O(1)

Locating the index takes O(n).

---

# 26. Scenario-Based Interview Questions

## Q123. You need fast lookup by employee ID. Which collection would you choose?

**Answer:**

HashMap.

```java
Map<Long, Employee> employees = new HashMap<>();
```

Average lookup complexity: O(1).

Ensure keys have stable equals() and hashCode() behavior.

## Q124. You need unique values while preserving insertion order.

**Answer:** LinkedHashSet.

```java
Set<String> names = new LinkedHashSet<>();
```

## Q125. You need sorted unique values and range queries.

**Answer:** TreeSet.

```java
NavigableSet<Integer> numbers = new TreeSet<>();

numbers.floor(50);

numbers.ceiling(50);
```

## Q126. You need to process tasks in FIFO order.

**Answer:** ArrayDeque.

```java
Queue<String> tasks = new ArrayDeque<>();
```

For concurrent producer-consumer processing, use a bounded BlockingQueue.

## Q127. You need to process the highest-priority task first.

**Answer:** PriorityQueue.

```java
Queue<Integer> tasks =
        new PriorityQueue<>(Comparator.reverseOrder());
```

For concurrent processing, consider PriorityBlockingQueue.

## Q128. You need a read-heavy list shared across threads.

**Answer:** Consider CopyOnWriteArrayList if writes are rare.

## Q129. You need a thread-safe map for request counters.

**Answer:** ConcurrentHashMap.

```java
ConcurrentHashMap<String, Long> counts =
        new ConcurrentHashMap<>();

counts.merge("requests", 1L, Long::sum);
```

## Q130. You need to remove duplicates from a List but preserve first-seen order.

**Answer:**

```java
List<Integer> unique =
        new ArrayList<>(
            new LinkedHashSet<>(values)
        );
```

## Q131. You need an LRU cache.

**Answer:**

Use an access-order LinkedHashMap for a simple bounded cache.

For production use, consider a dedicated cache library when expiration, eviction policies, metrics, or advanced concurrency are required.

## Q132. You need to group employees by department.

**Answer:**

```java
Map<String, List<Employee>> byDepartment =
        employees.stream()
                 .collect(
                     Collectors.groupingBy(
                         Employee::getDepartment
                     )
                 );
```

## Q133. You need to count word frequencies.

**Answer:**

```java
Map<String, Integer> frequencies = new HashMap<>();

for (String word : words) {
    frequencies.merge(word, 1, Integer::sum);
}
```

## Q134. You need to avoid duplicate concurrent inserts.

**Answer:**

Use atomic methods such as:

```java
map.putIfAbsent(key, value);
```

or:

```java
map.computeIfAbsent(key, this::createValue);
```

If uniqueness must be guaranteed across application instances, enforce it in the database as well.

## Q135. You need a sorted map with concurrent access.

**Answer:** ConcurrentSkipListMap.

## Q136. You need a set of enum values.

**Answer:** EnumSet.

## Q137. You need a Map whose keys are enum values.

**Answer:** EnumMap.

## Q138. You need to maintain listeners where reads are frequent and registrations are rare.

**Answer:** CopyOnWriteArrayList is a suitable candidate.

## Q139. You need to implement a producer-consumer architecture.

**Answer:** Use BlockingQueue.

```java
BlockingQueue<String> queue =
        new ArrayBlockingQueue<>(100);

queue.put("Task-1");

String task = queue.take();
```

The bounded queue prevents unlimited task accumulation.

## Q140. You need fast random access and frequent iteration.

**Answer:** ArrayList.

## Q141. You need fast insertion and removal at both ends.

**Answer:** ArrayDeque.

## Q142. You need to retrieve the top K largest elements.

**Answer:**

Use a min-heap of size K.

```java
public static List<Integer> topK(
        int[] numbers,
        int k) {

    PriorityQueue<Integer> minHeap =
            new PriorityQueue<>();

    for (int number : numbers) {

        minHeap.offer(number);

        if (minHeap.size() > k) {
            minHeap.poll();
        }
    }

    return new ArrayList<>(minHeap);
}
```

Time complexity: O(n log k).

---

# 27. Additional Interview Questions and Answers

## Q143. What is the difference between add() and offer()?

**Answer:**

Both attempt to insert an element into a Queue.

- add() may throw an exception if insertion fails.
- offer() returns false if insertion fails.

## Q144. What is the difference between poll() and remove()?

**Answer:**

- poll() returns null when the queue is empty.
- remove() throws an exception when the queue is empty.

## Q145. What is the difference between peek() and element()?

**Answer:**

- peek() returns null when the queue is empty.
- element() throws an exception when the queue is empty.

## Q146. Can collections contain primitive types?

**Answer:** No.

Collections store objects.

Java autoboxing converts primitive values into wrapper objects.

```java
List<Integer> numbers = new ArrayList<>();

numbers.add(10);
```

The primitive int is converted into Integer.

## Q147. Why should you use ArrayDeque instead of Stack?

**Answer:**

ArrayDeque:

- Is generally faster.
- Avoids legacy Stack inheritance.
- Supports stack and queue operations.
- Does not introduce synchronization overhead.

## Q148. What is the difference between snapshot and fail-fast iterators?

**Answer:**

Snapshot iterator:

- Traverses a fixed snapshot.
- Ignores subsequent modifications to the snapshot.
- Example: CopyOnWriteArrayList.

Fail-fast iterator:

- May detect structural modifications.
- May throw ConcurrentModificationException.
- Example: ArrayList.

## Q149. What is the difference between weakly consistent and snapshot iterators?

**Answer:**

Weakly consistent iterators can reflect some updates during iteration.

Snapshot iterators always traverse the snapshot captured when the iterator was created.

Examples:

- ConcurrentHashMap: Weakly consistent.
- CopyOnWriteArrayList: Snapshot-based.

## Q150. How do you safely iterate a synchronized list?

```java
List<String> list =
        Collections.synchronizedList(
            new ArrayList<>()
        );

synchronized (list) {

    for (String value : list) {
        System.out.println(value);
    }
}
```

## Q151. What is the difference between ArrayList and Vector?

| ArrayList | Vector |
|---|---|
| Not synchronized | Synchronized methods |
| Modern implementation | Legacy implementation |
| Generally faster in single-threaded use | Synchronization overhead |
| Growth policy is implementation-specific | Historically doubles capacity by default |

## Q152. What is the difference between HashSet and LinkedHashSet?

**Answer:**

HashSet does not guarantee iteration order.

LinkedHashSet preserves insertion order.

Both use hashing-based uniqueness.

## Q153. What is the difference between TreeSet and HashSet?

**Answer:**

HashSet provides average O(1) basic operations and no guaranteed order.

TreeSet provides O(log n) basic operations and sorted order.

## Q154. What is the difference between HashMap and ConcurrentHashMap atomic operations?

**Answer:**

ConcurrentHashMap provides atomic operations such as:

- putIfAbsent()
- compute()
- computeIfAbsent()
- computeIfPresent()
- merge()

These are useful for thread-safe updates.

## Q155. What happens when computeIfAbsent() returns null?

**Answer:**

The mapping is not established.

A null result from the mapping function does not create a mapping.

## Q156. What happens when merge() receives a null remapping result?

**Answer:**

The existing mapping is removed.

## Q157. Can two different keys have the same hash code?

**Answer:** Yes.

Hash collisions are allowed.

Different keys can have the same hash code as long as equals() distinguishes them.

## Q158. What is the difference between capacity and size in HashMap?

**Answer:**

- Capacity: Number of buckets.
- Size: Number of key-value mappings.

## Q159. What is the default load factor of HashMap?

**Answer:** 0.75.

## Q160. What is the default initial capacity of HashMap?

**Answer:** The default initial capacity is 16 when the internal table is allocated. Default construction can defer allocation until insertion.

## Q161. Why should HashMap keys preferably be immutable?

**Answer:**

Because modifying equality-relevant state can change the hash and make existing mappings difficult to locate.

## Q162. Can TreeMap contain null values?

**Answer:** Yes, TreeMap permits null values.

With natural ordering, it generally does not permit null keys.

## Q163. Does HashMap maintain insertion order?

**Answer:** No.

Use LinkedHashMap if insertion order is required.

## Q164. Does PriorityQueue maintain sorted iteration order?

**Answer:** No.

Only its head is guaranteed to be the highest-priority element according to its ordering.

## Q165. What is the difference between a view and a copy?

**Answer:**

View:

- Backed by the original collection.
- Changes can reflect between both structures.

Copy:

- Has an independent collection structure.
- Does not automatically reflect structural changes in the source.

Examples:

- subList(): View.
- keySet(): Map-backed view.
- new ArrayList<>(list): Copy.

## Q166. What is the difference between synchronizedMap() and ConcurrentHashMap?

**Answer:**

SynchronizedMap wraps a Map and synchronizes its operations.

ConcurrentHashMap is specifically designed for concurrent access and scalability.

Iteration over a synchronized map requires external synchronization on the returned wrapper.

## Q167. What is the difference between Iterator.remove() and Collection.remove()?

**Answer:**

Iterator.remove() removes the current element through the iterator's supported modification mechanism.

Collection.remove() removes the first matching element from the collection.

When iterating with a fail-fast iterator, use Iterator.remove() for safe removal through that iterator.

## Q168. Can an Iterator be reused?

**Answer:** No.

Once the iterator reaches the end, obtain a new iterator to traverse the collection again.

## Q169. What is the difference between stream() and parallelStream()?

**Answer:**

- stream(): Sequential stream.
- parallelStream(): Potentially parallel stream using the common ForkJoinPool by default.

Parallel streams can improve performance for suitable CPU-intensive operations, but they introduce overhead and do not guarantee faster execution.

## Q170. What is the difference between Collections.sort() and List.sort()?

**Answer:**

Both sort a List.

```java
Collections.sort(list);
```

```java
list.sort(Comparator.naturalOrder());
```

List.sort() is available directly on the List interface.

## Q171. What is the difference between unmodifiableList() and synchronizedList()?

**Answer:**

unmodifiableList():
- Prevents modifications through the returned reference.

synchronizedList():
- Synchronizes access to the wrapped list.

They solve different problems.

## Q172. How do you create an immutable collection containing mutable objects?

**Answer:**

```java
List<StringBuilder> list =
        List.of(new StringBuilder("Java"));
```

The list cannot be structurally modified.

However:

```java
list.get(0).append(" 17");
```

The StringBuilder object can still be modified.

## Q173. How would you choose a collection for a real-world Spring Boot application?

**Answer:**

Consider the operation and concurrency requirements.

| Use case | Collection |
|---|---|
| Employee lookup by ID | HashMap |
| Unique permission names | HashSet |
| Ordered processing | ArrayDeque |
| Sorted configuration keys | TreeMap |
| Request-level counters | ConcurrentHashMap |
| Event listeners | CopyOnWriteArrayList |
| Background task processing | BlockingQueue |
| Top-priority jobs | PriorityQueue |
| Sorted concurrent data | ConcurrentSkipListMap |

Also consider memory usage, expected size, access patterns, and whether state must be shared between application instances.

---

# 28. Revision Checklist

## Fundamentals

- [ ] Collection vs Collections
- [ ] Collection vs Map
- [ ] List, Set, Queue, Deque, Map
- [ ] Ordered vs sorted
- [ ] equals() and hashCode()
- [ ] Fail-fast vs snapshot vs weakly consistent

## List

- [ ] ArrayList internal implementation
- [ ] Dynamic resizing
- [ ] Size vs capacity
- [ ] Amortized O(1)
- [ ] ArrayList vs LinkedList
- [ ] Vector vs Stack
- [ ] remove(index) vs remove(Object)
- [ ] subList() view
- [ ] clear(), removeAll(), retainAll()
- [ ] ensureCapacity(), trimToSize()
- [ ] replaceAll(), removeIf()
- [ ] ConcurrentModificationException

## Set

- [ ] HashSet internal implementation
- [ ] LinkedHashSet insertion order
- [ ] TreeSet and Red-Black Tree
- [ ] Comparable and Comparator
- [ ] EnumSet
- [ ] Set union/intersection/difference

## Queue and Deque

- [ ] Queue method pairs
- [ ] ArrayDeque
- [ ] Stack implementation using Deque
- [ ] Queue implementation using Deque
- [ ] PriorityQueue internal heap
- [ ] Min-heap and max-heap
- [ ] BlockingQueue
- [ ] Producer-consumer pattern
- [ ] ArrayBlockingQueue vs LinkedBlockingQueue

## Map

- [ ] HashMap internals
- [ ] Hashing and bucket calculation
- [ ] Hash collision
- [ ] equals() and hashCode()
- [ ] Capacity and load factor
- [ ] Resizing
- [ ] Treeification
- [ ] Mutable keys
- [ ] LinkedHashMap
- [ ] LRU cache
- [ ] TreeMap
- [ ] NavigableMap
- [ ] Hashtable vs ConcurrentHashMap
- [ ] computeIfAbsent()
- [ ] computeIfPresent()
- [ ] merge()
- [ ] putIfAbsent()
- [ ] EnumMap
- [ ] IdentityHashMap
- [ ] WeakHashMap

## Iteration and Sorting

- [ ] Iterator vs ListIterator
- [ ] Spliterator
- [ ] Fail-fast iterators
- [ ] Snapshot iterators
- [ ] Weakly consistent iterators
- [ ] Comparable vs Comparator
- [ ] Sorting by multiple fields
- [ ] Sorting Map entries

## Copying and Generics

- [ ] Shallow vs deep copy
- [ ] View vs copy
- [ ] Unmodifiable vs immutable
- [ ] List.of()
- [ ] List.copyOf()
- [ ] Arrays.asList()
- [ ] Type erasure
- [ ] Generic arrays
- [ ] PECS

## Concurrency

- [ ] ConcurrentHashMap
- [ ] CopyOnWriteArrayList
- [ ] CopyOnWriteArraySet
- [ ] ConcurrentLinkedQueue
- [ ] BlockingQueue
- [ ] ConcurrentSkipListMap
- [ ] Synchronized wrappers
- [ ] Atomic Map operations

## Java 8+ Features

- [ ] removeIf()
- [ ] replaceAll()
- [ ] forEach()
- [ ] stream()
- [ ] parallelStream()
- [ ] groupingBy()
- [ ] partitioningBy()
- [ ] toMap()
- [ ] Collectors.toCollection()
- [ ] Stream.toList()

---

# Final Interview Preparation Priority

For a Java Full Stack Developer with 5+ years of experience, prioritize the following topics.

| Priority | Topic | What you should be able to explain |
|---|---|---|
| 1 | HashMap | Internal working, hashing, collisions, resizing, treeification |
| 2 | ArrayList | Internal array, resizing, capacity, complexity |
| 3 | equals() and hashCode() | Contracts and HashMap/HashSet behavior |
| 4 | HashSet | Internal HashMap and uniqueness |
| 5 | ConcurrentHashMap | Concurrency mechanisms and atomic methods |
| 6 | Comparable vs Comparator | Natural and custom sorting |
| 7 | ArrayList vs LinkedList | Internal structure and performance |
| 8 | Queue and Deque | FIFO, LIFO, ArrayDeque |
| 9 | PriorityQueue | Heap implementation and top-K problems |
| 10 | Java Generics | Wildcards, PECS, type erasure |
| 11 | Copying and Immutability | Shallow/deep copy, views, defensive copies |
| 12 | Concurrent Collections | BlockingQueue, CopyOnWriteArrayList |
| 13 | Map APIs | computeIfAbsent(), merge(), putIfAbsent() |
| 14 | Streams and Collectors | groupingBy(), toMap(), filtering |
| 15 | TreeSet and TreeMap | Sorting and navigation operations |

**Interview tip:** Do not just memorize the definitions. For every collection, be ready to explain:

1. What data structure is used internally?
2. How does insertion work?
3. How does searching work?
4. What happens when collisions occur?
5. What is the time complexity?
6. Is it thread-safe?
7. Does it allow null?
8. When would you choose it over another implementation?
9. What are its practical advantages and disadvantages?

**Goal:** Be able to select the right collection for a real-world application, explain its internal implementation, write working Java 17 code, and justify the performance and concurrency trade-offs.