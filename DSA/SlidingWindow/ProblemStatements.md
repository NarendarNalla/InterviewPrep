# Sliding Window – Complete DSA Roadmap (Java 17)

**Goal:** Master all important Sliding Window patterns for Java Developer / SDE interviews (4–6 YOE).

**Total Problems:** 50  
**Language:** Java 17  
**Difficulty:** Easy, Medium, Hard

---

# Table of Contents

1. [Sliding Window Pattern Classification](#1-sliding-window-pattern-classification)
2. [Fixed Size Sliding Window](#2-fixed-size-sliding-window)
3. [Variable Size – Longest Window](#3-variable-size--longest-window)
4. [Variable Size – Minimum Window](#4-variable-size--minimum-window)
5. [HashMap / HashSet + Sliding Window](#5-hashmap--hashset--sliding-window)
6. [Sliding Window + Monotonic Deque](#6-sliding-window--monotonic-deque)
7. [Binary Search + Sliding Window](#7-binary-search--sliding-window)
8. [Advanced Sliding Window](#8-advanced-sliding-window)
9. [Java 17 Templates](#9-java-17-templates)
10. [Interview Priority Problems](#10-interview-priority-problems)
11. [How to Identify Sliding Window](#11-how-to-identify-sliding-window)
12. [Recommended Learning Order](#12-recommended-learning-order)
13. [Important Interview Concepts](#13-important-interview-concepts)

---

# 1. Sliding Window Pattern Classification

Sliding Window is primarily divided into the following patterns:

## Pattern 1: Fixed Size Window

- Window size remains constant (K).
- Add the new element when expanding.
- Remove the previous element when moving the window.
- Commonly used for maximum/minimum sum and averages.

## Pattern 2: Variable Size Window

- Window size changes dynamically.
- Expand using `right`.
- Shrink using `left`.
- Commonly used for longest and shortest subarrays or substrings.

## Pattern 3: Variable Window + HashMap / HashSet

- Maintain character or element frequencies.
- Used for distinct elements, anagrams, permutations and substring problems.

## Pattern 4: Sliding Window + Monotonic Deque

- Maintain maximum/minimum elements efficiently.
- Used for sliding window maximum/minimum and advanced optimization problems.

## Pattern 5: Binary Search + Sliding Window

- Binary search on the answer.
- Use a sliding window or a feasibility check to validate the answer.

## Pattern 6: Advanced Sliding Window

- Multiple conditions.
- Exactly K distinct elements.
- Subarray product.
- Prefix sum + deque combinations.

---

# 2. Fixed Size Sliding Window

**Concept:** The window size is always K.

Example:

```text
Array:  [2, 1, 5, 1, 3, 2]
K = 3

Window 1: [2, 1, 5] = 8
Window 2:    [1, 5, 1] = 7
Window 3:       [5, 1, 3] = 9
Window 4:          [1, 3, 2] = 6

Maximum Sum = 9
```

### Problems

| # | Problem | Difficulty |
|---|---|---|
| 1 | Maximum Sum Subarray of Size K | Easy |
| 2 | Minimum Sum Subarray of Size K | Easy |
| 3 | Average of All Subarrays of Size K | Easy |
| 4 | First Negative Number in Every Window of Size K | Medium |
| 5 | Maximum of All Subarrays of Size K | Medium |
| 6 | Count Occurrences of Anagrams | Medium |
| 7 | Find All Anagrams in a String | Medium |
| 8 | Permutation in String | Medium |
| 9 | Sliding Window Maximum | Hard |

### Problem 1: Maximum Sum Subarray of Size K

**Problem Statement:**

Given an integer array and an integer K, find the maximum sum of any contiguous subarray of size K.

**Example:**

```text
Input:
arr = [2, 1, 5, 1, 3, 2]
k = 3

Output:
9

Explanation:
Subarray [5, 1, 3] has the maximum sum.
```

### Problem 2: Minimum Sum Subarray of Size K

**Problem Statement:**

Given an integer array and K, find the minimum sum of any contiguous subarray of size K.

**Example:**

```text
Input:
arr = [2, 1, 5, 1, 3, 2]
k = 3

Output:
6

Explanation:
Subarray [1, 3, 2] has the minimum sum.
```

### Problem 3: Average of All Subarrays of Size K

**Problem Statement:**

Given an integer array and K, calculate the average of every contiguous subarray of size K.

**Example:**

```text
Input:
arr = [1, 3, 2, 6, -1, 4, 1, 8, 2]
k = 5

Output:
[2.2, 2.8, 2.4, 3.6, 2.8]
```

### Problem 4: First Negative Number in Every Window of Size K

**Problem Statement:**

Given an integer array and K, find the first negative number in every contiguous window of size K. Return 0 if a window has no negative number.

**Example:**

```text
Input:
arr = [12, -1, -7, 8, -15, 30, 16, 28]
k = 3

Output:
[-1, -1, -7, -15, -15, 0]
```

### Problem 5: Maximum of All Subarrays of Size K

**Problem Statement:**

Given an integer array and K, find the maximum element in every contiguous subarray of size K.

**Example:**

```text
Input:
arr = [1, 3, -1, -3, 5, 3, 6, 7]
k = 3

Output:
[3, 3, 5, 5, 6, 7]
```

### Problem 6: Count Occurrences of Anagrams

**Problem Statement:**

Given two strings, find how many substrings of the first string are anagrams of the second string.

**Example:**

```text
Input:
txt = "forxxorfxdofr"
pat = "for"

Output:
3
```

### Problem 7: Find All Anagrams in a String

**Problem Statement:**

Given strings S and P, return all starting indices of substrings in S that are anagrams of P.

**Example:**

```text
Input:
s = "cbaebabacd"
p = "abc"

Output:
[0, 6]
```

### Problem 8: Permutation in String

**Problem Statement:**

Given two strings s1 and s2, determine whether s2 contains any permutation of s1.

**Example:**

```text
Input:
s1 = "ab"
s2 = "eidbaooo"

Output:
true
```

### Problem 9: Sliding Window Maximum

**Problem Statement:**

Given an integer array and K, return the maximum value in every sliding window of size K.

**Example:**

```text
Input:
nums = [1, 3, -1, -3, 5, 3, 6, 7]
k = 3

Output:
[3, 3, 5, 5, 6, 7]
```

---

# 3. Variable Size – Longest Window

**Concept:**

- Expand the window using `right`.
- Check whether the current window is valid.
- Shrink the window using `left` when invalid.
- Update the maximum length.

### Problems

| # | Problem | Difficulty |
|---|---|---|
| 10 | Longest Subarray with Sum Less Than or Equal to K (positive numbers) | Medium |
| 11 | Longest Substring Without Repeating Characters | Medium |
| 12 | Longest Substring with At Most K Distinct Characters | Medium |
| 13 | Fruit Into Baskets | Medium |
| 14 | Longest Repeating Character Replacement | Medium |
| 15 | Max Consecutive Ones III | Medium |
| 16 | Longest Subarray of 1s After Deleting One Element | Medium |
| 17 | Longest Substring with At Most Two Distinct Characters | Medium |
| 18 | Longest Subarray with At Most K Zeros | Medium |

### Problem 10: Longest Subarray with Sum Less Than or Equal to K

**Problem Statement:**

Given an array of positive integers and K, find the maximum length of a contiguous subarray whose sum is less than or equal to K.

**Example:**

```text
Input:
arr = [2, 1, 5, 1, 3, 2]
k = 7

Output:
3

Explanation:
[2, 1, 5] has sum 8, which is invalid.
[5, 1] has sum 6 and length 2.
[1, 3, 2] has sum 6 and length 3.
```

### Problem 11: Longest Substring Without Repeating Characters

**Problem Statement:**

Given a string, find the length of the longest substring without repeating characters.

**Example:**

```text
Input:
s = "abcabcbb"

Output:
3

Explanation:
"abc" is the longest substring without repeating characters.
```

### Problem 12: Longest Substring with At Most K Distinct Characters

**Problem Statement:**

Given a string and K, find the length of the longest substring containing at most K distinct characters.

**Example:**

```text
Input:
s = "eceba"
k = 2

Output:
3

Explanation:
"ece" contains two distinct characters.
```

### Problem 13: Fruit Into Baskets

**Problem Statement:**

Given an array representing fruit types on trees, find the maximum number of fruits that can be collected from a contiguous sequence containing at most two distinct fruit types.

**Example:**

```text
Input:
fruits = [1, 2, 1, 2, 3]

Output:
4

Explanation:
[1, 2, 1, 2] contains only two fruit types.
```

### Problem 14: Longest Repeating Character Replacement

**Problem Statement:**

Given a string containing uppercase English letters and an integer K, find the longest substring that can be converted into a string of identical characters by replacing at most K characters.

**Example:**

```text
Input:
s = "AABABBA"
k = 1

Output:
4

Explanation:
Replace one B in "AABA" to obtain "AAAA".
```

### Problem 15: Max Consecutive Ones III

**Problem Statement:**

Given a binary array and K, find the maximum number of consecutive 1s after flipping at most K zeros.

**Example:**

```text
Input:
nums = [1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0]
k = 2

Output:
6
```

### Problem 16: Longest Subarray of 1s After Deleting One Element

**Problem Statement:**

Given a binary array, delete exactly one element and find the longest contiguous sequence of 1s remaining.

**Example:**

```text
Input:
nums = [1, 1, 0, 1]

Output:
3
```

### Problem 17: Longest Substring with At Most Two Distinct Characters

**Problem Statement:**

Given a string, find the length of the longest substring containing at most two distinct characters.

**Example:**

```text
Input:
s = "eceba"

Output:
3
```

### Problem 18: Longest Subarray with At Most K Zeros

**Problem Statement:**

Given a binary array and K, find the longest contiguous subarray containing at most K zeros.

**Example:**

```text
Input:
nums = [1, 1, 0, 0, 1, 1, 1, 0]
k = 2

Output:
5
```

---

# 4. Variable Size – Minimum Window

**Concept:**

- Expand the window until the required condition is satisfied.
- Shrink the window while the condition remains satisfied.
- Update the minimum window length.

### Problems

| # | Problem | Difficulty |
|---|---|---|
| 19 | Minimum Size Subarray Sum | Medium |
| 20 | Minimum Window Substring | Hard |
| 21 | Smallest Subarray with Sum Greater Than or Equal to K (positive numbers) | Medium |
| 22 | Minimum Window Subsequence | Hard |
| 23 | Minimum Operations to Reduce X to Zero | Medium |
| 24 | Minimum Swaps to Group All 1s Together | Medium |

### Problem 19: Minimum Size Subarray Sum

**Problem Statement:**

Given an array of positive integers and a target value, find the minimum length of a contiguous subarray whose sum is greater than or equal to the target.

**Example:**

```text
Input:
target = 7
nums = [2, 3, 1, 2, 4, 3]

Output:
2

Explanation:
[4, 3] has sum 7 and length 2.
```

### Problem 20: Minimum Window Substring

**Problem Statement:**

Given strings s and t, find the minimum window substring of s that contains all characters of t, including duplicates.

**Example:**

```text
Input:
s = "ADOBECODEBANC"
t = "ABC"

Output:
"BANC"
```

### Problem 21: Smallest Subarray with Sum Greater Than or Equal to K

**Problem Statement:**

Given an array of positive integers and K, find the minimum length of a contiguous subarray whose sum is at least K.

**Example:**

```text
Input:
arr = [2, 3, 1, 2, 4, 3]
k = 7

Output:
2
```

### Problem 22: Minimum Window Subsequence

**Problem Statement:**

Given strings S and T, find the minimum-length substring of S in which T appears as a subsequence in the same order.

**Example:**

```text
Input:
S = "abcdebdde"
T = "bde"

Output:
"bcde"
```

### Problem 23: Minimum Operations to Reduce X to Zero

**Problem Statement:**

Given an integer array and X, remove elements from either the beginning or the end until their sum becomes exactly X. Return the minimum number of operations.

**Example:**

```text
Input:
nums = [1, 1, 4, 2, 3]
x = 5

Output:
2

Explanation:
Remove 2 and 3 from the right.
```

### Problem 24: Minimum Swaps to Group All 1s Together

**Problem Statement:**

Given a binary array, find the minimum number of swaps required to group all 1s together.

**Example:**

```text
Input:
nums = [1, 0, 1, 0, 1]

Output:
1
```

---

# 5. HashMap / HashSet + Sliding Window

**Concept:**

Maintain a frequency map or set to track elements inside the current window.

Important operations:

- Insert the right element.
- Update its frequency.
- Remove the left element when shrinking.
- Remove map entries when frequency becomes zero.
- Check distinct character counts.

### Problems

| # | Problem | Difficulty |
|---|---|---|
| 25 | Longest Substring Without Repeating Characters | Medium |
| 26 | Longest Substring with At Most K Distinct Characters | Medium |
| 27 | Count Number of Substrings with Exactly K Distinct Characters | Hard |
| 28 | Subarrays with K Different Integers | Hard |
| 29 | Find All Anagrams in a String | Medium |
| 30 | Permutation in String | Medium |
| 31 | Longest Substring with Exactly K Distinct Characters | Medium |
| 32 | Count Occurrences of Each Anagram | Medium |

### Problem 25: Longest Substring Without Repeating Characters

**Problem Statement:**

Find the length of the longest substring without duplicate characters.

**Example:**

```text
Input:
s = "pwwkew"

Output:
3

Explanation:
"wke" is the longest valid substring.
```

### Problem 26: Longest Substring with At Most K Distinct Characters

**Problem Statement:**

Find the longest substring containing at most K distinct characters.

**Example:**

```text
Input:
s = "araaci"
k = 2

Output:
4

Explanation:
"araa" contains two distinct characters.
```

### Problem 27: Count Number of Substrings with Exactly K Distinct Characters

**Problem Statement:**

Given a string and K, count the number of substrings containing exactly K distinct characters.

**Example:**

```text
Input:
s = "pqpqs"
k = 2

Output:
7
```

### Problem 28: Subarrays with K Different Integers

**Problem Statement:**

Given an integer array and K, count the number of subarrays containing exactly K distinct integers.

**Example:**

```text
Input:
nums = [1, 2, 1, 2, 3]
k = 2

Output:
7
```

### Problem 29: Find All Anagrams in a String

**Problem Statement:**

Return the starting indices of all substrings of s that are anagrams of p.

**Example:**

```text
Input:
s = "abab"
p = "ab"

Output:
[0, 1, 2]
```

### Problem 30: Permutation in String

**Problem Statement:**

Check whether s2 contains any permutation of s1.

**Example:**

```text
Input:
s1 = "ab"
s2 = "eidbaooo"

Output:
true
```

### Problem 31: Longest Substring with Exactly K Distinct Characters

**Problem Statement:**

Given a string and K, find the longest substring containing exactly K distinct characters. Return 0 if no valid substring exists.

**Example:**

```text
Input:
s = "aabacbebebe"
k = 3

Output:
7

Explanation:
"cbebebe" contains exactly three distinct characters.
```

### Problem 32: Count Occurrences of Each Anagram

**Problem Statement:**

Given a text and a pattern, count all occurrences of anagrams of the pattern in the text.

**Example:**

```text
Input:
text = "cbaebabacd"
pattern = "abc"

Output:
2
```

---

# 6. Sliding Window + Monotonic Deque

**Concept:**

Use a Deque to maintain elements in increasing or decreasing order.

For maximum:

- Remove smaller elements from the back.
- Remove expired indices from the front.
- The front contains the maximum element.

For minimum:

- Remove larger elements from the back.
- Remove expired indices from the front.
- The front contains the minimum element.

### Problems

| # | Problem | Difficulty |
|---|---|---|
| 33 | Sliding Window Maximum | Hard |
| 34 | Sliding Window Minimum | Hard |
| 35 | Shortest Subarray with Sum at Least K | Hard |
| 36 | Constrained Subsequence Sum | Hard |
| 37 | Jump Game VI | Hard |
| 38 | Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit | Medium |

### Problem 33: Sliding Window Maximum

**Problem Statement:**

Given an integer array and K, find the maximum element in each contiguous window of size K.

**Example:**

```text
Input:
nums = [1, 3, -1, -3, 5, 3, 6, 7]
k = 3

Output:
[3, 3, 5, 5, 6, 7]
```

### Problem 34: Sliding Window Minimum

**Problem Statement:**

Given an integer array and K, find the minimum element in every contiguous subarray of size K.

**Example:**

```text
Input:
nums = [1, 3, -1, -3, 5, 3, 6, 7]
k = 3

Output:
[-1, -3, -3, -3, 3, 3]
```

### Problem 35: Shortest Subarray with Sum at Least K

**Problem Statement:**

Given an integer array that may contain negative numbers and an integer K, find the length of the shortest non-empty subarray whose sum is at least K. Return -1 if none exists.

**Example:**

```text
Input:
nums = [2, -1, 2]
k = 3

Output:
3
```

### Problem 36: Constrained Subsequence Sum

**Problem Statement:**

Given an integer array and K, find the maximum sum of a non-empty subsequence such that the distance between consecutive selected indices is at most K.

**Example:**

```text
Input:
nums = [10, 2, -10, 5, 20]
k = 2

Output:
37
```

### Problem 37: Jump Game VI

**Problem Statement:**

Given an integer array and K, start at index 0 and reach the last index. At each step, you can jump at most K positions. Find the maximum score obtainable by summing the values of visited positions.

**Example:**

```text
Input:
nums = [1, -1, -2, 4, -7, 3]
k = 2

Output:
7
```

### Problem 38: Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit

**Problem Statement:**

Given an integer array and a limit, find the longest contiguous subarray in which the absolute difference between its maximum and minimum elements is at most the limit.

**Example:**

```text
Input:
nums = [8, 2, 4, 7]
limit = 4

Output:
2
```

---

# 7. Binary Search + Sliding Window

**Concept:**

- Binary search on the possible answer.
- Check whether a candidate answer is feasible.
- Use a window or other efficient feasibility condition.
- Adjust the search range.

### Problems

| # | Problem | Difficulty |
|---|---|---|
| 39 | Minimum Number of Days to Make m Bouquets | Medium |
| 40 | Frequency of the Most Frequent Element | Medium |
| 41 | Maximum Average Subarray II | Hard |
| 42 | Maximum Candies Allocated to K Children | Medium |

### Problem 39: Minimum Number of Days to Make m Bouquets

**Problem Statement:**

Given an array representing flower blooming days, make M bouquets using K adjacent flowers per bouquet. Return the minimum number of days required. Return -1 if impossible.

**Example:**

```text
Input:
bloomDay = [1, 10, 3, 10, 2]
m = 3
k = 1

Output:
3
```

### Problem 40: Frequency of the Most Frequent Element

**Problem Statement:**

Given an integer array and K operations, each operation can increment one element by 1. Find the maximum possible frequency of any element after at most K operations.

**Example:**

```text
Input:
nums = [1, 2, 4]
k = 5

Output:
3
```

### Problem 41: Maximum Average Subarray II

**Problem Statement:**

Given an integer array and minimum length K, find the maximum average of any contiguous subarray whose length is at least K.

**Example:**

```text
Input:
nums = [1, 12, -5, -6, 50, 3]
k = 4

Output:
12.75
```

### Problem 42: Maximum Candies Allocated to K Children

**Problem Statement:**

Given an array where each element represents the number of candies in a pile, divide the candies into equal-sized portions for K children. Find the maximum number of candies each child can receive.

**Example:**

```text
Input:
candies = [5, 8, 6]
k = 3

Output:
5
```

---

# 8. Advanced Sliding Window

### Problems

| # | Problem | Difficulty |
|---|---|---|
| 43 | Subarray Product Less Than K | Medium |
| 44 | Binary Subarrays With Sum | Medium |
| 45 | Count Number of Nice Subarrays | Medium |
| 46 | Number of Substrings Containing All Three Characters | Medium |
| 47 | Count Substrings That Satisfy K Constraint I | Medium |
| 48 | Take K of Each Character From Left and Right | Medium |
| 49 | Grumpy Bookstore Owner | Medium |
| 50 | Maximum Points You Can Obtain from Cards | Medium |

### Problem 43: Subarray Product Less Than K

**Problem Statement:**

Given an array of positive integers and K, count the number of contiguous subarrays whose product is strictly less than K.

**Example:**

```text
Input:
nums = [10, 5, 2, 6]
k = 100

Output:
8
```

### Problem 44: Binary Subarrays With Sum

**Problem Statement:**

Given a binary array and a goal, count the number of non-empty subarrays whose sum equals the goal.

**Example:**

```text
Input:
nums = [1, 0, 1, 0, 1]
goal = 2

Output:
4
```

### Problem 45: Count Number of Nice Subarrays

**Problem Statement:**

Given an integer array and K, count the number of contiguous subarrays containing exactly K odd numbers.

**Example:**

```text
Input:
nums = [1, 1, 2, 1, 1]
k = 3

Output:
2
```

### Problem 46: Number of Substrings Containing All Three Characters

**Problem Statement:**

Given a string containing only a, b and c, count the number of substrings containing at least one occurrence of each character.

**Example:**

```text
Input:
s = "abcabc"

Output:
10
```

### Problem 47: Count Substrings That Satisfy K Constraint I

**Problem Statement:**

Given a binary string and K, count the substrings in which the number of zeros or the number of ones is at most K.

**Example:**

```text
Input:
s = "10101"
k = 1

Output:
12
```

### Problem 48: Take K of Each Character From Left and Right

**Problem Statement:**

Given a string containing a, b and c, take at least K occurrences of each character by removing characters from either end. Return the minimum number of characters removed. Return -1 if impossible.

**Example:**

```text
Input:
s = "aabaaaacaabc"
k = 2

Output:
8
```

### Problem 49: Grumpy Bookstore Owner

**Problem Statement:**

Given customer counts and a binary array representing whether the bookstore owner is grumpy, use a technique that can suppress grumpiness for a contiguous window of K minutes. Find the maximum number of satisfied customers.

**Example:**

```text
Input:
customers = [1, 0, 1, 2, 1, 1, 7, 5]
grumpy =    [0, 1, 0, 1, 0, 1, 0, 1]
minutes = 3

Output:
16
```

### Problem 50: Maximum Points You Can Obtain from Cards

**Problem Statement:**

Given an array of card points and K, pick exactly K cards from either the beginning or the end. Find the maximum possible score.

**Example:**

```text
Input:
cardPoints = [1, 2, 3, 4, 5, 6, 1]
k = 3

Output:
12
```

---

# 9. Java 17 Templates

## Template 1: Fixed Size Sliding Window

```java
int left = 0;
int sum = 0;
int maxSum = Integer.MIN_VALUE;

for (int right = 0; right < arr.length; right++) {

    // Add new element
    sum += arr[right];

    // Check if window size is K
    if (right - left + 1 == k) {

        maxSum = Math.max(maxSum, sum);

        // Remove outgoing element
        sum -= arr[left];

        left++;
    }
}
```

## Template 2: Variable Size – Longest Window

```java
int left = 0;
int maxLength = 0;

for (int right = 0; right < arr.length; right++) {

    // Expand window

    while (/* invalid condition */) {

        // Remove arr[left] from window

        left++;
    }

    maxLength = Math.max(
        maxLength,
        right - left + 1
    );
}
```

## Template 3: Variable Size – Minimum Window

```java
int left = 0;
int minLength = Integer.MAX_VALUE;

for (int right = 0; right < arr.length; right++) {

    // Expand window

    while (/* valid condition */) {

        minLength = Math.min(
            minLength,
            right - left + 1
        );

        // Shrink window

        left++;
    }
}
```

## Template 4: HashMap Frequency Window

```java
Map<Character, Integer> map = new HashMap<>();

int left = 0;
int maxLength = 0;

for (int right = 0; right < s.length(); right++) {

    char ch = s.charAt(right);

    map.put(ch, map.getOrDefault(ch, 0) + 1);

    while (map.size() > k) {

        char leftChar = s.charAt(left);

        map.put(
            leftChar,
            map.get(leftChar) - 1
        );

        if (map.get(leftChar) == 0) {
            map.remove(leftChar);
        }

        left++;
    }

    maxLength = Math.max(
        maxLength,
        right - left + 1
    );
}
```

## Template 5: Sliding Window Maximum – Monotonic Deque

```java
Deque<Integer> deque = new ArrayDeque<>();

for (int right = 0; right < arr.length; right++) {

    // Remove expired indices
    while (!deque.isEmpty()
            && deque.peekFirst() <= right - k) {

        deque.pollFirst();
    }

    // Maintain decreasing order
    while (!deque.isEmpty()
            && arr[deque.peekLast()] <= arr[right]) {

        deque.pollLast();
    }

    deque.offerLast(right);

    // Window is ready
    if (right >= k - 1) {

        System.out.println(arr[deque.peekFirst()]);
    }
}
```

## Template 6: Exactly K = At Most K - At Most K-1

This is an important interview technique.

```java
int exactlyK = atMostK(nums, k)
             - atMostK(nums, k - 1);
```

Used in:

- Subarrays with K Different Integers
- Count Number of Substrings with Exactly K Distinct Characters
- Count Number of Nice Subarrays
- Binary Subarrays With Sum

---

# 10. Interview Priority Problems

Prioritize these 15 problems before attempting all 50.

| Priority | Problem | Pattern |
|---|---|---|
| 1 | Maximum Sum Subarray of Size K | Fixed |
| 2 | First Negative Number in Every Window | Fixed |
| 3 | Maximum of All Subarrays of Size K | Deque |
| 4 | Longest Substring Without Repeating Characters | HashMap |
| 5 | Longest Substring with At Most K Distinct Characters | HashMap |
| 6 | Fruit Into Baskets | Variable |
| 7 | Minimum Size Subarray Sum | Minimum Window |
| 8 | Minimum Window Substring | Frequency Map |
| 9 | Longest Repeating Character Replacement | Frequency |
| 10 | Permutation in String | Fixed + Frequency |
| 11 | Find All Anagrams in a String | Fixed + Frequency |
| 12 | Max Consecutive Ones III | Variable |
| 13 | Sliding Window Maximum | Monotonic Deque |
| 14 | Subarray Product Less Than K | Variable |
| 15 | Minimum Operations to Reduce X to Zero | Variable |

---

# 11. How to Identify Sliding Window in Interviews

| Problem Statement Clue | Likely Pattern |
|---|---|
| Every subarray of size K | Fixed Window |
| Maximum sum of K elements | Fixed Window |
| Minimum sum of K elements | Fixed Window |
| Longest substring/subarray | Variable Window |
| At most K distinct elements | HashMap + Variable Window |
| Minimum length satisfying a condition | Shrinking Window |
| Anagrams / permutations | Frequency Window |
| Maximum in every window | Monotonic Deque |
| Exactly K distinct elements | At Most K - At Most K-1 |
| Positive numbers + target sum | Variable Window |
| Negative numbers + shortest sum condition | Prefix Sum + Monotonic Deque |

---

# 12. Recommended Learning Order

| Phase | Pattern | Problems |
|---|---|---|
| 1 | Fixed Size Window | 1–9 |
| 2 | Longest Variable Window | 10–18 |
| 3 | Minimum Variable Window | 19–24 |
| 4 | HashMap / HashSet | 25–32 |
| 5 | Monotonic Deque | 33–38 |
| 6 | Binary Search + Window | 39–42 |
| 7 | Advanced Problems | 43–50 |

## Suggested Practice Schedule

| Day | Topics | Target |
|---|---|---|
| Day 1 | Fixed Size Window | Problems 1–5 |
| Day 2 | Fixed Window + Anagrams | Problems 6–9 |
| Day 3 | Longest Variable Window | Problems 10–18 |
| Day 4 | Minimum Variable Window | Problems 19–24 |
| Day 5 | HashMap / HashSet | Problems 25–32 |
| Day 6 | Monotonic Deque | Problems 33–38 |
| Day 7 | Binary Search + Advanced | Problems 39–50 |

---

# 13. Important Interview Concepts

Make sure you understand the following concepts before interviews.

### Basic Concepts

- What is Sliding Window?
- Difference between Fixed and Variable Sliding Window.
- Difference between Subarray and Subsequence.
- Why is Sliding Window better than Brute Force in suitable problems?
- What is the role of `left` and `right` pointers?
- When should we use `while` instead of `if`?
- How do we calculate window size?

### HashMap Concepts

- How to maintain character frequencies?
- How to remove elements from a frequency map?
- Why remove a key when its frequency becomes zero?
- How to find distinct characters inside a window?
- How to compare frequency arrays?

### Advanced Concepts

- What is a Monotonic Queue?
- Difference between Monotonic Stack and Monotonic Queue.
- Why store indices instead of values in a Deque?
- How does the Exactly K = At Most K - At Most K-1 technique work?
- Why does standard sum-based Sliding Window fail with negative numbers?
- When should we use Prefix Sum + HashMap instead?
- When should we use Prefix Sum + Monotonic Deque?

### Complexity Analysis

| Pattern | Typical Time Complexity | Space Complexity |
|---|---|---|
| Fixed Size Window | O(N) | O(1) |
| Variable Size Window | O(N) | O(1) |
| HashMap + Sliding Window | O(N) average | O(K) |
| Frequency Array | O(N) | O(1) for fixed alphabet |
| Monotonic Deque | O(N) | O(K) |
| Binary Search + Window | O(N log R) typically | Depends on feasibility check |

---

# Final Preparation Strategy

For every problem:

1. Understand the brute-force solution first.
2. Identify whether the window size is fixed or variable.
3. Decide what data structure is needed.
4. Dry-run with `left` and `right` pointers.
5. Write the Java 17 solution.
6. Explain the time and space complexity.
7. Try solving it again without looking at the solution.

**Golden Rule:**

- Fixed K → Fixed Window.
- Longest valid window → Expand and shrink when invalid.
- Minimum valid window → Expand and shrink while valid.
- Frequency / Distinct → HashMap or Frequency Array.
- Maximum / Minimum in every window → Monotonic Deque.
- Exactly K → At Most K minus At Most K-1.

**Target:** Solve all 50 problems, understand the patterns, and be able to identify the correct approach within 2–3 minutes during an interview.

---

**Language:** Java 17  
**Roadmap:** 50 Problems  
**Focus:** SDE / Java Full Stack Interviews  
**Goal:** Pattern Recognition + Problem Solving + Interview Readiness
