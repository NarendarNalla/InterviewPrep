
# STRING DSA — COMPLETE PROBLEM STATEMENT WORKBOOK

**Target:** 5+ Years Experience | Product-Based Companies
**Language:** Java
**Total:** 118 Problems
**Difficulty:** Easy → Medium → Hard

---

# PHASE 1: STRING FUNDAMENTALS

**Goal:** Understand string manipulation, character operations and basic traversal.

## 1. Reverse a String

**Difficulty:** Easy

### Problem Statement
Given a string `s`, reverse the order of its characters and return the reversed string.

### Examples
Input: `s = "hello"`
Output: `"olleh"`

Input: `s = "Java"`
Output: `"avaJ"`

### Constraints
- 1 <= s.length <= 10^5
- String may contain uppercase and lowercase letters.

### Expected Approach
- Two Pointers
- StringBuilder
- Character Array

---

## 2. Reverse Words in a String

**Difficulty:** Medium

### Problem Statement
Given a string containing multiple words separated by spaces, reverse the order of the words.

Remove leading and trailing spaces and ensure that multiple spaces between words are replaced by a single space.

### Examples
Input: `"the sky is blue"`
Output: `"blue is sky the"`

Input: `"  hello   world  "`
Output: `"world hello"`

### Constraints
- 1 <= s.length <= 10^4

### Expected Approach
- String Manipulation
- Two Pointers
- StringBuilder

---

## 3. Check if a String is Palindrome

**Difficulty:** Easy

### Problem Statement
Given a string, determine whether it reads the same forward and backward.

Return `true` if it is a palindrome; otherwise, return `false`.

### Examples
Input: `"madam"`
Output: `true`

Input: `"hello"`
Output: `false`

### Expected Approach
- Two Pointers
- Character Comparison

---

## 4. Convert Uppercase to Lowercase

**Difficulty:** Easy

### Problem Statement
Given a string containing uppercase and lowercase English letters, convert all uppercase characters into lowercase without using the built-in `toLowerCase()` method.

### Examples
Input: `"HELLO Java"`
Output: `"hello java"`

Input: `"HeLLo"`
Output: `"hello"`

### Expected Approach
- ASCII Values
- Character Manipulation

---

## 5. Count Vowels and Consonants

**Difficulty:** Easy

### Problem Statement
Given a string containing English alphabet characters, count the number of vowels and consonants.

Consider `a, e, i, o, u` as vowels.

### Examples
Input: `"programming"`
Output: `Vowels = 3, Consonants = 8`

Input: `"hello"`
Output: `Vowels = 2, Consonants = 3`

### Expected Approach
- String Traversal
- Character Comparison

---

## 6. Remove Spaces from a String

**Difficulty:** Easy

### Problem Statement
Given a string containing spaces, remove all whitespace characters and return the resulting string.

### Examples
Input: `"Java Programming Language"`
Output: `"JavaProgrammingLanguage"`

Input: `"a b c d"`
Output: `"abcd"`

### Expected Approach
- String Traversal
- StringBuilder

---

## 7. Remove a Given Character

**Difficulty:** Easy

### Problem Statement
Given a string `s` and a character `ch`, remove all occurrences of `ch` from the string.

### Examples
Input: `s = "programming", ch = 'm'`
Output: `"prograing"`

Input: `s = "banana", ch = 'a'`
Output: `"bnn"`

### Expected Approach
- String Traversal
- StringBuilder

---

## 8. Find Length Without Using length()

**Difficulty:** Easy

### Problem Statement
Given a string, calculate its length without using the built-in `length()` method.

### Examples
Input: `"Hello"`
Output: `5`

Input: `"Java Programming"`
Output: `16`

### Expected Approach
- Character Array
- Iteration

---

## 9. Find First and Last Occurrence of a Character

**Difficulty:** Easy

### Problem Statement
Given a string `s` and a character `ch`, find the first and last positions where the character appears.

Return `-1` for both positions if the character does not exist.

Use zero-based indexing.

### Examples
Input: `s = "programming", ch = 'g'`
Output: `First = 3, Last = 10`

Input: `s = "hello", ch = 'z'`
Output: `First = -1, Last = -1`

### Expected Approach
- String Traversal

---

## 10. Check if Two Strings are Equal

**Difficulty:** Easy

### Problem Statement
Given two strings, determine whether they contain exactly the same characters in the same order.

Do not use the built-in `equals()` method.

### Examples
Input: `s1 = "java", s2 = "java"`
Output: `true`

Input: `s1 = "Java", s2 = "java"`
Output: `false`

### Expected Approach
- String Traversal
- Character Comparison

---

# PHASE 2: FREQUENCY COUNTING AND HASHING

**Goal:** Master character frequency arrays, HashMap and HashSet.

## 11. Find Frequency of Each Character

**Difficulty:** Easy

### Problem Statement
Given a string, calculate the frequency of every distinct character.

Display each character along with the number of occurrences.

### Examples
Input: `"programming"`

Output:
- p = 1
- r = 2
- o = 1
- g = 2
- a = 1
- m = 2
- i = 1
- n = 1

### Expected Approach
- Frequency Array
- HashMap

---

## 12. First Non-Repeating Character

**Difficulty:** Easy

### Problem Statement
Given a string, find the first character that appears exactly once.

Return `-1` if every character appears more than once.

### Examples
Input: `"leetcode"`
Output: `'l'`

Input: `"aabb"`
Output: `-1`

### Expected Approach
- Frequency Array
- HashMap

---

## 13. First Repeating Character

**Difficulty:** Easy

### Problem Statement
Given a string, find the first character that repeats when traversing from left to right.

### Examples
Input: `"abccba"`
Output: `'c'`

Input: `"abcdef"`
Output: `-1`

### Expected Approach
- HashSet
- Frequency Array

---

## 14. Check if Two Strings are Anagrams

**Difficulty:** Easy

### Problem Statement
Given two strings, determine whether one string can be rearranged to form the other.

Both strings must contain exactly the same characters with identical frequencies.

### Examples
Input: `s1 = "listen", s2 = "silent"`
Output: `true`

Input: `s1 = "hello", s2 = "world"`
Output: `false`

### Expected Approach
- Frequency Array
- Sorting
- HashMap

---

## 15. Find Duplicate Characters

**Difficulty:** Easy

### Problem Statement
Given a string, identify all characters that appear more than once.

Display each duplicate character and its frequency.

### Examples
Input: `"programming"`

Output:
- r = 2
- g = 2
- m = 2

### Expected Approach
- HashMap
- Frequency Array

---

## 16. Check if Two Strings are Isomorphic

**Difficulty:** Medium

### Problem Statement
Two strings are isomorphic if every character in the first string can be consistently mapped to exactly one character in the second string.

The mapping must preserve character order and must be one-to-one.

Determine whether two given strings are isomorphic.

### Examples
Input: `s = "egg", t = "add"`
Output: `true`

Input: `s = "foo", t = "bar"`
Output: `false`

Input: `s = "paper", t = "title"`
Output: `true`

### Expected Approach
- HashMap
- Character Mapping
- Two Arrays

---

## 17. Group Anagrams

**Difficulty:** Medium

### Problem Statement
Given an array of strings, group together all strings that are anagrams of one another.

The order of groups does not matter.

### Examples
Input:
`["eat", "tea", "tan", "ate", "nat", "bat"]`

Output:
`[["eat","tea","ate"],["tan","nat"],["bat"]]`

### Expected Approach
- HashMap
- Sorting
- Frequency Signature

---

## 18. Sort Characters by Frequency

**Difficulty:** Medium

### Problem Statement
Given a string, rearrange its characters in descending order based on their frequency.

If multiple characters have the same frequency, any order is acceptable.

### Examples
Input: `"tree"`
Output: `"eert"` or `"eetr"`

Input: `"cccaaa"`
Output: `"aaaccc"` or `"cccaaa"`

### Expected Approach
- HashMap
- PriorityQueue
- Sorting

---

## 19. Find Most Frequent Character

**Difficulty:** Easy

### Problem Statement
Given a string, find the character that occurs the maximum number of times.

If multiple characters have the same maximum frequency, return the character that appears first in the string.

### Examples
Input: `"success"`
Output: `'s'`

Input: `"aabb"`
Output: `'a'`

### Expected Approach
- Frequency Array
- HashMap

---

## 20. Ransom Note

**Difficulty:** Easy

### Problem Statement
You are given two strings, `ransomNote` and `magazine`.

Determine whether the characters available in `magazine` can be used to construct `ransomNote`.

Each character in `magazine` can be used only once.

### Examples
Input:
`ransomNote = "a", magazine = "b"`
Output: `false`

Input:
`ransomNote = "aa", magazine = "aab"`
Output: `true`

### Expected Approach
- Frequency Counting
- HashMap

---

## 21. Valid Anagram

**Difficulty:** Easy

### Problem Statement
Given two strings `s` and `t`, determine whether `t` is an anagram of `s`.

Anagrams contain the same characters with the same frequencies, regardless of order.

### Examples
Input: `s = "anagram", t = "nagaram"`
Output: `true`

Input: `s = "rat", t = "car"`
Output: `false`

### Expected Approach
- Frequency Array
- Sorting

---

## 22. Word Pattern

**Difficulty:** Easy

### Problem Statement
Given a pattern string and a sentence containing words separated by spaces, determine whether the sentence follows the given pattern.

Each pattern character must map to exactly one unique word, and each word must map to exactly one pattern character.

### Examples
Input:
`pattern = "abba", s = "dog cat cat dog"`
Output: `true`

Input:
`pattern = "abba", s = "dog cat cat fish"`
Output: `false`

### Expected Approach
- HashMap
- HashSet
- Bijective Mapping

---

## 23. Find Common Characters

**Difficulty:** Easy

### Problem Statement
Given an array of lowercase strings, return all characters that appear in every string.

If a character appears multiple times in every string, include it that many times.

### Examples
Input:
`["bella", "label", "roller"]`

Output:
`["e", "l", "l"]`

### Expected Approach
- Frequency Array
- Minimum Frequency

---

## 24. Determine if Two Strings are Close

**Difficulty:** Medium

### Problem Statement
Two strings are considered close if one can be transformed into the other using these operations:

1. Swap any two existing characters.
2. Transform every occurrence of one existing character into another existing character, and vice versa.

Determine whether two given strings are close.

### Examples
Input: `word1 = "abc", word2 = "bca"`
Output: `true`

Input: `word1 = "a", word2 = "aa"`
Output: `false`

### Expected Approach
- Frequency Counting
- Sorting Frequencies
- HashSet

---

# PHASE 3: TWO POINTERS

**Goal:** Solve problems using left and right pointers.

## 25. Valid Palindrome

**Difficulty:** Easy

### Problem Statement
Given a string, determine whether it is a palindrome after converting uppercase letters to lowercase and removing all non-alphanumeric characters.

### Examples
Input: `"A man, a plan, a canal: Panama"`
Output: `true`

Input: `"race a car"`
Output: `false`

### Expected Approach
- Two Pointers
- Character Filtering

---

## 26. Valid Palindrome II

**Difficulty:** Easy

### Problem Statement
Given a string, determine whether it can become a palindrome by deleting at most one character.

### Examples
Input: `"aba"`
Output: `true`

Input: `"abca"`
Output: `true`

Input: `"abc"`
Output: `false`

### Expected Approach
- Two Pointers
- Greedy

---

## 27. Reverse Vowels of a String

**Difficulty:** Easy

### Problem Statement
Given a string, reverse only the vowels while keeping all other characters in their original positions.

### Examples
Input: `"hello"`
Output: `"holle"`

Input: `"leetcode"`
Output: `"leotcede"`

### Expected Approach
- Two Pointers
- Character Array

---

## 28. Reverse Only Letters

**Difficulty:** Easy

### Problem Statement
Given a string containing English letters and special characters, reverse only the letters.

All special characters must remain at their original indexes.

### Examples
Input: `"ab-cd"`
Output: `"dc-ba"`

Input: `"a-bC-dEf-ghIj"`
Output: `"j-Ih-gfE-dCba"`

### Expected Approach
- Two Pointers
- Character Array

---

## 29. Merge Strings Alternately

**Difficulty:** Easy

### Problem Statement
Given two strings, merge them by taking one character alternately from each string, starting with the first string.

If one string is longer, append its remaining characters.

### Examples
Input: `word1 = "abc", word2 = "pqr"`
Output: `"apbqcr"`

Input: `word1 = "ab", word2 = "pqrs"`
Output: `"apbqrs"`

### Expected Approach
- Two Pointers
- StringBuilder

---

## 30. Is Subsequence

**Difficulty:** Easy

### Problem Statement
Given two strings `s` and `t`, determine whether `s` is a subsequence of `t`.

A subsequence is formed by deleting zero or more characters without changing the relative order of the remaining characters.

### Examples
Input: `s = "abc", t = "ahbgdc"`
Output: `true`

Input: `s = "axc", t = "ahbgdc"`
Output: `false`

### Expected Approach
- Two Pointers
- Greedy

---

## 31. Compare Version Numbers

**Difficulty:** Medium

### Problem Statement
Given two version strings consisting of numeric components separated by dots, compare them.

Treat missing components as zero and ignore leading zeros in each component.

Return:
- -1 if version1 is smaller.
- 1 if version1 is greater.
- 0 if both are equal.

### Examples
Input: `"1.01", "1.001"`
Output: `0`

Input: `"1.0", "1.0.0"`
Output: `0`

Input: `"0.1", "1.1"`
Output: `-1`

### Expected Approach
- Two Pointers
- String Parsing

---

## 32. String Compression

**Difficulty:** Medium

### Problem Statement
Given an array of characters, compress it in-place.

For consecutive repeating characters, keep one character followed by its count if the count is greater than one.

Return the new length of the compressed array.

If the count is 12, store the digits '1' and '2' separately.

### Examples
Input: `['a','a','b','b','c','c','c']`
Output: Length = 6, Array = `['a','2','b','2','c','3']`

Input: `['a']`
Output: Length = 1, Array = `['a']`

### Expected Approach
- Two Pointers
- In-place Modification

---

## 33. Backspace String Compare

**Difficulty:** Easy

### Problem Statement
Given two strings containing lowercase letters and the character `#`, compare them after processing backspaces.

The `#` character removes the previous valid character, if one exists.

Determine whether the final strings are equal.

### Examples
Input: `s = "ab#c", t = "ad#c"`
Output: `true`

Input: `s = "a#c", t = "b"`
Output: `false`

### Expected Approach
- Two Pointers
- Stack
- Reverse Traversal

---

## 34. Container-style Character Pair Problems

**Difficulty:** Medium

### Problem Statement
Given a string containing lowercase English letters, find the maximum number of matching character pairs that can be formed.

Each character can belong to only one pair.

### Examples
Input: `"aabbcc"`
Output: `3`

Input: `"aaaaa"`
Output: `2`

### Expected Approach
- Two Pointers
- Frequency Counting

---

## 35. Minimum Length After Deleting Similar Ends

**Difficulty:** Medium

### Problem Statement
Given a string, repeatedly remove matching characters from both ends.

During each operation:
1. The first and last characters must be equal.
2. Remove the longest possible prefix and suffix consisting of that character.

Return the minimum possible length of the remaining string.

### Examples
Input: `"ca"`
Output: `2`

Input: `"cabaabac"`
Output: `0`

Input: `"aabccabba"`
Output: `3`

### Expected Approach
- Two Pointers
- Greedy

---

# PHASE 4: SLIDING WINDOW

**Goal:** Master fixed and variable sliding window patterns.

## 36. Maximum Number of Vowels in a Substring

**Difficulty:** Medium

### Problem Statement
Given a string `s` and an integer `k`, find the maximum number of vowels in any substring of length exactly `k`.

### Examples
Input: `s = "abciiidef", k = 3`
Output: `3`

Input: `s = "aeiou", k = 2`
Output: `2`

### Expected Approach
- Fixed Sliding Window

---

## 37. Longest Substring Without Repeating Characters

**Difficulty:** Medium

### Problem Statement
Given a string, find the length of the longest substring that contains no repeated characters.

A substring must consist of consecutive characters.

### Examples
Input: `"abcabcbb"`
Output: `3`

Input: `"bbbbb"`
Output: `1`

Input: `"pwwkew"`
Output: `3`

### Expected Approach
- Variable Sliding Window
- HashSet
- HashMap

---

## 38. Longest Repeating Character Replacement

**Difficulty:** Medium

### Problem Statement
Given a string containing uppercase English letters and an integer `k`, you may replace at most `k` characters with any uppercase letter.

Find the length of the longest substring that can be converted into a string containing only one repeated character.

### Examples
Input: `s = "ABAB", k = 2`
Output: `4`

Input: `s = "AABABBA", k = 1`
Output: `4`

### Expected Approach
- Sliding Window
- Frequency Array

---

## 39. Permutation in String

**Difficulty:** Medium

### Problem Statement
Given two strings `s1` and `s2`, determine whether any permutation of `s1` appears as a contiguous substring in `s2`.

### Examples
Input: `s1 = "ab", s2 = "eidbaooo"`
Output: `true`

Input: `s1 = "ab", s2 = "eidboaoo"`
Output: `false`

### Expected Approach
- Fixed Sliding Window
- Frequency Comparison

---

## 40. Find All Anagrams in a String

**Difficulty:** Medium

### Problem Statement
Given strings `s` and `p`, find all starting indexes of substrings in `s` that are anagrams of `p`.

Return the indexes in any order.

### Examples
Input: `s = "cbaebabacd", p = "abc"`
Output: `[0, 6]`

Input: `s = "abab", p = "ab"`
Output: `[0, 1, 2]`

### Expected Approach
- Sliding Window
- Frequency Array

---

## 41. Minimum Window Substring

**Difficulty:** Hard

### Problem Statement
Given strings `s` and `t`, find the smallest substring of `s` that contains every character of `t`, including duplicate characters.

If no such substring exists, return an empty string.

If multiple answers have the same minimum length, return any one of them.

### Examples
Input: `s = "ADOBECODEBANC", t = "ABC"`
Output: `"BANC"`

Input: `s = "a", t = "aa"`
Output: `""`

### Expected Approach
- Variable Sliding Window
- HashMap
- Frequency Counting

---

## 42. Substring with Concatenation of All Words

**Difficulty:** Hard

### Problem Statement
Given a string `s` and an array of words where every word has the same length, find all starting indexes of substrings that are concatenations of every word exactly once and without any extra characters.

The words can appear in any order.

### Examples
Input:
`s = "barfoothefoobarman"`
`words = ["foo", "bar"]`

Output: `[0, 9]`

### Expected Approach
- Sliding Window
- HashMap
- Multiple Window Offsets

---

## 43. Maximum Length of Substring with Two Occurrences

**Difficulty:** Medium

### Problem Statement
Given a string, find the maximum length of a substring in which every distinct character appears at most twice.

### Examples
Input: `"bcbbbcba"`
Output: `4`

Input: `"aaaa"`
Output: `2`

### Expected Approach
- Variable Sliding Window
- Frequency Map

---

## 44. Number of Substrings Containing All Three Characters

**Difficulty:** Medium

### Problem Statement
Given a string containing only the characters `a`, `b`, and `c`, count the number of substrings that contain at least one occurrence of all three characters.

### Examples
Input: `"abcabc"`
Output: `10`

Input: `"aaacb"`
Output: `3`

### Expected Approach
- Sliding Window
- Frequency Counting

---

## 45. Count Complete Substrings

**Difficulty:** Hard

### Problem Statement
Given a string `word` and an integer `k`, count substrings that satisfy both conditions:

1. Every character in the substring appears exactly `k` times.
2. The absolute difference between adjacent characters in the original substring is at most 2.

### Examples
Input: `word = "igigee", k = 2`
Output: `3`

### Expected Approach
- Sliding Window
- Frequency Counting
- Multiple Window Sizes

---

# PHASE 5: PALINDROME PROBLEMS

**Goal:** Understand palindrome expansion, substring and subsequence DP.

## 46. Longest Palindromic Substring

**Difficulty:** Medium

### Problem Statement
Given a string, return its longest palindromic substring.

If multiple answers have the same maximum length, return any one of them.

### Examples
Input: `"babad"`
Output: `"bab"` or `"aba"`

Input: `"cbbd"`
Output: `"bb"`

### Expected Approach
- Expand Around Center
- Dynamic Programming

---

## 47. Palindromic Substrings

**Difficulty:** Medium

### Problem Statement
Given a string, count how many non-empty substrings are palindromes.

Different starting or ending positions count as different substrings, even if their contents are identical.

### Examples
Input: `"abc"`
Output: `3`

Input: `"aaa"`
Output: `6`

### Expected Approach
- Expand Around Center
- Dynamic Programming

---

## 48. Longest Palindromic Subsequence

**Difficulty:** Medium

### Problem Statement
Given a string, find the length of its longest subsequence that is a palindrome.

Characters do not need to be contiguous, but their relative order must remain unchanged.

### Examples
Input: `"bbbab"`
Output: `4`

Input: `"cbbd"`
Output: `2`

### Expected Approach
- 2D Dynamic Programming
- LCS

---

## 49. Valid Palindrome III

**Difficulty:** Hard

### Problem Statement
Given a string `s` and an integer `k`, determine whether the string can be transformed into a palindrome by removing at most `k` characters.

### Examples
Input: `s = "abcdeca", k = 2`
Output: `true`

Input: `s = "abbababa", k = 1`
Output: `true`

### Expected Approach
- Dynamic Programming
- Longest Palindromic Subsequence

---

## 50. Minimum Insertion Steps to Make a String Palindrome

**Difficulty:** Hard

### Problem Statement
Given a string, find the minimum number of characters that must be inserted anywhere in the string to make it a palindrome.

### Examples
Input: `"zzazz"`
Output: `0`

Input: `"mbadm"`
Output: `2`

Input: `"leetcode"`
Output: `5`

### Expected Approach
- Dynamic Programming
- Longest Palindromic Subsequence

---

## 51. Shortest Palindrome

**Difficulty:** Hard

### Problem Statement
Given a string `s`, add characters only to the beginning of the string to make it a palindrome.

Return the shortest possible palindrome.

### Examples
Input: `"aacecaaa"`
Output: `"aaacecaaa"`

Input: `"abcd"`
Output: `"dcbabcd"`

### Expected Approach
- KMP
- Prefix and Suffix Matching
- String Reversal

---

## 52. Palindrome Partitioning

**Difficulty:** Medium

### Problem Statement
Given a string, partition it into all possible combinations of substrings such that every substring in each partition is a palindrome.

Return all valid partitions.

### Examples
Input: `"aab"`

Output:
`[["a","a","b"], ["aa","b"]]`

### Expected Approach
- Backtracking
- Recursion
- Palindrome Checking

---

## 53. Palindrome Partitioning II

**Difficulty:** Hard

### Problem Statement
Given a string, partition it into substrings such that every substring is a palindrome.

Return the minimum number of cuts required.

### Examples
Input: `"aab"`
Output: `1`

Input: `"a"`
Output: `0`

### Expected Approach
- Dynamic Programming
- Palindrome Precomputation

---

## 54. Count Different Palindromic Subsequences

**Difficulty:** Hard

### Problem Statement
Given a string, count the number of distinct non-empty palindromic subsequences.

Two subsequences are considered identical if they produce the same resulting string.

Return the answer modulo 10^9 + 7.

### Examples
Input: `"bccb"`
Output: `6`

Input: `"abcd"`
Output: `4`

### Expected Approach
- Interval DP
- Dynamic Programming

---

# PHASE 6: STRING MATCHING AND PATTERN SEARCHING

**Goal:** Learn efficient pattern searching algorithms.

## 55. Implement strStr()

**Difficulty:** Easy

### Problem Statement
Given two strings `haystack` and `needle`, return the index of the first occurrence of `needle` in `haystack`.

Return `-1` if `needle` does not exist.

If `needle` is empty, return `0`.

### Examples
Input: `haystack = "sadbutsad", needle = "sad"`
Output: `0`

Input: `haystack = "leetcode", needle = "leeto"`
Output: `-1`

### Expected Approach
- Brute Force
- KMP

---

## 56. Find the Index of the First Occurrence

**Difficulty:** Easy

### Problem Statement
Given a text and a pattern, locate the first starting index where the complete pattern occurs in the text.

Return `-1` if no occurrence exists.

Do not use built-in substring search methods.

### Examples
Input: `text = "mississippi", pattern = "issip"`
Output: `4`

### Expected Approach
- Naive Pattern Matching
- KMP

---

## 57. Repeated Substring Pattern

**Difficulty:** Easy

### Problem Statement
Given a string, determine whether it can be constructed by repeating one of its proper non-empty substrings multiple times.

### Examples
Input: `"abab"`
Output: `true`

Input: `"aba"`
Output: `false`

Input: `"abcabcabcabc"`
Output: `true`

### Expected Approach
- String Manipulation
- KMP
- Prefix Function

---

## 58. Find the Longest Prefix Which Is Also Suffix

**Difficulty:** Medium

### Problem Statement
Given a string, find the longest proper prefix that is also a suffix.

The entire string cannot be considered a proper prefix or suffix.

### Examples
Input: `"abab"`
Output: `"ab"`

Input: `"aaaa"`
Output: `"aaa"`

Input: `"abcd"`
Output: `""`

### Expected Approach
- KMP
- LPS Array

---

## 59. KMP Algorithm

**Difficulty:** Hard

### Problem Statement
Given a text string and a pattern string, find all starting indexes where the pattern occurs in the text.

Implement the Knuth-Morris-Pratt algorithm using the Longest Prefix Suffix (LPS) array.

Your algorithm must avoid unnecessary comparisons after a mismatch.

### Examples
Input:
`text = "ababcabcabababd"`
`pattern = "ababd"`

Output: `[10]`

### Expected Approach
- LPS Construction
- KMP
- Prefix and Suffix Matching

---

## 60. Rabin-Karp Algorithm

**Difficulty:** Medium

### Problem Statement
Given a text and a pattern, find all occurrences of the pattern in the text using the Rabin-Karp rolling hash algorithm.

Use a rolling hash to efficiently compare substrings.

Verify actual characters when hash values match to handle collisions.

### Examples
Input:
`text = "ababcabcabababd"`
`pattern = "abc"`

Output: `[2, 5]`

### Expected Approach
- Rolling Hash
- Hash Function
- Pattern Matching

---

## 61. Z Algorithm

**Difficulty:** Hard

### Problem Statement
Given a string, construct its Z-array.

The value at index `i` represents the length of the longest substring starting at `i` that matches the prefix of the original string.

### Examples
Input: `"aabxaabxcaabxaabxay"`

Output:
`[0, 1, 0, 0, 3, 1, 0, 0, 2, 3, 1, 0, 0, 3, 1, 0, 0, 1]`

### Expected Approach
- Z Algorithm
- Prefix Matching

---

## 62. Repeated String Match

**Difficulty:** Medium

### Problem Statement
Given two strings `a` and `b`, find the minimum number of times `a` must be repeated so that `b` becomes a substring of the repeated string.

Return `-1` if it is impossible.

### Examples
Input: `a = "abcd", b = "cdabcdab"`
Output: `3`

Input: `a = "a", b = "aa"`
Output: `2`

### Expected Approach
- String Matching
- Repetition
- KMP

---

## 63. Shortest Repeating Pattern

**Difficulty:** Medium

### Problem Statement
Given a string, find the shortest non-empty substring that can be repeated one or more times to construct the entire string.

Return that shortest substring.

If no smaller repeating pattern exists, return the original string.

### Examples
Input: `"ababab"`
Output: `"ab"`

Input: `"abcabc"`
Output: `"abc"`

Input: `"abcd"`
Output: `"abcd"`

### Expected Approach
- KMP
- LPS Array

---

## 64. Find All Occurrences of a Pattern

**Difficulty:** Medium

### Problem Statement
Given a text and a pattern, return every starting index where the pattern occurs.

Occurrences may overlap.

### Examples
Input:
`text = "aaaaa"`
`pattern = "aa"`

Output: `[0, 1, 2, 3]`

### Expected Approach
- KMP
- Rabin-Karp
- Pattern Matching

---

# PHASE 7: STACK-BASED STRING PROBLEMS

**Goal:** Master stack operations, nested expressions and character processing.

## 65. Valid Parentheses

**Difficulty:** Easy

### Problem Statement
Given a string containing only `()`, `{}`, and `[]`, determine whether the brackets are valid.

A valid string must satisfy:
1. Every opening bracket has a corresponding closing bracket.
2. Brackets must close in the correct order.
3. Every closing bracket must match the most recent unmatched opening bracket.

### Examples
Input: `"()[]{}"`
Output: `true`

Input: `"(]"`
Output: `false`

Input: `"([{}])"`
Output: `true`

### Expected Approach
- Stack
- HashMap

---

## 66. Remove All Adjacent Duplicates in String

**Difficulty:** Easy

### Problem Statement
Given a string, repeatedly remove pairs of adjacent identical characters until no such pair remains.

Return the final string.

### Examples
Input: `"abbaca"`
Output: `"ca"`

Input: `"azxxzy"`
Output: `"ay"`

### Expected Approach
- Stack
- StringBuilder

---

## 67. Remove All Adjacent Duplicates II

**Difficulty:** Medium

### Problem Statement
Given a string `s` and an integer `k`, repeatedly remove groups of exactly `k` adjacent identical characters.

Continue until no more groups can be removed.

### Examples
Input: `s = "deeedbbcccbdaa", k = 3`
Output: `"aa"`

Input: `s = "pbbcggttciiippooaais", k = 2`
Output: `"ps"`

### Expected Approach
- Stack
- Frequency Tracking

---

## 68. Make The String Great

**Difficulty:** Easy

### Problem Statement
Given a string containing uppercase and lowercase English letters, remove adjacent pairs where the two characters represent the same letter but have different cases.

Continue until no more such pairs exist.

### Examples
Input: `"leEeetcode"`
Output: `"leetcode"`

Input: `"abBAcC"`
Output: `""`

### Expected Approach
- Stack
- Character Case Comparison

---

## 69. Decode String

**Difficulty:** Medium

### Problem Statement
An encoded string follows the format `k[encoded_string]`, where the contents inside brackets must be repeated `k` times.

Decode the complete string and return the result.

Nested encodings are allowed.

### Examples
Input: `"3[a]2[bc]"`
Output: `"aaabcbc"`

Input: `"3[a2[c]]"`
Output: `"accaccacc"`

### Expected Approach
- Stack
- Recursion
- StringBuilder

---

## 70. Simplify Path

**Difficulty:** Medium

### Problem Statement
Given an absolute Unix-style file path, simplify it into its canonical path.

Rules:
- A single dot represents the current directory.
- Two dots represent the parent directory.
- Multiple consecutive slashes are treated as one.
- Directory names must be preserved.

### Examples
Input: `"/home/"`
Output: `"/home"`

Input: `"/home//foo/"`
Output: `"/home/foo"`

Input: `"/a/./b/../../c/"`
Output: `"/c"`

### Expected Approach
- Stack
- String Splitting

---

## 71. Minimum Remove to Make Valid Parentheses

**Difficulty:** Medium

### Problem Statement
Given a string containing lowercase letters and parentheses, remove the minimum number of parentheses to make the resulting string valid.

Return any valid result.

### Examples
Input: `"lee(t(c)o)de)"`
Output: `"lee(t(c)o)de"`

Input: `"a)b(c)d"`
Output: `"ab(c)d"`

### Expected Approach
- Stack
- Two Passes
- Character Array

---

## 72. Basic Calculator II

**Difficulty:** Medium

### Problem Statement
Given a string representing a mathematical expression containing non-negative integers and operators `+`, `-`, `*`, and `/`, evaluate the expression.

Division must truncate toward zero.

Assume the expression is valid and contains no parentheses.

### Examples
Input: `"3+2*2"`
Output: `7`

Input: `" 3/2 "`
Output: `1`

Input: `"3+5 / 2"`
Output: `5`

### Expected Approach
- Stack
- Expression Evaluation

---

## 73. Remove K Digits

**Difficulty:** Medium

### Problem Statement
Given a non-negative integer represented as a string and an integer `k`, remove exactly `k` digits so that the resulting number is as small as possible.

Remove leading zeros from the result.

Return `"0"` if all digits are removed or the result becomes zero.

### Examples
Input: `num = "1432219", k = 3`
Output: `"1219"`

Input: `num = "10200", k = 1`
Output: `"200"`

### Expected Approach
- Monotonic Stack
- Greedy

---

## 74. Score of Parentheses

**Difficulty:** Medium

### Problem Statement
Given a balanced parentheses string, calculate its score using these rules:

- `()` has score 1.
- `AB` has score A + B.
- `(A)` has score 2 * A.

### Examples
Input: `"()"`
Output: `1`

Input: `"(())"`
Output: `2`

Input: `"()()"`
Output: `2`

Input: `"(()(()))"`
Output: `6`

### Expected Approach
- Stack
- Recursion
- Depth Counting

---

# PHASE 8: RECURSION AND BACKTRACKING

**Goal:** Generate combinations, permutations and valid string partitions.

## 75. Generate All Subsequences of a String

**Difficulty:** Medium

### Problem Statement
Given a string, generate all possible subsequences.

A subsequence can be formed by including or excluding each character while maintaining the original relative order.

Include the empty subsequence.

### Examples
Input: `"abc"`

Output:
`["", "a", "b", "c", "ab", "ac", "bc", "abc"]`

### Expected Approach
- Recursion
- Pick / Not Pick
- Backtracking

---

## 76. Generate All Permutations of a String

**Difficulty:** Medium

### Problem Statement
Given a string containing distinct characters, generate all possible permutations of its characters.

Each character must appear exactly once in every permutation.

### Examples
Input: `"abc"`

Output:
`["abc", "acb", "bac", "bca", "cab", "cba"]`

### Expected Approach
- Backtracking
- Swapping
- Visited Array

---

## 77. Letter Combinations of a Phone Number

**Difficulty:** Medium

### Problem Statement
Given a string containing digits from 2 to 9, return all possible letter combinations represented by those digits on a telephone keypad.

The mapping follows the standard telephone keypad.

### Examples
Input: `"23"`

Output:
`["ad","ae","af","bd","be","bf","cd","ce","cf"]`

Input: `""`
Output: `[]`

### Expected Approach
- Backtracking
- Recursion

---

## 78. Generate Parentheses

**Difficulty:** Medium

### Problem Statement
Given an integer `n`, generate all combinations of `n` pairs of parentheses that form valid balanced parentheses strings.

### Examples
Input: `n = 2`
Output: `["(())","()()"]`

Input: `n = 3`
Output:
`["((()))","(()())","(())()","()(())","()()()"]`

### Expected Approach
- Backtracking
- Recursion
- Constraint Checking

---

## 79. Restore IP Addresses

**Difficulty:** Medium

### Problem Statement
Given a string containing only digits, return all possible valid IP addresses that can be formed by inserting exactly three dots.

Each segment must:
- Contain between 1 and 3 digits.
- Have a value between 0 and 255.
- Not contain leading zeros unless the segment is exactly `"0"`.

### Examples
Input: `"25525511135"`

Output:
`["255.255.11.135","255.255.111.35"]`

### Expected Approach
- Backtracking
- Recursion
- Validation

---

## 80. Word Break II

**Difficulty:** Hard

### Problem Statement
Given a string `s` and a dictionary of valid words, insert spaces into the string so that every resulting word exists in the dictionary.

Return all possible valid sentences.

### Examples
Input:
`s = "catsanddog"`
`wordDict = ["cat","cats","and","sand","dog"]`

Output:
`["cats and dog","cat sand dog"]`

### Expected Approach
- Backtracking
- DFS
- HashSet
- Memoization

---

## 81. Palindrome Partitioning

**Difficulty:** Medium

### Problem Statement
Given a string, return all possible ways to partition it such that every resulting substring is a palindrome.

### Examples
Input: `"aab"`

Output:
`[["a","a","b"],["aa","b"]]`

### Expected Approach
- Backtracking
- Recursion
- Palindrome Checking

---

## 82. Different Ways to Add Parentheses

**Difficulty:** Medium

### Problem Statement
Given a mathematical expression containing numbers and binary operators `+`, `-`, and `*`, return all possible results obtained by adding parentheses in every possible valid way.

### Examples
Input: `"2-1-1"`
Output: `[0, 2]`

Input: `"2*3-4*5"`
Output: `[-34, -14, -10, -10, 10]`

### Expected Approach
- Divide and Conquer
- Recursion
- Memoization

---

## 83. Letter Case Permutation

**Difficulty:** Easy

### Problem Statement
Given a string containing letters and digits, generate all strings by independently changing each letter to lowercase or uppercase.

Digits must remain unchanged.

### Examples
Input: `"a1b2"`

Output:
`["a1b2","a1B2","A1b2","A1B2"]`

### Expected Approach
- Backtracking
- Recursion

---

## 84. Expression Add Operators

**Difficulty:** Hard

### Problem Statement
Given a string containing digits and a target integer, insert binary operators `+`, `-`, or `*` between digits so that the resulting expression evaluates to the target.

Return all valid expressions.

Numbers cannot contain leading zeros unless the number itself is zero.

### Examples
Input: `num = "123", target = 6`

Output:
`["1+2+3","1*2*3"]`

Input: `num = "232", target = 8`

Output:
`["2+3*2","2*3+2"]`

### Expected Approach
- Backtracking
- Recursion
- Expression Evaluation

---

# PHASE 9: TRIE DATA STRUCTURE

**Goal:** Master prefix-based search and dictionary operations.

## 85. Implement Trie

**Difficulty:** Medium

### Problem Statement
Implement a Trie data structure supporting these operations:

1. `insert(word)` - Insert a word.
2. `search(word)` - Return true if the complete word exists.
3. `startsWith(prefix)` - Return true if any inserted word begins with the given prefix.

### Example
Operations:
- insert("apple")
- search("apple") -> true
- search("app") -> false
- startsWith("app") -> true
- insert("app")
- search("app") -> true

### Expected Approach
- TrieNode
- Children Array
- End-of-Word Marker

---

## 86. Implement Trie II

**Difficulty:** Medium

### Problem Statement
Implement a Trie supporting:

1. `insert(word)`
2. `countWordsEqualTo(word)`
3. `countWordsStartingWith(prefix)`
4. `erase(word)`

The implementation must correctly maintain counts when duplicate words are inserted.

### Expected Approach
- Trie
- Prefix Count
- Word Count

---

## 87. Search Suggestions System

**Difficulty:** Medium

### Problem Statement
Given an array of product names and a search word, return up to three product suggestions after each character of the search word is typed.

Suggestions must:
- Begin with the currently typed prefix.
- Be sorted lexicographically.
- Contain at most three products.

### Examples
Input:
`products = ["mobile","mouse","moneypot","monitor","mousepad"]`
`searchWord = "mouse"`

Output:
`[["mobile","moneypot","monitor"],["mobile","moneypot","monitor"],["mouse","mousepad"],["mouse","mousepad"],["mouse","mousepad"]]`

### Expected Approach
- Trie
- Sorting
- Prefix Search

---

## 88. Longest Word in Dictionary

**Difficulty:** Medium

### Problem Statement
Given a list of words, find the longest word that can be constructed one character at a time by adding characters to the end of a previously existing word.

If multiple words have the same maximum length, return the lexicographically smallest one.

### Examples
Input:
`["w","wo","wor","worl","world"]`

Output: `"world"`

### Expected Approach
- Trie
- HashSet
- Sorting

---

## 89. Replace Words

**Difficulty:** Medium

### Problem Statement
Given a dictionary of root words and a sentence, replace every word in the sentence with the shortest root that is a prefix of that word.

If no root matches, leave the word unchanged.

### Examples
Input:
`dictionary = ["cat","bat","rat"]`
`sentence = "the cattle was rattled by the battery"`

Output:
`"the cat was rat by the bat"`

### Expected Approach
- Trie
- Prefix Matching

---

## 90. Word Search II

**Difficulty:** Hard

### Problem Statement
Given an `m x n` character board and an array of words, find all words that can be formed by traversing adjacent cells.

Rules:
- Adjacent cells can be horizontal or vertical.
- The same cell cannot be used more than once in a single word.
- Return each found word only once.

### Examples
Board:
`[["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]]`

Words:
`["oath","pea","eat","rain"]`

Output:
`["eat","oath"]`

### Expected Approach
- Trie
- DFS
- Backtracking

---

## 91. Design Add and Search Words Data Structure

**Difficulty:** Medium

### Problem Statement
Design a data structure that supports:

1. `addWord(word)` - Add a word.
2. `search(word)` - Search for a word.

The search word may contain the wildcard character `.` which can match any single character.

### Examples
Operations:
- addWord("bad")
- addWord("dad")
- addWord("mad")
- search("pad") -> false
- search("bad") -> true
- search(".ad") -> true
- search("b..") -> true

### Expected Approach
- Trie
- DFS
- Backtracking

---

## 92. Maximum XOR of Two Numbers

**Difficulty:** Medium

### Problem Statement
Given an integer array, find the maximum XOR value obtainable by XORing any two distinct elements.

### Examples
Input: `[3, 10, 5, 25, 2, 8]`
Output: `28`

Explanation:
`5 XOR 25 = 28`

### Expected Approach
- Binary Trie
- Bit Manipulation
- Greedy

---

## 93. Longest Common Prefix Using Trie

**Difficulty:** Medium

### Problem Statement
Given an array of strings, find the longest prefix shared by every string.

Return an empty string if there is no common prefix.

Implement the solution using a Trie.

### Examples
Input: `["flower","flow","flight"]`
Output: `"fl"`

Input: `["dog","racecar","car"]`
Output: `""`

### Expected Approach
- Trie
- Prefix Traversal

---

# PHASE 10: DYNAMIC PROGRAMMING ON STRINGS

**Goal:** Master LCS, edit distance, subsequence DP and interval DP.

## 94. Longest Common Subsequence

**Difficulty:** Medium

### Problem Statement
Given two strings `text1` and `text2`, find the length of their longest common subsequence.

A subsequence does not need to be contiguous, but character order must be maintained.

### Examples
Input: `text1 = "abcde", text2 = "ace"`
Output: `3`

Input: `text1 = "abc", text2 = "abc"`
Output: `3`

### Expected Approach
- 2D DP
- Recursion + Memoization
- Tabulation
- Space Optimization

---

## 95. Longest Common Substring

**Difficulty:** Medium

### Problem Statement
Given two strings, find the length of their longest common contiguous substring.

Unlike a subsequence, the characters must be consecutive in both strings.

### Examples
Input: `s1 = "abcjklp", s2 = "acjkp"`
Output: `3`

Explanation: `"cjk"` is the longest common substring.

### Expected Approach
- 2D DP
- Tabulation
- Space Optimization

---

## 96. Edit Distance

**Difficulty:** Medium

### Problem Statement
Given two strings, find the minimum number of operations required to convert the first string into the second.

Allowed operations:
1. Insert a character.
2. Delete a character.
3. Replace a character.

### Examples
Input: `word1 = "horse", word2 = "ros"`
Output: `3`

Input: `word1 = "intention", word2 = "execution"`
Output: `5`

### Expected Approach
- 2D DP
- Recursion
- Memoization
- Tabulation

---

## 97. Delete Operation for Two Strings

**Difficulty:** Medium

### Problem Statement
Given two strings, find the minimum number of character deletions required to make both strings equal.

You can delete characters from either string.

### Examples
Input: `word1 = "sea", word2 = "eat"`
Output: `2`

Input: `word1 = "leetcode", word2 = "etco"`
Output: `4`

### Expected Approach
- LCS
- 2D DP

---

## 98. Minimum ASCII Delete Sum for Two Strings

**Difficulty:** Medium

### Problem Statement
Given two strings, delete characters from either string so that both strings become equal.

The cost of deleting a character is its ASCII value.

Find the minimum possible total deletion cost.

### Examples
Input: `s1 = "sea", s2 = "eat"`
Output: `231`

### Expected Approach
- 2D DP
- ASCII Values
- Weighted LCS

---

## 99. Distinct Subsequences

**Difficulty:** Hard

### Problem Statement
Given two strings `s` and `t`, count the number of distinct subsequences of `s` that are equal to `t`.

The order of characters must be preserved.

### Examples
Input: `s = "rabbbit", t = "rabbit"`
Output: `3`

Input: `s = "babgbag", t = "bag"`
Output: `5`

### Expected Approach
- 2D DP
- Recursion
- Memoization
- Tabulation

---

## 100. Interleaving String

**Difficulty:** Medium

### Problem Statement
Given three strings `s1`, `s2`, and `s3`, determine whether `s3` can be formed by interleaving `s1` and `s2`.

The relative order of characters from each original string must remain unchanged.

### Examples
Input:
`s1 = "aabcc"`
`s2 = "dbbca"`
`s3 = "aadbbcbcac"`

Output: `true`

Input:
`s1 = "aabcc"`
`s2 = "dbbca"`
`s3 = "aadbbbaccc"`

Output: `false`

### Expected Approach
- 2D DP
- Recursion
- Memoization

---

## 101. Regular Expression Matching

**Difficulty:** Hard

### Problem Statement
Given an input string `s` and a pattern `p`, implement regular expression matching with support for:

- `.` Matches any single character.
- `*` Matches zero or more occurrences of the preceding character.

The entire input string must match the entire pattern.

### Examples
Input: `s = "aa", p = "a"`
Output: `false`

Input: `s = "aa", p = "a*"`
Output: `true`

Input: `s = "ab", p = ".*"`
Output: `true`

### Expected Approach
- 2D DP
- Recursion
- Memoization

---

## 102. Wildcard Matching

**Difficulty:** Hard

### Problem Statement
Given an input string `s` and a pattern `p`, implement wildcard matching with support for:

- `?` Matches exactly one character.
- `*` Matches any sequence of characters, including an empty sequence.

The complete string must match the complete pattern.

### Examples
Input: `s = "aa", p = "a"`
Output: `false`

Input: `s = "aa", p = "*"`
Output: `true`

Input: `s = "cb", p = "?a"`
Output: `false`

### Expected Approach
- 2D DP
- Recursion
- Memoization
- Greedy

---

## 103. Shortest Common Supersequence

**Difficulty:** Hard

### Problem Statement
Given two strings, construct the shortest string that contains both strings as subsequences.

Return any valid shortest common supersequence.

### Examples
Input: `str1 = "abac", str2 = "cab"`
Output: `"cabac"`

Input: `str1 = "abc", str2 = "def"`
Output: `"abcdef"`

### Expected Approach
- LCS
- 2D DP
- Sequence Reconstruction

---

## 104. Longest Palindromic Subsequence

**Difficulty:** Medium

### Problem Statement
Given a string, return the length of its longest palindromic subsequence.

Characters can be deleted from the original string, but their remaining order must be maintained.

### Examples
Input: `"bbbab"`
Output: `4`

Input: `"cbbd"`
Output: `2`

### Expected Approach
- Interval DP
- LCS with Reversed String

---

## 105. Minimum Insertions to Make String Palindrome

**Difficulty:** Hard

### Problem Statement
Given a string, find the minimum number of insertions required to make it a palindrome.

Characters can be inserted at any position.

### Examples
Input: `"zzazz"`
Output: `0`

Input: `"mbadm"`
Output: `2`

### Expected Approach
- 2D DP
- Longest Palindromic Subsequence

---

## 106. Word Break

**Difficulty:** Medium

### Problem Statement
Given a string `s` and a dictionary of valid words, determine whether the string can be segmented into one or more dictionary words.

Words may be reused multiple times.

### Examples
Input:
`s = "leetcode"`
`wordDict = ["leet","code"]`

Output: `true`

Input:
`s = "catsandog"`
`wordDict = ["cats","dog","sand","and","cat"]`

Output: `false`

### Expected Approach
- Dynamic Programming
- HashSet
- Recursion + Memoization

---

## 107. Word Break II

**Difficulty:** Hard

### Problem Statement
Given a string and a dictionary, return all possible sentences formed by inserting spaces so that every word belongs to the dictionary.

### Examples
Input:
`s = "pineapplepenapple"`
`wordDict = ["apple","pen","applepen","pine","pineapple"]`

Output:
`["pine apple pen apple","pineapple pen apple","pine applepen apple"]`

### Expected Approach
- DP
- Backtracking
- Memoization

---

## 108. Count Different Subsequences

**Difficulty:** Hard

### Problem Statement
Given a string, count the number of distinct subsequences, including the empty subsequence.

Two subsequences are considered different if their resulting strings are different.

Return the count modulo 10^9 + 7 if necessary.

### Examples
Input: `"abc"`
Output: `8`

Input: `"aaa"`
Output: `4`

### Expected Approach
- Dynamic Programming
- Last Occurrence Tracking
- Frequency Array

---

# PHASE 11: ADVANCED STRING ALGORITHMS

**Goal:** Understand advanced string data structures and algorithms.

## 109. Manacher's Algorithm

**Difficulty:** Hard

### Problem Statement
Given a string, find the longest palindromic substring in linear time.

Implement Manacher's algorithm to calculate palindrome radii around transformed string positions.

### Examples
Input: `"babad"`
Output: `"bab"` or `"aba"`

Input: `"cbbd"`
Output: `"bb"`

### Expected Approach
- Manacher's Algorithm
- Palindrome Radius
- Linear-Time Optimization

---

## 110. Suffix Array

**Difficulty:** Hard

### Problem Statement
Given a string, construct its suffix array.

A suffix array contains the starting indexes of all suffixes sorted in lexicographical order.

### Examples
Input: `"banana"`

Output:
`[5, 3, 1, 0, 4, 2]`

### Expected Approach
- Suffix Sorting
- Prefix Doubling
- Rank Arrays

---

## 111. Suffix Tree

**Difficulty:** Hard

### Problem Statement
Given a string, construct a suffix tree that represents all suffixes of the string.

Support efficient pattern searching by traversing compressed edge labels.

### Expected Approach
- Suffix Tree
- Compressed Trie
- Ukkonen's Algorithm

---

## 112. Rolling Hash

**Difficulty:** Hard

### Problem Statement
Given a string, calculate rolling hash values for every substring of a fixed length.

Design the algorithm so that the next window hash can be calculated efficiently without recomputing the entire hash.

Explain how to handle hash collisions.

### Expected Approach
- Polynomial Hash
- Rolling Hash
- Modular Arithmetic

---

## 113. Rabin-Karp Advanced

**Difficulty:** Hard

### Problem Statement
Given a text and multiple patterns, identify all occurrences of the patterns using hashing.

Optimize repeated substring comparisons using rolling hash techniques.

Handle possible hash collisions by verifying matching substrings.

### Expected Approach
- Rabin-Karp
- Rolling Hash
- Hash Collision Handling

---

## 114. KMP Advanced

**Difficulty:** Hard

### Problem Statement
Given a text and multiple pattern-search queries, efficiently search for each pattern using prefix-function or LPS-based matching.

Avoid restarting the text scan unnecessarily after mismatches.

### Expected Approach
- KMP
- LPS
- Prefix Function

---

## 115. Aho-Corasick Algorithm

**Difficulty:** Hard

### Problem Statement
Given a text and a collection of patterns, find all occurrences of every pattern in the text.

Build an automaton using a Trie and failure links to support efficient multi-pattern matching.

### Examples
Text: `"ahishers"`

Patterns:
`["he", "she", "his", "hers"]`

Expected matches:
- `"his"`
- `"she"`
- `"he"`
- `"hers"`

### Expected Approach
- Trie
- Failure Links
- BFS
- Multi-Pattern Matching

---

## 116. Longest Duplicate Substring

**Difficulty:** Hard

### Problem Statement
Given a string, find the longest substring that appears at least twice.

The two occurrences may overlap.

If multiple answers have the same maximum length, return any one.

### Examples
Input: `"banana"`
Output: `"ana"`

Input: `"abcd"`
Output: `""`

### Expected Approach
- Binary Search
- Rolling Hash
- Suffix Array

---

## 117. Longest Happy Prefix

**Difficulty:** Hard

### Problem Statement
Given a string, find the longest non-empty prefix that is also a suffix.

The prefix and suffix must not overlap with the entire string itself.

### Examples
Input: `"level"`
Output: `"l"`

Input: `"ababab"`
Output: `"abab"`

Input: `"leetcodeleet"`
Output: `"leet"`

### Expected Approach
- KMP
- LPS Array
- Prefix Function

---

## 118. Count Unique Substrings

**Difficulty:** Hard

### Problem Statement
Given a string, count the number of distinct non-empty substrings it contains.

Two substrings are considered identical if their character sequences are equal, even if they occur at different indexes.

### Examples
Input: `"aaa"`
Output: `3`

Explanation:
Distinct substrings are `"a"`, `"aa"`, and `"aaa"`.

Input: `"abc"`
Output: `6`

### Expected Approach
- HashSet
- Rolling Hash
- Suffix Array
- Suffix Automaton

---

# FINAL PRACTICE GUIDELINES

## How to solve each problem

For every problem, follow this sequence:

1. Understand the problem statement.
2. Identify the input constraints.
3. Think of a brute-force solution.
4. Write the brute-force code.
5. Identify the optimal pattern.
6. Optimize time and space complexity.
7. Dry-run with at least two examples.
8. Test edge cases.
9. Reimplement without looking at previous code.
10. Record the pattern and complexity.

## Complexity Targets

| Pattern | Target Time Complexity |
|---|---|
| String Traversal | O(n) |
| Frequency Counting | O(n) |
| Two Pointers | O(n) |
| Sliding Window | O(n) |
| Palindrome Expansion | O(n²) |
| Stack | O(n) |
| Backtracking | Depends on output size |
| Trie Search | O(L) |
| KMP | O(n + m) |
| Rabin-Karp | O(n + m) average |
| LCS | O(n × m) |
| Edit Distance | O(n × m) |
| Manacher | O(n) |

## Suggested Completion Strategy

**Stage 1:** Problems 1–35
- Fundamentals
- Hashing
- Two Pointers

**Stage 2:** Problems 36–74
- Sliding Window
- Palindromes
- Pattern Matching
- Stack

**Stage 3:** Problems 75–108
- Backtracking
- Trie
- Dynamic Programming

**Stage 4:** Problems 109–118
- Advanced String Algorithms

**Important:** Master the first 108 problems before spending significant time on advanced algorithms. Prioritize understanding patterns over memorizing solutions.
