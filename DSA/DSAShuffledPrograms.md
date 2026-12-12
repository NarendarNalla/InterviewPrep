# EPAM Second Technical Round — Java DSA Practice Sheet

**Target Role:** Java Full Stack Developer  
**Experience:** 5 Years  
**Language:** Java 17  
**Total Problems:** 200  
**Objective:** Interview preparation — problem-solving, pattern recognition, optimisation and coding skills.

---

# TABLE OF CONTENTS

1. Basic Programming & Logic — Q1–Q10
2. Mixed Problem Solving — Q11–Q22
3. Sorting & Searching — Q23–Q34
4. Hashing — Q35–Q48
5. Strings — Q49–Q64
6. Linked Lists — Q65–Q82
7. Sliding Window — Q83–Q96
8. Binary Search — Q97–Q110
9. Stacks & Queues — Q111–Q126
10. Binary Trees — Q127–Q144
11. Binary Search Trees — Q145–Q156
12. Greedy — Q157–Q168
13. Heaps — Q169–Q178
14. Recursion & Backtracking — Q179–Q190
15. Mixed Interview Challenges — Q191–Q200

**Note:** The actual questions are intentionally shuffled. The topic ranges above describe coverage, not the order in which you should solve them. The problems below use mixed patterns throughout.

---

# PART 1 — FOUNDATION AND MIXED PROBLEMS

## Q1. Two Sum

**Difficulty:** Easy  
**Pattern:** HashMap / Complement Lookup

**Problem Statement:**

Given an integer array and a target, find the indices of two distinct elements whose sum equals the target. Assume exactly one solution exists.

**Sample Input:**
```text
nums = [2, 7, 11, 15]
target = 9
```

**Sample Output:**
```text
[0, 1]
```

**Hint:**
- Brute force: Check every pair.
- Can you calculate the required complement as `target - nums[i]`?
- Store previously visited values and their indices in a HashMap.

## Q2. Reverse a Linked List

**Difficulty:** Easy  
**Pattern:** Three Pointers / In-place Reversal

**Problem Statement:**

Given the head of a singly linked list, reverse the entire linked list and return the new head.

**Sample Input:**
```text
1 -> 2 -> 3 -> 4 -> 5
```

**Sample Output:**
```text
5 -> 4 -> 3 -> 2 -> 1
```

**Hint:**
- Maintain `prev`, `curr` and `next`.
- Save the next node before modifying the current link.
- Reverse the link and move both pointers forward.

## Q3. Maximum Subarray Sum

**Difficulty:** Medium  
**Pattern:** Kadane's Algorithm

**Problem Statement:**

Given an integer array, find the contiguous subarray with the maximum possible sum. Return the maximum sum.

**Sample Input:**
```text
nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
```

**Sample Output:**
```text
6
```

**Hint:**
- Maintain the current subarray sum.
- Decide whether to extend the existing subarray or start a new one.
- Maintain a global maximum.

## Q4. Valid Parentheses

**Difficulty:** Easy  
**Pattern:** Stack / Matching Pairs

**Problem Statement:**

Given a string containing `()`, `{}` and `[]`, determine whether the brackets are correctly balanced and properly nested.

**Sample Input:**
```text
s = "{[()]}"
```

**Sample Output:**
```text
true
```

**Hint:**
- Push opening brackets onto a stack.
- For every closing bracket, check the most recent opening bracket.
- The stack must be empty at the end.

## Q5. Find the Missing Number

**Difficulty:** Easy  
**Pattern:** Mathematics / XOR

**Problem Statement:**

An array contains distinct numbers from the range `0` to `n`, with exactly one number missing. Find the missing number.

**Sample Input:**
```text
nums = [3, 0, 1]
```

**Sample Output:**
```text
2
```

**Hint:**
- Calculate the expected sum using `n * (n + 1) / 2`.
- Alternatively, use XOR to avoid sum overflow.

## Q6. Merge Two Sorted Linked Lists

**Difficulty:** Easy  
**Pattern:** Two Pointers / Dummy Node

**Problem Statement:**

Given the heads of two sorted linked lists, merge them into one sorted linked list.

**Sample Input:**
```text
list1 = 1 -> 2 -> 4
list2 = 1 -> 3 -> 4
```

**Sample Output:**
```text
1 -> 1 -> 2 -> 3 -> 4 -> 4
```

**Hint:**
- Use a dummy node and a tail pointer.
- Compare the current nodes of both lists.
- Attach the smaller node and move its pointer.

## Q7. Longest Substring Without Repeating Characters

**Difficulty:** Medium  
**Pattern:** Sliding Window / HashSet

**Problem Statement:**

Given a string, find the length of the longest substring containing no repeated characters.

**Sample Input:**
```text
s = "abcabcbb"
```

**Sample Output:**
```text
3
```

**Hint:**
- Maintain a window containing unique characters.
- Expand the right pointer.
- When a duplicate appears, move the left pointer until the duplicate is removed.

## Q8. Find the Second Largest Element

**Difficulty:** Easy  
**Pattern:** Single Traversal / Two Variables

**Problem Statement:**

Given an integer array, find the second-largest distinct element. Return `-1` if it does not exist.

**Sample Input:**
```text
nums = [12, 35, 1, 10, 34, 1]
```

**Sample Output:**
```text
34
```

**Hint:**
- Maintain `largest` and `secondLargest`.
- Update both carefully when a new maximum is encountered.
- Avoid counting duplicate maximum values.

## Q9. Reverse Nodes in Pairs

**Difficulty:** Medium  
**Pattern:** Linked List Pointer Manipulation

**Problem Statement:**

Given a linked list, swap every two adjacent nodes. Do not swap their values; change the actual links.

**Sample Input:**
```text
1 -> 2 -> 3 -> 4
```

**Sample Output:**
```text
2 -> 1 -> 4 -> 3
```

**Hint:**
- Use a dummy node.
- Identify `prev`, `first` and `second`.
- Reconnect the three links in the correct order.

## Q10. Binary Search

**Difficulty:** Easy  
**Pattern:** Binary Search

**Problem Statement:**

Given a sorted array and a target, return its index. Return `-1` if the target is not present.

**Sample Input:**
```text
nums = [-1, 0, 3, 5, 9, 12]
target = 9
```

**Sample Output:**
```text
4
```

**Hint:**
- Maintain `low` and `high`.
- Calculate `mid = low + (high - low) / 2`.
- Eliminate half of the search space in every iteration.

## Q11. Move Zeroes to the End

**Difficulty:** Easy  
**Pattern:** Two Pointers / In-place Modification

**Problem Statement:**

Move all zeroes to the end of an array while maintaining the relative order of non-zero elements.

**Sample Input:**
```text
nums = [0, 1, 0, 3, 12]
```

**Sample Output:**
```text
[1, 3, 12, 0, 0]
```

**Hint:**
- Maintain a pointer for the next non-zero position.
- Traverse the array once.
- Avoid unnecessary swaps when both positions are identical.

## Q12. Detect Cycle in Linked List

**Difficulty:** Easy  
**Pattern:** Floyd's Cycle Detection

**Problem Statement:**

Given the head of a linked list, determine whether the list contains a cycle.

**Sample Input:**
```text
1 -> 2 -> 3 -> 4
     ^         |
     |_________|
```

**Sample Output:**
```text
true
```

**Hint:**
- Use slow and fast pointers.
- Move slow by one step and fast by two steps.
- If they meet, a cycle exists.

## Q13. Group Anagrams

**Difficulty:** Medium  
**Pattern:** HashMap / Frequency Counting

**Problem Statement:**

Given an array of strings, group strings that are anagrams of one another.

**Sample Input:**
```text
["eat", "tea", "tan", "ate", "nat", "bat"]
```

**Sample Output:**
```text
[["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]
```

**Hint:**
- Anagrams have the same character frequencies.
- Alternatively, sort every string to generate a common key.
- Use a HashMap from key to list of strings.

## Q14. Find Peak Element

**Difficulty:** Medium  
**Pattern:** Binary Search on Slope

**Problem Statement:**

A peak element is greater than its neighbours. Given an array where adjacent elements are different, find any peak index.

**Sample Input:**
```text
nums = [1, 2, 3, 1]
```

**Sample Output:**
```text
2
```

**Hint:**
- Compare `nums[mid]` with `nums[mid + 1]`.
- If the right neighbour is greater, a peak exists on the right.
- Otherwise, search the left half, including mid.

## Q15. Maximum Depth of Binary Tree

**Difficulty:** Easy  
**Pattern:** Tree DFS / Recursion

**Problem Statement:**

Given the root of a binary tree, find its maximum depth.

**Sample Input:**
```text
    3
   / \
  9  20
     / \
    15  7
```

**Sample Output:**
```text
3
```

**Hint:**
- Base case: a null node has depth zero.
- Recursively calculate the left and right subtree depths.
- Return `1 + max(left, right)`.

## Q16. Sort an Array of 0s, 1s and 2s

**Difficulty:** Medium  
**Pattern:** Dutch National Flag / Three Pointers

**Problem Statement:**

Sort an array containing only `0`, `1` and `2` without using a built-in sorting function.

**Sample Input:**
```text
nums = [2, 0, 2, 1, 1, 0]
```

**Sample Output:**
```text
[0, 0, 1, 1, 2, 2]
```

**Hint:**
- Maintain `low`, `mid` and `high`.
- Put zeroes on the left and twos on the right.
- Process ones in the middle.
- Be careful not to increment mid after swapping with high.

## Q17. Implement Queue Using Two Stacks

**Difficulty:** Medium  
**Pattern:** Stack / Queue Simulation

**Problem Statement:**

Implement a FIFO queue using two stacks. Support enqueue, dequeue, peek and empty operations.

**Sample Input:**
```text
push(1)
push(2)
peek()
pop()
empty()
```

**Sample Output:**
```text
1
1
false
```

**Hint:**
- One stack handles incoming elements.
- The second stack handles outgoing elements.
- Transfer elements only when the outgoing stack is empty.

## Q18. Majority Element

**Difficulty:** Easy  
**Pattern:** Boyer-Moore Voting Algorithm

**Problem Statement:**

Given an array, find the element that appears more than `n / 2` times. Assume such an element exists.

**Sample Input:**
```text
nums = [2, 2, 1, 1, 1, 2, 2]
```

**Sample Output:**
```text
2
```

**Hint:**
- Maintain a candidate and a count.
- Increase count for matching elements.
- Decrease count for different elements.
- The majority candidate survives the voting process.

## Q19. Rotate Array

**Difficulty:** Medium  
**Pattern:** Array Reversal

**Problem Statement:**

Rotate an array to the right by `k` positions.

**Sample Input:**
```text
nums = [1, 2, 3, 4, 5, 6, 7]
k = 3
```

**Sample Output:**
```text
[5, 6, 7, 1, 2, 3, 4]
```

**Hint:**
- Reduce k using `k % n`.
- Reverse the complete array.
- Reverse the first k elements and then the remaining elements.

## Q20. Find the Intersection of Two Arrays

**Difficulty:** Easy  
**Pattern:** HashSet

**Problem Statement:**

Given two integer arrays, return their unique common elements.

**Sample Input:**
```text
nums1 = [1, 2, 2, 1]
nums2 = [2, 2]
```

**Sample Output:**
```text
[2]
```

**Hint:**
- Store elements from one array in a HashSet.
- Traverse the second array.
- Use another set to avoid duplicate results.

## Q21. Climbing Stairs

**Difficulty:** Easy  
**Pattern:** Dynamic Programming / Fibonacci

**Problem Statement:**

You can climb either one or two steps at a time. Find the number of distinct ways to reach the nth stair.

**Sample Input:**
```text
n = 5
```

**Sample Output:**
```text
8
```

**Hint:**
- To reach stair n, you must come from n-1 or n-2.
- Form the recurrence `dp[n] = dp[n-1] + dp[n-2]`.
- Can you optimise space to two variables?

## Q22. Find All Duplicates in an Array

**Difficulty:** Medium  
**Pattern:** Hashing / Index Marking

**Problem Statement:**

An array contains integers in the range `1` to `n`. Some elements appear twice. Return all elements that appear twice.

**Sample Input:**
```text
nums = [4, 3, 2, 7, 8, 2, 3, 1]
```

**Sample Output:**
```text
[2, 3]
```

**Hint:**
- Consider using the value as an index.
- Mark the corresponding index as visited.
- Alternatively, use a HashSet for a simpler solution.

## Q23. Merge Sort

**Difficulty:** Medium  
**Pattern:** Divide and Conquer / Sorting

**Problem Statement:**

Sort an integer array using merge sort.

**Sample Input:**
```text
[5, 2, 3, 1]
```

**Sample Output:**
```text
[1, 2, 3, 5]
```

**Hint:**
- Divide the array into two halves.
- Recursively sort both halves.
- Merge the sorted halves.
- Complexity should be O(n log n).

## Q24. Find the Kth Largest Element

**Difficulty:** Medium  
**Pattern:** Heap / Quickselect

**Problem Statement:**

Given an unsorted array, return the kth largest element. Duplicates count as separate positions.

**Sample Input:**
```text
nums = [3, 2, 1, 5, 6, 4]
k = 2
```

**Sample Output:**
```text
5
```

**Hint:**
- Maintain a min-heap of size k.
- Remove the smallest element whenever heap size exceeds k.
- The root is the kth largest element.

## Q25. Remove Nth Node From End

**Difficulty:** Medium  
**Pattern:** Two Pointers / Dummy Node

**Problem Statement:**

Given the head of a linked list and an integer n, remove the nth node from the end and return the head.

**Sample Input:**
```text
1 -> 2 -> 3 -> 4 -> 5
n = 2
```

**Sample Output:**
```text
1 -> 2 -> 3 -> 5
```

**Hint:**
- Use a dummy node before head.
- Move fast n steps ahead.
- Move slow and fast together until fast reaches the last node.
- Remove `slow.next`.

## Q26. First Non-Repeating Character

**Difficulty:** Easy  
**Pattern:** HashMap / Frequency Counting

**Problem Statement:**

Given a string, find the index of the first character that appears exactly once. Return `-1` if no such character exists.

**Sample Input:**
```text
s = "leetcode"
```

**Sample Output:**
```text
0
```

**Hint:**
- Count character frequencies in one traversal.
- Traverse again to find the first character with frequency one.

## Q27. Search in Rotated Sorted Array

**Difficulty:** Medium  
**Pattern:** Modified Binary Search

**Problem Statement:**

An ascending sorted array has been rotated at an unknown pivot. Find the target index in O(log n), or return -1.

**Sample Input:**
```text
nums = [4, 5, 6, 7, 0, 1, 2]
target = 0
```

**Sample Output:**
```text
4
```

**Hint:**
- At every iteration, at least one half is sorted.
- Identify whether the left or right half is sorted.
- Check whether the target belongs to that half.

## Q28. Reverse Words in a String

**Difficulty:** Medium  
**Pattern:** String Manipulation / Two Pointers

**Problem Statement:**

Given a string containing words separated by spaces, reverse the order of words. Remove leading, trailing and extra spaces.

**Sample Input:**
```text
s = "  the sky is blue  "
```

**Sample Output:**
```text
"blue is sky the"
```

**Hint:**
- Split into words and process from right to left.
- Alternatively, trim, reverse the entire character array and reverse individual words.

## Q29. Lowest Common Ancestor of Binary Tree

**Difficulty:** Medium  
**Pattern:** Tree DFS / Recursion

**Problem Statement:**

Given a binary tree and two nodes p and q, find their lowest common ancestor.

**Sample Input:**
```text
root = [3,5,1,6,2,0,8]
p = 5
q = 1
```

**Sample Output:**
```text
3
```

**Hint:**
- If the current node is null, p or q, return it.
- Search both subtrees recursively.
- If both sides return non-null nodes, current node is the LCA.

## Q30. Activity Selection

**Difficulty:** Medium  
**Pattern:** Greedy / Sorting by End Time

**Problem Statement:**

Given activities with start and end times, select the maximum number of non-overlapping activities.

**Sample Input:**
```text
start = [1, 3, 0, 5, 8, 5]
end   = [2, 4, 6, 7, 9, 9]
```

**Sample Output:**
```text
4
```

**Hint:**
- Sort activities by ending time.
- Select the earliest finishing activity.
- Continue selecting activities whose start time is at least the previous end time.

## Q31. Next Greater Element

**Difficulty:** Medium  
**Pattern:** Monotonic Stack

**Problem Statement:**

For every element in an array, find the first greater element to its right. Return -1 if no greater element exists.

**Sample Input:**
```text
nums = [4, 5, 2, 10, 8]
```

**Sample Output:**
```text
[5, 10, 10, -1, -1]
```

**Hint:**
- Traverse from right to left.
- Maintain a decreasing stack.
- Remove elements smaller than or equal to the current element.

## Q32. Check if a Binary Tree Is Balanced

**Difficulty:** Easy  
**Pattern:** Tree DFS / Height Calculation

**Problem Statement:**

A binary tree is height-balanced if the height difference between the left and right subtrees of every node is at most one.

Determine whether a tree is balanced.

**Sample Input:**
```text
root = [3, 9, 20, null, null, 15, 7]
```

**Sample Output:**
```text
true
```

**Hint:**
- Calculate subtree heights recursively.
- Return a special value such as -1 when an unbalanced subtree is detected.
- Avoid calculating height repeatedly.

## Q33. Find the Median of Two Sorted Arrays

**Difficulty:** Hard  
**Pattern:** Binary Search on Partition

**Problem Statement:**

Given two sorted arrays, find their combined median in O(log(min(m,n))) time.

**Sample Input:**
```text
nums1 = [1, 3]
nums2 = [2]
```

**Sample Output:**
```text
2.0
```

**Hint:**
- Binary search on the smaller array.
- Divide both arrays into left and right partitions.
- Ensure every element on the left is less than or equal to every element on the right.

## Q34. Implement Min Stack

**Difficulty:** Medium  
**Pattern:** Stack / Auxiliary Minimum

**Problem Statement:**

Design a stack supporting push, pop, top and retrieving the minimum element in constant time.

**Sample Input:**
```text
push(-2)
push(0)
push(-3)
getMin()
pop()
top()
getMin()
```

**Sample Output:**
```text
-3
0
-2
```

**Hint:**
- Maintain an additional stack of minimum values.
- Update it whenever a new minimum is inserted.
- Keep both stacks synchronised during pop.

## Q35. Subarray Sum Equals K

**Difficulty:** Medium  
**Pattern:** Prefix Sum + HashMap

**Problem Statement:**

Given an integer array and an integer k, count the number of continuous subarrays whose sum equals k.

**Sample Input:**
```text
nums = [1, 1, 1]
k = 2
```

**Sample Output:**
```text
2
```

**Hint:**
- Maintain a running prefix sum.
- If `prefixSum - k` has occurred before, those occurrences form valid subarrays.
- Store prefix sum frequencies, initially including sum zero with frequency one.

## Q36. Longest Consecutive Sequence

**Difficulty:** Medium  
**Pattern:** HashSet / Sequence Expansion

**Problem Statement:**

Given an unsorted integer array, return the length of its longest consecutive sequence in O(n) average time.

**Sample Input:**
```text
nums = [100, 4, 200, 1, 3, 2]
```

**Sample Output:**
```text
4
```

**Hint:**
- Store elements in a HashSet.
- Start counting only when the previous number is absent.
- Expand the sequence using consecutive values.

## Q37. Implement LRU Cache

**Difficulty:** Hard  
**Pattern:** HashMap + Doubly Linked List

**Problem Statement:**

Design an LRU cache with a fixed capacity. Implement `get(key)` and `put(key, value)` in O(1) average time. Evict the least recently used entry when necessary.

**Sample Input:**
```text
capacity = 2
put(1, 1)
put(2, 2)
get(1)
put(3, 3)
get(2)
```

**Sample Output:**
```text
1
-1
```

**Hint:**
- HashMap provides O(1) key lookup.
- Doubly linked list maintains usage order.
- Move recently accessed nodes to the front.
- Remove the tail when capacity is exceeded.

## Q38. Longest Palindromic Substring

**Difficulty:** Medium  
**Pattern:** Expand Around Center

**Problem Statement:**

Given a string, return its longest palindromic substring.

**Sample Input:**
```text
s = "babad"
```

**Sample Output:**
```text
"bab"
```

**Hint:**
- Every palindrome has a centre.
- Expand around each character and each gap between characters.
- Track the longest valid range.

## Q39. Container With Most Water

**Difficulty:** Medium  
**Pattern:** Two Pointers / Greedy Movement

**Problem Statement:**

Given an array of heights, find two lines that together with the x-axis form a container holding the maximum amount of water.

**Sample Input:**
```text
height = [1,8,6,2,5,4,8,3,7]
```

**Sample Output:**
```text
49
```

**Hint:**
- Start with the first and last positions.
- Area depends on the shorter height and the distance.
- Move the pointer with the smaller height inward.

## Q40. Implement Stack Using Queues

**Difficulty:** Medium  
**Pattern:** Queue / Stack Simulation

**Problem Statement:**

Implement a LIFO stack using one or two FIFO queues. Support push, pop, top and empty.

**Sample Input:**
```text
push(1)
push(2)
top()
pop()
empty()
```

**Sample Output:**
```text
2
2
false
```

**Hint:**
- Consider rotating queue elements after insertion.
- Ensure the newest element is always accessible first.

## Q41. Minimum Window Substring

**Difficulty:** Hard  
**Pattern:** Variable Sliding Window / Frequency Map

**Problem Statement:**

Given strings s and t, find the smallest substring of s containing all characters of t, including duplicates. Return an empty string if none exists.

**Sample Input:**
```text
s = "ADOBECODEBANC"
t = "ABC"
```

**Sample Output:**
```text
"BANC"
```

**Hint:**
- Maintain required and current character frequencies.
- Expand until all required characters are present.
- Shrink from the left while the window remains valid.

## Q42. Find First and Last Position of Element

**Difficulty:** Medium  
**Pattern:** Lower Bound / Upper Bound

**Problem Statement:**

Given a sorted array and a target, return the starting and ending indices of the target. Return [-1,-1] if absent.

**Sample Input:**
```text
nums = [5,7,7,8,8,10]
target = 8
```

**Sample Output:**
```text
[3, 4]
```

**Hint:**
- Perform two binary searches.
- First search finds the first occurrence.
- Second search finds the position immediately after the last occurrence.

## Q43. Implement Trie

**Difficulty:** Medium  
**Pattern:** Prefix Tree

**Problem Statement:**

Design a Trie supporting insertion, exact-word search and prefix search.

**Sample Input:**
```text
insert("apple")
search("apple")
search("app")
startsWith("app")
```

**Sample Output:**
```text
true
false
true
```

**Hint:**
- Every node stores character references.
- Maintain a flag indicating the end of a complete word.
- Prefix search should not require the end-of-word flag.

## Q44. Sort Characters by Frequency

**Difficulty:** Medium  
**Pattern:** HashMap + Heap / Bucket Sort

**Problem Statement:**

Given a string, sort its characters in decreasing order of frequency.

**Sample Input:**
```text
s = "tree"
```

**Sample Output:**
```text
"eert"
```

**Hint:**
- Count each character using a HashMap.
- Use a max-heap or frequency buckets.
- Append characters according to their frequency.

## Q45. Find K Most Frequent Elements

**Difficulty:** Medium  
**Pattern:** HashMap + Min Heap

**Problem Statement:**

Given an integer array, return the k most frequent elements.

**Sample Input:**
```text
nums = [1,1,1,2,2,3]
k = 2
```

**Sample Output:**
```text
[1, 2]
```

**Hint:**
- Count frequencies.
- Maintain a min-heap of size k.
- The least frequent selected element should be removable first.

## Q46. Maximum Width of Binary Tree

**Difficulty:** Medium  
**Pattern:** BFS / Indexed Tree Nodes

**Problem Statement:**

Given a binary tree, calculate the maximum width between the leftmost and rightmost non-null nodes at any level, counting the null positions between them.

**Sample Input:**
```text
root = [1,3,2,5,3,null,9]
```

**Sample Output:**
```text
4
```

**Hint:**
- Use level-order traversal.
- Assign conceptual indices to nodes.
- Width is last index minus first index plus one.
- Normalise indices at each level to avoid overflow.

## Q47. Insert Interval

**Difficulty:** Medium  
**Pattern:** Sorting / Interval Merging

**Problem Statement:**

Given non-overlapping intervals sorted by start time, insert a new interval and merge overlapping intervals.

**Sample Input:**
```text
intervals = [[1,3],[6,9]]
newInterval = [2,5]
```

**Sample Output:**
```text
[[1,5],[6,9]]
```

**Hint:**
- Add intervals ending before the new interval starts.
- Merge all overlapping intervals.
- Add the remaining intervals.

## Q48. Find Minimum in Rotated Sorted Array

**Difficulty:** Medium  
**Pattern:** Binary Search

**Problem Statement:**

A sorted array has been rotated. Find its minimum element in O(log n).

**Sample Input:**
```text
nums = [3,4,5,1,2]
```

**Sample Output:**
```text
1
```

**Hint:**
- Compare mid with high.
- If mid is greater than high, minimum is on the right.
- Otherwise, minimum is at mid or on the left.

## Q49. Valid Palindrome

**Difficulty:** Easy  
**Pattern:** Two Pointers / String Normalisation

**Problem Statement:**

Determine whether a string is a palindrome after ignoring non-alphanumeric characters and letter case.

**Sample Input:**
```text
s = "A man, a plan, a canal: Panama"
```

**Sample Output:**
```text
true
```

**Hint:**
- Start from both ends.
- Skip characters that are not letters or digits.
- Compare characters ignoring case.

## Q50. Reverse Linked List II

**Difficulty:** Medium  
**Pattern:** Sublist Reversal / Head Insertion

**Problem Statement:**

Given a linked list and positions left and right, reverse the nodes between those positions. Positions are 1-indexed.

**Sample Input:**
```text
head = [1,2,3,4,5]
left = 2
right = 4
```

**Sample Output:**
```text
[1,4,3,2,5]
```

**Hint:**
- Use a dummy node to handle left = 1.
- Move a pointer to the node before the reversal section.
- Repeatedly move the node after curr to the front of the section.

## Q51. Product of Array Except Self

**Difficulty:** Medium  
**Pattern:** Prefix and Suffix Products

**Problem Statement:**

Return an array where each element contains the product of every other element, without using division.

**Sample Input:**
```text
nums = [1,2,3,4]
```

**Sample Output:**
```text
[24,12,8,6]
```

**Hint:**
- First calculate prefix products.
- Then calculate suffix products while traversing backward.
- Combine them without division.

## Q52. Remove Duplicates From Sorted Array

**Difficulty:** Easy  
**Pattern:** Two Pointers / In-place Modification

**Problem Statement:**

Given a sorted array, remove duplicates in-place so that every distinct value appears once. Return the new length.

**Sample Input:**
```text
nums = [1,1,2]
```

**Sample Output:**
```text
length = 2
array = [1,2]
```

**Hint:**
- Maintain a write pointer.
- Compare each element with the last retained element.
- Write only new distinct values.

## Q53. Set Matrix Zeroes

**Difficulty:** Medium  
**Pattern:** Matrix / In-place Marking

**Problem Statement:**

If an element in an m x n matrix is zero, set its entire row and column to zero. Do this in-place.

**Sample Input:**
```text
matrix = [
 [1,1,1],
 [1,0,1],
 [1,1,1]
]
```

**Sample Output:**
```text
[
 [1,0,1],
 [0,0,0],
 [1,0,1]
]
```

**Hint:**
- Avoid changing values immediately while scanning.
- Use the first row and first column as markers.
- Track whether they originally contained zero.

## Q54. Find the Duplicate Number

**Difficulty:** Medium  
**Pattern:** Floyd's Cycle Detection

**Problem Statement:**

An array contains n+1 integers in the range 1 to n. Exactly one number is duplicated, possibly multiple times. Find it without modifying the array and using O(1) extra space.

**Sample Input:**
```text
nums = [1,3,4,2,2]
```

**Sample Output:**
```text
2
```

**Hint:**
- Treat array values as pointers to indices.
- A duplicate creates a cycle.
- Apply Floyd's slow/fast pointer algorithm.

## Q55. Find the Inorder Successor in BST

**Difficulty:** Medium  
**Pattern:** BST Traversal

**Problem Statement:**

Given a BST and a target node, find the smallest node value strictly greater than the target.

**Sample Input:**
```text
BST = [5,3,6,2,4,null,null]
target = 4
```

**Sample Output:**
```text
5
```

**Hint:**
- If the target has a right subtree, its successor is the minimum of that subtree.
- Otherwise, find the lowest ancestor for which the target lies in the left subtree.

## Q56. Merge Overlapping Intervals

**Difficulty:** Medium  
**Pattern:** Sorting + Greedy

**Problem Statement:**

Given an array of intervals, merge all overlapping intervals and return the resulting non-overlapping intervals.

**Sample Input:**
```text
[[1,3],[2,6],[8,10],[15,18]]
```

**Sample Output:**
```text
[[1,6],[8,10],[15,18]]
```

**Hint:**
- Sort intervals by start.
- Compare the next interval's start with the current interval's end.
- Extend the current interval when overlapping.

## Q57. Evaluate Reverse Polish Notation

**Difficulty:** Medium  
**Pattern:** Stack / Expression Evaluation

**Problem Statement:**

Evaluate an arithmetic expression written in Reverse Polish Notation. Supported operators are +, -, *, and /.

**Sample Input:**
```text
["2","1","+","3","*"]
```

**Sample Output:**
```text
9
```

**Hint:**
- Push operands onto a stack.
- When an operator appears, pop two operands.
- Apply the operation in the correct order.

## Q58. Diameter of Binary Tree

**Difficulty:** Easy  
**Pattern:** Tree DFS / Height + Global Maximum

**Problem Statement:**

Find the diameter of a binary tree, defined as the number of edges in the longest path between any two nodes.

**Sample Input:**
```text
root = [1,2,3,4,5]
```

**Sample Output:**
```text
3
```

**Hint:**
- Calculate the height of left and right subtrees.
- At each node, consider left height + right height.
- Maintain a global maximum.

## Q59. Implement Binary Tree Level Order Traversal

**Difficulty:** Medium  
**Pattern:** BFS / Queue

**Problem Statement:**

Given a binary tree, return its node values level by level from left to right.

**Sample Input:**
```text
root = [3,9,20,null,null,15,7]
```

**Sample Output:**
```text
[[3],[9,20],[15,7]]
```

**Hint:**
- Use a queue.
- Capture the queue size before processing each level.
- Process exactly that many nodes for the current level.

## Q60. Kth Smallest Element in BST

**Difficulty:** Medium  
**Pattern:** Inorder Traversal

**Problem Statement:**

Given a BST and integer k, return its kth smallest element.

**Sample Input:**
```text
root = [3,1,4,null,2]
k = 1
```

**Sample Output:**
```text
1
```

**Hint:**
- Inorder traversal of BST gives sorted values.
- Count visited nodes.
- Return the node when the count reaches k.

## Q61. Minimum Number of Platforms

**Difficulty:** Medium  
**Pattern:** Greedy / Sorting Two Arrays

**Problem Statement:**

Given train arrival and departure times, find the minimum number of platforms required so that no train waits.

**Sample Input:**
```text
arrival   = [900, 940, 950, 1100, 1500, 1800]
departure = [910, 1200, 1120, 1130, 1900, 2000]
```

**Sample Output:**
```text
3
```

**Hint:**
- Sort arrival and departure arrays independently.
- Use two pointers to process events.
- Arrival before departure increases the platform count.

## Q62. Top K Frequent Words

**Difficulty:** Medium  
**Pattern:** HashMap + PriorityQueue

**Problem Statement:**

Given an array of words, return the k most frequent words. Resolve frequency ties using lexicographical order.

**Sample Input:**
```text
words = ["i","love","leetcode","i","love","coding"]
k = 2
```

**Sample Output:**
```text
["i","love"]
```

**Hint:**
- Count word frequencies.
- Use a custom Comparator.
- Higher frequency should rank first; alphabetical order breaks ties.

## Q63. Subsets

**Difficulty:** Medium  
**Pattern:** Recursion / Backtracking

**Problem Statement:**

Given an array of distinct integers, return all possible subsets, including the empty subset.

**Sample Input:**
```text
nums = [1,2,3]
```

**Sample Output:**
```text
[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
```

**Hint:**
- At each index, make two choices: include or exclude.
- Use a recursive function with a current subset.
- Backtrack after including an element.

## Q64. House Robber

**Difficulty:** Medium  
**Pattern:** Greedy Choice / Dynamic Programming

**Problem Statement:**

A robber cannot rob two adjacent houses. Find the maximum money that can be robbed.

**Sample Input:**
```text
nums = [2,7,9,3,1]
```

**Sample Output:**
```text
12
```

**Hint:**
- At each house, choose between robbing it or skipping it.
- Compare current money plus the best result two houses back with the best result one house back.

## Q65. Reorder Linked List

**Difficulty:** Medium  
**Pattern:** Slow/Fast + Reverse + Merge

**Problem Statement:**

Reorder a linked list from L0 -> L1 -> ... -> Ln into L0 -> Ln -> L1 -> Ln-1 and so on.

**Sample Input:**
```text
1 -> 2 -> 3 -> 4 -> 5
```

**Sample Output:**
```text
1 -> 5 -> 2 -> 4 -> 3
```

**Hint:**
- Find the middle using slow and fast pointers.
- Split and reverse the second half.
- Merge both halves alternately.

## Q66. Sort Linked List

**Difficulty:** Medium  
**Pattern:** Merge Sort on Linked List

**Problem Statement:**

Sort a singly linked list in O(n log n) time and O(1) auxiliary space, excluding recursion stack if using a recursive implementation.

**Sample Input:**
```text
4 -> 2 -> 1 -> 3
```

**Sample Output:**
```text
1 -> 2 -> 3 -> 4
```

**Hint:**
- Find the middle using slow and fast pointers.
- Split the list.
- Recursively sort both halves and merge them.

## Q67. Add Two Numbers

**Difficulty:** Medium  
**Pattern:** Linked List / Carry Simulation

**Problem Statement:**

Two non-empty linked lists represent non-negative integers in reverse digit order. Add the numbers and return the result as a linked list.

**Sample Input:**
```text
l1 = 2 -> 4 -> 3
l2 = 5 -> 6 -> 4
```

**Sample Output:**
```text
7 -> 0 -> 8
```

**Hint:**
- Add corresponding digits.
- Maintain a carry.
- Continue while either list has nodes or carry remains.
- Use a dummy node.

## Q68. Intersection of Two Linked Lists

**Difficulty:** Easy  
**Pattern:** Two Pointers / Pointer Switching

**Problem Statement:**

Given the heads of two singly linked lists, return the node where they intersect. Return null if they do not intersect.

**Sample Input:**
```text
A = 1 -> 2 -> 3 -> 6 -> 7
B = 4 -> 5 ------> 6 -> 7
```

**Sample Output:**
```text
Intersection node = 6
```

**Hint:**
- Traverse each list using two pointers.
- When a pointer reaches null, move it to the other list's head.
- Both pointers eventually travel equal total distances.

## Q69. Reverse Nodes in K-Group

**Difficulty:** Hard  
**Pattern:** Linked List Reversal / Group Processing

**Problem Statement:**

Given a linked list and integer k, reverse nodes in groups of k. Nodes left over in a group smaller than k must remain unchanged.

**Sample Input:**
```text
head = [1,2,3,4,5]
k = 2
```

**Sample Output:**
```text
[2,1,4,3,5]
```

**Hint:**
- Check whether a complete group of k nodes exists.
- Reverse only that group.
- Connect the previous group, reversed group and remaining list.

## Q70. Rotate List

**Difficulty:** Medium  
**Pattern:** Linked List / Circular Connection

**Problem Statement:**

Rotate a linked list to the right by k positions.

**Sample Input:**
```text
head = [1,2,3,4,5]
k = 2
```

**Sample Output:**
```text
[4,5,1,2,3]
```

**Hint:**
- Calculate the list length.
- Reduce k using modulo length.
- Temporarily connect the tail to the head.
- Find the new tail and break the cycle.

## Q71. Copy List With Random Pointer

**Difficulty:** Medium  
**Pattern:** HashMap / Node Mapping

**Problem Statement:**

Each node contains next and random pointers. Create a deep copy of the list with all corresponding pointers correctly connected.

**Sample Input:**
```text
nodes = [[7,null],[13,0],[11,4],[10,2],[1,0]]
```

**Sample Output:**
```text
A deep copy with equivalent next and random relationships
```

**Hint:**
- Create a mapping from original nodes to cloned nodes.
- Connect cloned next and random pointers using the map.
- Explore the O(1) interweaving alternative.

## Q72. Split Linked List Into Parts

**Difficulty:** Medium  
**Pattern:** Linked List / Length Distribution

**Problem Statement:**

Split a linked list into k consecutive parts. Part sizes should be as equal as possible, with earlier parts containing extra nodes when necessary.

**Sample Input:**
```text
head = [1,2,3]
k = 5
```

**Sample Output:**
```text
[[1],[2],[3],[],[]]
```

**Hint:**
- Calculate list length.
- Base size is `n / k`.
- Distribute the remainder among the first parts.
- Disconnect each part.

## Q73. Delete Node in a Linked List

**Difficulty:** Easy  
**Pattern:** Node Replacement

**Problem Statement:**

You are given a node to delete, but not the head. Delete that node, assuming it is not the tail.

**Sample Input:**
```text
List = 4 -> 5 -> 1 -> 9
Node to delete = 5
```

**Sample Output:**
```text
4 -> 1 -> 9
```

**Hint:**
- Copy the next node's value into the current node.
- Skip the next node.
- This technique cannot delete a tail node.

## Q74. Remove Duplicates From Sorted List

**Difficulty:** Easy  
**Pattern:** Linked List Traversal

**Problem Statement:**

Given a sorted linked list, remove duplicate nodes so that each value appears only once.

**Sample Input:**
```text
1 -> 1 -> 2 -> 3 -> 3
```

**Sample Output:**
```text
1 -> 2 -> 3
```

**Hint:**
- Compare current node with current.next.
- If values match, skip the next node.
- Otherwise, move current forward.

## Q75. Remove All Duplicates From Sorted List II

**Difficulty:** Medium  
**Pattern:** Dummy Node / Linked List Pointer Manipulation

**Problem Statement:**

Given a sorted linked list, remove every value that occurs more than once. Only values occurring exactly once should remain.

**Sample Input:**
```text
1 -> 2 -> 3 -> 3 -> 4 -> 4 -> 5
```

**Sample Output:**
```text
1 -> 2 -> 5
```

**Hint:**
- Use a dummy node.
- Detect consecutive duplicate groups.
- Skip the entire group when duplicates are found.

## Q76. Swap Nodes in Pairs

**Difficulty:** Medium  
**Pattern:** Pointer Rewiring / Dummy Node

**Problem Statement:**

Swap every two adjacent nodes without changing their values.

**Sample Input:**
```text
1 -> 2 -> 3 -> 4
```

**Sample Output:**
```text
2 -> 1 -> 4 -> 3
```

**Hint:**
- Use `prev`, `first` and `second`.
- Reconnect first to the remaining list.
- Point second to first.
- Connect prev to second.

## Q77. Linked List Palindrome

**Difficulty:** Easy  
**Pattern:** Slow/Fast + Reverse + Compare

**Problem Statement:**

Determine whether a singly linked list is a palindrome.

**Sample Input:**
```text
1 -> 2 -> 2 -> 1
```

**Sample Output:**
```text
true
```

**Hint:**
- Find the middle.
- Reverse the second half.
- Compare both halves.
- Optionally restore the original list.

## Q78. Partition List

**Difficulty:** Medium  
**Pattern:** Two Dummy Lists

**Problem Statement:**

Given a linked list and a value x, rearrange it so that nodes less than x come before nodes greater than or equal to x. Preserve relative order.

**Sample Input:**
```text
head = [1,4,3,2,5,2]
x = 3
```

**Sample Output:**
```text
[1,2,2,4,3,5]
```

**Hint:**
- Create two separate lists.
- One holds values smaller than x.
- The other holds values greater than or equal to x.
- Join them at the end.

## Q79. Find Middle of Linked List

**Difficulty:** Easy  
**Pattern:** Slow and Fast Pointers

**Problem Statement:**

Given a linked list, return its middle node. If there are two middle nodes, return the second one.

**Sample Input:**
```text
1 -> 2 -> 3 -> 4 -> 5 -> 6
```

**Sample Output:**
```text
4
```

**Hint:**
- Move slow one step.
- Move fast two steps.
- When fast reaches the end, slow is at the middle.

## Q80. Add Two Numbers II

**Difficulty:** Medium  
**Pattern:** Stack / Linked List Arithmetic

**Problem Statement:**

Two linked lists represent numbers in forward order. Add them and return the result in forward order.

**Sample Input:**
```text
l1 = 7 -> 2 -> 4 -> 3
l2 = 5 -> 6 -> 4
```

**Sample Output:**
```text
7 -> 8 -> 0 -> 7
```

**Hint:**
- Use two stacks to reverse access order.
- Add digits from the least significant position.
- Prepend every result node to the output.

## Q81. Design Browser History

**Difficulty:** Medium  
**Pattern:** Doubly Linked List / Stack Simulation

**Problem Statement:**

Implement a browser history supporting visit, back and forward operations.

**Sample Input:**
```text
visit("google.com")
visit("facebook.com")
visit("youtube.com")
back(1)
forward(1)
```

**Sample Output:**
```text
facebook.com
youtube.com
```

**Hint:**
- Track the current page and its previous/next page.
- Visiting a new page removes the forward history.

## Q82. Flatten a Multilevel Doubly Linked List

**Difficulty:** Medium  
**Pattern:** DFS / Doubly Linked List Rewiring

**Problem Statement:**

Each node contains next, prev and child pointers. Flatten the list so that all child lists appear inline and child pointers become null.

**Sample Input:**
```text
1 - 2 - 3
        |
        7 - 8
```

**Sample Output:**
```text
1 - 2 - 3 - 7 - 8
```

**Hint:**
- Use DFS or a stack.
- Connect child lists between the current node and its next node.
- Correct both next and prev pointers.

## Q83. Maximum Sum Subarray of Size K

**Difficulty:** Easy  
**Pattern:** Fixed Sliding Window

**Problem Statement:**

Given an integer array and k, find the maximum sum among all contiguous subarrays of size k.

**Sample Input:**
```text
nums = [2,1,5,1,3,2]
k = 3
```

**Sample Output:**
```text
9
```

**Hint:**
- Calculate the first window sum.
- Add the incoming element and remove the outgoing element.
- Maintain the maximum window sum.

## Q84. Longest Subarray With Sum K

**Difficulty:** Medium  
**Pattern:** Prefix Sum + HashMap

**Problem Statement:**

Given an integer array containing positive, negative and zero values, find the length of the longest contiguous subarray with sum k.

**Sample Input:**
```text
nums = [10,5,2,7,1,9]
k = 15
```

**Sample Output:**
```text
4
```

**Hint:**
- Maintain prefix sum.
- Store the earliest index at which each prefix sum occurs.
- If `prefixSum - k` exists, calculate the candidate length.

## Q85. Longest Repeating Character Replacement

**Difficulty:** Medium  
**Pattern:** Sliding Window / Frequency Count

**Problem Statement:**

Given an uppercase string and integer k, find the longest substring that can be converted into a string of identical characters by replacing at most k characters.

**Sample Input:**
```text
s = "AABABBA"
k = 1
```

**Sample Output:**
```text
4
```

**Hint:**
- Maintain the frequency of characters in the current window.
- Track the maximum frequency.
- The number of replacements needed is window size minus maximum frequency.

## Q86. Permutation in String

**Difficulty:** Medium  
**Pattern:** Fixed Sliding Window / Frequency Matching

**Problem Statement:**

Given strings s1 and s2, determine whether s2 contains a permutation of s1 as a substring.

**Sample Input:**
```text
s1 = "ab"
s2 = "eidbaooo"
```

**Sample Output:**
```text
true
```

**Hint:**
- A permutation has the same character frequencies.
- Use a window with the same length as s1.
- Compare the window frequency with the target frequency.

## Q87. Find All Anagrams in a String

**Difficulty:** Medium  
**Pattern:** Sliding Window / Frequency Array

**Problem Statement:**

Given strings s and p, return all starting indices of substrings of s that are anagrams of p.

**Sample Input:**
```text
s = "cbaebabacd"
p = "abc"
```

**Sample Output:**
```text
[0, 6]
```

**Hint:**
- Maintain a fixed-size window.
- Update character counts when the window moves.
- Record the starting index when frequencies match.

## Q88. Minimum Size Subarray Sum

**Difficulty:** Medium  
**Pattern:** Variable Sliding Window

**Problem Statement:**

Given a positive integer target and an array of positive integers, find the minimum length of a contiguous subarray whose sum is at least target. Return zero if none exists.

**Sample Input:**
```text
target = 7
nums = [2,3,1,2,4,3]
```

**Sample Output:**
```text
2
```

**Hint:**
- Expand the right boundary until the sum reaches target.
- Shrink from the left while the condition remains satisfied.
- Update the minimum length.

## Q89. Maximum Number of Vowels in a Substring

**Difficulty:** Medium  
**Pattern:** Fixed Sliding Window

**Problem Statement:**

Given a lowercase string and k, return the maximum number of vowels in any substring of length k.

**Sample Input:**
```text
s = "abciiidef"
k = 3
```

**Sample Output:**
```text
3
```

**Hint:**
- Count vowels in the first window.
- Slide one character at a time.
- Add an incoming vowel and remove an outgoing vowel.

## Q90. Fruit Into Baskets

**Difficulty:** Medium  
**Pattern:** Longest Window With At Most Two Distinct Values

**Problem Statement:**

Given an array representing fruit types, find the maximum number of fruits that can be collected from a contiguous section containing at most two distinct types.

**Sample Input:**
```text
fruits = [1,2,1,2,3]
```

**Sample Output:**
```text
4
```

**Hint:**
- Maintain frequencies of values in the window.
- Shrink when distinct count exceeds two.
- Track maximum window length.

## Q91. Sliding Window Maximum

**Difficulty:** Hard  
**Pattern:** Monotonic Deque

**Problem Statement:**

Given an array and window size k, return the maximum value in every contiguous window.

**Sample Input:**
```text
nums = [1,3,-1,-3,5,3,6,7]
k = 3
```

**Sample Output:**
```text
[3,3,5,5,6,7]
```

**Hint:**
- Maintain indices in a deque.
- Remove indices outside the current window.
- Remove smaller elements from the back.
- The front always represents the maximum.

## Q92. Longest Substring With At Most K Distinct Characters

**Difficulty:** Medium  
**Pattern:** Variable Sliding Window / HashMap

**Problem Statement:**

Given a string and integer k, return the length of the longest substring containing at most k distinct characters.

**Sample Input:**
```text
s = "eceba"
k = 2
```

**Sample Output:**
```text
3
```

**Hint:**
- Maintain a frequency map.
- Expand the right boundary.
- Shrink the left boundary when distinct character count exceeds k.

## Q93. Count Subarrays With Exactly K Distinct Integers

**Difficulty:** Hard  
**Pattern:** Sliding Window / AtMost Difference

**Problem Statement:**

Given an integer array, count the number of subarrays containing exactly k distinct integers.

**Sample Input:**
```text
nums = [1,2,1,2,3]
k = 2
```

**Sample Output:**
```text
7
```

**Hint:**
- Calculate `atMost(k)`.
- Calculate `atMost(k-1)`.
- Exactly k equals their difference.

## Q94. Max Consecutive Ones III

**Difficulty:** Medium  
**Pattern:** Sliding Window / At Most K Zeros

**Problem Statement:**

Given a binary array and k, find the longest subarray containing at most k zeroes.

**Sample Input:**
```text
nums = [1,1,1,0,0,0,1,1,1,1,0]
k = 2
```

**Sample Output:**
```text
6
```

**Hint:**
- Count zeroes in the window.
- Expand the right pointer.
- Shrink while zero count exceeds k.

## Q95. Longest Subarray With At Most K Frequency

**Difficulty:** Medium  
**Pattern:** Frequency Map / Sliding Window

**Problem Statement:**

Given an array and integer k, find the longest contiguous subarray in which no value appears more than k times.

**Sample Input:**
```text
nums = [1,2,3,1,2,3,1,2]
k = 2
```

**Sample Output:**
```text
6
```

**Hint:**
- Maintain the frequency of each value.
- When an element exceeds k occurrences, shrink the window.
- Track maximum valid window size.

## Q96. Count Subarrays With Product Less Than K

**Difficulty:** Medium  
**Pattern:** Sliding Window / Product

**Problem Statement:**

Given an array of positive integers and k, count contiguous subarrays whose product is strictly less than k.

**Sample Input:**
```text
nums = [10,5,2,6]
k = 100
```

**Sample Output:**
```text
8
```

**Hint:**
- Maintain a running product.
- Expand the right pointer.
- Divide out elements from the left until the product is valid.
- Every valid suffix ending at right contributes `right - left + 1`.

## Q97. Search Insert Position

**Difficulty:** Easy  
**Pattern:** Lower Bound Binary Search

**Problem Statement:**

Given a sorted array and target, return the index if found; otherwise return the index where it should be inserted to maintain sorted order.

**Sample Input:**
```text
nums = [1,3,5,6]
target = 2
```

**Sample Output:**
```text
1
```

**Hint:**
- Search for the first element greater than or equal to target.
- If no such element exists, return n.

## Q98. Find Square Root of Integer

**Difficulty:** Easy  
**Pattern:** Binary Search on Answer

**Problem Statement:**

Given a non-negative integer x, return the integer square root, rounded down.

**Sample Input:**
```text
x = 8
```

**Sample Output:**
```text
2
```

**Hint:**
- Search in the range 0 to x.
- Compare using `mid <= x / mid` to avoid multiplication overflow.
- Store the best valid answer.

## Q99. Koko Eating Bananas

**Difficulty:** Medium  
**Pattern:** Binary Search on Answer

**Problem Statement:**

Koko has piles of bananas and h hours. Find the minimum integer eating speed needed to finish all piles within h hours.

**Sample Input:**
```text
piles = [3,6,7,11]
h = 8
```

**Sample Output:**
```text
4
```

**Hint:**
- Minimum speed is one.
- Maximum speed is the largest pile.
- For a given speed, calculate total hours using ceiling division.
- Binary search for the minimum valid speed.

## Q100. Allocate Minimum Number of Pages

**Difficulty:** Hard  
**Pattern:** Binary Search on Answer / Greedy Feasibility

**Problem Statement:**

Given an array representing pages in books and m students, allocate contiguous books to students. Minimise the maximum number of pages assigned to any student. Each student must receive at least one book.

**Sample Input:**
```text
pages = [12,34,67,90]
students = 2
```

**Sample Output:**
```text
113
```

**Hint:**
- Minimum possible answer is the largest book.
- Maximum is the total number of pages.
- For a candidate maximum, greedily count the required students.
- Binary search for the smallest feasible maximum.

## Q101. Capacity to Ship Packages Within D Days

**Difficulty:** Medium  
**Pattern:** Binary Search on Answer

**Problem Statement:**

Given package weights in order and a number of days, find the minimum ship capacity required to ship all packages within the given days.

**Sample Input:**
```text
weights = [1,2,3,4,5,6,7,8,9,10]
days = 5
```

**Sample Output:**
```text
15
```

**Hint:**
- Lower bound is maximum package weight.
- Upper bound is total weight.
- Check how many days a given capacity requires.
- Binary search the minimum feasible capacity.

## Q102. Median of a Row-Wise Sorted Matrix

**Difficulty:** Hard  
**Pattern:** Binary Search on Answer / Matrix

**Problem Statement:**

Given a matrix where every row is sorted and the total number of elements is odd, find the median of all elements.

**Sample Input:**
```text
matrix = [
 [1,3,5],
 [2,6,9],
 [3,6,9]
]
```

**Sample Output:**
```text
5
```

**Hint:**
- Binary search over the minimum and maximum matrix values.
- Count elements less than or equal to mid in each row using upper bound.
- Find the smallest value with count greater than half the total elements.

## Q103. Aggressive Cows

**Difficulty:** Hard  
**Pattern:** Binary Search on Answer / Greedy Placement

**Problem Statement:**

Given stall positions and c cows, place the cows so that the minimum distance between any two cows is maximised.

**Sample Input:**
```text
stalls = [1,2,4,8,9]
cows = 3
```

**Sample Output:**
```text
3
```

**Hint:**
- Sort stall positions.
- Binary search on the minimum allowed distance.
- Greedily place each next cow in the earliest valid stall.

## Q104. Find a Number in a 2D Matrix

**Difficulty:** Medium  
**Pattern:** Binary Search / Matrix Flattening

**Problem Statement:**

A matrix has rows sorted individually and the first element of each row is greater than the last element of the previous row. Search for a target in O(log(m*n)).

**Sample Input:**
```text
matrix = [
 [1,3,5,7],
 [10,11,16,20],
 [23,30,34,60]
]
target = 3
```

**Sample Output:**
```text
true
```

**Hint:**
- Treat the matrix as a flattened sorted array.
- Convert index mid into row and column.
- Use binary search.

## Q105. Find Median in a Data Stream

**Difficulty:** Hard  
**Pattern:** Two Heaps

**Problem Statement:**

Design a data structure that supports adding numbers and returning the median of all inserted numbers at any time.

**Sample Input:**
```text
addNum(1)
addNum(2)
findMedian()
addNum(3)
findMedian()
```

**Sample Output:**
```text
1.5
2.0
```

**Hint:**
- Maintain a max-heap for the lower half.
- Maintain a min-heap for the upper half.
- Balance their sizes.
- Median comes from heap roots.

## Q106. Search in Nearly Sorted Array

**Difficulty:** Medium  
**Pattern:** Modified Binary Search

**Problem Statement:**

An array is sorted but every element may be at most one position away from its correct sorted position. Find a target efficiently.

**Sample Input:**
```text
nums = [10,3,40,20,50,80,70]
target = 40
```

**Sample Output:**
```text
2
```

**Hint:**
- Check mid, mid-1 and mid+1.
- Eliminate three positions from future consideration.
- Adjust the search boundaries carefully.

## Q107. Find K Closest Elements

**Difficulty:** Medium  
**Pattern:** Binary Search / Sliding Window

**Problem Statement:**

Given a sorted array, return k elements closest to x. If two values have equal distance, prefer the smaller value.

**Sample Input:**
```text
arr = [1,2,3,4,5]
k = 4
x = 3
```

**Sample Output:**
```text
[1,2,3,4]
```

**Hint:**
- Binary search the starting position of a window of length k.
- Compare the elements immediately outside the window.
- Shrink the search space accordingly.

## Q108. Find Rotation Count

**Difficulty:** Medium  
**Pattern:** Binary Search / Minimum Element

**Problem Statement:**

Given a rotated sorted array with distinct elements, find how many positions it has been rotated.

**Sample Input:**
```text
nums = [15,18,2,3,6,12]
```

**Sample Output:**
```text
2
```

**Hint:**
- Find the minimum element.
- Its index is the number of rotations.
- Compare mid with high to identify the unsorted half.

## Q109. Find the Single Element in Sorted Array

**Difficulty:** Medium  
**Pattern:** Binary Search / Index Parity

**Problem Statement:**

Every element in a sorted array appears exactly twice except one element, which appears once. Find the single element in O(log n).

**Sample Input:**
```text
nums = [1,1,2,3,3,4,4,8,8]
```

**Sample Output:**
```text
2
```

**Hint:**
- Before the unique element, pairs start at even indices.
- After it, pairing alignment changes.
- Use index parity to decide which half contains the answer.

## Q110. Find Minimum in Rotated Sorted Array With Duplicates

**Difficulty:** Hard  
**Pattern:** Binary Search With Duplicates

**Problem Statement:**

Given a rotated sorted array containing duplicates, find the minimum value.

**Sample Input:**
```text
nums = [2,2,2,0,1]
```

**Sample Output:**
```text
0
```

**Hint:**
- Compare mid and high.
- When they are equal, decrement high because the comparison is inconclusive.
- Account for worst-case O(n).

## Q111. Daily Temperatures

**Difficulty:** Medium  
**Pattern:** Monotonic Decreasing Stack

**Problem Statement:**

Given daily temperatures, return how many days one must wait until a warmer temperature. Return zero if no warmer day exists.

**Sample Input:**
```text
temperatures = [73,74,75,71,69,72,76,73]
```

**Sample Output:**
```text
[1,1,4,2,1,1,0,0]
```

**Hint:**
- Maintain indices in a decreasing stack.
- When a warmer day appears, resolve all smaller temperatures.
- Difference between indices gives the waiting days.

## Q112. Largest Rectangle in Histogram

**Difficulty:** Hard  
**Pattern:** Monotonic Stack / Nearest Smaller Element

**Problem Statement:**

Given histogram bar heights, find the largest rectangular area that can be formed.

**Sample Input:**
```text
heights = [2,1,5,6,2,3]
```

**Sample Output:**
```text
10
```

**Hint:**
- Find nearest smaller bars on both sides.
- Width is the distance between boundaries minus one.
- Maintain an increasing stack of indices.
- Add a sentinel at the end to process remaining bars.

## Q113. Min Stack

**Difficulty:** Medium  
**Pattern:** Stack / Auxiliary Data Structure

**Problem Statement:**

Implement a stack that supports push, pop, top and getMin in O(1).

**Sample Input:**
```text
push(3)
push(5)
push(2)
getMin()
pop()
getMin()
```

**Sample Output:**
```text
2
3
```

**Hint:**
- Maintain a second stack of minimum values or store the minimum alongside every element.
- Handle duplicate minimum values correctly.

## Q114. Next Greater Element II

**Difficulty:** Medium  
**Pattern:** Circular Array / Monotonic Stack

**Problem Statement:**

Given a circular integer array, find the next greater element for each position. Return -1 if none exists.

**Sample Input:**
```text
nums = [1,2,1]
```

**Sample Output:**
```text
[2,-1,2]
```

**Hint:**
- Traverse the array twice.
- Use modulo n to simulate circular indexing.
- Maintain a monotonic stack of indices.

## Q115. Asteroid Collision

**Difficulty:** Medium  
**Pattern:** Stack Simulation

**Problem Statement:**

Asteroids move in a line. Positive values move right and negative values move left. When two asteroids collide, the smaller one explodes; equal sizes destroy both. Return the remaining asteroids.

**Sample Input:**
```text
asteroids = [5,10,-5]
```

**Sample Output:**
```text
[5,10]
```

**Hint:**
- A collision is possible only when the previous asteroid moves right and current asteroid moves left.
- Use a stack to simulate collisions.
- Handle equal sizes separately.

## Q116. Remove K Digits

**Difficulty:** Medium  
**Pattern:** Monotonic Increasing Stack / Greedy

**Problem Statement:**

Given a non-negative number as a string and integer k, remove k digits so that the remaining number is as small as possible.

**Sample Input:**
```text
num = "1432219"
k = 3
```

**Sample Output:**
```text
"1219"
```

**Hint:**
- Maintain an increasing stack of digits.
- Remove previous larger digits when a smaller digit arrives.
- Remove remaining digits from the end if k remains.
- Remove leading zeroes.

## Q117. Simplify Unix File Path

**Difficulty:** Medium  
**Pattern:** Stack / Path Normalisation

**Problem Statement:**

Given an absolute Unix path, simplify it by resolving `.` and `..` and removing redundant slashes.

**Sample Input:**
```text
path = "/home//foo/../bar/"
```

**Sample Output:**
```text
"/home/bar"
```

**Hint:**
- Split the path by slash.
- Ignore empty strings and dots.
- Pop a directory for `..` when possible.

## Q118. Implement Circular Queue

**Difficulty:** Medium  
**Pattern:** Array / Circular Indexing

**Problem Statement:**

Design a circular queue of fixed capacity with enqueue, dequeue, front, rear, isEmpty and isFull operations.

**Sample Input:**
```text
capacity = 3
enqueue(1)
enqueue(2)
enqueue(3)
dequeue()
enqueue(4)
rear()
```

**Sample Output:**
```text
4
```

**Hint:**
- Use front, rear and size variables.
- Update indices using modulo capacity.
- Distinguish empty from full using size or an extra slot.

## Q119. Implement Deque

**Difficulty:** Medium  
**Pattern:** Circular Array / Double-Ended Queue

**Problem Statement:**

Implement a fixed-capacity deque supporting insertion and deletion at both ends.

**Sample Input:**
```text
insertLast(1)
insertLast(2)
insertFront(3)
getFront()
getRear()
```

**Sample Output:**
```text
3
2
```

**Hint:**
- Use a circular array.
- Maintain front and rear indices.
- Wrap indices using modulo arithmetic.

## Q120. Sliding Window Maximum

**Difficulty:** Hard  
**Pattern:** Monotonic Deque

**Problem Statement:**

Return the maximum value for every contiguous subarray of size k.

**Sample Input:**
```text
nums = [1,3,-1,-3,5,3,6,7]
k = 3
```

**Sample Output:**
```text
[3,3,5,5,6,7]
```

**Hint:**
- Store indices, not just values.
- Remove expired indices.
- Keep deque values in decreasing order.

## Q121. Online Stock Span

**Difficulty:** Medium  
**Pattern:** Monotonic Stack

**Problem Statement:**

For each day's stock price, calculate the number of consecutive previous days with price less than or equal to today's price, including today.

**Sample Input:**
```text
prices = [100,80,60,70,60,75,85]
```

**Sample Output:**
```text
[1,1,1,2,1,4,6]
```

**Hint:**
- Maintain decreasing prices in a stack.
- Pop previous prices that are less than or equal to the current price.
- Calculate span using stored indices or aggregated spans.

## Q122. Decode String

**Difficulty:** Medium  
**Pattern:** Stack / Nested Expression Parsing

**Problem Statement:**

Decode strings encoded using the pattern `k[encoded_string]`, where the encoded string inside brackets repeats k times. Nested expressions are supported.

**Sample Input:**
```text
s = "3[a2[c]]"
```

**Sample Output:**
```text
"accaccacc"
```

**Hint:**
- Use stacks for previous strings and repetition counts.
- Accumulate numbers when reading digits.
- On closing bracket, repeat the current substring and append it to the previous string.

## Q123. Binary Tree Inorder Traversal

**Difficulty:** Easy  
**Pattern:** DFS / Recursion or Stack

**Problem Statement:**

Return the inorder traversal of a binary tree.

**Sample Input:**
```text
root = [1,null,2,3]
```

**Sample Output:**
```text
[1,3,2]
```

**Hint:**
- Traversal order is left, root, right.
- Implement recursively or with an explicit stack.

## Q124. Validate Binary Search Tree

**Difficulty:** Medium  
**Pattern:** Tree DFS / Range Validation

**Problem Statement:**

Determine whether a binary tree is a valid BST. Every left subtree value must be smaller than its node, and every right subtree value must be greater.

**Sample Input:**
```text
root = [2,1,3]
```

**Sample Output:**
```text
true
```

**Hint:**
- Do not only compare each node with its immediate children.
- Pass valid minimum and maximum bounds recursively.
- Use long bounds to handle integer extremes.

## Q125. Zigzag Level Order Traversal

**Difficulty:** Medium  
**Pattern:** BFS / Level Order

**Problem Statement:**

Return the binary tree level order traversal, alternating between left-to-right and right-to-left at each level.

**Sample Input:**
```text
root = [3,9,20,null,null,15,7]
```

**Sample Output:**
```text
[[3],[20,9],[15,7]]
```

**Hint:**
- Use BFS.
- Track the current level direction.
- Reverse the level output or insert values at opposite ends of a deque.

## Q126. Invert Binary Tree

**Difficulty:** Easy  
**Pattern:** Tree DFS / Recursive Swapping

**Problem Statement:**

Invert a binary tree by swapping left and right children at every node.

**Sample Input:**
```text
root = [4,2,7,1,3,6,9]
```

**Sample Output:**
```text
[4,7,2,9,6,3,1]
```

**Hint:**
- Base case is null.
- Swap left and right child references.
- Recursively invert both children.

## Q127. Binary Tree Right Side View

**Difficulty:** Medium  
**Pattern:** BFS / DFS

**Problem Statement:**

Return the values visible when viewing a binary tree from the right side.

**Sample Input:**
```text
root = [1,2,3,null,5,null,4]
```

**Sample Output:**
```text
[1,3,4]
```

**Hint:**
- BFS: take the last node at every level.
- DFS: visit right before left and record the first node at each depth.

## Q128. Path Sum

**Difficulty:** Easy  
**Pattern:** Tree DFS / Root-to-Leaf

**Problem Statement:**

Determine whether a binary tree has a root-to-leaf path whose node values sum to targetSum.

**Sample Input:**
```text
root = [5,4,8,11,null,13,4,7,2,null,null,null,1]
targetSum = 22
```

**Sample Output:**
```text
true
```

**Hint:**
- Subtract the current node value from the remaining target.
- Check only at leaf nodes.
- Explore both subtrees.

## Q129. Path Sum II

**Difficulty:** Medium  
**Pattern:** DFS / Backtracking

**Problem Statement:**

Return all root-to-leaf paths whose node values sum to targetSum.

**Sample Input:**
```text
root = [5,4,8,11,null,13,4,7,2,null,null,5,1]
targetSum = 22
```

**Sample Output:**
```text
[[5,4,11,2],[5,8,4,5]]
```

**Hint:**
- Maintain a current path.
- Add a node before exploring children.
- Remove it after returning from recursion.
- Save a copy when a valid leaf is reached.

## Q130. Construct Binary Tree From Preorder and Inorder

**Difficulty:** Medium  
**Pattern:** Divide and Conquer / HashMap

**Problem Statement:**

Given preorder and inorder traversals of a binary tree with unique values, construct the original binary tree.

**Sample Input:**
```text
preorder = [3,9,20,15,7]
inorder  = [9,3,15,20,7]
```

**Sample Output:**
```text
[3,9,20,null,null,15,7]
```

**Hint:**
- The first preorder element is the root.
- Find its position in inorder.
- Elements to its left form the left subtree.
- Use a HashMap to find positions efficiently.

## Q131. Serialize and Deserialize Binary Tree

**Difficulty:** Hard  
**Pattern:** BFS / Tree Encoding

**Problem Statement:**

Design algorithms to convert a binary tree into a string and reconstruct the exact tree from that string.

**Sample Input:**
```text
root = [1,2,3,null,null,4,5]
```

**Sample Output:**
```text
Deserializing(Serializing(root)) = original tree
```

**Hint:**
- Use BFS or preorder DFS.
- Include null markers.
- Preserve child positions and traversal order.

## Q132. Balanced Binary Tree

**Difficulty:** Easy  
**Pattern:** DFS / Bottom-Up Height

**Problem Statement:**

Check whether every node in a binary tree has left and right subtree heights differing by at most one.

**Sample Input:**
```text
root = [3,9,20,null,null,15,7]
```

**Sample Output:**
```text
true
```

**Hint:**
- Calculate heights bottom-up.
- Return -1 when an unbalanced subtree is found.
- Avoid repeated height calculations.

## Q133. Binary Tree Maximum Path Sum

**Difficulty:** Hard  
**Pattern:** DFS / Tree Dynamic Programming

**Problem Statement:**

Find the maximum sum of any non-empty path in a binary tree. The path may start and end at any nodes.

**Sample Input:**
```text
root = [-10,9,20,null,null,15,7]
```

**Sample Output:**
```text
42
```

**Hint:**
- For every node, calculate the maximum contribution from its left and right subtrees.
- A path through the node can include both sides.
- Return only one side's maximum contribution to the parent.
- Ignore negative contributions.

## Q134. Count Complete Tree Nodes

**Difficulty:** Medium  
**Pattern:** Binary Tree / Height Comparison

**Problem Statement:**

Given a complete binary tree, count the number of nodes more efficiently than visiting every node.

**Sample Input:**
```text
root = [1,2,3,4,5,6]
```

**Sample Output:**
```text
6
```

**Hint:**
- Compare the leftmost and rightmost heights.
- A perfect subtree has `2^h - 1` nodes.
- Recurse only when the subtree is not perfect.

## Q135. Symmetric Tree

**Difficulty:** Easy  
**Pattern:** Recursive Tree Comparison

**Problem Statement:**

Determine whether a binary tree is a mirror of itself around its centre.

**Sample Input:**
```text
root = [1,2,2,3,4,4,3]
```

**Sample Output:**
```text
true
```

**Hint:**
- Compare left subtree's left child with right subtree's right child.
- Compare left subtree's right child with right subtree's left child.

## Q136. Binary Tree Vertical Order Traversal

**Difficulty:** Hard  
**Pattern:** BFS / Coordinate Mapping / Sorting

**Problem Statement:**

Group tree nodes by their vertical column. For nodes sharing a position, order them by row and then value.

**Sample Input:**
```text
root = [3,9,20,null,null,15,7]
```

**Sample Output:**
```text
[[9],[3,15],[20],[7]]
```

**Hint:**
- Assign row and column coordinates.
- Left decreases column; right increases column.
- Use a sorted map for columns.
- Apply row and value ordering when positions overlap.

## Q137. Lowest Common Ancestor in BST

**Difficulty:** Medium  
**Pattern:** BST Property / Iterative Search

**Problem Statement:**

Given a BST and two existing nodes p and q, find their lowest common ancestor.

**Sample Input:**
```text
root = [6,2,8,0,4,7,9,3,5]
p = 2
q = 8
```

**Sample Output:**
```text
6
```

**Hint:**
- If both values are smaller, move left.
- If both values are greater, move right.
- Otherwise, the current node is the split point.

## Q138. Delete Node in BST

**Difficulty:** Medium  
**Pattern:** BST Deletion / Recursion

**Problem Statement:**

Given the root of a BST and a key, delete the node with that key while maintaining BST properties.

**Sample Input:**
```text
root = [5,3,6,2,4,null,7]
key = 3
```

**Sample Output:**
```text
[5,4,6,2,null,null,7]
```

**Hint:**
- Handle leaf nodes and one-child nodes directly.
- For two children, replace the node with its inorder successor or predecessor.
- Delete the replacement node from its original position.

## Q139. Convert Sorted Array to BST

**Difficulty:** Easy  
**Pattern:** Divide and Conquer / Balanced Tree

**Problem Statement:**

Given a sorted array, construct a height-balanced BST.

**Sample Input:**
```text
nums = [-10,-3,0,5,9]
```

**Sample Output:**
```text
[0,-3,9,-10,null,5]
```

**Hint:**
- Select the middle element as the root.
- Recursively construct left and right subtrees.
- Use index boundaries instead of copying arrays.

## Q140. Validate Preorder Serialization of Binary Tree

**Difficulty:** Medium  
**Pattern:** Stack / Slot Counting

**Problem Statement:**

Given a preorder serialization where null nodes are represented by `#`, determine whether it represents a valid binary tree.

**Sample Input:**
```text
"9,3,4,#,#,1,#,#,2,#,6,#,#"
```

**Sample Output:**
```text
true
```

**Hint:**
- A binary tree begins with one available slot.
- A non-null node consumes one slot and creates two.
- A null node only consumes one.
- Valid serialization must finish with exactly zero slots.

## Q141. BST Iterator

**Difficulty:** Medium  
**Pattern:** Stack / Controlled Inorder Traversal

**Problem Statement:**

Implement a BST iterator with `next()` and `hasNext()` methods. `next()` should return the next smallest element.

**Sample Input:**
```text
BST = [7,3,15,null,null,9,20]
next()
next()
hasNext()
next()
```

**Sample Output:**
```text
3
7
true
9
```

**Hint:**
- Push the entire left path onto a stack.
- Pop the next smallest node.
- Then push the left path of its right child.

## Q142. Recover Binary Search Tree

**Difficulty:** Hard  
**Pattern:** Inorder Traversal / Anomaly Detection

**Problem Statement:**

Two nodes in a BST have been swapped by mistake. Recover the tree without changing its structure.

**Sample Input:**
```text
root = [3,1,4,null,null,2]
```

**Sample Output:**
```text
[2,1,4,null,null,3]
```

**Hint:**
- Inorder traversal should produce sorted values.
- Find the two misplaced nodes by detecting inversions.
- Swap their values.

## Q143. Construct BST From Preorder

**Difficulty:** Medium  
**Pattern:** Recursion / Range Boundaries

**Problem Statement:**

Given the preorder traversal of a BST with unique values, construct the BST.

**Sample Input:**
```text
preorder = [8,5,1,7,10,12]
```

**Sample Output:**
```text
[8,5,10,1,7,null,12]
```

**Hint:**
- The first value is the root.
- Maintain valid minimum and maximum bounds.
- Consume values only when they belong in the current range.

## Q144. Find Floor and Ceil in BST

**Difficulty:** Medium  
**Pattern:** BST Search / Candidate Tracking

**Problem Statement:**

Given a BST and key x, find the largest value less than or equal to x (floor) and smallest value greater than or equal to x (ceil).

**Sample Input:**
```text
BST = [8,4,12,2,6,10,14]
x = 5
```

**Sample Output:**
```text
floor = 4
ceil = 6
```

**Hint:**
- When current value is smaller than x, update floor and move right.
- When current value is greater than x, update ceil and move left.
- Return exact match for both.

## Q145. Find Kth Largest in BST

**Difficulty:** Medium  
**Pattern:** Reverse Inorder Traversal

**Problem Statement:**

Given a BST and integer k, return the kth largest element.

**Sample Input:**
```text
root = [3,1,4,null,2]
k = 1
```

**Sample Output:**
```text
4
```

**Hint:**
- Reverse inorder traversal gives descending order.
- Visit right, root, left.
- Stop when the counter reaches k.

## Q146. Two Sum in BST

**Difficulty:** Easy  
**Pattern:** HashSet / Tree DFS

**Problem Statement:**

Given a BST and target k, determine whether there are two distinct nodes whose values sum to k.

**Sample Input:**
```text
root = [5,3,6,2,4,null,7]
k = 9
```

**Sample Output:**
```text
true
```

**Hint:**
- Traverse the tree.
- For every value, check whether its complement exists in a HashSet.
- Add the current value after checking.

## Q147. Inorder Successor in BST

**Difficulty:** Medium  
**Pattern:** BST Search / Candidate Tracking

**Problem Statement:**

Find the inorder successor of a given node in a BST: the node with the smallest value strictly greater than the target.

**Sample Input:**
```text
BST = [20,8,22,4,12,10,14]
target = 8
```

**Sample Output:**
```text
10
```

**Hint:**
- If a right subtree exists, find its minimum.
- Otherwise, search from the root while maintaining the next greater candidate.

## Q148. Range Sum of BST

**Difficulty:** Easy  
**Pattern:** BST Pruning / DFS

**Problem Statement:**

Given a BST and range [low, high], calculate the sum of all nodes whose values lie within that range.

**Sample Input:**
```text
root = [10,5,15,3,7,null,18]
low = 7
high = 15
```

**Sample Output:**
```text
32
```

**Hint:**
- Include the current value if it belongs to the range.
- If current value is below low, only search right.
- If above high, only search left.

## Q149. Assign Cookies

**Difficulty:** Easy  
**Pattern:** Greedy / Sorting / Two Pointers

**Problem Statement:**

Each child has a greed factor and each cookie has a size. A child is satisfied if the assigned cookie size is at least their greed factor. Maximise the number of satisfied children.

**Sample Input:**
```text
g = [1,2,3]
s = [1,1]
```

**Sample Output:**
```text
1
```

**Hint:**
- Sort greed factors and cookie sizes.
- Give the smallest sufficient cookie to the least greedy child.
- Use two pointers.

## Q150. Jump Game

**Difficulty:** Medium  
**Pattern:** Greedy / Reachability

**Problem Statement:**

Given an array where each element represents the maximum jump length, determine whether the last index can be reached from the first index.

**Sample Input:**
```text
nums = [2,3,1,1,4]
```

**Sample Output:**
```text
true
```

**Hint:**
- Maintain the farthest reachable index.
- If the current index exceeds it, the end is unreachable.
- Update reach after each valid index.

## Q151. Jump Game II

**Difficulty:** Medium  
**Pattern:** Greedy / Range Expansion

**Problem Statement:**

Find the minimum number of jumps required to reach the last index. Assume the last index is reachable.

**Sample Input:**
```text
nums = [2,3,1,1,4]
```

**Sample Output:**
```text
2
```

**Hint:**
- Track the current jump boundary.
- Track the farthest position reachable within the current range.
- Increase jump count when reaching the current boundary.

## Q152. Gas Station

**Difficulty:** Medium  
**Pattern:** Greedy / Total Balance

**Problem Statement:**

There are gas stations arranged in a circle. Given gas and cost arrays, return the starting station index from which a complete circuit is possible, or -1.

**Sample Input:**
```text
gas  = [1,2,3,4,5]
cost = [3,4,5,1,2]
```

**Sample Output:**
```text
3
```

**Hint:**
- If total gas is less than total cost, no solution exists.
- Maintain current tank.
- When tank becomes negative, reset the starting point to the next station.

## Q153. Non-overlapping Intervals

**Difficulty:** Medium  
**Pattern:** Greedy / Sorting by End Time

**Problem Statement:**

Given intervals, find the minimum number of intervals to remove so that the remaining intervals do not overlap.

**Sample Input:**
```text
intervals = [[1,2],[2,3],[3,4],[1,3]]
```

**Sample Output:**
```text
1
```

**Hint:**
- Sort by ending time.
- Keep the interval that finishes earliest.
- Remove intervals that overlap with the previously retained interval.

## Q154. Partition Labels

**Difficulty:** Medium  
**Pattern:** Greedy / Last Occurrence

**Problem Statement:**

Partition a string into as many parts as possible so that each character appears in at most one part. Return the lengths of the partitions.

**Sample Input:**
```text
s = "ababcbacadefegdehijhklij"
```

**Sample Output:**
```text
[9,7,8]
```

**Hint:**
- Record the last index of every character.
- Expand the current partition boundary as characters are encountered.
- Close a partition when the current index reaches its boundary.

## Q155. Minimum Number of Arrows to Burst Balloons

**Difficulty:** Medium  
**Pattern:** Greedy / Interval Intersection

**Problem Statement:**

Given balloon intervals, find the minimum number of vertical arrows needed to burst every balloon.

**Sample Input:**
```text
points = [[10,16],[2,8],[1,6],[7,12]]
```

**Sample Output:**
```text
2
```

**Hint:**
- Sort by interval end.
- Shoot an arrow at the earliest ending point.
- Reuse it for all intervals containing that point.

## Q156. Candy Distribution

**Difficulty:** Hard  
**Pattern:** Greedy / Two Passes

**Problem Statement:**

Children stand in a line with ratings. Each child must receive at least one candy. Children with a higher rating than an adjacent child must receive more candies. Find the minimum total.

**Sample Input:**
```text
ratings = [1,0,2]
```

**Sample Output:**
```text
5
```

**Hint:**
- First pass left to right handles increasing ratings.
- Second pass right to left handles decreasing ratings.
- Use the maximum of both requirements for each child.

## Q157. Minimum Number of Coins

**Difficulty:** Medium  
**Pattern:** Greedy / Coin Denominations

**Problem Statement:**

Given a set of coin denominations and an amount, find the minimum number of coins required. Assume the denominations form a canonical coin system where greedy is optimal.

**Sample Input:**
```text
coins = [1,5,10,25]
amount = 30
```

**Sample Output:**
```text
2
```

**Hint:**
- Sort denominations in descending order.
- Select as many largest coins as possible.
- Note: greedy does not work for arbitrary denominations.

## Q158. Fractional Knapsack

**Difficulty:** Medium  
**Pattern:** Greedy / Value-to-Weight Ratio

**Problem Statement:**

Given items with weights and values and a knapsack capacity, maximise total value. Fractions of items are allowed.

**Sample Input:**
```text
weights = [10,20,30]
values = [60,100,120]
capacity = 50
```

**Sample Output:**
```text
240.0
```

**Hint:**
- Calculate value / weight for each item.
- Sort by descending ratio.
- Take full items while possible, then a fraction of the next item.

## Q159. Job Sequencing With Deadlines

**Difficulty:** Medium  
**Pattern:** Greedy / Sorting by Profit

**Problem Statement:**

Each job has a deadline and profit. Every job takes one unit of time. Schedule jobs to maximise total profit without missing deadlines.

**Sample Input:**
```text
jobs = [
 [1,2,100],
 [2,1,19],
 [3,2,27],
 [4,1,25],
 [5,3,15]
]
```

**Sample Output:**
```text
jobsCompleted = 3
maximumProfit = 142
```

**Hint:**
- Sort jobs by descending profit.
- Place each job in the latest available slot before its deadline.
- Use a boolean array or disjoint-set optimisation.

## Q160. Meeting Rooms II

**Difficulty:** Medium  
**Pattern:** Greedy / Min Heap

**Problem Statement:**

Given meeting intervals, find the minimum number of conference rooms required.

**Sample Input:**
```text
intervals = [[0,30],[5,10],[15,20]]
```

**Sample Output:**
```text
2
```

**Hint:**
- Sort meetings by start time.
- Maintain meeting end times in a min-heap.
- Remove completed meetings before assigning a new room.

## Q161. Maximum Units on a Truck

**Difficulty:** Easy  
**Pattern:** Greedy / Sorting by Units

**Problem Statement:**

Given box types with number of boxes and units per box, maximise units loaded onto a truck with a box capacity.

**Sample Input:**
```text
boxTypes = [[1,3],[2,2],[3,1]]
truckSize = 4
```

**Sample Output:**
```text
8
```

**Hint:**
- Sort by units per box descending.
- Take as many high-value boxes as possible.
- Stop when truck capacity is full.

## Q162. Lemonade Change

**Difficulty:** Easy  
**Pattern:** Greedy / State Tracking

**Problem Statement:**

Customers pay using 5, 10 or 20 dollar bills. Each lemonade costs 5 dollars. Determine whether you can provide correct change to every customer.

**Sample Input:**
```text
bills = [5,5,5,10,20]
```

**Sample Output:**
```text
true
```

**Hint:**
- Track counts of 5 and 10 dollar bills.
- For a 20 dollar bill, prefer giving one 10 and one 5.
- Otherwise give three 5 dollar bills.

## Q163. Merge K Sorted Lists

**Difficulty:** Hard  
**Pattern:** Min Heap / Linked List

**Problem Statement:**

Given k sorted linked lists, merge them into one sorted linked list.

**Sample Input:**
```text
[
  1 -> 4 -> 5,
  1 -> 3 -> 4,
  2 -> 6
]
```

**Sample Output:**
```text
1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6
```

**Hint:**
- Insert the head of every non-empty list into a min-heap.
- Extract the smallest node.
- Insert its next node.
- Continue until the heap is empty.

## Q164. Connect Ropes With Minimum Cost

**Difficulty:** Medium  
**Pattern:** Min Heap / Greedy

**Problem Statement:**

Given rope lengths, connect all ropes into one rope. The cost of joining two ropes is their combined length. Minimise total cost.

**Sample Input:**
```text
ropes = [4,3,2,6]
```

**Sample Output:**
```text
29
```

**Hint:**
- Insert all lengths into a min-heap.
- Repeatedly extract the two smallest ropes.
- Add their sum to the total and insert the combined rope.

## Q165. K Closest Points to Origin

**Difficulty:** Medium  
**Pattern:** Max Heap / Distance Comparison

**Problem Statement:**

Given points on a 2D plane, return the k points closest to the origin.

**Sample Input:**
```text
points = [[1,3],[-2,2]]
k = 1
```

**Sample Output:**
```text
[[-2,2]]
```

**Hint:**
- Compare squared distances to avoid square roots.
- Maintain a max-heap of size k.
- Remove the farthest point when size exceeds k.

## Q166. Kth Smallest Element in Sorted Matrix

**Difficulty:** Medium  
**Pattern:** Min Heap / Multiway Merge

**Problem Statement:**

Given an n x n matrix where rows and columns are sorted, find the kth smallest element.

**Sample Input:**
```text
matrix = [
 [1,5,9],
 [10,11,13],
 [12,13,15]
]
k = 8
```

**Sample Output:**
```text
13
```

**Hint:**
- Insert the first element of every row into a min-heap.
- Extract the smallest and insert its next element from the same row.
- Repeat k times.

## Q167. Find Median From Data Stream

**Difficulty:** Hard  
**Pattern:** Two Heaps / Dynamic Ordering

**Problem Statement:**

Design a structure that continuously receives integers and returns the median after each insertion.

**Sample Input:**
```text
add(5)
add(15)
add(1)
add(3)
```

**Sample Output:**
```text
5
10
5
4
```

**Hint:**
- Maintain lower and upper halves.
- Lower half uses max-heap.
- Upper half uses min-heap.
- Keep their sizes balanced.

## Q168. Task Scheduler

**Difficulty:** Medium  
**Pattern:** Greedy / Max Heap / Frequency Counting

**Problem Statement:**

Given tasks represented by uppercase characters and a cooldown interval n, calculate the minimum time required to execute all tasks.

**Sample Input:**
```text
tasks = ["A","A","A","B","B","B"]
n = 2
```

**Sample Output:**
```text
8
```

**Hint:**
- Count task frequencies.
- Schedule the most frequent tasks first.
- Consider idle slots created by cooldown.
- A max-heap can simulate execution.

## Q169. Top K Frequent Elements

**Difficulty:** Medium  
**Pattern:** Min Heap / Frequency Map

**Problem Statement:**

Find the k most frequent numbers in an integer array.

**Sample Input:**
```text
nums = [1,1,1,2,2,3]
k = 2
```

**Sample Output:**
```text
[1,2]
```

**Hint:**
- Use HashMap to count.
- Use a min-heap limited to k elements.
- Consider bucket sort for O(n) average time.

## Q170. Find K Pairs With Smallest Sums

**Difficulty:** Hard  
**Pattern:** Min Heap / Multiway Merge

**Problem Statement:**

Given two sorted arrays, return the k pairs with the smallest sums.

**Sample Input:**
```text
nums1 = [1,7,11]
nums2 = [2,4,6]
k = 3
```

**Sample Output:**
```text
[[1,2],[1,4],[1,6]]
```

**Hint:**
- Begin with pairs using the smallest element of the first array.
- Maintain candidate pairs in a min-heap.
- Expand neighbours without generating every possible pair.

## Q171. Sort a Nearly Sorted Array

**Difficulty:** Medium  
**Pattern:** Min Heap / K-Sorted Array

**Problem Statement:**

Every element in an array is at most k positions away from its sorted position. Sort the array efficiently.

**Sample Input:**
```text
nums = [6,5,3,2,8,10,9]
k = 3
```

**Sample Output:**
```text
[2,3,5,6,8,9,10]
```

**Hint:**
- Maintain a min-heap of size k+1.
- Extract the smallest element and insert the next array value.
- Each extracted element belongs in the next sorted position.

## Q172. Find Kth Largest Element Using Quickselect

**Difficulty:** Medium  
**Pattern:** Quickselect / Partition

**Problem Statement:**

Find the kth largest element in an unsorted array without fully sorting it.

**Sample Input:**
```text
nums = [3,2,1,5,6,4]
k = 2
```

**Sample Output:**
```text
5
```

**Hint:**
- Use partition logic similar to quicksort.
- Position the pivot at its final sorted index.
- Search only the relevant partition.
- Expected time complexity is O(n).

## Q173. Last Stone Weight

**Difficulty:** Easy  
**Pattern:** Max Heap / Simulation

**Problem Statement:**

Repeatedly take the two heaviest stones. If their weights differ, replace them with the difference. Return the final remaining weight, or zero.

**Sample Input:**
```text
stones = [2,7,4,1,8,1]
```

**Sample Output:**
```text
1
```

**Hint:**
- Use a max-heap.
- Extract the two largest values.
- Insert their positive difference when they are unequal.

## Q174. Kth Smallest Element in an Array

**Difficulty:** Medium  
**Pattern:** Max Heap / Quickselect

**Problem Statement:**

Find the kth smallest element in an unsorted array.

**Sample Input:**
```text
nums = [7,10,4,3,20,15]
k = 3
```

**Sample Output:**
```text
7
```

**Hint:**
- Maintain a max-heap containing the smallest k elements.
- The root is the kth smallest.
- Alternatively, use Quickselect.

## Q175. Find the Kth Largest in a Stream

**Difficulty:** Medium  
**Pattern:** Min Heap / Online Processing

**Problem Statement:**

Design a class that receives a stream of integers and returns the kth largest element after each insertion.

**Sample Input:**
```text
k = 3
initial = [4,5,8,2]
add(3)
add(5)
add(10)
```

**Sample Output:**
```text
4
5
5
```

**Hint:**
- Keep a min-heap of at most k elements.
- The root is the kth largest among values seen so far.
- Handle initial input containing fewer than k elements.

## Q176. Permutations of an Array

**Difficulty:** Medium  
**Pattern:** Recursion / Backtracking

**Problem Statement:**

Given an array of distinct integers, return all possible permutations.

**Sample Input:**
```text
nums = [1,2,3]
```

**Sample Output:**
```text
[
 [1,2,3],
 [1,3,2],
 [2,1,3],
 [2,3,1],
 [3,1,2],
 [3,2,1]
]
```

**Hint:**
- Choose an unused element at every level.
- Maintain the current permutation.
- Backtrack by removing the last choice.
- A boolean array can track used elements.

## Q177. Generate Parentheses

**Difficulty:** Medium  
**Pattern:** Recursion / Backtracking

**Problem Statement:**

Given n pairs of parentheses, generate every valid combination.

**Sample Input:**
```text
n = 3
```

**Sample Output:**
```text
["((()))","(()())","(())()","()(())","()()()"]
```

**Hint:**
- Track opening and closing counts.
- Add an opening bracket while openings are less than n.
- Add a closing bracket only when closing count is smaller than opening count.

## Q178. Combination Sum

**Difficulty:** Medium  
**Pattern:** Backtracking / Reusable Choices

**Problem Statement:**

Given distinct positive candidates and a target, return all combinations whose sum equals target. A candidate may be used multiple times.

**Sample Input:**
```text
candidates = [2,3,6,7]
target = 7
```

**Sample Output:**
```text
[[2,2,3],[7]]
```

**Hint:**
- Choose a candidate and recurse with the remaining target.
- Pass the same index when reuse is allowed.
- Backtrack when the target becomes negative.

## Q179. Combination Sum II

**Difficulty:** Medium  
**Pattern:** Backtracking / Sorting / Duplicate Skipping

**Problem Statement:**

Given candidates that may contain duplicates, find unique combinations that sum to target. Each element may be used only once.

**Sample Input:**
```text
candidates = [10,1,2,7,6,1,5]
target = 8
```

**Sample Output:**
```text
[[1,1,6],[1,2,5],[1,7],[2,6]]
```

**Hint:**
- Sort the candidates.
- Move to the next index after selecting an element.
- Skip duplicate candidates at the same recursion level.

## Q180. Subsets II

**Difficulty:** Medium  
**Pattern:** Backtracking / Duplicate Handling

**Problem Statement:**

Given an array containing duplicates, return all unique subsets.

**Sample Input:**
```text
nums = [1,2,2]
```

**Sample Output:**
```text
[[],[1],[1,2],[1,2,2],[2],[2,2]]
```

**Hint:**
- Sort the array.
- Include or exclude each element.
- Skip duplicates at the same recursion depth.

## Q181. Word Search

**Difficulty:** Medium  
**Pattern:** DFS / Backtracking / Matrix

**Problem Statement:**

Given a character grid and a word, determine whether the word exists in the grid. Adjacent horizontal or vertical cells may be used, but a cell cannot be reused.

**Sample Input:**
```text
board = [
 ["A","B","C","E"],
 ["S","F","C","S"],
 ["A","D","E","E"]
]
word = "ABCCED"
```

**Sample Output:**
```text
true
```

**Hint:**
- Start DFS from cells matching the first character.
- Explore four directions.
- Mark the current cell as visited.
- Restore it during backtracking.

## Q182. N-Queens

**Difficulty:** Hard  
**Pattern:** Backtracking / Constraint Checking

**Problem Statement:**

Place n queens on an n x n chessboard so that no two queens attack each other. Return all valid board configurations.

**Sample Input:**
```text
n = 4
```

**Sample Output:**
```text
2 valid configurations
```

**Hint:**
- Place one queen per row.
- Track occupied columns.
- Track diagonals using `row - col` and `row + col`.
- Backtrack when a position is unsafe.

## Q183. Letter Combinations of Phone Number

**Difficulty:** Medium  
**Pattern:** Recursion / Cartesian Product

**Problem Statement:**

Given a string containing digits 2–9, return all possible letter combinations based on a telephone keypad.

**Sample Input:**
```text
digits = "23"
```

**Sample Output:**
```text
["ad","ae","af","bd","be","bf","cd","ce","cf"]
```

**Hint:**
- Maintain a digit-to-character mapping.
- At each recursion level, select one letter for the current digit.
- Move to the next digit.

## Q184. Palindrome Partitioning

**Difficulty:** Medium  
**Pattern:** Backtracking / String Partitioning

**Problem Statement:**

Partition a string into substrings such that every substring is a palindrome. Return all possible valid partitions.

**Sample Input:**
```text
s = "aab"
```

**Sample Output:**
```text
[["a","a","b"],["aa","b"]]
```

**Hint:**
- Try every possible ending position.
- Check whether the selected substring is a palindrome.
- Recurse only when it is valid.

## Q185. Rat in a Maze

**Difficulty:** Medium  
**Pattern:** DFS / Backtracking / Matrix

**Problem Statement:**

Given a binary matrix, find all paths from the top-left cell to the bottom-right cell. A cell containing zero is blocked.

**Sample Input:**
```text
maze = [
 [1,0,0,0],
 [1,1,0,1],
 [1,1,0,0],
 [0,1,1,1]
]
```

**Sample Output:**
```text
["DDRDRR","DRDDRR"]
```

**Hint:**
- Explore valid directions.
- Maintain a visited matrix to prevent cycles.
- Backtrack after exploring a path.
- Check boundaries and blocked cells.

## Q186. Tower of Hanoi

**Difficulty:** Easy  
**Pattern:** Recursion / Divide and Conquer

**Problem Statement:**

Move n disks from source to destination using an auxiliary rod. Only one disk may be moved at a time, and a larger disk cannot be placed on a smaller disk.

**Sample Input:**
```text
n = 2
source = A
auxiliary = B
destination = C
```

**Sample Output:**
```text
Move disk 1 from A to B
Move disk 2 from A to C
Move disk 1 from B to C
```

**Hint:**
- Move n-1 disks to auxiliary.
- Move the largest disk to destination.
- Move n-1 disks from auxiliary to destination.

## Q187. Power of a Number

**Difficulty:** Easy  
**Pattern:** Recursion / Fast Exponentiation

**Problem Statement:**

Implement x raised to the power n without using built-in power functions.

**Sample Input:**
```text
x = 2.0
n = 10
```

**Sample Output:**
```text
1024.0
```

**Hint:**
- If n is even, calculate the half power and square it.
- If n is odd, multiply by x.
- Handle negative exponents and Integer.MIN_VALUE carefully.

## Q188. Generate All Binary Strings of Length N

**Difficulty:** Easy  
**Pattern:** Recursion / Decision Tree

**Problem Statement:**

Generate all binary strings of length n.

**Sample Input:**
```text
n = 2
```

**Sample Output:**
```text
00
01
10
11
```

**Hint:**
- At each position, choose zero or one.
- Recurse until the required length is reached.
- The total number of outputs is 2^n.

## Q189. Permutations With Duplicates

**Difficulty:** Medium  
**Pattern:** Backtracking / Sorting / Duplicate Handling

**Problem Statement:**

Given an array that may contain duplicate integers, return all unique permutations.

**Sample Input:**
```text
nums = [1,1,2]
```

**Sample Output:**
```text
[[1,1,2],[1,2,1],[2,1,1]]
```

**Hint:**
- Sort the input.
- Use a boolean visited array.
- Skip a duplicate when its previous equal element has not been used in the current path.

## Q190. Sudoku Solver

**Difficulty:** Hard  
**Pattern:** Backtracking / Constraint Validation

**Problem Statement:**

Solve a partially completed 9 x 9 Sudoku board. Empty cells are represented by dots. Every row, column and 3 x 3 box must contain digits 1–9 exactly once.

**Sample Input:**
```text
board = partially filled 9x9 Sudoku grid
```

**Sample Output:**
```text
A valid completed Sudoku board
```

**Hint:**
- Find an empty cell.
- Try digits 1–9.
- Validate row, column and box constraints.
- Recurse and undo invalid choices.

---

# PART 2 — MIXED INTERVIEW CHALLENGES

These final ten problems are deliberately mixed. They test whether you can recognise patterns without being told which pattern to use.

## Q191. Trapping Rain Water

**Difficulty:** Hard  
**Pattern:** Two Pointers / Prefix Maximum / Monotonic Stack

**Problem Statement:**

Given an array representing elevation heights, calculate how much rainwater can be trapped after raining.

**Sample Input:**
```text
height = [0,1,0,2,1,0,1,3,2,1,2,1]
```

**Sample Output:**
```text
6
```

**Hint:**
- Water at an index depends on maximum height on its left and right.
- Use prefix/suffix maxima or two pointers.
- In the two-pointer approach, process the side with the smaller maximum.

## Q192. Find All Pairs With Given Sum

**Difficulty:** Easy  
**Pattern:** HashMap / Complement

**Problem Statement:**

Given an integer array and target, return all unique pairs whose sum equals the target.

**Sample Input:**
```text
nums = [1,5,7,-1,5]
target = 6
```

**Sample Output:**
```text
[[1,5],[7,-1]]
```

**Hint:**
- Store visited values in a frequency map.
- Look for the complement.
- Normalise pairs and avoid duplicate outputs.

## Q193. Maximum Sum Circular Subarray

**Difficulty:** Medium  
**Pattern:** Kadane's Algorithm / Circular Array

**Problem Statement:**

Find the maximum sum of a non-empty circular subarray. The subarray may wrap from the end to the beginning.

**Sample Input:**
```text
nums = [5,-3,5]
```

**Sample Output:**
```text
10
```

**Hint:**
- Calculate normal maximum subarray sum.
- Calculate minimum subarray sum.
- Circular maximum is total sum minus minimum subarray sum.
- Handle the all-negative case separately.

## Q194. Minimum Number of Bracket Reversals

**Difficulty:** Medium  
**Pattern:** Stack / Greedy Counting

**Problem Statement:**

Given a string containing only opening and closing curly braces, find the minimum number of reversals required to make it balanced. Return -1 if the string length is odd.

**Sample Input:**
```text
s = "}}{{"
```

**Sample Output:**
```text
2
```

**Hint:**
- Cancel every valid `{}` pair.
- Count unmatched opening and closing braces.
- Each pair of unmatched identical-direction braces needs one reversal.

## Q195. Find the Minimum in a Bitonic Array

**Difficulty:** Medium  
**Pattern:** Binary Search / Peak Structure

**Problem Statement:**

A bitonic array first strictly increases and then strictly decreases. Find its maximum element.

**Sample Input:**
```text
nums = [1,3,8,12,9,5,2]
```

**Sample Output:**
```text
12
```

**Hint:**
- Compare mid with mid+1.
- If mid is smaller, move right.
- Otherwise move left, including mid.
- The peak is the maximum.

## Q196. Word Break

**Difficulty:** Medium  
**Pattern:** Dynamic Programming / HashSet

**Problem Statement:**

Given a string and a dictionary of words, determine whether the string can be segmented into one or more dictionary words.

**Sample Input:**
```text
s = "leetcode"
wordDict = ["leet","code"]
```

**Sample Output:**
```text
true
```

**Hint:**
- Use a boolean DP array.
- `dp[i]` indicates whether the prefix ending at i can be segmented.
- Check previous valid boundaries and dictionary membership.

## Q197. Find Median of Two Sorted Arrays

**Difficulty:** Hard  
**Pattern:** Binary Search / Partition

**Problem Statement:**

Given two sorted arrays, find their combined median in logarithmic time.

**Sample Input:**
```text
nums1 = [1,2]
nums2 = [3,4]
```

**Sample Output:**
```text
2.5
```

**Hint:**
- Binary search the smaller array.
- Ensure the left partition contains half the total elements.
- Compare the maximum left values and minimum right values.

## Q198. Longest Increasing Subsequence

**Difficulty:** Medium  
**Pattern:** Dynamic Programming / Binary Search

**Problem Statement:**

Given an integer array, return the length of its longest strictly increasing subsequence. Elements need not be contiguous.

**Sample Input:**
```text
nums = [10,9,2,5,3,7,101,18]
```

**Sample Output:**
```text
4
```

**Hint:**
- DP approach: calculate the best subsequence ending at every index.
- Optimised approach: maintain a tails array.
- Use binary search to replace the first element greater than or equal to the current value.

## Q199. Find the Shortest Path in an Unweighted Graph

**Difficulty:** Medium  
**Pattern:** BFS / Graph Traversal

**Problem Statement:**

Given an undirected unweighted graph, source node and destination node, find the shortest distance between them. Return -1 if unreachable.

**Sample Input:**
```text
vertices = 5
edges = [[0,1],[0,2],[1,3],[2,3],[3,4]]
source = 0
destination = 4
```

**Sample Output:**
```text
3
```

**Hint:**
- Use BFS because all edges have equal weight.
- Maintain a visited array and distance array.
- Mark nodes visited when enqueued, not when dequeued.

## Q200. LRU Cache With O(1) Operations

**Difficulty:** Hard  
**Pattern:** HashMap + Doubly Linked List / Design

**Problem Statement:**

Design an LRU cache with a given capacity. Implement get and put operations in O(1) average time.

When capacity is exceeded, remove the least recently used entry.

**Sample Input:**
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

**Sample Output:**
```text
1
-1
-1
3
4
```

**Hint:**
- Use HashMap for key-to-node mapping.
- Use a doubly linked list for usage ordering.
- Most recently used goes near the head.
- Least recently used goes near the tail.
- Implement detach and insert operations in O(1).

---

# FINAL REVISION — PATTERN RECOGNITION CHEAT SHEET

Use this section after completing the 200 problems.

## 1. Arrays and Basic Patterns

| Problem Clue | Pattern to Consider |
|---|---|
| Find pair with target sum | HashMap / Two Pointers |
| Move elements without extra array | Two Pointers |
| Maximum contiguous sum | Kadane's Algorithm |
| Rotate array | Reversal |
| Repeated elements | HashSet / Frequency Map |
| Product excluding current index | Prefix + Suffix |
| Sorted array manipulation | Binary Search / Two Pointers |
| Subarray sum equals k | Prefix Sum + HashMap |
| Circular maximum subarray | Kadane's + Total Sum |

## 2. Sorting Patterns

| Problem Clue | Pattern |
|---|---|
| Divide and merge | Merge Sort |
| Partition around pivot | Quick Sort |
| Sort 0, 1, 2 | Dutch National Flag |
| Intervals overlap | Sort by start/end |
| Nearly sorted array | Min Heap |
| Kth smallest/largest | Heap / Quickselect |
| Sort by frequency | HashMap + Heap |
| Jobs by profit | Greedy Sorting |

## 3. Hashing Patterns

| Problem Clue | Pattern |
|---|---|
| Find complement | HashMap |
| Find duplicates | HashSet |
| Frequency counting | HashMap |
| Group anagrams | Frequency signature |
| Longest consecutive sequence | HashSet |
| Subarray sum equals k | Prefix Sum + HashMap |
| LRU Cache | HashMap + Doubly Linked List |
| Character occurrence | Frequency Array / HashMap |

## 4. String Patterns

| Problem Clue | Pattern |
|---|---|
| Palindrome check | Two Pointers |
| Longest palindrome substring | Expand Around Center |
| Anagram | Frequency Array |
| Reverse words | Two Pointers / String Manipulation |
| Longest unique substring | Sliding Window |
| Minimum window containing characters | Variable Sliding Window |
| Nested expression | Stack |
| Word dictionary matching | Trie / HashSet / DP |

## 5. Linked List Patterns

| Problem Clue | Pattern |
|---|---|
| Reverse complete list | Three Pointers |
| Reverse between positions | Head Insertion |
| Find middle | Slow/Fast Pointers |
| Detect cycle | Floyd's Algorithm |
| Find intersection | Pointer Switching |
| Check palindrome | Middle + Reverse + Compare |
| Reorder list | Middle + Reverse + Merge |
| Swap adjacent nodes | Pointer Rewiring |
| Reverse every k nodes | Group Reversal |
| Merge sorted lists | Dummy Node / Two Pointers |
| Merge k sorted lists | Min Heap |
| Remove nth node from end | Two Pointers + Dummy |
| LRU cache | HashMap + Doubly Linked List |

## 6. Sliding Window Patterns

| Problem Clue | Pattern |
|---|---|
| Fixed size subarray | Fixed Window |
| Longest valid substring | Variable Window |
| Maximum sum of k elements | Fixed Window |
| At most k distinct | Variable Window + HashMap |
| Exactly k distinct | AtMost(k) - AtMost(k-1) |
| Minimum window containing target | Frequency Map |
| Maximum in every window | Monotonic Deque |
| At most k replacements | Frequency + Sliding Window |
| Product less than k | Variable Window |

## 7. Binary Search Patterns

| Problem Clue | Pattern |
|---|---|
| Find element in sorted array | Standard Binary Search |
| First occurrence | Lower Bound |
| Last occurrence | Upper Bound |
| Rotated sorted array | Modified Binary Search |
| Minimum in rotated array | Binary Search |
| Square root | Binary Search on Answer |
| Minimum feasible capacity | Binary Search on Answer |
| Allocate pages | Binary Search + Greedy Feasibility |
| Koko eating bananas | Binary Search on Answer |
| Median of two sorted arrays | Partition Binary Search |
| Peak element | Binary Search on Slope |

## 8. Stack and Queue Patterns

| Problem Clue | Pattern |
|---|---|
| Matching brackets | Stack |
| Next greater element | Monotonic Stack |
| Previous smaller element | Monotonic Stack |
| Histogram rectangle | Monotonic Stack |
| Daily temperatures | Monotonic Stack |
| Maximum in sliding window | Deque |
| Expression evaluation | Stack |
| Queue using stacks | Two Stacks |
| Stack using queues | Queue Rotation |
| Circular queue | Modulo Indexing |
| LRU | HashMap + Doubly Linked List |

## 9. Binary Tree Patterns

| Problem Clue | Pattern |
|---|---|
| Visit every node | DFS |
| Level-wise traversal | BFS |
| Height / Depth | DFS |
| Diameter | Height + Global Maximum |
| Balanced tree | Bottom-Up DFS |
| Root-to-leaf path | DFS |
| All valid paths | Backtracking |
| Lowest common ancestor | Recursive DFS |
| Maximum path sum | Tree DP |
| Vertical traversal | Coordinates + BFS |
| Serialize tree | BFS / DFS |

## 10. Binary Search Tree Patterns

| Problem Clue | Pattern |
|---|---|
| Sorted traversal | Inorder |
| Kth smallest | Inorder + Counter |
| Kth largest | Reverse Inorder |
| Search | BST Property |
| Insert | BST Traversal |
| Delete | Inorder Successor |
| Validate BST | Min/Max Range |
| Lowest common ancestor | BST Split Point |
| Floor and ceil | Candidate Tracking |
| Inorder successor | Right Minimum / Ancestor |

## 11. Greedy Patterns

| Problem Clue | Pattern |
|---|---|
| Maximum non-overlapping activities | Sort by End Time |
| Minimum platforms | Two Sorted Arrays |
| Maximum profit jobs | Sort by Profit |
| Jump reachability | Farthest Reach |
| Minimum jumps | Range Expansion |
| Gas station circuit | Total Balance |
| Fractional knapsack | Value / Weight Ratio |
| Meeting rooms | Min Heap |
| Intervals removal | Sort by End Time |
| Cookie assignment | Two Pointers |
| Candy distribution | Two Passes |

## 12. Heap Patterns

| Problem Clue | Pattern |
|---|---|
| K largest elements | Min Heap |
| K smallest elements | Max Heap |
| Top K frequent | HashMap + Heap |
| Merge K sorted lists | Min Heap |
| Median stream | Two Heaps |
| Connect ropes | Min Heap |
| Closest points | Max Heap |
| Task scheduling | Max Heap |
| K sorted array | Min Heap |
| K pairs smallest sum | Min Heap |

## 13. Recursion and Backtracking Patterns

| Problem Clue | Pattern |
|---|---|
| All subsets | Include / Exclude |
| All permutations | Used Array |
| Combinations | Start Index |
| Combination sum | Reusable Choices |
| Unique combinations | Sorting + Duplicate Skip |
| Generate parentheses | Open / Close Constraints |
| Word search | DFS + Visited |
| N-Queens | Constraint Tracking |
| Sudoku | Backtracking |
| Palindrome partition | Partition + Validation |
| Tower of Hanoi | Divide and Conquer |

---

# JAVA 17 IMPLEMENTATION CHECKLIST

For every problem, practise these Java concepts:

- Arrays and ArrayList
- HashMap, HashSet and LinkedHashMap
- ArrayDeque instead of legacy Stack
- PriorityQueue with custom Comparator
- Comparable vs Comparator
- Custom ListNode and TreeNode classes
- StringBuilder for string manipulation
- Sorting with `Arrays.sort()` and custom comparators
- Recursion and helper methods
- Integer overflow and boundary conditions
- Null handling and edge cases
- Time and space complexity analysis

## Interview Coding Standards

For every problem, be prepared to explain:

1. What is the brute-force solution?
2. What is the bottleneck in the brute-force solution?
3. Which pattern optimises it?
4. Why does the chosen pattern work?
5. What is the time complexity?
6. What is the auxiliary space complexity?
7. What happens for empty input, one element, duplicates and negative values?
8. Can the solution be optimised further?

## Suggested Practice Strategy

| Phase | Problems | Focus |
|---|---:|---|
| Phase 1 | 1–50 | Build fundamentals and recognise common patterns |
| Phase 2 | 51–100 | Intermediate problems and optimisation |
| Phase 3 | 101–150 | Binary search, stacks, trees and BST |
| Phase 4 | 151–190 | Greedy, heaps and recursion |
| Phase 5 | 191–200 | Mixed interview simulation |

**Suggested daily target:** 8–10 problems, with at least 2 problems solved without looking at hints.

**Important:** Do not just memorise solutions. Be able to explain the intuition, write the code from scratch and dry-run it.

**Final goal:** Be comfortable solving a new Easy problem in 10–15 minutes and a Medium problem in 20–30 minutes, while communicating your approach clearly.