# String DSA Learning Path

A comprehensive roadmap progressing from basic string manipulation to advanced pattern matching and dynamic programming.

---

## Table of Contents

1. String Fundamentals
2. Frequency Counting & Hashing
3. Two Pointers
4. Sliding Window
5. Palindrome Problems
6. String Matching & Pattern Searching
7. Stack-Based String Problems
8. Backtracking & Recursion
9. Trie Data Structure
10. String Dynamic Programming
11. Advanced String Algorithms
12. Recommended Practice Order

## 1. String Fundamentals

**Level:** Beginner · **Goal:** Become comfortable with Java String operations and character manipulation.

| # | Problem | Difficulty |
| --- | --- | --- |
| 1 | Reverse a String | Easy |
| 2 | Reverse Words in a String | Medium |
| 3 | Check if String is Palindrome | Easy |
| 4 | Convert Uppercase to Lowercase | Easy |
| 5 | Count Vowels and Consonants | Easy |
| 6 | Remove Spaces from String | Easy |
| 7 | Remove a Given Character | Easy |
| 8 | Find the Length Without Using length() | Easy |
| 9 | Find First and Last Occurrence of Character | Easy |
| 10 | Check if Two Strings are Equal | Easy |

### Java Concepts to Learn

- `String` vs `StringBuilder` vs `StringBuffer`
- String immutability and the String pool
- `charAt()`, `substring()`, `toCharArray()`
- `equals()` vs `==`
- `StringBuilder.reverse()`
- ASCII values and character conversion

## 2. Frequency Counting & Hashing

**Level:** Easy–Medium · ⭐ Important Pattern · **Goal:** Solve problems using character frequencies, arrays and HashMaps.

| # | Problem | Difficulty |
| --- | --- | --- |
| 11 | Find Frequency of Each Character | Easy |
| 12 | Find First Non-Repeating Character | Easy |
| 13 | Find First Repeating Character | Easy |
| 14 | Check if Two Strings are Anagrams | Easy |
| 15 | Find Duplicate Characters | Easy |
| 16 | Check if Two Strings are Isomorphic | Medium |
| 17 | Group Anagrams | Medium |
| 18 | Sort Characters by Frequency | Medium |
| 19 | Find Most Frequent Character | Easy |
| 20 | Ransom Note | Easy |
| 21 | Valid Anagram | Easy |
| 22 | Word Pattern | Easy |
| 23 | Find Common Characters | Easy |
| 24 | Determine if Two Strings are Close | Medium |

### Patterns to Master

- `int[26]` frequency array
- `int[128]` ASCII frequency array
- `HashMap` character counting
- `HashSet` duplicate detection
- Frequency comparison and character mapping

---

## 3. Two Pointers

**Level:** Easy–Medium · ⭐ Important Pattern · **Goal:** Understand how two indexes can process strings efficiently.

| # | Problem | Difficulty |
| --- | --- | --- |
| 25 | Valid Palindrome | Easy |
| 26 | Valid Palindrome II | Easy |
| 27 | Reverse Vowels of a String | Easy |
| 28 | Reverse Only Letters | Easy |
| 29 | Merge Strings Alternately | Easy |
| 30 | Is Subsequence | Easy |
| 31 | Compare Version Numbers | Medium |
| 32 | String Compression | Medium |
| 33 | Backspace String Compare | Easy |
| 34 | Container-style Character Pair Problems | Medium |
| 35 | Minimum Length After Deleting Similar Ends | Medium |

### Patterns to Master

- Left and right pointers; same-direction pointers
- Skip unwanted characters
- In-place modifications
- Comparing two strings simultaneously

## 4. Sliding Window

**Level:** Medium–Hard · 🔥 Very Important · **Goal:** Find substrings satisfying certain conditions without repeatedly checking every substring.

> This is one of the most important patterns for product-company interviews.

| # | Problem | Difficulty |
| --- | --- | --- |
| 36 | Maximum Number of Vowels in a Substring | Medium |
| 37 | Longest Substring Without Repeating Characters | Medium |
| 38 | Longest Repeating Character Replacement | Medium |
| 39 | Permutation in String | Medium |
| 40 | Find All Anagrams in a String | Medium |
| 41 | Minimum Window Substring | Hard |
| 42 | Substring with Concatenation of All Words | Hard |
| 43 | Maximum Length of Substring with Two Occurrences | Medium |
| 44 | Number of Substrings Containing All Three Characters | Medium |
| 45 | Count Complete Substrings | Hard |

### Patterns to Master

- Fixed-size and variable-size sliding window
- Frequency-based window
- Expand and shrink window
- Minimum/maximum window with validity conditions

---

## 5. Palindrome Problems

**Level:** Medium–Hard · **Goal:** Understand palindrome expansion, substring checking and DP-based palindrome problems.

| # | Problem | Difficulty |
| --- | --- | --- |
| 46 | Longest Palindromic Substring | Medium |
| 47 | Palindromic Substrings | Medium |
| 48 | Longest Palindromic Subsequence | Medium |
| 49 | Valid Palindrome III | Hard |
| 50 | Minimum Insertion Steps to Make a String Palindrome | Hard |
| 51 | Shortest Palindrome | Hard |
| 52 | Palindrome Partitioning | Medium |
| 53 | Palindrome Partitioning II | Hard |
| 54 | Count Different Palindromic Subsequences | Hard |

### Patterns to Master

- Expand around center (odd and even length)
- 2D DP and LCS-based palindrome solutions
- Recursive partitioning

## 6. String Matching & Pattern Searching

**Level:** Medium–Hard · **Goal:** Learn how to find patterns inside larger strings efficiently.

| # | Problem | Difficulty |
| --- | --- | --- |
| 55 | Implement strStr() / Find First Occurrence | Easy |
| 56 | Find the Index of the First Occurrence | Easy |
| 57 | Repeated Substring Pattern | Easy |
| 58 | Find the Longest Prefix Which Is Also Suffix | Medium |
| 59 | KMP Algorithm | Hard |
| 60 | Rabin-Karp Algorithm | Medium |
| 61 | Z Algorithm | Hard |
| 62 | Repeated String Match | Medium |
| 63 | Shortest Repeating Pattern | Medium |
| 64 | Find All Occurrences of a Pattern | Medium |

### Algorithms to Master

- Naive pattern matching
- KMP (LPS array)
- Rabin-Karp (rolling hash)
- Z Algorithm
- Prefix and suffix matching

---

## 7. Stack-Based String Problems

**Level:** Easy–Medium

| # | Problem | Difficulty |
| --- | --- | --- |
| 65 | Valid Parentheses | Easy |
| 66 | Remove All Adjacent Duplicates in String | Easy |
| 67 | Remove All Adjacent Duplicates II | Medium |
| 68 | Make The String Great | Easy |
| 69 | Decode String | Medium |
| 70 | Simplify Path | Medium |
| 71 | Minimum Remove to Make Valid Parentheses | Medium |
| 72 | Basic Calculator II | Medium |
| 73 | Remove K Digits | Medium |
| 74 | Score of Parentheses | Medium |

### Patterns to Master

- Character stack and `StringBuilder` as stack
- Nested expressions
- Consecutive duplicate removal
- Monotonic stack

## 8. Backtracking & Recursion

**Level:** Medium–Hard

| # | Problem | Difficulty |
| --- | --- | --- |
| 75 | Generate All Subsequences of a String | Medium |
| 76 | Generate All Permutations of a String | Medium |
| 77 | Letter Combinations of a Phone Number | Medium |
| 78 | Generate Parentheses | Medium |
| 79 | Restore IP Addresses | Medium |
| 80 | Word Break II | Hard |
| 81 | Palindrome Partitioning | Medium |
| 82 | Different Ways to Add Parentheses | Medium |
| 83 | Letter Case Permutation | Easy |
| 84 | Expression Add Operators | Hard |

### Patterns to Master

- Pick / Not Pick and Include / Exclude
- Recursive string construction
- Backtracking with pruning
- Memoization

---

## 9. Trie Data Structure

**Level:** Medium–Hard · **Goal:** Understand prefix-based searching and efficient dictionary operations.

| # | Problem | Difficulty |
| --- | --- | --- |
| 85 | Implement Trie | Medium |
| 86 | Implement Trie II | Medium |
| 87 | Search Suggestions System | Medium |
| 88 | Longest Word in Dictionary | Medium |
| 89 | Replace Words | Medium |
| 90 | Word Search II | Hard |
| 91 | Design Add and Search Words Data Structure | Medium |
| 92 | Maximum XOR of Two Numbers | Medium |
| 93 | Longest Common Prefix Using Trie | Medium |

### Concepts to Master

- `TrieNode`, children array, end-of-word marker
- Insert / Search / StartsWith
- Prefix matching
- Trie + DFS and Trie + Backtracking

## 10. String Dynamic Programming

**Level:** Medium–Hard · 🔥 Very Important

> Especially important for interviews — many string problems are variations of LCS, edit distance, and subsequence DP.

| # | Problem | Difficulty |
| --- | --- | --- |
| 94 | Longest Common Subsequence | Medium |
| 95 | Longest Common Substring | Medium |
| 96 | Edit Distance | Medium |
| 97 | Delete Operation for Two Strings | Medium |
| 98 | Minimum ASCII Delete Sum for Two Strings | Medium |
| 99 | Distinct Subsequences | Hard |
| 100 | Interleaving String | Medium |
| 101 | Regular Expression Matching | Hard |
| 102 | Wildcard Matching | Hard |
| 103 | Shortest Common Supersequence | Hard |
| 104 | Longest Palindromic Subsequence | Medium |
| 105 | Minimum Insertions to Make String Palindrome | Hard |
| 106 | Word Break | Medium |
| 107 | Word Break II | Hard |
| 108 | Count Different Subsequences | Hard |

### Patterns to Master

- LCS and Longest Common Substring
- DP on prefixes and DP on two strings
- Subsequence DP and edit distance
- Partition DP and space optimization

---

## 11. Advanced String Algorithms

**Level:** Hard

> Additional topics for strong algorithmic knowledge.

| # | Problem / Concept |
| --- | --- |
| 109 | Manacher's Algorithm |
| 110 | Suffix Array |
| 111 | Suffix Tree |
| 112 | Rolling Hash |
| 113 | Rabin-Karp Advanced |
| 114 | KMP Advanced |
| 115 | Aho-Corasick Algorithm |
| 116 | Longest Duplicate Substring |
| 117 | Longest Happy Prefix |
| 118 | Count Unique Substrings |

---

## Recommended Practice Order

Don't try to solve all 118 problems at once. Follow this priority:

| Priority | Topic | Problems | Focus |
| --- | --- | --- | --- |
| 1 | Fundamentals | 10 | Foundation |
| 2 | Frequency & Hashing | 14 | Must master |
| 3 | Two Pointers | 11 | Must master |
| 4 | Sliding Window | 10 | Must master |
| 5 | Palindrome | 9 | Important |
| 6 | String Matching | 10 | Important |
| 7 | Stack | 10 | Important |
| 8 | Backtracking | 10 | Important |
| 9 | Trie | 9 | Important |
| 10 | String DP | 15 | Must master |
| 11 | Advanced Algorithms | 10 | Optional initially |
