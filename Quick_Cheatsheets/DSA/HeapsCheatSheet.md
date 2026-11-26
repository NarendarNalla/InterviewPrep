Below is a complete **Java Heap & PriorityQueue Cheat Sheet in Markdown**, designed for quick revision before 5+ YOE product-company interviews.

It covers:

- Heap fundamentals and implementation syntax.
- Java `PriorityQueue` methods and custom comparators.
- All 7 major heap patterns.
- When to use Min Heap vs Max Heap.
- Reusable Java code templates.
- All 25 problems and their approaches.
- Time and space complexities.
- Common interview mistakes and edge cases.

# Java Heap & PriorityQueue — Complete Cheat Sheet

**Target:** 5+ Years Experience | Java Developer | DSA Interviews\
**Language:** Java 17+\
**Purpose:** Quick Revision + Pattern Recognition + Interview Preparation

---

# TABLE OF CONTENTS

1. Heap Fundamentals
2. Heap Array Representation
3. Heap Operations and Complexity
4. Min Heap vs Max Heap
5. Java PriorityQueue — Complete Syntax
6. Custom Comparators
7. Heap Implementation from Scratch
8. Pattern 1 — Kth Largest / Kth Smallest
9. Pattern 2 — Top K Frequent Elements
10. Pattern 3 — K Closest Elements
11. Pattern 4 — Merge K Sorted Lists
12. Pattern 5 — Scheduling Problems
13. Pattern 6 — Two Heaps
14. Pattern 7 — Advanced Heap Problems
15. All 25 Problems — Pattern Mapping
16. Comparator Templates
17. Heap Problem-Solving Decision Guide
18. Time and Space Complexity
19. Important Interview Questions
20. Common Mistakes and Edge Cases

---

# 1. Heap Fundamentals

## 1.1 What is a Heap?

A Heap is a Complete Binary Tree that follows a specific ordering property.

Two types:

### Min Heap

- Parent node is always smaller than or equal to its children.
- Smallest element is always at the root.
- Useful when we repeatedly need the minimum element.

### Max Heap

- Parent node is always greater than or equal to its children.
- Largest element is always at the root.
- Useful when we repeatedly need the maximum element.

## 1.2 Complete Binary Tree

A Complete Binary Tree satisfies:

1. Every level is completely filled except possibly the last level.
2. The last level is filled from left to right.
3. No gaps are allowed between nodes at the last level.

## 1.3 Heap Properties

| Property    | Min Heap         | Max Heap         |
| ----------- | ---------------- | ---------------- |
| Root        | Minimum          | Maximum          |
| Parent      | Smaller          | Greater          |
| Left Child  | Greater or Equal | Smaller or Equal |
| Right Child | Greater or Equal | Smaller or Equal |
| Insert      | O(log N)         | O(log N)         |
| Delete Root | O(log N)         | O(log N)         |
| Peek        | O(1)             | O(1)             |

**Important:** A Heap does not maintain complete sorted order. It only guarantees the relationship between parent and children.

---

# 2. Heap Array Representation

A Heap is generally implemented using an array.

For a node at index `i`, using 0-based indexing:

| Operation   | Formula       |
| ----------- | ------------- |
| Parent      | `(i - 1) / 2` |
| Left Child  | `(2 * i) + 1` |
| Right Child | `(2 * i) + 2` |
| Root        | `0`           |
| Last Node   | `n - 1`       |
| First Leaf  | `n / 2`       |

Example:

```
             10
           /    \
          20     30
         /  \   /
        40  50 60

Array = [10, 20, 30, 40, 50, 60]

Index 0 = 10
Index 1 = 20
Index 2 = 30
Index 3 = 40
Index 4 = 50
Index 5 = 60
```

For index `1`:

```
Parent      = (1 - 1) / 2 = 0
Left Child  = (2 * 1) + 1 = 3
Right Child = (2 * 1) + 2 = 4
```

---

# 3. Heap Operations and Complexity

| Operation    | Time Complexity |
| ------------ | --------------- |
| Peek Root    | O(1)            |
| Insert       | O(log N)        |
| Delete Root  | O(log N)        |
| Heapify Up   | O(log N)        |
| Heapify Down | O(log N)        |
| Build Heap   | O(N)            |
| Search       | O(N)            |
| Heap Sort    | O(N log N)      |

## 3.1 Heapify Up

Used during insertion.

Steps:

1. Insert new element at the end.
2. Find its parent.
3. Compare parent and child.
4. Swap if heap property is violated.
5. Continue until the root or correct position is reached.

## 3.2 Heapify Down

Used during root deletion.

Steps:

1. Replace root with the last element.
2. Remove the last element.
3. Compare the current node with its children.
4. Swap with the appropriate child.
5. Continue until heap property is restored.

For Min Heap, swap with the smaller child.

For Max Heap, swap with the larger child.

## 3.3 Build Heap

Convert an unsorted array into a Heap.

Last non-leaf node:

```
int lastNonLeaf = (n / 2) - 1;
```

Bottom-up heapification:

```
for (int i = n / 2 - 1; i >= 0; i--) {
    heapifyDown(arr, i, n);
}
```

Time Complexity: O(N).

**Interview question:** Why is Build Heap O(N) instead of O(N log N)?

Most nodes are close to the leaves and require very little work. Only a small number of nodes near the root require more heapification.

---

# 4. Min Heap vs Max Heap — Selection Rules

This is one of the most important concepts in Heap problems.

| Requirement             | Heap to Use         |
| ----------------------- | ------------------- |
| Get minimum quickly     | Min Heap            |
| Get maximum quickly     | Max Heap            |
| Kth Largest             | Min Heap of size K  |
| Kth Smallest            | Max Heap of size K  |
| K Largest Elements      | Min Heap of size K  |
| K Smallest Elements     | Max Heap of size K  |
| K Closest Elements      | Max Heap of size K  |
| Top K Frequent          | Min Heap of size K  |
| Merge K Sorted Arrays   | Min Heap            |
| Meeting Rooms II        | Min Heap            |
| Median from Data Stream | Max Heap + Min Heap |
| Reorganize String       | Max Heap            |
| IPO                     | Min Heap + Max Heap |

## Why does Kth Largest use Min Heap?

Suppose:

```
Array = [3, 2, 1, 5, 6, 4]
K = 2
```

We need the two largest elements.

Maintain a Min Heap of size K.

```
Process 3 -> [3]
Process 2 -> [2, 3]
Process 1 -> [2, 3] -> Remove 1
Process 5 -> [3, 5] -> Remove 2
Process 6 -> [5, 6] -> Remove 3
Process 4 -> [5, 6] -> Remove 4
```

Final Heap:

```
       5
      /
     6

Root = 5
```

Answer = 2nd Largest = 5.

**Remember:** The root represents the smallest element among the K largest elements.

---

# 5. Java PriorityQueue — Complete Syntax

Java's `PriorityQueue` is a Heap implementation.

Default behavior: Min Heap.

Import:

```
import java.util.*;
```

## 5.1 Min Heap

```
PriorityQueue<Integer> minHeap = new PriorityQueue<>();

minHeap.offer(30);
minHeap.offer(10);
minHeap.offer(20);

System.out.println(minHeap.peek()); // 10
System.out.println(minHeap.poll()); // 10
```

## 5.2 Max Heap

```
PriorityQueue<Integer> maxHeap =
    new PriorityQueue<>(Collections.reverseOrder());

maxHeap.offer(30);
maxHeap.offer(10);
maxHeap.offer(20);

System.out.println(maxHeap.peek()); // 30
System.out.println(maxHeap.poll()); // 30
```

## 5.3 Important Methods

| Method        | Description             | Complexity |
| ------------- | ----------------------- | ---------- |
| `offer(e)`    | Insert element          | O(log N)   |
| `add(e)`      | Insert element          | O(log N)   |
| `peek()`      | Read root               | O(1)       |
| `poll()`      | Remove root             | O(log N)   |
| `remove(e)`   | Remove specific element | O(N)       |
| `contains(e)` | Search element          | O(N)       |
| `size()`      | Get size                | O(1)       |
| `isEmpty()`   | Check empty             | O(1)       |
| `clear()`     | Remove all elements     | O(N)       |

## 5.4 offer() vs add()

Both insert elements.

```
pq.offer(10);
pq.add(20);
```

`offer()` returns false if insertion cannot be performed.

`add()` throws an exception if insertion fails.

## 5.5 peek() vs poll()

```
pq.peek(); // Reads root, does not remove

pq.poll(); // Reads root and removes it
```

## 5.6 Iterate Over PriorityQueue

```
for (Integer num : pq) {
    System.out.println(num);
}
```

Important: Iteration does NOT guarantee sorted order.

To extract elements in priority order:

```
while (!pq.isEmpty()) {
    System.out.println(pq.poll());
}
```

---

# 6. Custom Comparators

Custom comparators are essential for Heap problems involving objects, arrays, frequencies and distances.

## 6.1 Integer Min Heap

```
PriorityQueue<Integer> pq =
    new PriorityQueue<>((a, b) -> Integer.compare(a, b));
```

## 6.2 Integer Max Heap

```
PriorityQueue<Integer> pq =
    new PriorityQueue<>((a, b) -> Integer.compare(b, a));
```

Or:

```
PriorityQueue<Integer> pq =
    new PriorityQueue<>(Collections.reverseOrder());
```

## 6.3 Custom Object

```
class Node {
    int value;
    int index;

    Node(int value, int index) {
        this.value = value;
        this.index = index;
    }
}
```

Min Heap by value:

```
PriorityQueue<Node> pq =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(a.value, b.value)
    );
```

Max Heap by value:

```
PriorityQueue<Node> pq =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(b.value, a.value)
    );
```

## 6.4 Multiple Comparator Conditions

Sort by:

1. Frequency ascending.
2. If frequency is equal, value ascending.

```
PriorityQueue<Integer> pq =
    new PriorityQueue<>((a, b) -> {

        int freqCompare =
            Integer.compare(freq.get(a), freq.get(b));

        if (freqCompare != 0) {
            return freqCompare;
        }

        return Integer.compare(a, b);
    });
```

## 6.5 Comparator with Arrays

```
PriorityQueue<int[]> pq =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(a[0], b[0])
    );
```

Here:

```
a[0] = Primary sorting value
a[1] = Additional information
```

## 6.6 Comparator with Distance

```
PriorityQueue<int[]> pq =
    new PriorityQueue<>((a, b) -> {

        long distA = (long) a[0] * a[0]
                   + (long) a[1] * a[1];

        long distB = (long) b[0] * b[0]
                   + (long) b[1] * b[1];

        return Long.compare(distA, distB);
    });
```

**Important:** Avoid `a - b` and `b - a` in comparators because integer overflow can produce incorrect ordering.

---

# 7. Heap Implementation from Scratch

## 7.1 Min Heap — Insert

```
public void insert(int value) {

    heap.add(value);

    int index = heap.size() - 1;

    while (index > 0) {

        int parent = (index - 1) / 2;

        if (heap.get(parent) <= heap.get(index)) {
            break;
        }

        Collections.swap(heap, parent, index);

        index = parent;
    }
}
```

## 7.2 Min Heap — Delete Root

```
public int deleteRoot() {

    if (heap.isEmpty()) {
        throw new NoSuchElementException();
    }

    int root = heap.get(0);

    int last = heap.remove(heap.size() - 1);

    if (!heap.isEmpty()) {

        heap.set(0, last);

        heapifyDown(0);
    }

    return root;
}
```

## 7.3 Min Heap — Heapify Down

```
private void heapifyDown(int index) {

    int n = heap.size();

    while (true) {

        int smallest = index;

        int left = 2 * index + 1;
        int right = 2 * index + 2;

        if (left < n &&
            heap.get(left) < heap.get(smallest)) {

            smallest = left;
        }

        if (right < n &&
            heap.get(right) < heap.get(smallest)) {

            smallest = right;
        }

        if (smallest == index) {
            break;
        }

        Collections.swap(heap, index, smallest);

        index = smallest;
    }
}
```

## 7.4 Max Heap — Heapify Down

Change the comparison:

```
private void heapifyDown(int index) {

    int n = heap.size();

    while (true) {

        int largest = index;

        int left = 2 * index + 1;
        int right = 2 * index + 2;

        if (left < n &&
            heap.get(left) > heap.get(largest)) {

            largest = left;
        }

        if (right < n &&
            heap.get(right) > heap.get(largest)) {

            largest = right;
        }

        if (largest == index) {
            break;
        }

        Collections.swap(heap, index, largest);

        index = largest;
    }
}
```

## 7.5 Build Heap

```
public void buildHeap(int[] arr) {

    int n = arr.length;

    for (int i = n / 2 - 1; i >= 0; i--) {

        heapifyDown(arr, i, n);
    }
}
```

Time Complexity: O(N).

---

# 8. Pattern 1 — Kth Largest / Kth Smallest

Problems:

1. Kth Largest Element
2. Kth Smallest Element
3. K Largest Elements
4. K Smallest Elements

## Core Pattern

Maintain a Heap of size K.

| Problem             | Heap     |
| ------------------- | -------- |
| Kth Largest         | Min Heap |
| Kth Smallest        | Max Heap |
| K Largest Elements  | Min Heap |
| K Smallest Elements | Max Heap |

## 8.1 Kth Largest Element

```
public int findKthLargest(int[] nums, int k) {

    PriorityQueue<Integer> pq = new PriorityQueue<>();

    for (int num : nums) {

        pq.offer(num);

        if (pq.size() > k) {
            pq.poll();
        }
    }

    return pq.peek();
}
```

Complexity:

- Time: O(N log K)
- Space: O(K)

## 8.2 Kth Smallest Element

```
public int findKthSmallest(int[] nums, int k) {

    PriorityQueue<Integer> pq =
        new PriorityQueue<>(Collections.reverseOrder());

    for (int num : nums) {

        pq.offer(num);

        if (pq.size() > k) {
            pq.poll();
        }
    }

    return pq.peek();
}
```

Complexity: O(N log K).

## 8.3 K Largest Elements

Use Min Heap of size K.

```
public List<Integer> kLargest(int[] nums, int k) {

    PriorityQueue<Integer> pq = new PriorityQueue<>();

    for (int num : nums) {

        pq.offer(num);

        if (pq.size() > k) {
            pq.poll();
        }
    }

    return new ArrayList<>(pq);
}
```

## 8.4 K Smallest Elements

Use Max Heap of size K.

```
public List<Integer> kSmallest(int[] nums, int k) {

    PriorityQueue<Integer> pq =
        new PriorityQueue<>(Collections.reverseOrder());

    for (int num : nums) {

        pq.offer(num);

        if (pq.size() > k) {
            pq.poll();
        }
    }

    return new ArrayList<>(pq);
}
```

**Important:** The returned list is not guaranteed to be sorted.

---

# 9. Pattern 2 — Top K Frequent Elements

Problems:

5. Top K Frequent Elements
6. Top K Frequent Words
7. Sort Characters By Frequency

## Core Pattern

```
Input
  |
  v
HashMap (Frequency Count)
  |
  v
PriorityQueue (Frequency Comparator)
  |
  v
Top K Results
```

## 9.1 Top K Frequent Elements

```
public int[] topKFrequent(int[] nums, int k) {

    Map<Integer, Integer> freq = new HashMap<>();

    for (int num : nums) {
        freq.put(num, freq.getOrDefault(num, 0) + 1);
    }

    PriorityQueue<Integer> pq =
        new PriorityQueue<>(
            (a, b) -> Integer.compare(
                freq.get(a), freq.get(b)
            )
        );

    for (int num : freq.keySet()) {

        pq.offer(num);

        if (pq.size() > k) {
            pq.poll();
        }
    }

    int[] result = new int[k];

    for (int i = 0; i < k; i++) {
        result[i] = pq.poll();
    }

    return result;
}
```

Complexity:

- Frequency Map: O(N)
- Heap: O(M log K)
- Total: O(N + M log K)

M = Number of unique elements.

## 9.2 Top K Frequent Words

Use frequency ascending for a size-K Min Heap, but for equal frequency remove the lexicographically worst word first.

```
PriorityQueue<String> pq =
    new PriorityQueue<>((a, b) -> {

        int freqCompare =
            Integer.compare(freq.get(a), freq.get(b));

        if (freqCompare != 0) {
            return freqCompare;
        }

        return b.compareTo(a);
    });
```

When extracting results, reverse the extraction order if the required output is frequency descending and lexicographical ascending.

## 9.3 Sort Characters By Frequency

```
public String frequencySort(String s) {

    Map<Character, Integer> freq = new HashMap<>();

    for (char ch : s.toCharArray()) {
        freq.put(ch, freq.getOrDefault(ch, 0) + 1);
    }

    PriorityQueue<Character> pq =
        new PriorityQueue<>(
            (a, b) -> Integer.compare(
                freq.get(b), freq.get(a)
            )
        );

    pq.addAll(freq.keySet());

    StringBuilder result = new StringBuilder();

    while (!pq.isEmpty()) {

        char ch = pq.poll();

        result.append(String.valueOf(ch).repeat(freq.get(ch)));
    }

    return result.toString();
}
```

Complexity: O(N + M log M).

---

# 10. Pattern 3 — K Closest Elements

Problems:

8. K Closest Points to Origin
9. K Closest Numbers
10. K Closest Elements to Given Number

## Core Pattern

1. Calculate distance.
2. Use Max Heap.
3. Keep only K elements.
4. Remove the farthest element.
5. Remaining elements are the K closest.

## 10.1 K Closest Points to Origin

Distance:

```
distance = x * x + y * y;
```

Avoid square root.

```
public int[][] kClosest(int[][] points, int k) {

    PriorityQueue<int[]> pq =
        new PriorityQueue<>((a, b) -> {

            long distA = (long) a[0] * a[0]
                       + (long) a[1] * a[1];

            long distB = (long) b[0] * b[0]
                       + (long) b[1] * b[1];

            return Long.compare(distB, distA);
        });

    for (int[] point : points) {

        pq.offer(point);

        if (pq.size() > k) {
            pq.poll();
        }
    }

    int[][] result = new int[k][2];

    for (int i = 0; i < k; i++) {
        result[i] = pq.poll();
    }

    return result;
}
```

Complexity: O(N log K).

## 10.2 K Closest Numbers

Given an array and target X, find K numbers closest to X.

Distance:

```
Math.abs(num - x)
```

Use Max Heap of size K.

```
PriorityQueue<Integer> pq =
    new PriorityQueue<>((a, b) ->
        Integer.compare(
            Math.abs(b - x),
            Math.abs(a - x)
        )
    );
```

For unrestricted integer inputs, use `long` for distance calculation to avoid overflow.

## 10.3 K Closest Elements in Sorted Array

Use:

- Binary Search for the starting window.
- Or Max Heap for general candidate selection.

For the standard sorted-array problem, binary search is usually the optimal O(log(N-K) + K) approach.

---

# 11. Pattern 4 — Merge K Sorted Lists

Problems:

11. Merge K Sorted Arrays
12. Merge K Sorted Linked Lists
13. Smallest Range Covering Elements from K Lists

## Core Pattern

Maintain one current element from each sorted list in a Min Heap.

```
K Sorted Lists
      |
      v
Insert First Element of Every List
      |
      v
     Min Heap
      |
      v
Extract Minimum
      |
      v
Insert Next Element From Same List
      |
      v
Repeat Until Empty
```

## 11.1 Node Structure

```
class Node {

    int value;
    int arrayIndex;
    int elementIndex;

    Node(int value, int arrayIndex, int elementIndex) {

        this.value = value;
        this.arrayIndex = arrayIndex;
        this.elementIndex = elementIndex;
    }
}
```

## 11.2 Merge K Sorted Arrays

```
public List<Integer> mergeKSortedArrays(int[][] arr) {

    PriorityQueue<Node> pq =
        new PriorityQueue<>(
            (a, b) -> Integer.compare(a.value, b.value)
        );

    // Add first element of every non-empty array
    for (int i = 0; i < arr.length; i++) {

        if (arr[i].length > 0) {

            pq.offer(new Node(arr[i][0], i, 0));
        }
    }

    List<Integer> result = new ArrayList<>();

    while (!pq.isEmpty()) {

        Node current = pq.poll();

        result.add(current.value);

        int nextIndex = current.elementIndex + 1;

        if (nextIndex < arr[current.arrayIndex].length) {

            pq.offer(
                new Node(
                    arr[current.arrayIndex][nextIndex],
                    current.arrayIndex,
                    nextIndex
                )
            );
        }
    }

    return result;
}
```

Complexity:

- N = Total number of elements.
- K = Number of arrays.

Time: O(N log K).

Auxiliary Heap Space: O(K).

Output Space: O(N).

## 11.3 Merge K Sorted Linked Lists

Same pattern.

Difference:

Instead of storing arrayIndex and elementIndex, store the linked list node.

```
class ListNode {
    int val;
    ListNode next;
}
```

```
PriorityQueue<ListNode> pq =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(a.val, b.val)
    );
```

Insert the head of each linked list.

Extract the smallest node and insert its next node.

Complexity: O(N log K).

## 11.4 Smallest Range Covering Elements from K Lists

Goal:

Find the smallest range that contains at least one number from every sorted list.

Maintain:

- Min Heap for the smallest current element.
- Maximum value among current elements.
- Best range.

Steps:

1. Insert first element from each list.
2. Track the maximum value.
3. Extract minimum from heap.
4. Calculate current range.
5. Update best range.
6. Insert next element from the list that supplied the minimum.
7. Stop when any list is exhausted.

Key formula:

```
currentRange = currentMax - pq.peek().value;
```

Complexity: O(N log K) in total across the lists.

---

# 12. Pattern 5 — Scheduling Problems

Problems:

14. Meeting Rooms II
15. Minimum Number of Platforms
16. Task Scheduler
17. CPU Task Scheduling

## 12.1 Meeting Rooms II

Goal: Find minimum number of rooms required for meetings.

Core Pattern:

- Sort by start time.
- Min Heap stores end times.
- Remove completed meetings.
- Insert current meeting's end time.

```
public int minMeetingRooms(int[][] intervals) {

    if (intervals.length == 0) {
        return 0;
    }

    Arrays.sort(
        intervals,
        (a, b) -> Integer.compare(a[0], b[0])
    );

    PriorityQueue<Integer> pq = new PriorityQueue<>();

    for (int[] meeting : intervals) {

        if (!pq.isEmpty() &&
            pq.peek() <= meeting[0]) {

            pq.poll();
        }

        pq.offer(meeting[1]);
    }

    return pq.size();
}
```

Complexity: O(N log N).

## 12.2 Minimum Number of Platforms

Same interval-overlap pattern.

Two approaches:

### Approach 1: Two Pointers

1. Sort arrival times.
2. Sort departure times.
3. Track active trains.
4. Track maximum active trains.

### Approach 2: Min Heap

1. Sort trains by arrival.
2. Store departure times in Min Heap.
3. Remove all completed trains.
4. Insert current departure time.
5. Track maximum heap size.

## 12.3 Task Scheduler

Goal: Execute tasks with cooldown.

Example:

```
Tasks = A A A B B B
Cooldown = 2
```

Use:

- HashMap for frequencies.
- Max Heap for available task frequencies.
- Queue for tasks in cooldown.

Queue stores:

```
int[] task = {remainingFrequency, availableTime};
```

Algorithm:

1. Pick the task with highest remaining frequency.
2. Execute it.
3. Decrease its frequency.
4. Put it into cooldown queue if it has remaining occurrences.
5. Move time forward.
6. Reinsert tasks whose cooldown has expired.

Complexity: O(N log M), where M is the number of distinct task types, for the simulation with appropriate time-jump handling.

## 12.4 CPU Task Scheduling

Use:

- PriorityQueue based on priority or processing requirement.
- Queue for waiting tasks.
- Current time tracking.

Important: CPU scheduling problems can have different requirements. Identify whether the problem asks for shortest job, highest priority, or cooldown-based scheduling before selecting the comparator.

---

# 13. Pattern 6 — Two Heaps

Problems:

18. Find Median from Data Stream
19. Sliding Window Median

## Core Pattern

Maintain two heaps:

| Heap     | Purpose      |
| -------- | ------------ |
| Max Heap | Smaller half |
| Min Heap | Larger half  |

Rules:

1. Max Heap contains the smaller half.
2. Min Heap contains the larger half.
3. Every element in Max Heap must be less than or equal to every element in Min Heap.
4. Size difference must not exceed 1.
5. Prefer Max Heap to hold the extra element when total count is odd.

## 13.1 Median from Data Stream

```
class MedianFinder {

    PriorityQueue<Integer> left =
        new PriorityQueue<>(Collections.reverseOrder());

    PriorityQueue<Integer> right =
        new PriorityQueue<>();

    public void addNum(int num) {

        left.offer(num);

        right.offer(left.poll());

        if (left.size() < right.size()) {

            left.offer(right.poll());
        }
    }

    public double findMedian() {

        if (left.size() > right.size()) {

            return left.peek();
        }

        return ((double) left.peek() + right.peek()) / 2.0;
    }
}
```

Complexity:

| Operation   | Time     |
| ----------- | -------- |
| Add Number  | O(log N) |
| Find Median | O(1)     |

## 13.2 Sliding Window Median

Goal:

Find the median of every window of size K.

Example:

```
Array = [1, 3, -1, -3, 5, 3, 6, 7]
K = 3
```

Core Concepts:

- Two Heaps.
- Sliding Window.
- Lazy Deletion.
- Heap Balancing.
- Delayed Removal Map.

Important Java consideration:

`PriorityQueue.remove(value)` takes O(N).

Therefore, lazy deletion is commonly used to avoid expensive arbitrary deletion.

Lazy deletion concept:

1. Mark the outgoing element for deletion in a HashMap.
2. Before using a heap root, remove it if it is marked.
3. Rebalance the heaps.
4. Calculate median.

Complexity: O(N log N) with a standard lazy-deletion implementation.

---

# 14. Pattern 7 — Advanced Heap Problems

Problems:

20. Find K Pairs with Smallest Sums
21. Kth Smallest Element in Sorted Matrix
22. Kth Smallest Number in Multiple Sorted Lists
23. Reorganize String
24. Rearrange String K Distance Apart
25. IPO / Maximize Capital

## 14.1 Find K Pairs with Smallest Sums

Given two sorted arrays, find K pairs with the smallest sums.

Core Pattern:

- Min Heap.
- Store pair indexes.
- Compare pair sums.
- Generate neighboring candidates.

Node:

```
class PairNode {

    int i;
    int j;
    int sum;

    PairNode(int i, int j, int sum) {

        this.i = i;
        this.j = j;
        this.sum = sum;
    }
}
```

Comparator:

```
PriorityQueue<PairNode> pq =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(a.sum, b.sum)
    );
```

Important: Avoid inserting every possible pair. Generate only necessary neighboring candidates.

A common optimized method initializes the first `min(K, nums1.length)` pairs and advances the second-array index after extracting a pair.

## 14.2 Kth Smallest Element in Sorted Matrix

Core Pattern:

- Min Heap.
- Insert first element of each row.
- Extract minimum K times.
- Insert next element from the same row.

Same as Merge K Sorted Arrays, but stop after K extractions.

For an N × N matrix:

Time: O(K log N).

## 14.3 Kth Smallest Number in Multiple Sorted Lists

Same pattern as Merge K Sorted Arrays.

Stop after extracting K elements.

## 14.4 Reorganize String

Goal:

No two adjacent characters should be the same.

Core Pattern:

- Frequency Map.
- Max Heap.
- Previous character tracking.

```
PriorityQueue<Character> pq =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(
            freq.get(b), freq.get(a)
        )
    );
```

Algorithm:

1. Count frequencies.
2. Add all characters to Max Heap.
3. Pick highest frequency character.
4. Append it to result.
5. Temporarily hold its remaining frequency.
6. Pick a different character.
7. Reinsert the previously held character.
8. If no valid character is available, return empty string.

## 14.5 Rearrange String K Distance Apart

Goal:

Same character must have at least K distance between occurrences.

Core Pattern:

- Max Heap.
- Frequency Map.
- Cooldown Queue.

Queue element:

```
int[] item = {remainingFrequency, availableTime};
```

Algorithm:

1. Select the highest-frequency available character.
2. Append it.
3. Decrease its frequency.
4. Add it to cooldown queue.
5. Reinsert after K positions.

## 14.6 IPO / Maximize Capital

Goal:

Select at most K projects to maximize capital.

Each project contains:

- Required Capital.
- Profit.

Use two heaps:

| Heap     | Ordering                   |
| -------- | -------------------------- |
| Min Heap | Required Capital ascending |
| Max Heap | Profit descending          |

Algorithm:

1. Insert projects into Min Heap based on required capital.
2. Check which projects are affordable.
3. Move all affordable projects to Max Heap.
4. Select project with maximum profit.
5. Update capital.
6. Repeat K times.

Core syntax:

```
PriorityQueue<Project> minCapital =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(
            a.capital, b.capital
        )
    );

PriorityQueue<Project> maxProfit =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(
            b.profit, a.profit
        )
    );
```

Complexity: O(N log N + K log N).

---

# 15. All 25 Problems — Pattern Mapping

| #  | Problem                      | Pattern                  | Heap       |
| -- | ---------------------------- | ------------------------ | ---------- |
| 1  | Kth Largest                  | K Elements               | Min        |
| 2  | Kth Smallest                 | K Elements               | Max        |
| 3  | K Largest Elements           | K Elements               | Min        |
| 4  | K Smallest Elements          | K Elements               | Max        |
| 5  | Top K Frequent Elements      | Frequency                | Min        |
| 6  | Top K Frequent Words         | Frequency + Tie Break    | Min        |
| 7  | Sort Characters By Frequency | Frequency                | Max        |
| 8  | K Closest Points             | Distance                 | Max        |
| 9  | K Closest Numbers            | Distance                 | Max        |
| 10 | K Closest Elements           | Distance / Binary Search | Max / None |
| 11 | Merge K Sorted Arrays        | K-Way Merge              | Min        |
| 12 | Merge K Sorted Lists         | K-Way Merge              | Min        |
| 13 | Smallest Range K Lists       | K-Way Merge              | Min        |
| 14 | Meeting Rooms II             | Scheduling               | Min        |
| 15 | Minimum Platforms            | Scheduling               | Min        |
| 16 | Task Scheduler               | Frequency + Cooldown     | Max        |
| 17 | CPU Task Scheduling          | Scheduling               | Depends    |
| 18 | Median Data Stream           | Two Heaps                | Both       |
| 19 | Sliding Window Median        | Two Heaps + Deletion     | Both       |
| 20 | K Pairs Smallest Sums        | K Best Pairs             | Min        |
| 21 | Kth Smallest Matrix          | K-Way Merge              | Min        |
| 22 | Kth Smallest Multiple Lists  | K-Way Merge              | Min        |
| 23 | Reorganize String            | Frequency + Greedy       | Max        |
| 24 | Rearrange String K Distance  | Cooldown                 | Max        |
| 25 | IPO                          | Capital + Profit         | Both       |

---

# 16. Important Comparator Templates

```
// Integer Min Heap
PriorityQueue<Integer> minHeap = new PriorityQueue<>();

// Integer Max Heap
PriorityQueue<Integer> maxHeap =
    new PriorityQueue<>(Collections.reverseOrder());

// Ascending custom value
PriorityQueue<Node> pq1 =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(a.value, b.value)
    );

// Descending custom value
PriorityQueue<Node> pq2 =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(b.value, a.value)
    );

// Ascending frequency
PriorityQueue<Integer> pq3 =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(freq.get(a), freq.get(b))
    );

// Descending frequency
PriorityQueue<Integer> pq4 =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(freq.get(b), freq.get(a))
    );

// Ascending distance
PriorityQueue<Node> pq5 =
    new PriorityQueue<>(
        (a, b) -> Long.compare(a.distance, b.distance)
    );

// Descending distance
PriorityQueue<Node> pq6 =
    new PriorityQueue<>(
        (a, b) -> Long.compare(b.distance, a.distance)
    );

// Multiple conditions
PriorityQueue<Node> pq7 =
    new PriorityQueue<>((a, b) -> {

        int first = Integer.compare(a.frequency, b.frequency);

        if (first != 0) {
            return first;
        }

        return Integer.compare(a.value, b.value);
    });
```

---

# 17. Heap Problem-Solving Decision Guide

Ask these questions before coding.

### Question 1: Do I need the Kth largest or smallest?

Use:

- Kth Largest → Min Heap.
- Kth Smallest → Max Heap.

### Question 2: Do I need Top K frequent elements?

Use:

- HashMap.
- Frequency-based Heap.
- Heap size K.

### Question 3: Do I need K closest elements?

Use:

- Distance calculation.
- Max Heap of size K.

### Question 4: Do I need to merge multiple sorted lists?

Use:

- Min Heap.
- One current element per list.
- Store source index.

### Question 5: Do I need minimum rooms or platforms?

Use:

- Sort by start/arrival.
- Min Heap of end/departure times.

### Question 6: Do I need a running median?

Use:

- Max Heap for smaller half.
- Min Heap for larger half.

### Question 7: Do I need maximum frequency or priority?

Use:

- HashMap for counting.
- Max Heap for selection.

### Question 8: Do I need cooldown scheduling?

Use:

- Max Heap.
- Queue.
- Frequency Map.
- Time tracking.

---

# 18. Time and Space Complexity

| Problem               | Time Complexity      | Auxiliary Space         |
| --------------------- | -------------------- | ----------------------- |
| Heap Insert           | O(log N)             | O(1)                    |
| Heap Delete           | O(log N)             | O(1)                    |
| Heap Peek             | O(1)                 | O(1)                    |
| Build Heap            | O(N)                 | O(1) extra for in-place |
| Kth Largest           | O(N log K)           | O(K)                    |
| Kth Smallest          | O(N log K)           | O(K)                    |
| Top K Frequent        | O(N + M log K)       | O(M + K)                |
| K Closest Points      | O(N log K)           | O(K)                    |
| Merge K Sorted Arrays | O(N log K)           | O(K) auxiliary          |
| Merge K Sorted Lists  | O(N log K)           | O(K) auxiliary          |
| Meeting Rooms II      | O(N log N)           | O(N)                    |
| Median Stream Insert  | O(log N)             | O(N) total              |
| Median Query          | O(1)                 | O(1)                    |
| Sliding Window Median | O(N log N)           | O(N)                    |
| Kth Smallest Matrix   | O(K log N)           | O(N)                    |
| Reorganize String     | O(N log M)           | O(M)                    |
| IPO                   | O(N log N + K log N) | O(N)                    |

Where:

- N = Input size or total elements.
- K = Requested number of elements or number of lists depending on the problem.
- M = Number of unique elements.

---

# 19. Important Heap Interview Questions

## Fundamentals

1. What is a Heap?
2. What is a Complete Binary Tree?
3. Difference between Min Heap and Max Heap?
4. How is a Heap represented using an array?
5. What is Heapify Up?
6. What is Heapify Down?
7. Why is Build Heap O(N)?
8. Difference between Heap and PriorityQueue?
9. Can we search an element efficiently in Heap?
10. Is Heap completely sorted?

## Java PriorityQueue

11. Why is Java PriorityQueue a Min Heap by default?
12. Difference between offer() and add()?
13. Difference between peek() and poll()?
14. How do you implement Max Heap in Java?
15. How do you create a custom comparator?
16. How do you store custom objects?
17. Does PriorityQueue support duplicate elements?
18. Does PriorityQueue allow null?
19. Does PriorityQueue iteration return sorted elements?
20. What is the complexity of remove(Object)?

## Problem-Solving Patterns

21. Why does Kth Largest use Min Heap?
22. Why does Kth Smallest use Max Heap?
23. How do you find Top K Frequent Elements?
24. How do you merge K sorted arrays?
25. Why do we store indexes in Merge K Sorted Arrays?
26. How do you find K closest points?
27. Why do we use two heaps for Median?
28. How do you handle deletion in Sliding Window Median?
29. How do you solve Meeting Rooms II?
30. How do you solve Reorganize String?
31. How do you implement IPO using two heaps?
32. When should you use Heap instead of Sorting?

---

# 20. Common Mistakes and Edge Cases

## Common Mistakes

1. Using the wrong heap type.
2. Forgetting to maintain heap size K.
3. Using peek() instead of poll().
4. Assuming PriorityQueue iteration is sorted.
5. Using subtraction in comparators.
6. Forgetting empty arrays in Merge K Sorted Arrays.
7. Forgetting to balance two heaps.
8. Not handling duplicate elements.
9. Forgetting tie-breaking conditions.
10. Using `remove(Object)` repeatedly in Sliding Window Median without considering O(N) cost.

## Edge Cases Checklist

- Empty input.
- Single element.
- K = 1.
- K = N.
- K greater than input size.
- Duplicate values.
- Negative numbers.
- Integer overflow in distance or sum calculations.
- Empty arrays among K sorted arrays.
- Equal frequencies.
- Equal distances.
- All characters identical.
- No valid rearrangement.
- Meetings with identical start/end times.

---

# FINAL QUICK REVISION

## Seven Patterns to Remember

| Pattern         | Main Idea                |
| --------------- | ------------------------ |
| Kth Elements    | Heap Size K              |
| Top K Frequent  | HashMap + Heap           |
| K Closest       | Distance + Max Heap      |
| Merge K Sorted  | Min Heap + Index         |
| Scheduling      | Min Heap + Intervals     |
| Median          | Two Heaps                |
| Advanced Greedy | Heap + Queue / Two Heaps |

## Most Important Java Syntax

```
// Min Heap
PriorityQueue<Integer> min = new PriorityQueue<>();

// Max Heap
PriorityQueue<Integer> max =
    new PriorityQueue<>(Collections.reverseOrder());

// Insert
pq.offer(value);

// Peek
pq.peek();

// Remove Root
pq.poll();

// Size
pq.size();

// Empty Check
pq.isEmpty();

// Custom Comparator
PriorityQueue<Node> pq =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(a.value, b.value)
    );
```

## Golden Rules

1. Kth Largest → Min Heap of size K.
2. Kth Smallest → Max Heap of size K.
3. K Closest → Max Heap of size K.
4. Merge K Sorted → Min Heap with source indexes.
5. Scheduling → Min Heap of end times.
6. Median → Max Heap + Min Heap.
7. Frequency Greedy → Max Heap.
8. Cooldown → Max Heap + Queue.
9. IPO → Min Heap + Max Heap.
10. Build Heap → Bottom-up heapification in O(N).

**Interview Strategy:** Identify the selection requirement first, choose the correct heap, define what each heap element stores, decide whether heap size is fixed or dynamic, and only then implement the comparator and insertion/removal logic.

**How to revise this effectively:** First memorize Sections 4, 5, 6 and 17. Then practise the code templates for Kth Largest, Top K Frequent, K Closest, Merge K Sorted Arrays, Meeting Rooms II and Median Finder. These cover the most reusable heap concepts.