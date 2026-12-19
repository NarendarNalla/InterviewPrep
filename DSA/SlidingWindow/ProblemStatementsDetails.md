# Sliding Window – Complete DSA Roadmap (Java 17)

**Level:** Beginner to Advanced  
**Total Problems:** 50  
**Language:** Java 17  
**Goal:** Master Sliding Window patterns for SDE interviews (4–6 YOE).

---

# Table of Contents

1. [Pattern Classification](#1-pattern-classification)
2. [Fixed Size Sliding Window](#2-fixed-size-sliding-window)
3. [Variable Size – Longest Window](#3-variable-size--longest-window)
4. [Variable Size – Minimum Window](#4-variable-size--minimum-window)
5. [HashMap / HashSet + Sliding Window](#5-hashmap--hashset--sliding-window)
6. [Sliding Window + Monotonic Deque](#6-sliding-window--monotonic-deque)
7. [Binary Search + Sliding Window](#7-binary-search--sliding-window)
8. [Advanced Sliding Window](#8-advanced-sliding-window)
9. [Java 17 Templates](#9-java-17-templates)
10. [Interview Priority Problems](#10-interview-priority-problems)
11. [Pattern Identification](#11-pattern-identification)
12. [Learning Schedule](#12-learning-schedule)

---

# 1. Pattern Classification

| Pattern | Core Concept | Typical Applications |
|---|---|---|
| Fixed Size Window | Maintain a constant window size K | Maximum sum, averages |
| Variable Size – Longest | Find the longest valid window | Longest substring, subarray |
| Variable Size – Minimum | Find the shortest valid window | Minimum sum, minimum substring |
| HashMap / HashSet | Track frequencies and distinct elements | Anagrams, permutations |
| Monotonic Deque | Maintain window maximum/minimum | Sliding window maximum |
| Binary Search + Window | Search for an optimal feasible answer | Frequency optimization |
| Advanced Window | Combine multiple window techniques | Exactly K, product, prefix sums |

---

# 2. Fixed Size Sliding Window

**Pattern:** The window size remains constant at K.

## Problem 1: Maximum Sum Subarray of Size K

**Difficulty:** Easy

### Problem Statement

You are given an integer array `nums` of size N and an integer K.

Your task is to find the maximum sum among all contiguous subarrays containing exactly K elements.

A subarray must consist of consecutive elements from the original array. You cannot skip elements or rearrange them.

Return the maximum sum obtained from any valid subarray of size K.

### Input

- An integer array `nums`.
- An integer K representing the required window size.

### Output

- An integer representing the maximum sum of any contiguous subarray of exactly K elements.

### Example

```text
Input:
nums = [2, 1, 5, 1, 3, 2]
k = 3

Output:
9

Explanation:

All possible subarrays of size 3:

[2, 1, 5] = 8
[1, 5, 1] = 7
[5, 1, 3] = 9
[1, 3, 2] = 6

The maximum sum is 9.
```

### Constraints

```text
1 <= N <= 100000
1 <= K <= N
-10000 <= nums[i] <= 10000
```

### Expected Approach

Use a fixed-size sliding window. Calculate the first window sum, then subtract the outgoing element and add the incoming element.

---

## Problem 2: Minimum Sum Subarray of Size K

**Difficulty:** Easy

### Problem Statement

You are given an integer array `nums` containing positive and negative integers and an integer K.

Find the contiguous subarray of exactly K elements that has the smallest possible sum.

Return the minimum sum among all possible windows of size K.

### Input

- An integer array `nums`.
- An integer K representing the window size.

### Output

- An integer representing the minimum sum of any contiguous subarray of size K.

### Example

```text
Input:
nums = [2, 1, 5, 1, 3, 2]
k = 3

Output:
6

Explanation:

[2, 1, 5] = 8
[1, 5, 1] = 7
[5, 1, 3] = 9
[1, 3, 2] = 6

The minimum sum is 6.
```

### Constraints

```text
1 <= N <= 100000
1 <= K <= N
-10000 <= nums[i] <= 10000
```

### Expected Approach

Maintain the sum of a fixed-size window and update the minimum whenever the window reaches size K.

---

## Problem 3: Average of All Subarrays of Size K

**Difficulty:** Easy

### Problem Statement

You are given an integer array `nums` and an integer K.

Find the average of every possible contiguous subarray containing exactly K elements.

The result should contain N-K+1 averages, where each average is calculated by dividing the sum of the corresponding window by K.

Return the averages in the same order in which the windows appear.

### Input

- An integer array `nums`.
- An integer K.

### Output

- An array of floating-point values representing the average of each window.

### Example

```text
Input:
nums = [1, 3, 2, 6, -1, 4, 1, 8, 2]
k = 5

Output:
[2.2, 2.8, 2.4, 3.6, 2.8]

Explanation:

[1, 3, 2, 6, -1] = 11 / 5 = 2.2
[3, 2, 6, -1, 4] = 14 / 5 = 2.8
[2, 6, -1, 4, 1] = 12 / 5 = 2.4
[6, -1, 4, 1, 8] = 18 / 5 = 3.6
[-1, 4, 1, 8, 2] = 14 / 5 = 2.8
```

### Constraints

```text
1 <= N <= 100000
1 <= K <= N
-10000 <= nums[i] <= 10000
```

### Expected Approach

Maintain a running window sum. Remove the outgoing element, add the incoming element and calculate the average whenever the window reaches K.

---

## Problem 4: First Negative Number in Every Window of Size K

**Difficulty:** Medium

### Problem Statement

You are given an integer array `nums` containing positive, negative and zero values, along with an integer K.

Consider every contiguous subarray of exactly K elements.

For each window, identify the first negative integer when traversing from left to right.

If a window does not contain any negative number, return 0 for that window.

Return an array containing the first negative number from every window in the original order.

### Input

- An integer array `nums`.
- An integer K.

### Output

- An integer array containing the first negative number from each window.

### Example

```text
Input:
nums = [12, -1, -7, 8, -15, 30, 16, 28]
k = 3

Output:
[-1, -1, -7, -15, -15, 0]

Explanation:

Window 1: [12, -1, -7]       -> -1
Window 2: [-1, -7, 8]        -> -1
Window 3: [-7, 8, -15]       -> -7
Window 4: [8, -15, 30]       -> -15
Window 5: [-15, 30, 16]      -> -15
Window 6: [30, 16, 28]       -> 0
```

### Constraints

```text
1 <= N <= 100000
1 <= K <= N
-100000 <= nums[i] <= 100000
```

### Expected Approach

Maintain the indices of negative elements using a Queue or Deque. Remove indices that are no longer inside the current window.

---

## Problem 5: Maximum of All Subarrays of Size K

**Difficulty:** Medium

### Problem Statement

You are given an integer array `nums` and an integer K.

Generate every contiguous subarray of exactly K elements.

For each subarray, find its maximum element.

Return an array containing the maximum element from every window in the original order.

Your solution should run in O(N) time rather than scanning every element of each window.

### Input

- An integer array `nums`.
- An integer K.

### Output

- An integer array containing the maximum value of each window.

### Example

```text
Input:
nums = [1, 3, -1, -3, 5, 3, 6, 7]
k = 3

Output:
[3, 3, 5, 5, 6, 7]

Explanation:

[1, 3, -1]  -> 3
[3, -1, -3] -> 3
[-1, -3, 5] -> 5
[-3, 5, 3]  -> 5
[5, 3, 6]   -> 6
[3, 6, 7]   -> 7
```

### Constraints

```text
1 <= N <= 100000
1 <= K <= N
-100000 <= nums[i] <= 100000
```

### Expected Approach

Use a monotonic decreasing Deque storing indices. Remove expired indices from the front and smaller elements from the back.

---

## Problem 6: Count Occurrences of Anagrams

**Difficulty:** Medium

### Problem Statement

You are given two strings `txt` and `pat`.

Your task is to count how many contiguous substrings of `txt` are anagrams of `pat`.

Two strings are considered anagrams if they contain exactly the same characters with the same frequencies, regardless of character order.

Every valid substring must have exactly the same length as `pat`.

Return the total number of matching substrings.

### Input

- A string `txt` representing the main text.
- A string `pat` representing the pattern.

### Output

- An integer representing the number of substrings of `txt` that are anagrams of `pat`.

### Example

```text
Input:
txt = "forxxorfxdofr"
pat = "for"

Output:
3

Explanation:

The following substrings are anagrams of "for":

"for" at index 0
"orf" at index 6
"ofr" at index 10

Total occurrences = 3.
```

### Constraints

```text
1 <= txt.length <= 100000
1 <= pat.length <= txt.length
Strings contain lowercase English letters.
```

### Expected Approach

Use a fixed-size window equal to the pattern length and maintain character frequencies using an array or HashMap.

---

## Problem 7: Find All Anagrams in a String

**Difficulty:** Medium

### Problem Statement

You are given two strings `s` and `p`.

Find every starting index in `s` where a contiguous substring exists that is an anagram of `p`.

A substring is an anagram if it contains exactly the same characters as `p`, including the same frequency of each character.

Return all valid starting indices in ascending order.

If no matching substring exists, return an empty list.

### Input

- A string `s`.
- A string `p`.

### Output

- A list of integers representing the starting indices of all anagram substrings.

### Example

```text
Input:
s = "cbaebabacd"
p = "abc"

Output:
[0, 6]

Explanation:

Substring starting at index 0: "cba"
Substring starting at index 6: "bac"

Both are anagrams of "abc".
```

### Constraints

```text
1 <= s.length <= 30000
1 <= p.length <= 30000
s.length >= p.length
Strings contain lowercase English letters.
```

### Expected Approach

Use a fixed-size window of length `p.length()` and compare character frequencies efficiently.

---

## Problem 8: Permutation in String

**Difficulty:** Medium

### Problem Statement

You are given two strings `s1` and `s2`.

Determine whether `s2` contains at least one contiguous substring that is a permutation of `s1`.

A permutation contains exactly the same characters as the original string with identical frequencies, but the order may differ.

Return `true` if at least one such substring exists. Otherwise, return `false`.

### Input

- A string `s1`.
- A string `s2`.

### Output

- A boolean value.

### Example

```text
Input:
s1 = "ab"
s2 = "eidbaooo"

Output:
true

Explanation:

The substring "ba" in s2 is a permutation of "ab".

Therefore, return true.
```

### Constraints

```text
1 <= s1.length <= 10000
1 <= s2.length <= 10000
Strings contain lowercase English letters.
```

### Expected Approach

Use a fixed-size window with length equal to `s1.length()` and maintain character frequencies.

---

## Problem 9: Sliding Window Maximum

**Difficulty:** Hard

### Problem Statement

You are given an integer array `nums` and an integer K representing the window size.

A window of size K moves from the beginning of the array to the end, shifting exactly one position to the right each time.

For every window position, find the maximum element inside that window.

Return an array containing the maximum values in the same order as the windows.

Your solution must achieve O(N) time complexity.

### Input

- An integer array `nums`.
- An integer K.

### Output

- An integer array containing the maximum value of each sliding window.

### Example

```text
Input:
nums = [1, 3, -1, -3, 5, 3, 6, 7]
k = 3

Output:
[3, 3, 5, 5, 6, 7]

Explanation:

Window 1: [1, 3, -1] -> 3
Window 2: [3, -1, -3] -> 3
Window 3: [-1, -3, 5] -> 5
Window 4: [-3, 5, 3] -> 5
Window 5: [5, 3, 6] -> 6
Window 6: [3, 6, 7] -> 7
```

### Constraints

```text
1 <= N <= 100000
1 <= K <= N
-100000 <= nums[i] <= 100000
```

### Expected Approach

Use a monotonic decreasing Deque that stores indices, not values.

---

# 3. Variable Size – Longest Window

**Pattern:** Expand the window and shrink whenever the window violates a condition.

## Problem 10: Longest Subarray with Sum Less Than or Equal to K

**Difficulty:** Medium

### Problem Statement

You are given an array of positive integers `nums` and a positive integer K.

Find the maximum length of a contiguous subarray whose total sum is less than or equal to K.

A valid subarray can contain any number of consecutive elements, but its sum must never exceed K.

Return the maximum possible length. If no non-empty valid subarray exists, return 0.

### Input

- An array of positive integers.
- An integer K representing the maximum allowed sum.

### Output

- An integer representing the longest valid subarray length.

### Example

```text
Input:
nums = [2, 1, 5, 1, 3, 2]
k = 7

Output:
3

Explanation:

[2, 1]       -> Sum = 3, Length = 2
[5, 1]       -> Sum = 6, Length = 2
[1, 3, 2]    -> Sum = 6, Length = 3

The maximum valid length is 3.
```

### Constraints

```text
1 <= N <= 100000
1 <= nums[i] <= 10000
1 <= K <= 1000000000
```

### Expected Approach

Use two pointers. Expand the right boundary and shrink the left boundary while the sum exceeds K.

**Important:** This standard approach relies on positive numbers.

---

## Problem 11: Longest Substring Without Repeating Characters

**Difficulty:** Medium

### Problem Statement

You are given a string `s`.

Find the length of the longest contiguous substring that contains no repeated characters.

A substring must consist of consecutive characters. You cannot rearrange or skip characters.

Return the maximum length of a substring in which every character appears at most once.

If the input string is empty, return 0.

### Input

- A string `s`.

### Output

- An integer representing the maximum valid substring length.

### Example

```text
Input:
s = "abcabcbb"

Output:
3

Explanation:

Possible valid substrings include:

"abc" -> Length 3
"bca" -> Length 3
"cab" -> Length 3

No valid substring has length greater than 3.
```

### Constraints

```text
0 <= s.length <= 100000
s may contain uppercase letters, lowercase letters,
digits, spaces and symbols.
```

### Expected Approach

Use a HashSet or HashMap to track characters currently inside the window. Shrink when a duplicate appears.

---

## Problem 12: Longest Substring with At Most K Distinct Characters

**Difficulty:** Medium

### Problem Statement

You are given a string `s` and an integer K.

Find the length of the longest contiguous substring containing at most K distinct characters.

A character may appear multiple times, but the total number of unique characters in the substring must not exceed K.

Return 0 if K is zero or no valid non-empty substring exists.

### Input

- A string `s`.
- An integer K.

### Output

- An integer representing the maximum valid substring length.

### Example

```text
Input:
s = "eceba"
k = 2

Output:
3

Explanation:

"ece" contains:

e -> 2 occurrences
c -> 1 occurrence

Distinct characters = 2
Length = 3

No longer valid substring exists.
```

### Constraints

```text
0 <= s.length <= 100000
0 <= K <= 100000
```

### Expected Approach

Maintain a HashMap containing the frequency of each character. Shrink while the number of distinct characters exceeds K.

---

## Problem 13: Fruit Into Baskets

**Difficulty:** Medium

### Problem Statement

You are given an integer array `fruits`, where each element represents the type of fruit growing on a particular tree.

You have exactly two baskets. Each basket can hold only one type of fruit, but it can hold any number of fruits of that type.

You must start collecting fruits from some tree and move only to the right, collecting exactly one fruit from each tree until you encounter a fruit type that cannot fit into either basket.

Find the maximum number of fruits you can collect.

In other words, find the longest contiguous subarray containing at most two distinct values.

### Input

- An integer array `fruits`.

### Output

- An integer representing the maximum number of fruits collected.

### Example

```text
Input:
fruits = [1, 2, 1, 2, 3]

Output:
4

Explanation:

The subarray [1, 2, 1, 2] contains
only two different fruit types.

Maximum fruits collected = 4.
```

### Constraints

```text
1 <= fruits.length <= 100000
0 <= fruits[i] <= 100000
```

### Expected Approach

This is equivalent to finding the longest subarray with at most two distinct integers. Use a frequency HashMap.

---

## Problem 14: Longest Repeating Character Replacement

**Difficulty:** Medium

### Problem Statement

You are given a string `s` containing uppercase English letters and an integer K.

You can perform at most K replacement operations.

During each operation, you can choose any character in the string and replace it with another uppercase English letter.

Your task is to find the length of the longest substring that can be converted into a substring containing only one repeated character using at most K replacements.

The replacements must be applied to characters within the selected substring.

Return the maximum possible length.

### Input

- A string `s`.
- An integer K representing the maximum number of replacements.

### Output

- An integer representing the maximum valid substring length.

### Example

```text
Input:
s = "AABABBA"
k = 1

Output:
4

Explanation:

Consider substring "AABA".

Replace B with A:

"AABA" -> "AAAA"

Only one replacement is required.

Therefore, maximum length = 4.
```

### Constraints

```text
1 <= s.length <= 100000
0 <= K <= s.length
s contains uppercase English letters.
```

### Expected Approach

Maintain character frequencies and the highest frequency in the current window.

A window is valid when:

`windowLength - maximumFrequency <= K`

---

## Problem 15: Max Consecutive Ones III

**Difficulty:** Medium

### Problem Statement

You are given a binary array `nums` containing only 0s and 1s, and an integer K.

You are allowed to flip at most K zeros into ones.

A flip operation changes one zero into one.

Find the maximum number of consecutive ones that can be obtained after performing at most K flips.

The resulting consecutive ones must belong to a contiguous portion of the original array.

### Input

- A binary integer array `nums`.
- An integer K representing the maximum number of zeros that can be flipped.

### Output

- An integer representing the maximum consecutive ones possible.

### Example

```text
Input:
nums = [1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0]
k = 2

Output:
6

Explanation:

Flip two zeros in the window:

[0, 0, 1, 1, 1, 1]

After flipping:

[1, 1, 1, 1, 1, 1]

Maximum consecutive ones = 6.
```

### Constraints

```text
1 <= nums.length <= 100000
nums[i] is either 0 or 1
0 <= K <= nums.length
```

### Expected Approach

Use a variable-size window and maintain the number of zeros. Shrink whenever the zero count exceeds K.

---

## Problem 16: Longest Subarray of 1s After Deleting One Element

**Difficulty:** Medium

### Problem Statement

You are given a binary array `nums`.

You must delete exactly one element from the array.

After deleting the element, find the maximum possible length of a contiguous subarray containing only 1s.

You must delete exactly one element, even if the array already contains only ones.

Return the maximum possible length after deletion.

### Input

- A binary integer array `nums`.

### Output

- An integer representing the longest contiguous sequence of ones after deleting exactly one element.

### Example

```text
Input:
nums = [1, 1, 0, 1]

Output:
3

Explanation:

Delete the zero at index 2.

Remaining array:
[1, 1, 1]

Maximum consecutive ones = 3.
```

### Another Example

```text
Input:
nums = [1, 1, 1]

Output:
2

Explanation:

We must delete exactly one element.

Remaining consecutive ones = 2.
```

### Constraints

```text
1 <= nums.length <= 100000
nums[i] is either 0 or 1
```

### Expected Approach

Use a sliding window containing at most one zero. The answer is the maximum window length minus one because exactly one element must be deleted.

---

## Problem 17: Longest Substring with At Most Two Distinct Characters

**Difficulty:** Medium

### Problem Statement

You are given a string `s`.

Find the longest contiguous substring that contains no more than two distinct characters.

Repeated occurrences of the same character are allowed. However, introducing a third distinct character makes the current window invalid.

Return the maximum length of such a substring.

### Input

- A string `s`.

### Output

- An integer representing the maximum substring length.

### Example

```text
Input:
s = "eceba"

Output:
3

Explanation:

"ece" contains only two distinct characters:
e and c.

Its length is 3.
```

### Constraints

```text
0 <= s.length <= 100000
s contains English letters and symbols.
```

### Expected Approach

Use a HashMap to maintain character frequencies. Shrink the window when the map contains more than two distinct characters.

---

## Problem 18: Longest Subarray with At Most K Zeros

**Difficulty:** Medium

### Problem Statement

You are given a binary array `nums` containing only 0s and 1s and an integer K.

Find the maximum length of a contiguous subarray containing at most K zeros.

The subarray may contain any number of ones, but the total number of zeros must not exceed K.

Return the maximum possible length.

### Input

- A binary array `nums`.
- An integer K.

### Output

- An integer representing the maximum valid subarray length.

### Example

```text
Input:
nums = [1, 1, 0, 0, 1, 1, 1, 0]
k = 2

Output:
6

Explanation:

Subarray [1, 1, 0, 0, 1, 1]
contains exactly two zeros.

Its length is 6.
```

### Constraints

```text
1 <= nums.length <= 100000
nums[i] is either 0 or 1
0 <= K <= nums.length
```

### Expected Approach

Maintain a variable-size window and track the zero count. Shrink whenever the zero count becomes greater than K.

---

# 4. Variable Size – Minimum Window

**Pattern:** Expand until the window becomes valid. Then shrink as much as possible while maintaining validity.

## Problem 19: Minimum Size Subarray Sum

**Difficulty:** Medium

### Problem Statement

You are given an array of positive integers `nums` and a positive integer `target`.

Find the smallest possible length of a contiguous subarray whose sum is greater than or equal to the target.

The subarray must contain at least one element.

If no such subarray exists, return 0.

### Input

- A positive integer `target`.
- An array of positive integers `nums`.

### Output

- An integer representing the minimum valid subarray length.
- Return 0 if no valid subarray exists.

### Example

```text
Input:
target = 7
nums = [2, 3, 1, 2, 4, 3]

Output:
2

Explanation:

[2, 3, 1, 2] -> Sum = 8, Length = 4
[3, 1, 2, 4] -> Sum = 10, Length = 4
[4, 3]       -> Sum = 7, Length = 2

The minimum valid length is 2.
```

### Constraints

```text
1 <= target <= 1000000000
1 <= nums.length <= 100000
1 <= nums[i] <= 100000
```

### Expected Approach

Use a variable-size sliding window. Expand until the sum reaches the target, then shrink while the sum remains greater than or equal to the target.

---

## Problem 20: Minimum Window Substring

**Difficulty:** Hard

### Problem Statement

You are given two strings `s` and `t`.

Find the smallest contiguous substring of `s` that contains every character present in `t`, including the required number of occurrences of each character.

For example, if `t` contains two occurrences of `A`, the selected window must also contain at least two occurrences of `A`.

The characters can appear in any order inside the window.

If multiple windows have the same minimum length, return the first one that appears in `s`.

If no valid window exists, return an empty string.

### Input

- A string `s` representing the source.
- A string `t` representing the required characters.

### Output

- The minimum valid substring of `s`.
- Return an empty string if no valid window exists.

### Example

```text
Input:
s = "ADOBECODEBANC"
t = "ABC"

Output:
"BANC"

Explanation:

"BANC" contains:

B -> 1 occurrence
A -> 1 occurrence
C -> 1 occurrence

All required characters are present.

Its length is 4, which is the minimum possible.
```

### Additional Example

```text
Input:
s = "AAABBC"
t = "AABC"

Output:
"AABBC"
```

### Constraints

```text
1 <= s.length <= 100000
1 <= t.length <= 100000
s.length >= t.length
Strings contain English letters and symbols.
```

### Expected Approach

Use two frequency maps or frequency arrays. Track how many required character frequencies have been satisfied and shrink the window while it remains valid.

---

## Problem 21: Smallest Subarray with Sum Greater Than or Equal to K

**Difficulty:** Medium

### Problem Statement

You are given an array of positive integers `nums` and an integer K.

Find the length of the smallest contiguous subarray whose sum is greater than or equal to K.

A valid subarray must contain consecutive elements and have a total sum at least K.

If no such subarray exists, return 0.

### Input

- An array of positive integers.
- An integer K.

### Output

- An integer representing the minimum valid subarray length.

### Example

```text
Input:
nums = [2, 3, 1, 2, 4, 3]
k = 7

Output:
2

Explanation:

[4, 3] has a sum of 7 and length 2.

No shorter subarray satisfies the condition.
```

### Constraints

```text
1 <= nums.length <= 100000
1 <= nums[i] <= 100000
1 <= K <= 1000000000
```

### Expected Approach

Use a minimum-size variable window. This problem is closely related to Problem 19.

---

## Problem 22: Minimum Window Subsequence

**Difficulty:** Hard

### Problem Statement

You are given two strings `s` and `t`.

Find the minimum-length contiguous substring of `s` such that `t` appears as a subsequence inside that substring.

A subsequence means that all characters of `t` must appear in the same relative order, but they do not need to be adjacent.

The selected substring must be contiguous in `s`.

If multiple valid substrings have the same minimum length, return the one with the smallest starting index.

If no valid substring exists, return an empty string.

### Input

- A string `s`.
- A string `t`.

### Output

- The minimum-length substring of `s` containing `t` as a subsequence.

### Example

```text
Input:
s = "abcdebdde"
t = "bde"

Output:
"bcde"

Explanation:

Within "bcde":

b appears first
d appears next
e appears last

Therefore, "bde" appears as a subsequence.

"bcde" is the shortest valid window.
```

### Constraints

```text
1 <= s.length <= 20000
1 <= t.length <= 100
```

### Expected Approach

Use two-pointer scanning or dynamic programming. Unlike minimum window substring, character order matters.

---

## Problem 23: Minimum Operations to Reduce X to Zero

**Difficulty:** Medium

### Problem Statement

You are given an integer array `nums` and an integer X.

In one operation, you can remove either the leftmost element or the rightmost element from the array.

The removed element's value is subtracted from X.

Your task is to determine the minimum number of operations required to make X exactly zero.

You must remove elements only from the two ends of the array.

If it is impossible to make X zero, return -1.

### Input

- An integer array `nums`.
- An integer X.

### Output

- The minimum number of removal operations.
- Return -1 if it is impossible.

### Example

```text
Input:
nums = [1, 1, 4, 2, 3]
x = 5

Output:
2

Explanation:

Remove 2 from the right.
Remove 3 from the right.

Remaining array:
[1, 1, 4]

Operations = 2
```

### Constraints

```text
1 <= nums.length <= 100000
1 <= nums[i] <= 100000
0 <= X <= 1000000000000
```

### Expected Approach

Transform the problem into finding the longest contiguous subarray whose sum equals `totalSum - X`.

---

## Problem 24: Minimum Swaps to Group All 1s Together

**Difficulty:** Medium

### Problem Statement

You are given a binary array `nums` containing only 0s and 1s.

You can swap any two elements in the array.

Your task is to find the minimum number of swaps required to bring all occurrences of 1 together in one contiguous group.

The final group of ones can appear at any position in the array.

Return the minimum number of swaps required.

### Input

- A binary integer array `nums`.

### Output

- An integer representing the minimum number of swaps.

### Example

```text
Input:
nums = [1, 0, 1, 0, 1]

Output:
1

Explanation:

There are three occurrences of 1.

Consider every window of size 3:

[1, 0, 1] -> 1 zero
[0, 1, 0] -> 2 zeros
[1, 0, 1] -> 1 zero

Only one swap is required to group all ones.
```

### Constraints

```text
1 <= nums.length <= 100000
nums[i] is either 0 or 1
```

### Expected Approach

Count the total number of ones. Use that count as the fixed window size and find the window containing the fewest zeros.

---

# 5. HashMap / HashSet + Sliding Window

**Pattern:** Track element frequencies, distinct elements or character counts inside the current window.

## Problem 25: Longest Substring Without Repeating Characters

**Difficulty:** Medium

### Problem Statement

You are given a string `s` that may contain uppercase letters, lowercase letters, digits, spaces and special characters.

Find the length of the longest contiguous substring in which no character appears more than once.

The same character may appear multiple times in the original string, but the selected substring must contain unique characters.

Return the maximum valid length.

### Input

- A string `s`.

### Output

- An integer representing the longest substring length.

### Example

```text
Input:
s = "pwwkew"

Output:
3

Explanation:

"wke" contains three unique characters.

"pw" has length 2.
"wke" has length 3.
"kew" has length 3.

Maximum length = 3.
```

### Constraints

```text
0 <= s.length <= 100000
```

### Expected Approach

Use a HashMap to store the most recent index of every character. When a duplicate appears, move the left pointer beyond its previous occurrence.

---

## Problem 26: Longest Substring with At Most K Distinct Characters

**Difficulty:** Medium

### Problem Statement

Given a string `s` and integer K, find the longest contiguous substring containing no more than K unique characters.

The frequency of each character is unrestricted, but the number of distinct characters must be at most K.

Return the maximum length.

### Input

- String `s`.
- Integer K.

### Output

- Maximum valid substring length.

### Example

```text
Input:
s = "araaci"
k = 2

Output:
4

Explanation:

"araa" contains:

a -> 3 occurrences
r -> 1 occurrence

Distinct characters = 2.

Maximum length = 4.
```

### Constraints

```text
0 <= s.length <= 100000
0 <= K <= 100000
```

### Expected Approach

Maintain character frequencies in a HashMap. Shrink when the map contains more than K distinct characters.

---

## Problem 27: Count Number of Substrings with Exactly K Distinct Characters

**Difficulty:** Hard

### Problem Statement

You are given a string `s` and a positive integer K.

Count the total number of contiguous substrings that contain exactly K distinct characters.

Different starting or ending positions represent different substrings, even if the resulting substring values are identical.

Return the total count.

### Input

- A string `s`.
- An integer K.

### Output

- A long integer representing the number of valid substrings.

### Example

```text
Input:
s = "pqpqs"
k = 2

Output:
7

Explanation:

Valid substrings:

"pq"
"pqp"
"pqpq"
"qp"
"qpq"
"pq"
"qs"

Total = 7.
```

### Constraints

```text
1 <= s.length <= 100000
1 <= K <= 26
s contains lowercase English letters.
```

### Expected Approach

Use the relationship:

`Exactly K = At Most K - At Most (K - 1)`

Implement an efficient at-most-K distinct substring counting function.

---

## Problem 28: Subarrays with K Different Integers

**Difficulty:** Hard

### Problem Statement

You are given an integer array `nums` and an integer K.

Count the total number of contiguous subarrays that contain exactly K distinct integer values.

A subarray is valid if the number of unique values inside it is exactly K, regardless of how frequently each value appears.

Return the total number of valid subarrays.

### Input

- An integer array `nums`.
- An integer K.

### Output

- A long integer representing the number of valid subarrays.

### Example

```text
Input:
nums = [1, 2, 1, 2, 3]
k = 2

Output:
7

Explanation:

The valid subarrays are:

[1, 2]
[1, 2, 1]
[1, 2, 1, 2]
[2, 1]
[2, 1, 2]
[1, 2]
[2, 3]

Total = 7.
```

### Constraints

```text
1 <= nums.length <= 20000
1 <= nums[i] <= nums.length
1 <= K <= nums.length
```

### Expected Approach

Use two at-most-K sliding window counts and subtract them.

---

## Problem 29: Find All Anagrams in a String

**Difficulty:** Medium

### Problem Statement

Given two strings `s` and `p`, identify all starting positions in `s` where a contiguous substring is an anagram of `p`.

An anagram must contain every character from `p` with exactly the same frequency.

Return all starting indices in ascending order.

### Input

- String `s`.
- String `p`.

### Output

- A list of starting indices.

### Example

```text
Input:
s = "abab"
p = "ab"

Output:
[0, 1, 2]

Explanation:

Index 0 -> "ab"
Index 1 -> "ba"
Index 2 -> "ab"

All three substrings are anagrams of "ab".
```

### Constraints

```text
1 <= s.length <= 30000
1 <= p.length <= 30000
s.length >= p.length
s and p contain lowercase English letters.
```

### Expected Approach

Use a fixed-size window and frequency comparison.

---

## Problem 30: Permutation in String

**Difficulty:** Medium

### Problem Statement

Given two strings `s1` and `s2`, determine whether any permutation of `s1` appears as a contiguous substring of `s2`.

The selected substring must have exactly the same length and character frequencies as `s1`.

Return true if at least one permutation exists; otherwise, return false.

### Input

- String `s1`.
- String `s2`.

### Output

- Boolean result.

### Example

```text
Input:
s1 = "ab"
s2 = "eidbaooo"

Output:
true

Explanation:

The substring "ba" occurs in s2.

"ba" is a permutation of "ab".
```

### Constraints

```text
1 <= s1.length <= 10000
1 <= s2.length <= 10000
```

### Expected Approach

Use a fixed-size frequency window equal to the length of `s1`.

---

## Problem 31: Longest Substring with Exactly K Distinct Characters

**Difficulty:** Medium

### Problem Statement

Given a string `s` and an integer K, find the longest contiguous substring that contains exactly K distinct characters.

All K distinct characters must appear at least once in the selected substring.

If no valid substring contains exactly K distinct characters, return 0.

### Input

- String `s`.
- Integer K.

### Output

- Maximum length of a substring containing exactly K distinct characters.

### Example

```text
Input:
s = "aabacbebebe"
k = 3

Output:
7

Explanation:

"cbebebe" contains:

c -> 1 occurrence
b -> 3 occurrences
e -> 3 occurrences

Distinct characters = 3.

Length = 7.
```

### Constraints

```text
1 <= s.length <= 100000
1 <= K <= 26
s contains lowercase English letters.
```

### Expected Approach

Use a frequency HashMap. Maintain a valid window with exactly K distinct characters and update the maximum length.

---

## Problem 32: Count Occurrences of Each Anagram

**Difficulty:** Medium

### Problem Statement

Given a text string `text` and a pattern string `pattern`, find the number of contiguous substrings in `text` that are anagrams of `pattern`.

Each matching substring must have exactly the same character frequencies as the pattern.

Return the total number of matching positions.

### Input

- String `text`.
- String `pattern`.

### Output

- An integer representing the total count.

### Example

```text
Input:
text = "cbaebabacd"
pattern = "abc"

Output:
2

Explanation:

"cba" at index 0 is an anagram.
"bac" at index 6 is an anagram.

Total occurrences = 2.
```

### Constraints

```text
1 <= text.length <= 100000
1 <= pattern.length <= text.length
```

### Expected Approach

Use a fixed-size sliding window and a frequency array or HashMap.

---

# 6. Sliding Window + Monotonic Deque

**Pattern:** Use a Deque to maintain elements in sorted order while efficiently finding the maximum or minimum of a window.

## Problem 33: Sliding Window Maximum

**Difficulty:** Hard

### Problem Statement

Given an integer array `nums` and a positive integer K, find the maximum element in every contiguous subarray of size K.

The window moves one position to the right after every calculation.

Return an array containing the maximum values of all windows.

The expected time complexity is O(N).

### Input

- Integer array `nums`.
- Integer K.

### Output

- Integer array containing window maximums.

### Example

```text
Input:
nums = [1, 3, -1, -3, 5, 3, 6, 7]
k = 3

Output:
[3, 3, 5, 5, 6, 7]
```

### Constraints

```text
1 <= nums.length <= 100000
1 <= K <= nums.length
```

### Expected Approach

Use a monotonic decreasing Deque storing indices.

---

## Problem 34: Sliding Window Minimum

**Difficulty:** Hard

### Problem Statement

You are given an integer array `nums` and an integer K.

For every contiguous window of size K, find the smallest element present in that window.

Return an array containing the minimum element of each window in order.

Your solution should run in O(N) time.

### Input

- Integer array `nums`.
- Integer K.

### Output

- Integer array containing the minimum value from every window.

### Example

```text
Input:
nums = [1, 3, -1, -3, 5, 3, 6, 7]
k = 3

Output:
[-1, -3, -3, -3, 3, 3]

Explanation:

[1, 3, -1] -> -1
[3, -1, -3] -> -3
[-1, -3, 5] -> -3
[-3, 5, 3] -> -3
[5, 3, 6] -> 3
[3, 6, 7] -> 3
```

### Constraints

```text
1 <= nums.length <= 100000
1 <= K <= nums.length
```

### Expected Approach

Use a monotonic increasing Deque storing indices.

---

## Problem 35: Shortest Subarray with Sum at Least K

**Difficulty:** Hard

### Problem Statement

You are given an integer array `nums`, which may contain positive numbers, negative numbers and zeros, along with an integer K.

Find the length of the shortest non-empty contiguous subarray whose sum is greater than or equal to K.

Unlike standard positive-number sliding window problems, the array may contain negative values.

If no valid subarray exists, return -1.

### Input

- Integer array `nums`.
- Integer K.

### Output

- Minimum valid subarray length.
- Return -1 if no valid subarray exists.

### Example

```text
Input:
nums = [2, -1, 2]
k = 3

Output:
3

Explanation:

The entire array [2, -1, 2] has sum 3.

No shorter subarray reaches the required sum.
```

### Constraints

```text
1 <= nums.length <= 100000
-100000 <= nums[i] <= 100000
1 <= K <= 100000000000000
```

### Expected Approach

Use prefix sums and a monotonic increasing Deque. A standard sum-based sliding window is not sufficient because negative values can decrease the sum.

---

## Problem 36: Constrained Subsequence Sum

**Difficulty:** Hard

### Problem Statement

You are given an integer array `nums` and an integer K.

Find the maximum possible sum of a non-empty subsequence such that the difference between the indices of every two consecutive selected elements is at most K.

You can skip elements, but the selected elements must remain in their original order.

Return the maximum subsequence sum.

### Input

- Integer array `nums`.
- Integer K.

### Output

- Integer representing the maximum valid subsequence sum.

### Example

```text
Input:
nums = [10, 2, -10, 5, 20]
k = 2

Output:
37

Explanation:

Select:
10 + 2 + 5 + 20 = 37

The distance between consecutive selected indices
does not exceed 2.
```

### Constraints

```text
1 <= nums.length <= 100000
-10000 <= nums[i] <= 10000
1 <= K <= nums.length
```

### Expected Approach

Use dynamic programming combined with a monotonic decreasing Deque.

---

## Problem 37: Jump Game VI

**Difficulty:** Hard

### Problem Statement

You are given an integer array `nums` and an integer K.

Initially, you are positioned at index 0.

From any position i, you can jump to any position between i+1 and i+K, provided the destination is within the array.

Each time you land on an index, you gain the value at that index.

Your goal is to reach the last index while maximizing the total score collected.

Return the maximum possible score.

### Input

- Integer array `nums`.
- Integer K.

### Output

- Maximum score obtainable from index 0 to the last index.

### Example

```text
Input:
nums = [1, -1, -2, 4, -7, 3]
k = 2

Output:
7

Explanation:

One optimal path is:

Index 0 -> Index 1 -> Index 3 -> Index 5

Score:
1 + (-1) + 4 + 3 = 7
```

### Constraints

```text
1 <= nums.length <= 100000
-10000 <= nums[i] <= 10000
1 <= K <= nums.length
```

### Expected Approach

Use dynamic programming and a monotonic decreasing Deque to find the maximum previous DP value within the allowed jump range.

---

## Problem 38: Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit

**Difficulty:** Medium

### Problem Statement

You are given an integer array `nums` and an integer limit.

Find the longest contiguous subarray such that the absolute difference between the maximum and minimum elements inside that subarray is less than or equal to the given limit.

A valid subarray may contain duplicate values.

Return the maximum possible length.

### Input

- Integer array `nums`.
- Integer limit.

### Output

- Integer representing the longest valid subarray length.

### Example

```text
Input:
nums = [8, 2, 4, 7]
limit = 4

Output:
2

Explanation:

[2, 4] -> Maximum = 4, Minimum = 2
Difference = 2

[4, 7] -> Maximum = 7, Minimum = 4
Difference = 3

Both are valid.

Maximum length = 2.
```

### Constraints

```text
1 <= nums.length <= 100000
1 <= nums[i] <= 1000000000
0 <= limit <= 1000000000
```

### Expected Approach

Maintain two Deques:

- A decreasing Deque for the maximum.
- An increasing Deque for the minimum.

Shrink when maximum minus minimum exceeds the limit.

---

# 7. Binary Search + Sliding Window

**Pattern:** Search over a possible answer and check whether that answer is feasible.

## Problem 39: Minimum Number of Days to Make M Bouquets

**Difficulty:** Medium

### Problem Statement

You are given an integer array `bloomDay`, where `bloomDay[i]` represents the day on which the ith flower blooms.

You need to prepare M bouquets.

Each bouquet must contain exactly K adjacent flowers. A flower can be used in only one bouquet.

You can make a bouquet on a particular day only if all the flowers required for that bouquet have already bloomed.

Find the minimum number of days required to prepare all M bouquets.

If it is impossible to prepare M bouquets, return -1.

### Input

- Integer array `bloomDay`.
- Integer M representing the required bouquets.
- Integer K representing the number of adjacent flowers per bouquet.

### Output

- Minimum number of days required.
- Return -1 if it is impossible.

### Example

```text
Input:
bloomDay = [1, 10, 3, 10, 2]
m = 3
k = 1

Output:
3

Explanation:

On day 3, flowers at indices 0, 2 and 4
have bloomed.

We can make three bouquets using one flower each.
```

### Constraints

```text
1 <= bloomDay.length <= 100000
1 <= bloomDay[i] <= 1000000000
1 <= M <= 1000000000
1 <= K <= bloomDay.length
```

### Expected Approach

Use binary search on the number of days. For each candidate day, count how many bouquets can be created using adjacent bloomed flowers.

---

## Problem 40: Frequency of the Most Frequent Element

**Difficulty:** Medium

### Problem Statement

You are given an integer array `nums` and an integer K.

You can perform at most K operations.

In one operation, you can select any element and increase its value by 1.

Your goal is to make as many elements as possible equal to the same value.

Return the maximum frequency that can be achieved after performing at most K operations.

You may choose any target value that is achievable through increment operations.

### Input

- Integer array `nums`.
- Integer K representing the maximum number of operations.

### Output

- Maximum achievable frequency.

### Example

```text
Input:
nums = [1, 2, 4]
k = 5

Output:
3

Explanation:

Increase 1 to 4 -> 3 operations.
Increase 2 to 4 -> 2 operations.

Final array:
[4, 4, 4]

Total operations = 5.
Maximum frequency = 3.
```

### Constraints

```text
1 <= nums.length <= 100000
1 <= nums[i] <= 100000
0 <= K <= 1000000000000
```

### Expected Approach

Sort the array and use a variable-size window. The rightmost element can act as the target value. Use the window sum to calculate the operations required.

---

## Problem 41: Maximum Average Subarray II

**Difficulty:** Hard

### Problem Statement

You are given an integer array `nums` and an integer K.

Find the maximum possible average value among all contiguous subarrays whose length is at least K.

Unlike fixed-size average problems, the selected subarray may contain more than K elements.

Return the maximum average with an acceptable precision of 1e-5.

### Input

- Integer array `nums`.
- Integer K representing the minimum allowed subarray length.

### Output

- A floating-point value representing the maximum possible average.

### Example

```text
Input:
nums = [1, 12, -5, -6, 50, 3]
k = 4

Output:
12.75

Explanation:

Subarray [12, -5, -6, 50, 3] has:
Sum = 54
Length = 5
Average = 10.8

Subarray [-5, -6, 50, 3] has:
Sum = 42
Length = 4
Average = 10.5

Subarray [12, -5, -6, 50] has:
Sum = 51
Length = 4
Average = 12.75

Maximum average = 12.75.
```

### Constraints

```text
1 <= nums.length <= 100000
1 <= K <= nums.length
-10000 <= nums[i] <= 10000
```

### Expected Approach

Use binary search on the average value and transform each element by subtracting the candidate average. Check whether any subarray of length at least K has a non-negative transformed sum.

---

## Problem 42: Maximum Candies Allocated to K Children

**Difficulty:** Medium

### Problem Statement

You are given an integer array `candies`, where each element represents the number of candies in a pile.

You also have K children.

You must distribute candies such that every child receives the same positive number of candies.

A single pile can be split into multiple portions, but candies from different piles cannot be combined to create one portion.

Each child must receive candies from exactly one portion of a single pile.

Find the maximum number of candies that each child can receive.

If it is impossible to give at least one candy to every child, return 0.

### Input

- Integer array `candies`.
- Integer K representing the number of children.

### Output

- Maximum equal number of candies per child.

### Example

```text
Input:
candies = [5, 8, 6]
k = 3

Output:
5

Explanation:

From the piles:

5 -> 1 portion of size 5
8 -> 1 portion of size 5
6 -> 1 portion of size 5

All three children receive 5 candies each.
```

### Constraints

```text
1 <= candies.length <= 100000
1 <= candies[i] <= 10000000
1 <= K <= 1000000000
```

### Expected Approach

Use binary search on the number of candies per child. For each candidate, calculate the number of portions that can be obtained.

---

# 8. Advanced Sliding Window

## Problem 43: Subarray Product Less Than K

**Difficulty:** Medium

### Problem Statement

You are given an array of positive integers `nums` and a positive integer K.

Count the number of contiguous, non-empty subarrays whose product of all elements is strictly less than K.

The product must be calculated using all elements inside the selected subarray.

Return the total number of valid subarrays.

### Input

- Integer array `nums`.
- Integer K.

### Output

- A long integer representing the total count.

### Example

```text
Input:
nums = [10, 5, 2, 6]
k = 100

Output:
8

Explanation:

Valid subarrays:

[10]
[5]
[2]
[6]
[10, 5]
[5, 2]
[2, 6]
[5, 2, 6]

Total = 8.
```

### Constraints

```text
1 <= nums.length <= 30000
1 <= nums[i] <= 1000
0 <= K <= 1000000000
```

### Expected Approach

Use a variable-size window with a running product. Shrink the window while the product is greater than or equal to K.

**Important:** If K is less than or equal to 1, the answer is 0.

---

## Problem 44: Binary Subarrays With Sum

**Difficulty:** Medium

### Problem Statement

You are given a binary array `nums` containing only 0s and 1s, along with an integer goal.

Count the total number of non-empty contiguous subarrays whose sum is exactly equal to goal.

The order of elements must be preserved, and each subarray must consist of consecutive elements.

Return the total count.

### Input

- Binary integer array `nums`.
- Integer goal.

### Output

- A long integer representing the number of matching subarrays.

### Example

```text
Input:
nums = [1, 0, 1, 0, 1]
goal = 2

Output:
4

Explanation:

Valid subarrays:

[1, 0, 1] at index 0
[1, 0, 1, 0] is not valid because sum = 2? 
[0, 1, 0, 1] at index 1
[1, 0, 1] at index 2
[1, 0, 1] at index 0 is counted once.

The four valid subarrays are:

[1, 0, 1] at index 0
[1, 0, 1, 0, 1] at index 0? No, sum = 3.
[0, 1, 0, 1] at index 1
[1, 0, 1] at index 2
[1, 0, 1] at index 0? 

```

### Correct Explanation

The four valid subarrays are:

```text
[1, 0, 1] at indices 0–2
[1, 0, 1, 0] at indices 0–3
[0, 1, 0, 1] at indices 1–4
[1, 0, 1] at indices 2–4
```

### Constraints

```text
1 <= nums.length <= 30000
nums[i] is either 0 or 1
0 <= goal <= nums.length
```

### Expected Approach

Use `atMost(goal) - atMost(goal - 1)` for a binary array. Alternatively, prefix sum with a frequency map also works.

---

## Problem 45: Count Number of Nice Subarrays

**Difficulty:** Medium

### Problem Statement

You are given an integer array `nums` and an integer K.

A contiguous subarray is called a nice subarray if it contains exactly K odd numbers.

Your task is to count the total number of non-empty contiguous subarrays that satisfy this condition.

The values of the elements do not matter beyond whether they are odd or even.

Return the total number of nice subarrays.

### Input

- Integer array `nums`.
- Integer K.

### Output

- A long integer representing the number of nice subarrays.

### Example

```text
Input:
nums = [1, 1, 2, 1, 1]
k = 3

Output:
2

Explanation:

Valid subarrays:

[1, 1, 2, 1]
[1, 2, 1, 1]

Each contains exactly three odd numbers.

Total = 2.
```

### Constraints

```text
1 <= nums.length <= 50000
1 <= nums[i] <= 100000
1 <= K <= nums.length
```

### Expected Approach

Convert each number into 1 if odd and 0 if even. Use exactly-K counting with two at-most-K windows.

---

## Problem 46: Number of Substrings Containing All Three Characters

**Difficulty:** Medium

### Problem Statement

You are given a string `s` containing only the characters `a`, `b` and `c`.

Count all non-empty contiguous substrings that contain at least one occurrence of each of the three characters.

A valid substring must contain at least one `a`, at least one `b` and at least one `c`.

Return the total number of valid substrings.

### Input

- A string `s` containing only a, b and c.

### Output

- A long integer representing the total number of valid substrings.

### Example

```text
Input:
s = "abcabc"

Output:
10

Explanation:

Every substring that contains all three characters is valid.

The total number of such substrings is 10.
```

### Constraints

```text
3 <= s.length <= 50000
s contains only a, b and c.
```

### Expected Approach

Maintain frequencies of the three characters. Once a window contains all three characters, count the valid extensions or shrink to find valid starting positions.

---

## Problem 47: Count Substrings That Satisfy K Constraint I

**Difficulty:** Medium

### Problem Statement

You are given a binary string `s` containing only 0s and 1s, and an integer K.

A substring is considered valid if at least one of the following conditions is true:

- The number of zeros in the substring is at most K.
- The number of ones in the substring is at most K.

A substring is valid if either condition is satisfied, including when both are satisfied.

Count all non-empty contiguous substrings that satisfy this condition.

### Input

- A binary string `s`.
- An integer K.

### Output

- A long integer representing the number of valid substrings.

### Example

```text
Input:
s = "10101"
k = 1

Output:
12
```

### Constraints

```text
1 <= s.length <= 100000
s contains only 0 and 1.
1 <= K <= s.length
```

### Expected Approach

Maintain zero and one counts inside the window. A window becomes invalid only when both counts exceed K.

---

## Problem 48: Take K of Each Character From Left and Right

**Difficulty:** Medium

### Problem Statement

You are given a string `s` containing only the characters `a`, `b` and `c`, along with an integer K.

You can remove characters only from the left end or right end of the string.

Your task is to remove the minimum number of characters such that the removed characters contain at least K occurrences of `a`, at least K occurrences of `b` and at least K occurrences of `c`.

If it is impossible to obtain K occurrences of every character, return -1.

Return the minimum number of operations required.

### Input

- String `s`.
- Integer K.

### Output

- Minimum number of removals.
- Return -1 if impossible.

### Example

```text
Input:
s = "aabaaaacaabc"
k = 2

Output:
8

Explanation:

One optimal selection is to remove:

"aabaaaac" from the left.

The remaining right-side characters contain
the required two occurrences of b and c,
while the removed portion contains enough a characters.

Total operations = 8.
```

### Constraints

```text
1 <= s.length <= 100000
s contains only a, b and c.
0 <= K <= s.length
```

### Expected Approach

Calculate the total frequency of each character. Instead of finding the minimum removed prefix and suffix, find the longest middle window that can remain while leaving at least K of each character outside it.

---

## Problem 49: Grumpy Bookstore Owner

**Difficulty:** Medium

### Problem Statement

A bookstore owner has customers arriving every minute.

You are given two integer arrays:

- `customers[i]`: Number of customers arriving during minute i.
- `grumpy[i]`: Whether the owner is grumpy during minute i.

If `grumpy[i]` is 0, all customers arriving during that minute are satisfied.

If `grumpy[i]` is 1, all customers arriving during that minute are dissatisfied.

The owner has a secret technique that can suppress grumpiness for exactly one continuous period of at most K minutes.

During this period, all customers are satisfied, regardless of the original grumpy value.

Find the maximum total number of satisfied customers after using this technique optimally.

### Input

- Integer array `customers`.
- Binary array `grumpy`.
- Integer K representing the maximum technique duration.

### Output

- Integer representing the maximum number of satisfied customers.

### Example

```text
Input:
customers = [1, 0, 1, 2, 1, 1, 7, 5]
grumpy    = [0, 1, 0, 1, 0, 1, 0, 1]
minutes = 3

Output:
16

Explanation:

Without using the technique, satisfied customers = 10.

Apply the technique for the best three-minute window.

Additional satisfied customers = 6.

Maximum satisfied customers = 16.
```

### Constraints

```text
1 <= customers.length <= 20000
customers.length == grumpy.length
0 <= customers[i] <= 1000
grumpy[i] is either 0 or 1
1 <= K <= customers.length
```

### Expected Approach

First calculate customers who are already satisfied. Then use a fixed-size window to maximize the additional customers gained from suppressing grumpiness.

---

## Problem 50: Maximum Points You Can Obtain from Cards

**Difficulty:** Medium

### Problem Statement

You are given an integer array `cardPoints`, where each element represents the points available on a card.

You must pick exactly K cards.

During each move, you can select one card either from the beginning or from the end of the array.

After selecting a card, it is removed from the array.

Your task is to maximize the total points collected after selecting exactly K cards.

You cannot select cards from the middle of the array.

### Input

- Integer array `cardPoints`.
- Integer K representing the number of cards to select.

### Output

- Maximum possible total points.

### Example

```text
Input:
cardPoints = [1, 2, 3, 4, 5, 6, 1]
k = 3

Output:
12

Explanation:

Choose the last three cards:

6 + 1 + 5 = 12

Another optimal selection:

1 + 2 + 9? No.

The maximum possible score is 12.
```

### Constraints

```text
1 <= cardPoints.length <= 100000
1 <= K <= cardPoints.length
1 <= cardPoints[i] <= 10000
```

### Expected Approach

Use the total sum minus the minimum sum of a contiguous subarray of size N-K.

---

# 9. Java 17 Templates

## Template 1: Fixed Size Window

```java
int left = 0;
int sum = 0;
int maxSum = Integer.MIN_VALUE;

for (int right = 0; right < arr.length; right++) {

    sum += arr[right];

    if (right - left + 1 == k) {

        maxSum = Math.max(maxSum, sum);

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

        // Remove outgoing element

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

        map.put(leftChar, map.get(leftChar) - 1);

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

    if (right >= k - 1) {
        System.out.println(arr[deque.peekFirst()]);
    }
}
```

## Template 6: Exactly K = At Most K - At Most K-1

```java
long exactlyK = atMostK(nums, k)
              - atMostK(nums, k - 1);
```

Applicable to:

- Subarrays with K Different Integers.
- Count Substrings with Exactly K Distinct Characters.
- Count Number of Nice Subarrays.
- Binary Subarrays With Sum.

---

# 10. Interview Priority Problems

Solve these first.

| Priority | Problem | Pattern |
|---|---|---|
| 1 | Maximum Sum Subarray of Size K | Fixed Window |
| 2 | First Negative Number in Every Window | Fixed Window + Queue |
| 3 | Maximum of All Subarrays of Size K | Monotonic Deque |
| 4 | Longest Substring Without Repeating Characters | HashMap |
| 5 | Longest Substring with At Most K Distinct Characters | HashMap |
| 6 | Fruit Into Baskets | Variable Window |
| 7 | Minimum Size Subarray Sum | Minimum Window |
| 8 | Minimum Window Substring | Frequency Map |
| 9 | Longest Repeating Character Replacement | Frequency Window |
| 10 | Permutation in String | Fixed Window + Frequency |
| 11 | Find All Anagrams in a String | Fixed Window + Frequency |
| 12 | Max Consecutive Ones III | Variable Window |
| 13 | Sliding Window Maximum | Monotonic Deque |
| 14 | Subarray Product Less Than K | Variable Window |
| 15 | Minimum Operations to Reduce X to Zero | Variable Window |

---

# 11. Pattern Identification

| Interview Question Clue | Pattern to Identify |
|---|---|
| Every subarray of size K | Fixed Window |
| Maximum sum of K elements | Fixed Window |
| Minimum sum of K elements | Fixed Window |
| Longest substring/subarray | Variable Window |
| At most K distinct elements | HashMap + Variable Window |
| Minimum length satisfying a condition | Shrinking Window |
| Anagrams / Permutations | Frequency Window |
| Maximum in every window | Monotonic Deque |
| Exactly K distinct elements | At Most K - At Most K-1 |
| Positive numbers + target sum | Variable Window |
| Negative numbers + shortest sum condition | Prefix Sum + Monotonic Deque |
| Maximize frequency using increments | Sorting + Sliding Window |
| Maximum average of length at least K | Binary Search + Prefix Sum |

---

# 12. Recommended Learning Schedule

| Day | Topics | Problems |
|---|---|---|
| Day 1 | Fixed Size Window | 1–5 |
| Day 2 | Anagrams and Permutations | 6–9 |
| Day 3 | Longest Variable Window | 10–18 |
| Day 4 | Minimum Variable Window | 19–24 |
| Day 5 | HashMap / HashSet | 25–32 |
| Day 6 | Monotonic Deque | 33–38 |
| Day 7 | Binary Search + Advanced | 39–50 |

---

# 13. Important Interview Theory Questions

1. What is Sliding Window?
2. What is the difference between Fixed and Variable Sliding Window?
3. What is the difference between a Subarray and a Subsequence?
4. Why is Sliding Window better than Brute Force for suitable problems?
5. What are the roles of left and right pointers?
6. When should we use `while` instead of `if`?
7. How do we calculate the current window size?
8. How do we maintain character frequencies using HashMap?
9. Why should we remove a key when its frequency becomes zero?
10. How can we count distinct elements in a window?
11. How can we solve exactly K distinct elements?
12. What is a Monotonic Queue?
13. What is the difference between a Monotonic Stack and a Monotonic Queue?
14. Why do we store indices rather than values in a Deque?
15. Why does standard sum-based Sliding Window fail with negative numbers?
16. When should we use Prefix Sum + HashMap?
17. When should we use Prefix Sum + Monotonic Deque?
18. What is the difference between finding the longest valid window and minimum valid window?
19. How do we solve substring permutation problems?
20. What is the time complexity of a standard sliding window algorithm?

---

# Final Preparation Strategy

For every problem, follow these steps:

1. Understand the problem statement and constraints.
2. Identify the expected Sliding Window pattern.
3. First think of a Brute Force solution.
4. Identify redundant calculations in the Brute Force solution.
5. Decide whether to use a fixed or variable window.
6. Determine whether a HashMap, HashSet, Queue or Deque is required.
7. Dry-run the solution using `left` and `right` pointers.
8. Implement the solution in Java 17.
9. Analyze time and space complexity.
10. Try solving it again without looking at the solution.

## Golden Rules

- Fixed K → Fixed Size Window.
- Longest valid window → Expand and shrink when invalid.
- Minimum valid window → Expand and shrink while valid.
- Frequency / Distinct → HashMap or Frequency Array.
- Maximum / Minimum in every window → Monotonic Deque.
- Exactly K → At Most K minus At Most K-1.
- Positive numbers + target sum → Standard Variable Window.
- Negative numbers + sum constraints → Consider Prefix Sum and Monotonic Deque.

**Target:** Complete all 50 problems, recognize the pattern within 2–3 minutes, and independently implement the Java 17 solution.

**Focus:** Pattern Recognition + Dry Runs + Java Coding + Complexity Analysis.

