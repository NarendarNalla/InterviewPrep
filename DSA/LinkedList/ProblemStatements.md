
# Linked List — 39 Problem Statements with Examples

**Language:** Java  
**Input representation:** Linked Lists are represented as arrays for readability.

---

# Phase 1 — Fundamentals and Implementation

## Problem 1: Implement a Singly Linked List

**Difficulty:** Easy

### Problem Statement

Implement a singly linked list supporting the following operations:

- Insert a node at the beginning.
- Insert a node at the end.
- Delete a node by value.
- Search for a value.
- Return the length of the list.
- Display all elements.

### Sample Input

```text
insertAtEnd(10)
insertAtEnd(20)
insertAtEnd(30)
insertAtBeginning(5)
delete(20)
search(30)
getLength()
display()
```

### Sample Output

```text
true
3
5 -> 10 -> 30 -> null
```

### Explanation

The list becomes:

```text
5 -> 10 -> 30 -> null
```

The value 30 exists, and the list contains 3 nodes.

---

## Problem 2: Insert a Node at the Beginning

**Difficulty:** Easy

### Problem Statement

Given the head of a singly linked list and an integer value, insert a new node containing that value at the beginning of the list.

Return the updated head.

### Sample Input

```text
List: 10 -> 20 -> 30
Value: 5
```

### Sample Output

```text
5 -> 10 -> 20 -> 30
```

### Explanation

The new node becomes the head of the list.

---

## Problem 3: Insert a Node at the End

**Difficulty:** Easy

### Problem Statement

Given the head of a singly linked list and an integer value, insert a new node containing that value at the end of the list.

Return the updated head.

### Sample Input

```text
List: 10 -> 20 -> 30
Value: 40
```

### Sample Output

```text
10 -> 20 -> 30 -> 40
```

### Explanation

The new node is appended after the current last node.

---

## Problem 4: Delete a Node by Value

**Difficulty:** Easy

### Problem Statement

Given the head of a singly linked list and an integer value, delete the first node containing that value.

If the value does not exist, leave the list unchanged.

Return the updated head.

### Sample Input

```text
List: 10 -> 20 -> 30 -> 40
Value: 30
```

### Sample Output

```text
10 -> 20 -> 40
```

### Explanation

The first node containing 30 is removed.

---

## Problem 5: Search for an Element

**Difficulty:** Easy

### Problem Statement

Given the head of a singly linked list and a target value, determine whether the target exists in the list.

Return true if it exists; otherwise, return false.

### Sample Input

```text
List: 10 -> 20 -> 30 -> 40
Target: 30
```

### Sample Output

```text
true
```

### Explanation

The value 30 is present in the list.

---

## Problem 6: Find the Length of a Linked List

**Difficulty:** Easy

### Problem Statement

Given the head of a singly linked list, return the total number of nodes.

### Sample Input

```text
List: 10 -> 20 -> 30 -> 40 -> 50
```

### Sample Output

```text
5
```

### Explanation

The list contains five nodes.

---

# Phase 2 — Basic Traversal and Manipulation

## Problem 7: 876. Middle of the Linked List

**Difficulty:** Easy

[LeetCode Link](https://leetcode.com/problems/middle-of-the-linked-list/)

### Problem Statement

Given the head of a singly linked list, return the middle node.

If the list has an even number of nodes, return the second middle node.

### Sample Input

```text
head = [1, 2, 3, 4, 5, 6]
```

### Sample Output

```text
[4, 5, 6]
```

### Explanation

The list has two middle nodes: 3 and 4.

Return the second middle node, which contains 4.

---

## Problem 8: 203. Remove Linked List Elements

**Difficulty:** Easy

[LeetCode Link](https://leetcode.com/problems/remove-linked-list-elements/)

### Problem Statement

Given the head of a linked list and an integer val, remove every node whose value equals val.

Return the updated head.

### Sample Input

```text
head = [1, 2, 6, 3, 4, 5, 6]
val = 6
```

### Sample Output

```text
[1, 2, 3, 4, 5]
```

### Explanation

Both nodes containing 6 are removed.

---

## Problem 9: 237. Delete Node in a Linked List

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/delete-node-in-a-linked-list/)

### Problem Statement

You are given a reference to a node that must be deleted.

You are not given the head of the list.

The node to be deleted is guaranteed not to be the last node.

Delete the given node without changing the head reference.

### Sample Input

```text
List: [4, 5, 1, 9]
Node to delete: 5
```

### Sample Output

```text
[4, 1, 9]
```

### Explanation

Copy the value of the next node into the current node, then skip the next node.

The node containing 5 is effectively removed.

---

## Problem 10: 19. Remove Nth Node From End of List

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/remove-nth-node-from-end-of-list/)

### Problem Statement

Given the head of a linked list and an integer n, remove the nth node from the end of the list.

Return the updated head.

### Sample Input

```text
head = [1, 2, 3, 4, 5]
n = 2
```

### Sample Output

```text
[1, 2, 3, 5]
```

### Explanation

The second node from the end contains 4.

Remove that node.

---

## Problem 11: 83. Remove Duplicates from Sorted List

**Difficulty:** Easy

[LeetCode Link](https://leetcode.com/problems/remove-duplicates-from-sorted-list/)

### Problem Statement

Given the head of a sorted linked list, remove duplicate values so that each value appears only once.

Return the updated list.

### Sample Input

```text
head = [1, 1, 2, 3, 3]
```

### Sample Output

```text
[1, 2, 3]
```

### Explanation

Keep one occurrence of each value.

---

## Problem 12: 82. Remove Duplicates from Sorted List II

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/)

### Problem Statement

Given the head of a sorted linked list, remove every value that appears more than once.

Only values that appear exactly once should remain.

Return the updated list.

### Sample Input

```text
head = [1, 2, 3, 3, 4, 4, 5]
```

### Sample Output

```text
[1, 2, 5]
```

### Explanation

The values 3 and 4 appear multiple times, so all their occurrences are removed.

---

# Phase 3 — Fast and Slow Pointer

## Problem 13: 876. Middle of the Linked List

**Difficulty:** Easy

[LeetCode Link](https://leetcode.com/problems/middle-of-the-linked-list/)

### Problem Statement

Given the head of a linked list, return the middle node.

For an even-length list, return the second middle node.

### Sample Input

```text
head = [1, 2, 3, 4, 5]
```

### Sample Output

```text
[3, 4, 5]
```

### Explanation

The middle node contains 3.

This problem is repeated from Phase 2 because it is a fundamental fast/slow pointer pattern.

---

## Problem 14: 141. Linked List Cycle

**Difficulty:** Easy

[LeetCode Link](https://leetcode.com/problems/linked-list-cycle/)

### Problem Statement

Given the head of a linked list, determine whether the list contains a cycle.

A cycle exists if a node's next reference points to a previously visited node.

The input parameter pos represents the index of the node that the tail connects to. If pos = -1, there is no cycle.

### Sample Input

```text
head = [3, 2, 0, -4]
pos = 1
```

### Sample Output

```text
true
```

### Explanation

The last node points to the node at index 1, creating a cycle.

---

## Problem 15: 142. Linked List Cycle II

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/linked-list-cycle-ii/)

### Problem Statement

Given the head of a linked list containing a cycle, return the node where the cycle begins.

If no cycle exists, return null.

The input parameter pos represents the index of the node that the tail connects to.

### Sample Input

```text
head = [3, 2, 0, -4]
pos = 1
```

### Sample Output

```text
Node with value 2
```

### Explanation

The tail connects to the node at index 1, which contains 2.

Return that node, not its value alone.

---

## Problem 16: 234. Palindrome Linked List

**Difficulty:** Easy

[LeetCode Link](https://leetcode.com/problems/palindrome-linked-list/)

### Problem Statement

Given the head of a singly linked list, determine whether its values form a palindrome.

A palindrome reads the same forward and backward.

### Sample Input

```text
head = [1, 2, 2, 1]
```

### Sample Output

```text
true
```

### Explanation

The sequence is the same when reversed.

---

## Problem 17: 143. Reorder List

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/reorder-list/)

### Problem Statement

Given the head of a singly linked list, reorder the nodes in the following pattern:

L0 -> Ln -> L1 -> Ln-1 -> L2 -> Ln-2 -> ...

You must modify the list in place without changing node values.

### Sample Input

```text
head = [1, 2, 3, 4, 5]
```

### Sample Output

```text
[1, 5, 2, 4, 3]
```

### Explanation

Take the first node, then the last node, then the second node, then the second-last node, and continue.

---

## Problem 18: 2095. Delete the Middle Node of a Linked List

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/)

### Problem Statement

Given the head of a linked list, delete its middle node.

For an even-length list, delete the second middle node.

If the list contains only one node, return null.

### Sample Input

```text
head = [1, 3, 4, 7, 1, 2, 6]
```

### Sample Output

```text
[1, 3, 4, 1, 2, 6]
```

### Explanation

The middle node is at index 3 and contains 7.

Remove it.

---

# Phase 4 — Reversal Patterns

## Problem 19: 206. Reverse Linked List

**Difficulty:** Easy

[LeetCode Link](https://leetcode.com/problems/reverse-linked-list/)

### Problem Statement

Given the head of a singly linked list, reverse the list and return the new head.

### Sample Input

```text
head = [1, 2, 3, 4, 5]
```

### Sample Output

```text
[5, 4, 3, 2, 1]
```

### Explanation

Reverse the direction of every next pointer.

---

## Problem 20: 92. Reverse Linked List II

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/reverse-linked-list-ii/)

### Problem Statement

Given the head of a linked list and two positions left and right, reverse the nodes between those positions.

Positions are 1-indexed.

Return the updated list.

### Sample Input

```text
head = [1, 2, 3, 4, 5]
left = 2
right = 4
```

### Sample Output

```text
[1, 4, 3, 2, 5]
```

### Explanation

Reverse the sublist containing 2, 3, and 4.

---

## Problem 21: 25. Reverse Nodes in k-Group

**Difficulty:** Hard

[LeetCode Link](https://leetcode.com/problems/reverse-nodes-in-k-group/)

### Problem Statement

Given the head of a linked list and an integer k, reverse every group of k nodes.

If fewer than k nodes remain at the end, leave those nodes unchanged.

You may not change node values. Only node references may be modified.

### Sample Input

```text
head = [1, 2, 3, 4, 5]
k = 2
```

### Sample Output

```text
[2, 1, 4, 3, 5]
```

### Explanation

Reverse the first two nodes and the next two nodes.

The final node remains unchanged.

---

## Problem 22: 24. Swap Nodes in Pairs

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/swap-nodes-in-pairs/)

### Problem Statement

Given a linked list, swap every two adjacent nodes.

You must swap the nodes themselves, not merely their values.

If the list contains an odd number of nodes, leave the final node unchanged.

### Sample Input

```text
head = [1, 2, 3, 4]
```

### Sample Output

```text
[2, 1, 4, 3]
```

### Explanation

Swap the first pair and then the second pair.

---

## Problem 23: 2074. Reverse Nodes in Even Length Groups

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/reverse-nodes-in-even-length-groups/)

### Problem Statement

Given a linked list, divide it into consecutive groups.

The intended group sizes are 1, 2, 3, 4, and so on.

The final group may contain fewer nodes than intended.

Reverse a group if its actual length is even. Leave it unchanged if its actual length is odd.

### Sample Input

```text
head = [5, 2, 6, 3, 9, 1, 7, 3, 8, 4]
```

### Sample Output

```text
[5, 6, 2, 3, 9, 1, 4, 8, 3, 7]
```

### Explanation

Group 1 has length 1, so it remains unchanged.

Group 2 has length 2, so it is reversed.

Group 3 has length 3, so it remains unchanged.

Group 4 has length 4, so it is reversed.

The remaining group has length 0.

---

# Phase 5 — Dummy Node and Merging

## Problem 24: 21. Merge Two Sorted Lists

**Difficulty:** Easy

[LeetCode Link](https://leetcode.com/problems/merge-two-sorted-lists/)

### Problem Statement

Given the heads of two sorted linked lists, merge them into one sorted linked list.

The merged list should be constructed by reusing the existing nodes.

Return the head of the merged list.

### Sample Input

```text
list1 = [1, 2, 4]
list2 = [1, 3, 4]
```

### Sample Output

```text
[1, 1, 2, 3, 4, 4]
```

### Explanation

Combine both lists while maintaining ascending order.

---

## Problem 25: 2. Add Two Numbers

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/add-two-numbers/)

### Problem Statement

Two non-empty linked lists represent two non-negative integers.

The digits are stored in reverse order, with each node containing one digit.

Add the two numbers and return the result as a linked list in the same reverse-order format.

You may assume that the numbers do not contain leading zeroes, except for the number zero itself.

### Sample Input

```text
l1 = [2, 4, 3]
l2 = [5, 6, 4]
```

### Sample Output

```text
[7, 0, 8]
```

### Explanation

The lists represent:

342 + 465 = 807

The result is stored in reverse order.

---

## Problem 26: 86. Partition List

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/partition-list/)

### Problem Statement

Given the head of a linked list and an integer x, partition the list so that:

- Nodes with values less than x appear before nodes with values greater than or equal to x.
- The relative order of nodes within each partition is preserved.

Return the updated list.

### Sample Input

```text
head = [1, 4, 3, 2, 5, 2]
x = 3
```

### Sample Output

```text
[1, 2, 2, 4, 3, 5]
```

### Explanation

The nodes containing 1, 2, and 2 come first.

The remaining nodes follow in their original relative order.

---

## Problem 27: 23. Merge k Sorted Lists

**Difficulty:** Hard

[LeetCode Link](https://leetcode.com/problems/merge-k-sorted-lists/)

### Problem Statement

You are given an array of k sorted linked lists.

Merge all the lists into one sorted linked list and return its head.

### Sample Input

```text
lists = [
    [1, 4, 5],
    [1, 3, 4],
    [2, 6]
]
```

### Sample Output

```text
[1, 1, 2, 3, 4, 4, 5, 6]
```

### Explanation

Combine all nodes from the three sorted lists while maintaining ascending order.

---

## Problem 28: 148. Sort List

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/sort-list/)

### Problem Statement

Given the head of a linked list, sort the list in ascending order.

The expected solution should achieve O(n log n) time complexity and use constant auxiliary space if using an iterative approach.

### Sample Input

```text
head = [4, 2, 1, 3]
```

### Sample Output

```text
[1, 2, 3, 4]
```

### Explanation

Rearrange the nodes so that their values appear in ascending order.

---

# Phase 6 — Cycle Detection and Intersection

## Problem 29: 141. Linked List Cycle

**Difficulty:** Easy

[LeetCode Link](https://leetcode.com/problems/linked-list-cycle/)

### Problem Statement

Determine whether a linked list contains a cycle.

Return true if a cycle exists; otherwise, return false.

### Sample Input

```text
head = [1, 2, 3, 4]
pos = 1
```

### Sample Output

```text
true
```

### Explanation

The tail points to the node at index 1, creating a cycle.

---

## Problem 30: 142. Linked List Cycle II

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/linked-list-cycle-ii/)

### Problem Statement

Given a linked list containing a cycle, return the node where the cycle begins.

Return null if no cycle exists.

### Sample Input

```text
head = [1, 2, 3, 4, 5]
pos = 2
```

### Sample Output

```text
Node with value 3
```

### Explanation

The tail connects to the node at index 2.

That node contains 3.

---

## Problem 31: 160. Intersection of Two Linked Lists

**Difficulty:** Easy

[LeetCode Link](https://leetcode.com/problems/intersection-of-two-linked-lists/)

### Problem Statement

Given the heads of two singly linked lists, return the node where the two lists intersect.

If they do not intersect, return null.

The intersection is determined by node reference, not node value.

### Sample Input

```text
listA = [4, 1, 8, 4, 5]
listB = [5, 6, 1, 8, 4, 5]

Intersection node: 8
```

### Sample Output

```text
Node with value 8
```

### Explanation

Both lists share the same node containing 8 and all nodes following it.

The shared nodes are:

```text
8 -> 4 -> 5
```

The node containing 8 is the intersection point.

---

# Phase 7 — Advanced Pointer Manipulation

## Problem 32: 61. Rotate List

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/rotate-list/)

### Problem Statement

Given the head of a linked list, rotate the list to the right by k positions.

### Sample Input

```text
head = [1, 2, 3, 4, 5]
k = 2
```

### Sample Output

```text
[4, 5, 1, 2, 3]
```

### Explanation

Rotate the list to the right once:

```text
[5, 1, 2, 3, 4]
```

Rotate it to the right again:

```text
[4, 5, 1, 2, 3]
```

---

## Problem 33: 328. Odd Even Linked List

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/odd-even-linked-list/)

### Problem Statement

Given the head of a linked list, group all nodes at odd positions together, followed by all nodes at even positions.

Positions are 1-indexed.

Maintain the relative order of nodes within each group.

### Sample Input

```text
head = [1, 2, 3, 4, 5]
```

### Sample Output

```text
[1, 3, 5, 2, 4]
```

### Explanation

Odd-position nodes are:

```text
1 -> 3 -> 5
```

Even-position nodes are:

```text
2 -> 4
```

Combine the two groups.

---

## Problem 34: 138. Copy List with Random Pointer

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/copy-list-with-random-pointer/)

### Problem Statement

A linked list contains nodes with two references:

- next: points to the next node.
- random: points to any node in the list or null.

Create a deep copy of the list.

Each copied node must contain the same value as the original node, and its next and random references must point to copied nodes.

Return the head of the copied list.

### Sample Input

```text
nodes = [
    [7, null],
    [13, 0],
    [11, 4],
    [10, 2],
    [1, 0]
]
```

Each pair represents:

```text
[node value, random pointer index]
```

### Sample Output

```text
[
    [7, null],
    [13, 0],
    [11, 4],
    [10, 2],
    [1, 0]
]
```

### Explanation

The copied list has the same values and random-pointer structure.

However, every copied node must be a new object.

No copied node may reference an original node.

---

## Problem 35: 725. Split Linked List in Parts

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/split-linked-list-in-parts/)

### Problem Statement

Given the head of a linked list and an integer k, split the list into k consecutive parts.

The sizes of the parts should be as equal as possible.

If the list cannot be divided evenly, earlier parts must contain one extra node.

If k is greater than the number of nodes, some parts will be empty.

Return an array containing the heads of the k parts.

### Sample Input

```text
head = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
k = 3
```

### Sample Output

```text
[
    [1, 2, 3, 4],
    [5, 6, 7],
    [8, 9, 10]
]
```

### Explanation

The list contains 10 nodes.

Divide them into 3 parts:

- First part: 4 nodes
- Second part: 3 nodes
- Third part: 3 nodes

---

# Phase 8 — Advanced Interview Problems

## Problem 36: 146. LRU Cache

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/lru-cache/)

### Problem Statement

Design a data structure that implements a Least Recently Used (LRU) cache.

The cache must support:

- get(key): Return the value associated with the key if it exists; otherwise return -1.
- put(key, value): Insert or update the key-value pair.

When the cache exceeds its capacity, remove the least recently used entry.

Both operations should run in O(1) average time.

### Sample Input

```text
capacity = 2

put(1, 1)
put(2, 2)
get(1)
put(3, 3)
get(2)
put(4, 4)
get(1)
get(3)
get(4)
```

### Sample Output

```text
1
-1
-1
3
4
```

### Explanation

1. Insert keys 1 and 2.
2. Access key 1, making it most recently used.
3. Insert key 3, which evicts key 2.
4. Access key 2, which returns -1.
5. Insert key 4, which evicts key 1.
6. Access keys 1, 3, and 4.

The last two keys return 3 and 4.

---

## Problem 37: 460. LFU Cache

**Difficulty:** Hard

[LeetCode Link](https://leetcode.com/problems/lfu-cache/)

### Problem Statement

Design a Least Frequently Used (LFU) cache.

The cache must support:

- get(key): Return the value if the key exists; otherwise return -1.
- put(key, value): Insert or update a key-value pair.

When the cache exceeds its capacity, evict the key with the lowest access frequency.

If multiple keys have the same frequency, evict the least recently used among them.

Both operations should run in O(1) average time.

### Sample Input

```text
capacity = 2

put(1, 1)
put(2, 2)
get(1)
put(3, 3)
get(2)
get(3)
put(4, 4)
get(1)
get(3)
get(4)
```

### Sample Output

```text
1
-1
3
-1
3
4
```

### Explanation

1. Insert keys 1 and 2.
2. Access key 1, increasing its frequency.
3. Insert key 3, evicting key 2 because it has the lowest frequency.
4. Access key 2, which returns -1.
5. Access key 3, increasing its frequency.
6. Insert key 4, evicting key 1 because keys 1 and 3 have the same frequency, but key 1 is less recently used.
7. Access keys 1, 3, and 4.

---

## Problem 38: 430. Flatten a Multilevel Doubly Linked List

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/)

### Problem Statement

A doubly linked list contains nodes with:

- prev: pointer to the previous node.
- next: pointer to the next node.
- child: pointer to another doubly linked list or null.

Flatten the list so that all nodes appear in a single-level doubly linked list.

Child lists must be inserted immediately after their parent nodes.

Return the head of the flattened list.

### Sample Input

```text
1 - 2 - 3 - 4 - 5 - 6
        |
        7 - 8 - 9 - 10
            |
            11 - 12
```

### Sample Output

```text
1 - 2 - 3 - 7 - 8 - 11 - 12 - 9 - 10 - 4 - 5 - 6
```

### Explanation

The child list beginning at 7 is inserted after 3.

The child list beginning at 11 is inserted after 8.

All child pointers become null, and the list becomes a single-level doubly linked list.

---

## Problem 39: 109. Convert Sorted List to Binary Search Tree

**Difficulty:** Medium

[LeetCode Link](https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/)

### Problem Statement

Given the head of a singly linked list sorted in ascending order, convert it into a height-balanced binary search tree.

A height-balanced binary tree is one in which the heights of the left and right subtrees of every node differ by at most one.

Return the root of the resulting tree.

### Sample Input

```text
head = [-10, -3, 0, 5, 9]
```

### Sample Output

```text
        0
       / \
     -3   9
     /    /
   -10   5
```

### Explanation

The resulting tree satisfies the binary search tree property:

- Values in the left subtree are smaller than the root.
- Values in the right subtree are greater than the root.

The tree is also height-balanced.

---

# Final Practice Instructions

For every problem:

1. Understand the problem statement.
2. Identify the input and expected output.
3. Write the brute-force approach first, if applicable.
4. Identify the Linked List pattern.
5. Implement the optimized solution in Java.
6. Dry-run the sample input.
7. Test edge cases.
8. Explain time and space complexity.

## Important Edge Cases

Always consider:

- Empty linked list
- Single-node linked list
- Two-node linked list
- Odd number of nodes
- Even number of nodes
- Head node needs to be changed
- Tail node needs to be changed
- Target node does not exist
- Entire list needs to be reversed
- Linked list contains a cycle

## Recommended First 15 Problems

1. Implement a Linked List
2. 206. Reverse Linked List
3. 876. Middle of the Linked List
4. 21. Merge Two Sorted Lists
5. 141. Linked List Cycle
6. 19. Remove Nth Node From End of List
7. 234. Palindrome Linked List
8. 142. Linked List Cycle II
9. 160. Intersection of Two Linked Lists
10. 92. Reverse Linked List II
11. 143. Reorder List
12. 24. Swap Nodes in Pairs
13. 86. Partition List
14. 148. Sort List
15. 23. Merge k Sorted Lists

**Goal:** Be able to solve these 15 problems independently before moving to the advanced problems.
