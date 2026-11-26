
# ARRAYS DSA — COMPLETE PROBLEM STATEMENT WORKBOOK

**Target:** 5+ Years Experience | Product-Based Companies
**Language:** Java
**Total Problems:** 100
**Difficulty:** Easy → Medium → Hard

Each problem includes:
- Problem Statement
- Input and Output Examples
- Constraints / Assumptions
- Expected Pattern

---

# PHASE 1: ARRAYS FUNDAMENTALS

**Difficulty:** Easy

## 1. Find the Largest Element in an Array

**Problem Statement:**

Given an integer array, find and return the largest element.

Do not use sorting.

**Examples:**
- Input: `[10, 5, 20, 8, 15]`
- Output: `20`

- Input: `[-5, -2, -10]`
- Output: `-2`

**Expected Pattern:** Array Traversal

---

## 2. Find the Smallest Element in an Array

**Problem Statement:**

Given an integer array, find the smallest element without sorting the array.

**Examples:**
- Input: `[10, 5, 20, 8, 15]`
- Output: `5`

- Input: `[-5, -2, -10]`
- Output: `-10`

**Expected Pattern:** Array Traversal

---

## 3. Find the Second Largest Element

**Problem Statement:**

Given an array of integers, find the second-largest distinct element.

If no second-largest distinct element exists, return `-1`.

Do not sort the array.

**Examples:**
- Input: `[12, 35, 1, 10, 34, 1]`
- Output: `34`

- Input: `[10, 10, 10]`
- Output: `-1`

**Expected Pattern:** Single Traversal

---

## 4. Find the Second Smallest Element

**Problem Statement:**

Given an integer array, find the second-smallest distinct element.

Return `-1` if it does not exist.

**Examples:**
- Input: `[5, 2, 8, 1, 3]`
- Output: `2`

- Input: `[4, 4, 4]`
- Output: `-1`

**Expected Pattern:** Single Traversal

---

## 5. Calculate the Sum of Array Elements

**Problem Statement:**

Given an integer array, calculate the sum of all elements.

**Examples:**
- Input: `[1, 2, 3, 4, 5]`
- Output: `15`

- Input: `[-1, 2, -3, 4]`
- Output: `2`

**Expected Pattern:** Array Traversal

---

## 6. Reverse an Array

**Problem Statement:**

Given an integer array, reverse its elements in-place.

You must not use an additional array.

**Examples:**
- Input: `[1, 2, 3, 4, 5]`
- Output: `[5, 4, 3, 2, 1]`

- Input: `[10, 20, 30]`
- Output: `[30, 20, 10]`

**Expected Pattern:** Two Pointers

---

## 7. Check if an Array is Sorted

**Problem Statement:**

Given an integer array, determine whether it is sorted in non-decreasing order.

Return `true` if sorted; otherwise, return `false`.

**Examples:**
- Input: `[1, 2, 2, 3, 4]`
- Output: `true`

- Input: `[1, 3, 2, 4]`
- Output: `false`

**Expected Pattern:** Array Traversal

---

## 8. Find the Missing Number

**Problem Statement:**

An array contains `n` distinct numbers from the range `[0, n]`.

Exactly one number is missing.

Find and return the missing number.

**Examples:**
- Input: `[3, 0, 1]`
- Output: `2`

- Input: `[0, 1]`
- Output: `2`

**Expected Pattern:** Mathematics / XOR / Hashing

---

## 9. Linear Search

**Problem Statement:**

Given an integer array and a target value, return the index of the first occurrence of the target.

Return `-1` if the target does not exist.

**Examples:**
- Input: `arr = [10, 20, 30, 40], target = 30`
- Output: `2`

- Input: `arr = [1, 2, 3], target = 5`
- Output: `-1`

**Expected Pattern:** Linear Traversal

---

## 10. Find the Average of Array Elements

**Problem Statement:**

Given an integer array, calculate the average of all elements.

Return the result as a floating-point value.

**Examples:**
- Input: `[10, 20, 30, 40]`
- Output: `25.0`

- Input: `[1, 2, 2]`
- Output: `1.6667`

**Expected Pattern:** Array Traversal

---

# PHASE 2: BASIC ARRAY MANIPULATION

**Difficulty:** Easy–Medium

## 11. Left Rotate Array by One Position

**Problem Statement:**

Given an array, rotate it to the left by one position.

The first element should move to the last position.

**Examples:**
- Input: `[1, 2, 3, 4, 5]`
- Output: `[2, 3, 4, 5, 1]`

**Expected Pattern:** In-place Manipulation

---

## 12. Left Rotate Array by K Positions

**Problem Statement:**

Given an array and an integer `k`, rotate the array to the left by `k` positions.

If `k` is greater than the array length, handle it appropriately.

**Examples:**
- Input: `arr = [1, 2, 3, 4, 5], k = 2`
- Output: `[3, 4, 5, 1, 2]`

- Input: `arr = [1, 2, 3], k = 4`
- Output: `[2, 3, 1]`

**Expected Pattern:** Reversal Algorithm

---

## 13. Right Rotate Array by K Positions

**Problem Statement:**

Given an array and an integer `k`, rotate the array to the right by `k` positions.

**Examples:**
- Input: `arr = [1, 2, 3, 4, 5, 6, 7], k = 3`
- Output: `[5, 6, 7, 1, 2, 3, 4]`

**Expected Pattern:** Two Pointers / Reversal

---

## 14. Move All Zeros to the End

**Problem Statement:**

Given an integer array, move all zeros to the end while maintaining the relative order of non-zero elements.

Perform the operation in-place.

**Examples:**
- Input: `[0, 1, 0, 3, 12]`
- Output: `[1, 3, 12, 0, 0]`

**Expected Pattern:** Two Pointers

---

## 15. Remove Duplicates from Sorted Array

**Problem Statement:**

Given a sorted integer array, remove duplicate elements in-place so that each distinct element appears only once.

Return the number of unique elements.

The first `k` positions must contain the unique elements in sorted order.

**Examples:**
- Input: `[1, 1, 2]`
- Output: `k = 2`, Array = `[1, 2, ...]`

- Input: `[0, 0, 1, 1, 1, 2, 2, 3]`
- Output: `k = 4`, Array = `[0, 1, 2, 3, ...]`

**Expected Pattern:** Two Pointers

---

## 16. Remove a Given Element

**Problem Statement:**

Given an integer array and a target value, remove all occurrences of the target in-place.

Return the number of remaining elements.

The order of the remaining elements does not need to be preserved.

**Examples:**
- Input: `arr = [3, 2, 2, 3], val = 3`
- Output: `2`

- Input: `arr = [0, 1, 2, 2, 3, 0, 4, 2], val = 2`
- Output: `5`

**Expected Pattern:** Two Pointers

---

## 17. Merge Two Sorted Arrays

**Problem Statement:**

Given two sorted integer arrays, merge them into one sorted array.

The resulting array must contain all elements from both arrays.

**Examples:**
- Input: `[1, 3, 5]`, `[2, 4, 6]`
- Output: `[1, 2, 3, 4, 5, 6]`

**Expected Pattern:** Two Pointers

---

## 18. Find the Missing and Repeating Number

**Problem Statement:**

An array contains numbers from `1` to `n`.

One number appears twice, and another number is missing.

Find both numbers.

**Examples:**
- Input: `[3, 1, 2, 5, 3]`
- Output: `Repeating = 3, Missing = 4`

**Expected Pattern:** Hashing / Mathematics / XOR

---

## 19. Find the Duplicate Number

**Problem Statement:**

Given an integer array containing `n + 1` integers where every integer is in the range `[1, n]`, find the duplicate number.

Only one distinct number is duplicated, although it may appear more than twice.

Try solving without modifying the array and using constant extra space.

**Examples:**
- Input: `[1, 3, 4, 2, 2]`
- Output: `2`

- Input: `[3, 1, 3, 4, 2]`
- Output: `3`

**Expected Pattern:** Floyd's Cycle Detection / Binary Search

---

## 20. Rearrange Positive and Negative Numbers

**Problem Statement:**

Given an array containing positive and negative integers, rearrange the elements so that positive and negative numbers appear alternately.

Preserve the relative order of positive elements and negative elements.

Assume the array contains equal numbers of positive and negative elements.

**Examples:**
- Input: `[3, 1, -2, -5, 2, -4]`
- Output: `[3, -2, 1, -5, 2, -4]`

**Expected Pattern:** Array Partitioning / Two Pointers

---

# PHASE 3: HASHING AND FREQUENCY COUNTING

**Difficulty:** Easy–Medium

## 21. Two Sum

**Problem Statement:**

Given an integer array and a target value, find two distinct indices whose elements add up to the target.

Return the indices of the two elements.

Assume exactly one valid answer exists.

**Examples:**
- Input: `arr = [2, 7, 11, 15], target = 9`
- Output: `[0, 1]`

- Input: `arr = [3, 2, 4], target = 6`
- Output: `[1, 2]`

**Expected Pattern:** HashMap

---

## 22. Contains Duplicate

**Problem Statement:**

Given an integer array, determine whether any value appears at least twice.

Return `true` if duplicates exist; otherwise, return `false`.

**Examples:**
- Input: `[1, 2, 3, 1]`
- Output: `true`

- Input: `[1, 2, 3, 4]`
- Output: `false`

**Expected Pattern:** HashSet

---

## 23. Majority Element

**Problem Statement:**

Given an array of size `n`, find the element that appears more than `n / 2` times.

Assume such an element always exists.

**Examples:**
- Input: `[3, 2, 3]`
- Output: `3`

- Input: `[2, 2, 1, 1, 1, 2, 2]`
- Output: `2`

**Expected Pattern:** HashMap / Boyer-Moore Voting

---

## 24. Single Number

**Problem Statement:**

Given a non-empty integer array, every element appears exactly twice except for one element that appears once.

Find the element that appears only once.

Solve using linear time and constant extra space.

**Examples:**
- Input: `[2, 2, 1]`
- Output: `1`

- Input: `[4, 1, 2, 1, 2]`
- Output: `4`

**Expected Pattern:** XOR / Bit Manipulation

---

## 25. Find All Duplicates in an Array

**Problem Statement:**

Given an integer array of length `n` where each element is in the range `[1, n]`, return all elements that appear twice.

Solve without using extra space if possible.

**Examples:**
- Input: `[4, 3, 2, 7, 8, 2, 3, 1]`
- Output: `[2, 3]`

**Expected Pattern:** Hashing / Index Marking

---

## 26. Find All Numbers Disappeared in an Array

**Problem Statement:**

Given an array containing `n` integers where each integer is between `1` and `n`, return all numbers in the range that do not appear in the array.

**Examples:**
- Input: `[4, 3, 2, 7, 8, 2, 3, 1]`
- Output: `[5, 6]`

**Expected Pattern:** Index Marking / Hashing

---

## 27. Intersection of Two Arrays

**Problem Statement:**

Given two integer arrays, return their intersection.

Each element in the result must be unique, regardless of how many times it appears in either array.

**Examples:**
- Input: `[1, 2, 2, 1]`, `[2, 2]`
- Output: `[2]`

- Input: `[4, 9, 5]`, `[9, 4, 9, 8, 4]`
- Output: `[4, 9]`

**Expected Pattern:** HashSet

---

## 28. Union of Two Arrays

**Problem Statement:**

Given two arrays, return the union of their elements.

Every distinct element must appear exactly once in the result.

Return the result in sorted order.

**Examples:**
- Input: `[1, 2, 3, 4]`, `[3, 4, 5, 6]`
- Output: `[1, 2, 3, 4, 5, 6]`

**Expected Pattern:** HashSet / Two Pointers

---

## 29. Subarray Sum Equals K

**Problem Statement:**

Given an integer array and an integer `k`, return the total number of contiguous subarrays whose sum equals `k`.

The array may contain positive, negative and zero values.

**Examples:**
- Input: `arr = [1, 1, 1], k = 2`
- Output: `2`

- Input: `arr = [1, 2, 3], k = 3`
- Output: `2`

**Expected Pattern:** Prefix Sum + HashMap

---

## 30. Longest Consecutive Sequence

**Problem Statement:**

Given an unsorted integer array, find the length of the longest sequence of consecutive integers.

The consecutive numbers do not need to appear next to each other in the original array.

Your solution should run in O(n) average time.

**Examples:**
- Input: `[100, 4, 200, 1, 3, 2]`
- Output: `4`

Explanation: The longest sequence is `[1, 2, 3, 4]`.

- Input: `[0, 3, 7, 2, 5, 8, 4, 6, 0, 1]`
- Output: `9`

**Expected Pattern:** HashSet

---

# PHASE 4: TWO POINTERS

**Difficulty:** Easy–Hard

## 31. Two Sum II - Input Array Is Sorted

**Problem Statement:**

Given a sorted array of integers and a target, find two numbers whose sum equals the target.

Return their one-based indexes.

Exactly one solution exists, and the same element cannot be used twice.

**Examples:**
- Input: `arr = [2, 7, 11, 15], target = 9`
- Output: `[1, 2]`

**Expected Pattern:** Opposite-Direction Two Pointers

---

## 32. Find Pair With Given Sum

**Problem Statement:**

Given a sorted integer array and a target sum, determine whether any pair of distinct elements adds up to the target.

Return `true` if such a pair exists.

**Examples:**
- Input: `arr = [1, 2, 4, 6, 8], target = 10`
- Output: `true`

- Input: `arr = [1, 3, 5, 7], target = 20`
- Output: `false`

**Expected Pattern:** Two Pointers

---

## 33. Remove Duplicates from Sorted Array II

**Problem Statement:**

Given a sorted array, remove duplicates in-place so that each distinct element appears at most twice.

Return the new length and ensure the first `k` positions contain the valid elements.

**Examples:**
- Input: `[1, 1, 1, 2, 2, 3]`
- Output: `k = 5`, Array = `[1, 1, 2, 2, 3, ...]`

- Input: `[0, 0, 1, 1, 1, 1, 2, 3, 3]`
- Output: `k = 7`, Array = `[0, 0, 1, 1, 2, 3, 3, ...]`

**Expected Pattern:** Two Pointers

---

## 34. Move Zeros

**Problem Statement:**

Given an integer array, move all zeros to the end while preserving the relative order of non-zero elements.

Perform the operation in-place.

**Examples:**
- Input: `[0, 1, 0, 3, 12]`
- Output: `[1, 3, 12, 0, 0]`

**Expected Pattern:** Read and Write Pointers

---

## 35. Squares of a Sorted Array

**Problem Statement:**

Given a sorted integer array that may contain negative numbers, return a new array containing the squares of every number in sorted non-decreasing order.

**Examples:**
- Input: `[-4, -1, 0, 3, 10]`
- Output: `[0, 1, 9, 16, 100]`

**Expected Pattern:** Two Pointers

---

## 36. Container With Most Water

**Problem Statement:**

Given an array where each element represents the height of a vertical line, find two lines that together with the x-axis form a container holding the maximum amount of water.

The distance between the lines represents the width.

Return the maximum possible area.

**Examples:**
- Input: `[1, 8, 6, 2, 5, 4, 8, 3, 7]`
- Output: `49`

- Input: `[1, 1]`
- Output: `1`

**Expected Pattern:** Two Pointers / Greedy

---

## 37. 3Sum

**Problem Statement:**

Given an integer array, find all unique triplets `[a, b, c]` such that:

`a + b + c = 0`

The result must not contain duplicate triplets.

**Examples:**
- Input: `[-1, 0, 1, 2, -1, -4]`
- Output: `[[-1, -1, 2], [-1, 0, 1]]`

- Input: `[0, 1, 1]`
- Output: `[]`

**Expected Pattern:** Sorting + Two Pointers

---

## 38. 4Sum

**Problem Statement:**

Given an integer array and a target value, find all unique quadruplets whose sum equals the target.

The result must not contain duplicate quadruplets.

**Examples:**
- Input: `arr = [1, 0, -1, 0, -2, 2], target = 0`
- Output: `[[-2, -1, 1, 2], [-2, 0, 0, 2], [-1, 0, 0, 1]]`

**Expected Pattern:** Sorting + Two Pointers

---

## 39. Trapping Rain Water

**Problem Statement:**

Given an array representing the elevation map where each bar has width one, calculate how much rainwater can be trapped after raining.

**Examples:**
- Input: `[0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]`
- Output: `6`

- Input: `[4, 2, 0, 3, 2, 5]`
- Output: `9`

**Expected Pattern:** Two Pointers / Prefix and Suffix Maximum / Stack

---

## 40. Sort Colors

**Problem Statement:**

Given an array containing only `0`, `1`, and `2`, sort the array in-place so that elements of the same color are grouped together.

Do not use a built-in sorting algorithm.

**Examples:**
- Input: `[2, 0, 2, 1, 1, 0]`
- Output: `[0, 0, 1, 1, 2, 2]`

**Expected Pattern:** Dutch National Flag Algorithm

---

# PHASE 5: SLIDING WINDOW

**Difficulty:** Medium–Hard

## 41. Maximum Sum Subarray of Size K

**Problem Statement:**

Given an integer array and a positive integer `k`, find the maximum sum of any contiguous subarray of exactly `k` elements.

**Examples:**
- Input: `arr = [2, 1, 5, 1, 3, 2], k = 3`
- Output: `9`

Explanation: `[5, 1, 3]` has the maximum sum.

**Expected Pattern:** Fixed Sliding Window

---

## 42. Maximum Average Subarray I

**Problem Statement:**

Given an integer array and an integer `k`, find the contiguous subarray of length `k` that has the maximum average value.

Return the maximum average.

**Examples:**
- Input: `arr = [1, 12, -5, -6, 50, 3], k = 4`
- Output: `12.75`

**Expected Pattern:** Fixed Sliding Window

---

## 43. Minimum Size Subarray Sum

**Problem Statement:**

Given an array of positive integers and a target sum, find the minimum length of a contiguous subarray whose sum is greater than or equal to the target.

Return `0` if no such subarray exists.

**Examples:**
- Input: `target = 7, arr = [2, 3, 1, 2, 4, 3]`
- Output: `2`

Explanation: `[4, 3]` has sum 7.

**Expected Pattern:** Variable Sliding Window

---

## 44. Max Consecutive Ones

**Problem Statement:**

Given a binary array containing only `0` and `1`, find the maximum number of consecutive ones.

**Examples:**
- Input: `[1, 1, 0, 1, 1, 1]`
- Output: `3`

**Expected Pattern:** Sliding Window / Traversal

---

## 45. Max Consecutive Ones III

**Problem Statement:**

Given a binary array and an integer `k`, you can flip at most `k` zeros into ones.

Find the maximum number of consecutive ones possible after performing these operations.

**Examples:**
- Input: `arr = [1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0], k = 2`
- Output: `6`

**Expected Pattern:** Variable Sliding Window

---

## 46. Sliding Window Maximum

**Problem Statement:**

Given an integer array and a window size `k`, return the maximum element in every contiguous window of size `k`.

**Examples:**
- Input: `arr = [1, 3, -1, -3, 5, 3, 6, 7], k = 3`
- Output: `[3, 3, 5, 5, 6, 7]`

**Expected Pattern:** Monotonic Deque

---

## 47. First Negative Integer in Every Window of Size K

**Problem Statement:**

Given an integer array and a window size `k`, find the first negative number in every contiguous window.

If a window does not contain a negative number, return `0` for that window.

**Examples:**
- Input: `arr = [12, -1, -7, 8, -15, 30, 16, 28], k = 3`
- Output: `[-1, -1, -7, -15, -15, 0]`

**Expected Pattern:** Sliding Window + Queue

---

## 48. Count Subarrays With Product Less Than K

**Problem Statement:**

Given an array of positive integers and an integer `k`, count the number of contiguous subarrays whose product is strictly less than `k`.

**Examples:**
- Input: `arr = [10, 5, 2, 6], k = 100`
- Output: `8`

- Input: `arr = [1, 2, 3], k = 0`
- Output: `0`

**Expected Pattern:** Variable Sliding Window

---

## 49. Longest Subarray With At Most K Distinct Elements

**Problem Statement:**

Given an integer array and an integer `k`, find the length of the longest contiguous subarray containing at most `k` distinct elements.

**Examples:**
- Input: `arr = [1, 2, 1, 2, 3], k = 2`
- Output: `4`

- Input: `arr = [1, 2, 3, 4], k = 1`
- Output: `1`

**Expected Pattern:** Sliding Window + HashMap

---

## 50. Minimum Window Containing All Required Elements

**Problem Statement:**

Given two strings or character arrays, find the smallest contiguous window in the first that contains every required element from the second, including duplicate occurrences.

Return an empty result if no valid window exists.

**Examples:**
- Input: `source = "ADOBECODEBANC", target = "ABC"`
- Output: `"BANC"`

**Expected Pattern:** Variable Sliding Window + Frequency Map

---

# PHASE 6: PREFIX SUM AND DIFFERENCE ARRAY

**Difficulty:** Easy–Hard

## 51. Running Sum of Array

**Problem Statement:**

Given an integer array, return a new array where each position contains the sum of all elements from index `0` to that position.

**Examples:**
- Input: `[1, 2, 3, 4]`
- Output: `[1, 3, 6, 10]`

**Expected Pattern:** Prefix Sum

---

## 52. Find Pivot Index

**Problem Statement:**

Given an integer array, find the pivot index where the sum of all elements to the left equals the sum of all elements to the right.

If multiple pivot indexes exist, return the leftmost one.

Return `-1` if no pivot index exists.

**Examples:**
- Input: `[1, 7, 3, 6, 5, 6]`
- Output: `3`

**Expected Pattern:** Prefix Sum

---

## 53. Product of Array Except Self

**Problem Statement:**

Given an integer array, return an array where each position contains the product of all elements except the element at that position.

Do not use division.

Try to solve using O(1) extra space, excluding the output array.

**Examples:**
- Input: `[1, 2, 3, 4]`
- Output: `[24, 12, 8, 6]`

- Input: `[-1, 1, 0, -3, 3]`
- Output: `[0, 0, 9, 0, 0]`

**Expected Pattern:** Prefix and Suffix Products

---

## 54. Range Sum Query - Immutable

**Problem Statement:**

Given an integer array, preprocess it so that multiple queries can efficiently calculate the sum of elements between indexes `left` and `right`, inclusive.

Implement:
`sumRange(left, right)`

**Examples:**
- Input: `arr = [-2, 0, 3, -5, 2, -1]`
- Query: `sumRange(0, 2)`
- Output: `1`

**Expected Pattern:** Prefix Sum

---

## 55. Subarray Sum Equals K

**Problem Statement:**

Given an integer array and a target `k`, count the number of contiguous subarrays whose sum equals `k`.

The array may contain negative numbers and zeros.

**Examples:**
- Input: `arr = [1, 1, 1], k = 2`
- Output: `2`

- Input: `arr = [1, 2, 3], k = 3`
- Output: `2`

**Expected Pattern:** Prefix Sum + HashMap

---

## 56. Count Subarrays With Zero Sum

**Problem Statement:**

Given an integer array, count the number of contiguous subarrays whose sum is exactly zero.

The array may contain positive, negative and zero values.

**Examples:**
- Input: `[0, 0, 5, 5, 0, 0]`
- Output: `6`

- Input: `[1, -1, 2, -2]`
- Output: `3`

**Expected Pattern:** Prefix Sum + HashMap

---

## 57. Longest Subarray With Sum K

**Problem Statement:**

Given an integer array and an integer `k`, find the length of the longest contiguous subarray whose sum equals `k`.

The array may contain positive, negative and zero values.

**Examples:**
- Input: `arr = [10, 5, 2, 7, 1, 9], k = 15`
- Output: `4`

Explanation: `[5, 2, 7, 1]` has sum 15.

**Expected Pattern:** Prefix Sum + HashMap

---

## 58. Maximum Size Subarray Sum Equals K

**Problem Statement:**

Given an integer array and target `k`, find the maximum length of a contiguous subarray whose sum equals `k`.

If no such subarray exists, return `0`.

**Examples:**
- Input: `arr = [1, -1, 5, -2, 3], k = 3`
- Output: `4`

**Expected Pattern:** Prefix Sum + Earliest Index HashMap

---

## 59. Corporate Flight Bookings

**Problem Statement:**

There are `n` flights numbered from `1` to `n`.

You are given booking records where each record contains:

`[firstFlight, lastFlight, seatsBooked]`

Each booking adds the specified number of seats to every flight in the inclusive range.

Return an array containing the total number of booked seats for each flight.

**Examples:**
- Input: `n = 5`
- Bookings: `[[1, 2, 10], [2, 3, 20], [2, 5, 25]]`
- Output: `[10, 55, 45, 25, 25]`

**Expected Pattern:** Difference Array + Prefix Sum

---

## 60. 2D Matrix Range Sum Query

**Problem Statement:**

Given a matrix of integers, preprocess it so that multiple queries can efficiently calculate the sum of all elements inside a rectangular region.

Each query contains:
- Top-left row and column.
- Bottom-right row and column.

All boundaries are inclusive.

**Examples:**

Matrix:
`[[3, 0, 1, 4], [5, 6, 3, 2], [1, 2, 0, 1]]`

Query: Rows `1..2`, Columns `1..2`

Output: `11`

**Expected Pattern:** 2D Prefix Sum

---

# PHASE 7: BINARY SEARCH ON ARRAYS

**Difficulty:** Easy–Hard

## 61. Binary Search

**Problem Statement:**

Given a sorted integer array and a target value, find the index of the target.

Return `-1` if the target is not present.

Your solution must run in O(log n) time.

**Examples:**
- Input: `arr = [-1, 0, 3, 5, 9, 12], target = 9`
- Output: `4`

**Expected Pattern:** Binary Search

---

## 62. Search Insert Position

**Problem Statement:**

Given a sorted array of distinct integers and a target, return the index if the target exists.

Otherwise, return the index where the target should be inserted to maintain sorted order.

**Examples:**
- Input: `arr = [1, 3, 5, 6], target = 5`
- Output: `2`

- Input: `arr = [1, 3, 5, 6], target = 2`
- Output: `1`

**Expected Pattern:** Lower Bound

---

## 63. Find First and Last Position of Element

**Problem Statement:**

Given a sorted integer array that may contain duplicates and a target, find the first and last positions of the target.

Return `[-1, -1]` if the target is absent.

Your solution must run in O(log n) time.

**Examples:**
- Input: `arr = [5, 7, 7, 8, 8, 10], target = 8`
- Output: `[3, 4]`

**Expected Pattern:** Binary Search / Lower Bound / Upper Bound

---

## 64. Search in Rotated Sorted Array

**Problem Statement:**

An array was originally sorted in ascending order and then rotated at an unknown pivot.

Given the rotated array and a target, return the target's index.

Assume all elements are distinct.

Your solution must run in O(log n) time.

**Examples:**
- Input: `arr = [4, 5, 6, 7, 0, 1, 2], target = 0`
- Output: `4`

- Input: `arr = [4, 5, 6, 7, 0, 1, 2], target = 3`
- Output: `-1`

**Expected Pattern:** Modified Binary Search

---

## 65. Find Minimum in Rotated Sorted Array

**Problem Statement:**

Given an array that was originally sorted in ascending order and then rotated at an unknown pivot, find the minimum element.

All elements are distinct.

Your solution must run in O(log n) time.

**Examples:**
- Input: `[3, 4, 5, 1, 2]`
- Output: `1`

- Input: `[4, 5, 6, 7, 0, 1, 2]`
- Output: `0`

**Expected Pattern:** Binary Search

---

## 66. Find Peak Element

**Problem Statement:**

Given an integer array, find any peak element.

An element is a peak if it is strictly greater than its neighboring elements.

Assume values outside the array boundaries are negative infinity.

Your solution should run in O(log n) time.

**Examples:**
- Input: `[1, 2, 3, 1]`
- Output: `2`

- Input: `[1, 2, 1, 3, 5, 6, 4]`
- Output: `1` or `5`

**Expected Pattern:** Binary Search

---

## 67. Single Element in a Sorted Array

**Problem Statement:**

Given a sorted array where every element appears exactly twice except one element that appears once, find the single element.

Your solution must run in O(log n) time and O(1) extra space.

**Examples:**
- Input: `[1, 1, 2, 3, 3, 4, 4, 8, 8]`
- Output: `2`

**Expected Pattern:** Binary Search on Index Parity

---

## 68. Koko Eating Bananas

**Problem Statement:**

Koko has several piles of bananas and has `h` hours to finish eating them.

She chooses an integer eating speed `k` bananas per hour.

Each hour, she chooses one pile and eats up to `k` bananas from it. If the pile has fewer than `k`, she finishes it and cannot eat from another pile during that hour.

Find the minimum integer eating speed that allows her to finish all bananas within `h` hours.

**Examples:**
- Input: `piles = [3, 6, 7, 11], h = 8`
- Output: `4`

**Expected Pattern:** Binary Search on Answer

---

## 69. Capacity to Ship Packages Within D Days

**Problem Statement:**

A conveyor belt contains packages in a fixed order. Each package has a given weight.

You must ship all packages within `days` days.

Packages must be shipped in the given order, and the total weight shipped each day cannot exceed the ship's capacity.

Find the minimum ship capacity needed to ship all packages within the given number of days.

**Examples:**
- Input: `weights = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10], days = 5`
- Output: `15`

**Expected Pattern:** Binary Search on Answer

---

## 70. Median of Two Sorted Arrays

**Problem Statement:**

Given two sorted arrays, find the median of the combined sorted array.

The overall time complexity must be O(log(m + n)), preferably O(log(min(m, n))).

**Examples:**
- Input: `nums1 = [1, 3], nums2 = [2]`
- Output: `2.0`

- Input: `nums1 = [1, 2], nums2 = [3, 4]`
- Output: `2.5`

**Expected Pattern:** Binary Search on Partition

---

# PHASE 8: SORTING AND PARTITIONING

**Difficulty:** Easy–Hard

## 71. Sort an Array

**Problem Statement:**

Given an integer array, sort it in ascending order.

Implement an efficient sorting algorithm without using the built-in sorting method.

**Examples:**
- Input: `[5, 2, 3, 1]`
- Output: `[1, 2, 3, 5]`

**Expected Pattern:** Merge Sort / Quick Sort / Heap Sort

---

## 72. Sort Colors

**Problem Statement:**

Given an array containing only `0`, `1`, and `2`, sort it in-place without using a sorting library.

**Examples:**
- Input: `[2, 0, 2, 1, 1, 0]`
- Output: `[0, 0, 1, 1, 2, 2]`

**Expected Pattern:** Dutch National Flag

---

## 73. Merge Sorted Arrays In-Place

**Problem Statement:**

You are given two sorted arrays:

- `nums1` has `m` valid elements followed by `n` empty positions.
- `nums2` has `n` valid elements.

Merge `nums2` into `nums1` so that `nums1` becomes sorted.

Do not return a new array.

**Examples:**
- Input: `nums1 = [1, 2, 3, 0, 0, 0], m = 3`
- Input: `nums2 = [2, 5, 6], n = 3`
- Output: `[1, 2, 2, 3, 5, 6]`

**Expected Pattern:** Three Pointers

---

## 74. Merge Intervals

**Problem Statement:**

Given an array of intervals where each interval contains a start and end value, merge all overlapping intervals.

Return an array of non-overlapping intervals that cover the same ranges.

**Examples:**
- Input: `[[1, 3], [2, 6], [8, 10], [15, 18]]`
- Output: `[[1, 6], [8, 10], [15, 18]]`

**Expected Pattern:** Sorting + Greedy

---

## 75. Non-overlapping Intervals

**Problem Statement:**

Given a collection of intervals, find the minimum number of intervals that must be removed so that the remaining intervals do not overlap.

Intervals that touch at an endpoint are considered non-overlapping.

**Examples:**
- Input: `[[1, 2], [2, 3], [3, 4], [1, 3]]`
- Output: `1`

**Expected Pattern:** Sorting + Greedy

---

## 76. Insert Interval

**Problem Statement:**

You are given a sorted list of non-overlapping intervals and a new interval.

Insert the new interval into the list and merge any overlapping intervals.

Return the resulting list of non-overlapping intervals.

**Examples:**
- Input: `intervals = [[1, 3], [6, 9]], newInterval = [2, 5]`
- Output: `[[1, 5], [6, 9]]`

**Expected Pattern:** Interval Processing

---

## 77. Meeting Rooms

**Problem Statement:**

Given an array of meeting time intervals, determine whether a person can attend all meetings.

Return `true` if no meetings overlap; otherwise, return `false`.

**Examples:**
- Input: `[[0, 30], [5, 10], [15, 20]]`
- Output: `false`

- Input: `[[7, 10], [2, 4]]`
- Output: `true`

**Expected Pattern:** Sorting + Interval Comparison

---

## 78. Largest Number

**Problem Statement:**

Given a list of non-negative integers, arrange them so that they form the largest possible number.

Return the result as a string.

**Examples:**
- Input: `[10, 2]`
- Output: `"210"`

- Input: `[3, 30, 34, 5, 9]`
- Output: `"9534330"`

**Expected Pattern:** Custom Comparator + Sorting

---

## 79. Kth Largest Element in an Array

**Problem Statement:**

Given an integer array and an integer `k`, find the kth largest element.

The kth largest element is based on sorted order, not distinct values.

Try solving without completely sorting the array.

**Examples:**
- Input: `arr = [3, 2, 1, 5, 6, 4], k = 2`
- Output: `5`

- Input: `arr = [3, 2, 3, 1, 2, 4, 5, 5, 6], k = 4`
- Output: `4`

**Expected Pattern:** Quickselect / Heap

---

## 80. Find Median from Data Stream

**Problem Statement:**

Design a data structure that supports:

1. `addNum(num)` - Add an integer to the data stream.
2. `findMedian()` - Return the median of all numbers inserted so far.

The median is the middle element when the number of elements is odd, or the average of the two middle elements when even.

**Examples:**
- Add `1`
- Add `2`
- Find median -> `1.5`
- Add `3`
- Find median -> `2.0`

**Expected Pattern:** Two Heaps / PriorityQueue

---

# PHASE 9: GREEDY AND INTERVAL PROBLEMS

**Difficulty:** Medium–Hard

## 81. Best Time to Buy and Sell Stock

**Problem Statement:**

Given an array where each element represents the stock price on a particular day, find the maximum profit possible by buying once and selling once.

You must buy before selling.

Return `0` if no profit is possible.

**Examples:**
- Input: `[7, 1, 5, 3, 6, 4]`
- Output: `5`

- Input: `[7, 6, 4, 3, 1]`
- Output: `0`

**Expected Pattern:** Greedy / Minimum Tracking

---

## 82. Best Time to Buy and Sell Stock II

**Problem Statement:**

Given an array representing stock prices on each day, calculate the maximum profit by performing as many buy-and-sell transactions as desired.

You cannot hold multiple stocks simultaneously.

You must sell before buying again.

**Examples:**
- Input: `[7, 1, 5, 3, 6, 4]`
- Output: `7`

- Input: `[1, 2, 3, 4, 5]`
- Output: `4`

**Expected Pattern:** Greedy

---

## 83. Jump Game

**Problem Statement:**

You are given an array where each element represents the maximum number of steps you can jump forward from that position.

Starting at index `0`, determine whether you can reach the last index.

**Examples:**
- Input: `[2, 3, 1, 1, 4]`
- Output: `true`

- Input: `[3, 2, 1, 0, 4]`
- Output: `false`

**Expected Pattern:** Greedy

---

## 84. Jump Game II

**Problem Statement:**

Given an array where each element represents the maximum jump length from that position, find the minimum number of jumps required to reach the last index.

Assume the last index is always reachable.

**Examples:**
- Input: `[2, 3, 1, 1, 4]`
- Output: `2`

- Input: `[2, 3, 0, 1, 4]`
- Output: `2`

**Expected Pattern:** Greedy / BFS-style Range Expansion

---

## 85. Gas Station

**Problem Statement:**

There are `n` gas stations arranged in a circular route.

You are given:
- `gas[i]`: Amount of fuel available at station `i`.
- `cost[i]`: Fuel required to travel from station `i` to the next station.

Find the starting station index from which you can complete the entire circular journey.

Return `-1` if no valid starting station exists.

Assume the tank has unlimited capacity.

**Examples:**
- Input: `gas = [1, 2, 3, 4, 5]`
- Input: `cost = [3, 4, 5, 1, 2]`
- Output: `3`

**Expected Pattern:** Greedy

---

## 86. Candy

**Problem Statement:**

There are `n` children standing in a line. Each child has a rating.

You must distribute candies according to these rules:

1. Every child must receive at least one candy.
2. A child with a higher rating than an adjacent child must receive more candies than that neighbor.

Find the minimum total number of candies required.

**Examples:**
- Input: `[1, 0, 2]`
- Output: `5`

- Input: `[1, 2, 2]`
- Output: `4`

**Expected Pattern:** Greedy + Two Passes

---

## 87. Assign Cookies

**Problem Statement:**

You are given:
- An array `g` representing the minimum cookie size required by each child.
- An array `s` representing the available cookie sizes.

Each child can receive at most one cookie, and each cookie can be assigned to at most one child.

A child is satisfied if the assigned cookie size is at least their requirement.

Find the maximum number of satisfied children.

**Examples:**
- Input: `g = [1, 2, 3], s = [1, 1]`
- Output: `1`

- Input: `g = [1, 2], s = [1, 2, 3]`
- Output: `2`

**Expected Pattern:** Sorting + Greedy + Two Pointers

---

## 88. Non-overlapping Intervals

**Problem Statement:**

Given a collection of intervals, remove the minimum number of intervals so that no remaining intervals overlap.

**Examples:**
- Input: `[[1, 2], [2, 3], [3, 4], [1, 3]]`
- Output: `1`

**Expected Pattern:** Interval Scheduling + Greedy

---

## 89. Minimum Number of Arrows to Burst Balloons

**Problem Statement:**

You are given an array of balloon intervals.

Each balloon is represented by a horizontal interval `[start, end]`.

An arrow shot vertically at coordinate `x` bursts every balloon whose interval contains `x`.

Find the minimum number of arrows needed to burst all balloons.

**Examples:**
- Input: `[[10, 16], [2, 8], [1, 6], [7, 12]]`
- Output: `2`

**Expected Pattern:** Sorting + Greedy Intervals

---

## 90. Partition Labels

**Problem Statement:**

Given a string, partition it into as many parts as possible so that each character appears in at most one part.

Return the lengths of the partitions.

**Examples:**
- Input: `"ababcbacadefegdehijhklij"`
- Output: `[9, 7, 8]`

**Expected Pattern:** Greedy + Last Occurrence Tracking

---

# PHASE 10: ADVANCED ARRAYS AND MATRIX PROBLEMS

**Difficulty:** Medium–Hard

## 91. Maximum Subarray

**Problem Statement:**

Given an integer array, find the contiguous subarray with the largest possible sum.

Return the maximum sum.

The subarray must contain at least one element.

**Examples:**
- Input: `[-2, 1, -3, 4, -1, 2, 1, -5, 4]`
- Output: `6`

Explanation: `[4, -1, 2, 1]` has sum 6.

- Input: `[1]`
- Output: `1`

**Expected Pattern:** Kadane's Algorithm

---

## 92. Maximum Product Subarray

**Problem Statement:**

Given an integer array, find the contiguous subarray that produces the maximum product.

Return the maximum product.

The array may contain negative numbers and zeros.

**Examples:**
- Input: `[2, 3, -2, 4]`
- Output: `6`

- Input: `[-2, 0, -1]`
- Output: `0`

**Expected Pattern:** Dynamic Programming / Maximum and Minimum Product Tracking

---

## 93. Maximum Sum Circular Subarray

**Problem Statement:**

Given a circular integer array, find the maximum possible sum of a non-empty subarray.

A circular subarray may wrap around from the end of the array to the beginning.

**Examples:**
- Input: `[1, -2, 3, -2]`
- Output: `3`

- Input: `[5, -3, 5]`
- Output: `10`

**Expected Pattern:** Kadane's Algorithm

---

## 94. Set Matrix Zeroes

**Problem Statement:**

Given an `m x n` matrix, if any element is zero, set its entire row and column to zero.

Perform the transformation in-place.

Try to achieve O(1) extra space.

**Examples:**
- Input: `[[1,1,1],[1,0,1],[1,1,1]]`
- Output: `[[1,0,1],[0,0,0],[1,0,1]]`

**Expected Pattern:** Matrix Traversal / In-place Marking

---

## 95. Rotate Image

**Problem Statement:**

Given an `n x n` matrix representing an image, rotate it 90 degrees clockwise.

Modify the matrix in-place without using another matrix.

**Examples:**
- Input: `[[1,2,3],[4,5,6],[7,8,9]]`
- Output: `[[7,4,1],[8,5,2],[9,6,3]]`

**Expected Pattern:** Matrix Transpose + Reverse

---

## 96. Spiral Matrix

**Problem Statement:**

Given an `m x n` matrix, return all elements in spiral order.

Start from the top-left corner and move:
1. Left to right.
2. Top to bottom.
3. Right to left.
4. Bottom to top.

Continue inward until every element is visited.

**Examples:**
- Input: `[[1,2,3],[4,5,6],[7,8,9]]`
- Output: `[1,2,3,6,9,8,7,4,5]`

**Expected Pattern:** Matrix Boundary Traversal

---

## 97. Search a 2D Matrix

**Problem Statement:**

You are given an `m x n` matrix with these properties:

1. Each row is sorted in ascending order.
2. The first element of each row is greater than the last element of the previous row.

Given a target, determine whether it exists in the matrix.

Your solution must run in O(log(m × n)) time.

**Examples:**
- Input: `matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]]`
- Input: `target = 3`
- Output: `true`

**Expected Pattern:** Binary Search

---

## 98. Game of Life

**Problem Statement:**

Given an `m x n` board containing only `0` and `1`, update the board according to Conway's Game of Life rules.

For every cell:
1. A live cell with fewer than two live neighbors dies.
2. A live cell with two or three live neighbors survives.
3. A live cell with more than three live neighbors dies.
4. A dead cell with exactly three live neighbors becomes alive.

All cells must be updated simultaneously.

Try to solve in-place.

**Examples:**
- Input: `[[0,1,0],[0,0,1],[1,1,1],[0,0,0]]`
- Output: `[[0,0,0],[1,0,1],[0,1,1],[0,1,0]]`

**Expected Pattern:** Matrix Traversal / In-place State Encoding

---

## 99. First Missing Positive

**Problem Statement:**

Given an unsorted integer array, find the smallest missing positive integer.

Your algorithm must run in O(n) time and use O(1) extra space.

**Examples:**
- Input: `[1, 2, 0]`
- Output: `3`

- Input: `[3, 4, -1, 1]`
- Output: `2`

- Input: `[7, 8, 9, 11, 12]`
- Output: `1`

**Expected Pattern:** Index Placement / Cyclic Sort

---

## 100. Maximum Sum Rectangle in a 2D Matrix

**Problem Statement:**

Given an `m x n` matrix containing positive and negative integers, find the rectangular submatrix with the maximum possible sum.

The rectangle must contain at least one element.

Return the maximum sum.

**Examples:**

Input:
`[[1, 2, -1], [-3, 4, 5], [2, -1, 3]]`

Output: `13`

Explanation: The rectangle containing `[4, 5, -1, 3]` has sum 11; the maximum rectangle is determined by evaluating all valid row and column ranges.

**Expected Pattern:** 2D Prefix Sum / Kadane's Algorithm + Compression

---

# FINAL PRACTICE CHECKLIST

## Pattern Mastery

- [ ] Array Traversal
- [ ] In-place Modification
- [ ] Two Pointers
- [ ] HashMap
- [ ] HashSet
- [ ] Frequency Counting
- [ ] Sliding Window
- [ ] Prefix Sum
- [ ] Difference Array
- [ ] Binary Search
- [ ] Binary Search on Answer
- [ ] Sorting
- [ ] Custom Comparator
- [ ] Merge Intervals
- [ ] Greedy
- [ ] Kadane's Algorithm
- [ ] Monotonic Deque
- [ ] Heap / PriorityQueue
- [ ] Matrix Traversal
- [ ] Cyclic Sort

## Problem Completion Tracker

| Phase | Problems | Completed |
|---|---:|---|
| 1. Fundamentals | 10 | 0/10 |
| 2. Basic Manipulation | 10 | 0/10 |
| 3. Hashing | 10 | 0/10 |
| 4. Two Pointers | 10 | 0/10 |
| 5. Sliding Window | 10 | 0/10 |
| 6. Prefix Sum | 10 | 0/10 |
| 7. Binary Search | 10 | 0/10 |
| 8. Sorting | 10 | 0/10 |
| 9. Greedy | 10 | 0/10 |
| 10. Advanced Arrays | 10 | 0/10 |
| **Total** | **100** | **0/100** |

---

# SOLVING RULES

For every problem, maintain the following notes:

1. Problem statement.
2. Brute-force approach.
3. Brute-force Java implementation.
4. Optimized approach.
5. Optimized Java implementation.
6. Time complexity.
7. Space complexity.
8. Dry run with sample input.
9. Edge cases.
10. Important interview observations.

### Revision Strategy

- Day 1: Solve the problem.
- Day 2 or 3: Reimplement without referring to notes.
- Day 7: Solve again and explain the approach.
- Day 15: Revisit difficult problems.

### Important Interview Goal

Do not just complete 100 problems.

You should be able to:
- Identify the appropriate pattern.
- Explain why brute force is inefficient.
- Derive the optimized solution.
- Write clean Java code.
- Explain time and space complexity.
- Handle edge cases independently.

**Master the patterns, not the solutions.**
