# DSA Interview Problem Bank — 250 Problems (Revised Edition)

> 250 shuffled coding-interview exercises with descriptive prompts, multiple sample cases, and clickable navigation. The problem sections intentionally omit topic/concept labels so each prompt stands on its own.

## Instructions

- The master index is shuffled; use the links to jump to any problem.
- Each problem includes a descriptive interview-style requirement and multiple sample cases where available.
- Inputs and outputs are shown as separate test cases. Multi-line pattern outputs are rendered on actual lines, not escaped `\n` text.
- For Java implementations, state your assumptions, handle edge cases, and discuss time and space complexity.

## Master index — shuffled

| # | Problem | Difficulty | Navigate |
|---:|---|---|---|
| 1 | Average Salary by Department | Easy | [Open](#q001-average-salary-by-department) |
| 2 | Remove Element In-Place | Hard | [Open](#q002-remove-element-in-place) |
| 3 | Search in Rotated Sorted Array | Hard | [Open](#q003-search-in-rotated-sorted-array) |
| 4 | Search a 2D Matrix | Medium | [Open](#q004-search-a-2d-matrix) |
| 5 | Longest Repeating Character Replacement | Easy | [Open](#q005-longest-repeating-character-replacement) |
| 6 | Move Zeroes to End | Easy | [Open](#q006-move-zeroes-to-end) |
| 7 | Even or Odd | Easy | [Open](#q007-even-or-odd) |
| 8 | Right-Angled Star Triangle | Easy | [Open](#q008-right-angled-star-triangle) |
| 9 | Integer to Roman | Easy | [Open](#q009-integer-to-roman) |
| 10 | Median of Two Sorted Arrays | Easy | [Open](#q010-median-of-two-sorted-arrays) |
| 11 | Palindrome After One Deletion | Medium | [Open](#q011-palindrome-after-one-deletion) |
| 12 | Squares of a Sorted Array | Medium | [Open](#q012-squares-of-a-sorted-array) |
| 13 | Maximum Sum Subarray of Size K | Medium | [Open](#q013-maximum-sum-subarray-of-size-k) |
| 14 | Square Every Number | Easy | [Open](#q014-square-every-number) |
| 15 | Find the Peak Element | Easy | [Open](#q015-find-the-peak-element) |
| 16 | Maximum Subarray Sum | Easy | [Open](#q016-maximum-subarray-sum) |
| 17 | Longest Word in a Sentence | Easy | [Open](#q017-longest-word-in-a-sentence) |
| 18 | Minimum Swaps to Group Ones | Medium | [Open](#q018-minimum-swaps-to-group-ones) |
| 19 | First Occurrence | Medium | [Open](#q019-first-occurrence) |
| 20 | Top K Frequent Elements | Hard | [Open](#q020-top-k-frequent-elements) |
| 21 | Split Array Largest Sum | Easy | [Open](#q021-split-array-largest-sum) |
| 22 | Flatten Nested Lists | Medium | [Open](#q022-flatten-nested-lists) |
| 23 | Longest Zero-Sum Subarray | Medium | [Open](#q023-longest-zero-sum-subarray) |
| 24 | Max Consecutive Ones III | Medium | [Open](#q024-max-consecutive-ones-iii) |
| 25 | Search Insert Position | Hard | [Open](#q025-search-insert-position) |
| 26 | GCD of Two Numbers | Medium | [Open](#q026-gcd-of-two-numbers) |
| 27 | Median of Row-Wise Sorted Matrix | Medium | [Open](#q027-median-of-row-wise-sorted-matrix) |
| 28 | Running Sum | Hard | [Open](#q028-running-sum) |
| 29 | Search Row and Column Sorted Matrix | Hard | [Open](#q029-search-row-and-column-sorted-matrix) |
| 30 | Missing Number | Medium | [Open](#q030-missing-number) |
| 31 | Rotate Array Left | Easy | [Open](#q031-rotate-array-left) |
| 32 | Ransom Note Construction | Easy | [Open](#q032-ransom-note-construction) |
| 33 | Merge Sort | Medium | [Open](#q033-merge-sort) |
| 34 | Count Pairs with Equal Remainder | Easy | [Open](#q034-count-pairs-with-equal-remainder) |
| 35 | Best Time to Buy and Sell Stock | Hard | [Open](#q035-best-time-to-buy-and-sell-stock) |
| 36 | Sort Matrix Rows | Easy | [Open](#q036-sort-matrix-rows) |
| 37 | Sum of Digits | Medium | [Open](#q037-sum-of-digits) |
| 38 | Frequency Map with Grouping | Hard | [Open](#q038-frequency-map-with-grouping) |
| 39 | Longest Consecutive Sequence | Hard | [Open](#q039-longest-consecutive-sequence) |
| 40 | Roman to Integer | Easy | [Open](#q040-roman-to-integer) |
| 41 | Prime Number Check | Easy | [Open](#q041-prime-number-check) |
| 42 | Longest Ones After K Flips | Hard | [Open](#q042-longest-ones-after-k-flips) |
| 43 | Sort Strings by Length | Medium | [Open](#q043-sort-strings-by-length) |
| 44 | Subarrays with K Different Integers | Medium | [Open](#q044-subarrays-with-k-different-integers) |
| 45 | Palindrome String | Medium | [Open](#q045-palindrome-string) |
| 46 | Word Pattern | Easy | [Open](#q046-word-pattern) |
| 47 | Find the Duplicate | Easy | [Open](#q047-find-the-duplicate) |
| 48 | Leaders in an Array | Easy | [Open](#q048-leaders-in-an-array) |
| 49 | Floor and Ceil | Medium | [Open](#q049-floor-and-ceil) |
| 50 | Equilibrium Index | Hard | [Open](#q050-equilibrium-index) |
| 51 | Kth Largest Element | Hard | [Open](#q051-kth-largest-element) |
| 52 | Longest Ones with One Deletion | Medium | [Open](#q052-longest-ones-with-one-deletion) |
| 53 | Count Palindromic Substrings | Hard | [Open](#q053-count-palindromic-substrings) |
| 54 | Floyd's Triangle | Medium | [Open](#q054-floyds-triangle) |
| 55 | String Compression | Easy | [Open](#q055-string-compression) |
| 56 | Kth Element of Two Sorted Arrays | Medium | [Open](#q056-kth-element-of-two-sorted-arrays) |
| 57 | Filter Even Numbers | Easy | [Open](#q057-filter-even-numbers) |
| 58 | Minimum Difference Pair | Easy | [Open](#q058-minimum-difference-pair) |
| 59 | Decimal to Binary | Medium | [Open](#q059-decimal-to-binary) |
| 60 | Pair Sum in Sorted Array | Hard | [Open](#q060-pair-sum-in-sorted-array) |
| 61 | Single Element in Sorted Array | Easy | [Open](#q061-single-element-in-sorted-array) |
| 62 | Anagram Check | Medium | [Open](#q062-anagram-check) |
| 63 | Reorder Array by Parity | Medium | [Open](#q063-reorder-array-by-parity) |
| 64 | Closest Pair to Target | Hard | [Open](#q064-closest-pair-to-target) |
| 65 | Equal Row and Column Pairs | Hard | [Open](#q065-equal-row-and-column-pairs) |
| 66 | Selection Sort | Hard | [Open](#q066-selection-sort) |
| 67 | Alphabet Triangle | Easy | [Open](#q067-alphabet-triangle) |
| 68 | Last Occurrence | Hard | [Open](#q068-last-occurrence) |
| 69 | Compare Version Numbers | Easy | [Open](#q069-compare-version-numbers) |
| 70 | Count Set Bits | Medium | [Open](#q070-count-set-bits) |
| 71 | Maximum Product Subarray | Easy | [Open](#q071-maximum-product-subarray) |
| 72 | First Non-Repeating Character | Medium | [Open](#q072-first-non-repeating-character) |
| 73 | Maximum of Every Window | Hard | [Open](#q073-maximum-of-every-window) |
| 74 | Largest of Three | Hard | [Open](#q074-largest-of-three) |
| 75 | Longest Substring K Distinct | Medium | [Open](#q075-longest-substring-k-distinct) |
| 76 | Number Triangle | Medium | [Open](#q076-number-triangle) |
| 77 | Range Sum Query | Easy | [Open](#q077-range-sum-query) |
| 78 | Smallest Divisor Under Threshold | Medium | [Open](#q078-smallest-divisor-under-threshold) |
| 79 | Find Rotation Count | Medium | [Open](#q079-find-rotation-count) |
| 80 | Custom Comparator Records | Easy | [Open](#q080-custom-comparator-records) |
| 81 | Count Substrings with All Vowels | Hard | [Open](#q081-count-substrings-with-all-vowels) |
| 82 | LCM of Two Numbers | Hard | [Open](#q082-lcm-of-two-numbers) |
| 83 | Sort an Array of 0s 1s and 2s | Hard | [Open](#q083-sort-an-array-of-0s-1s-and-2s) |
| 84 | Permutation in String | Hard | [Open](#q084-permutation-in-string) |
| 85 | Top Three Scores | Easy | [Open](#q085-top-three-scores) |
| 86 | Sort Array by Parity II | Easy | [Open](#q086-sort-array-by-parity-ii) |
| 87 | Binary Subarrays with Sum | Medium | [Open](#q087-binary-subarrays-with-sum) |
| 88 | Second Largest Element | Easy | [Open](#q088-second-largest-element) |
| 89 | String Rotation Check | Hard | [Open](#q089-string-rotation-check) |
| 90 | First Negative in Every Window | Hard | [Open](#q090-first-negative-in-every-window) |
| 91 | Sort Nearly Sorted Array | Medium | [Open](#q091-sort-nearly-sorted-array) |
| 92 | Butterfly Pattern | Medium | [Open](#q092-butterfly-pattern) |
| 93 | Clockwise Number Matrix | Medium | [Open](#q093-clockwise-number-matrix) |
| 94 | Find First True | Easy | [Open](#q094-find-first-true) |
| 95 | Pyramid Pattern | Hard | [Open](#q095-pyramid-pattern) |
| 96 | Longest Harmonious Subsequence | Medium | [Open](#q096-longest-harmonious-subsequence) |
| 97 | Rotate Array Right | Hard | [Open](#q097-rotate-array-right) |
| 98 | Swap Without Temporary Variable | Hard | [Open](#q098-swap-without-temporary-variable) |
| 99 | Power Without Built-in Function | Hard | [Open](#q099-power-without-built-in-function) |
| 100 | Group Anagrams | Easy | [Open](#q100-group-anagrams) |
| 101 | Count Digits | Hard | [Open](#q101-count-digits) |
| 102 | Binary to Decimal | Easy | [Open](#q102-binary-to-decimal) |
| 103 | Maximum Points from Cards | Easy | [Open](#q103-maximum-points-from-cards) |
| 104 | Maximum Sum of Distinct Window | Easy | [Open](#q104-maximum-sum-of-distinct-window) |
| 105 | Pivot Index | Hard | [Open](#q105-pivot-index) |
| 106 | Binary Search | Medium | [Open](#q106-binary-search) |
| 107 | Is Subsequence | Hard | [Open](#q107-is-subsequence) |
| 108 | Maximum Subarray Sum with One Deletion | Hard | [Open](#q108-maximum-subarray-sum-with-one-deletion) |
| 109 | Insertion Sort | Hard | [Open](#q109-insertion-sort) |
| 110 | Summarize Statistics | Hard | [Open](#q110-summarize-statistics) |
| 111 | Check Perfect Square | Hard | [Open](#q111-check-perfect-square) |
| 112 | Unique Characters | Medium | [Open](#q112-unique-characters) |
| 113 | Merge Two Sorted Arrays | Medium | [Open](#q113-merge-two-sorted-arrays) |
| 114 | Longest Substring with At Most Two Distinct | Easy | [Open](#q114-longest-substring-with-at-most-two-distinct) |
| 115 | Hollow Pyramid | Hard | [Open](#q115-hollow-pyramid) |
| 116 | Fruit Into Baskets | Easy | [Open](#q116-fruit-into-baskets) |
| 117 | Product of Array Except Self | Hard | [Open](#q117-product-of-array-except-self) |
| 118 | Find Duplicate Elements | Easy | [Open](#q118-find-duplicate-elements) |
| 119 | Ship Packages Within D Days | Hard | [Open](#q119-ship-packages-within-d-days) |
| 120 | Frequency of Elements | Medium | [Open](#q120-frequency-of-elements) |
| 121 | Palindrome Number | Hard | [Open](#q121-palindrome-number) |
| 122 | Longest Subarray with Sum at Most K | Medium | [Open](#q122-longest-subarray-with-sum-at-most-k) |
| 123 | Minimum Swaps to Sort | Medium | [Open](#q123-minimum-swaps-to-sort) |
| 124 | Partition Around Pivot | Medium | [Open](#q124-partition-around-pivot) |
| 125 | Minimum Days to Make Bouquets | Hard | [Open](#q125-minimum-days-to-make-bouquets) |
| 126 | Print Primes in a Range | Easy | [Open](#q126-print-primes-in-a-range) |
| 127 | Count Distinct in Every Window | Hard | [Open](#q127-count-distinct-in-every-window) |
| 128 | Zigzag Conversion | Easy | [Open](#q128-zigzag-conversion) |
| 129 | Longest Subarray with Equal 0s and 1s | Medium | [Open](#q129-longest-subarray-with-equal-0s-and-1s) |
| 130 | Strong Number | Hard | [Open](#q130-strong-number) |
| 131 | Sort Colors | Easy | [Open](#q131-sort-colors) |
| 132 | Perfect Number | Hard | [Open](#q132-perfect-number) |
| 133 | Find Repeated DNA Sequences | Hard | [Open](#q133-find-repeated-dna-sequences) |
| 134 | Range XOR Queries | Hard | [Open](#q134-range-xor-queries) |
| 135 | Unique Email Addresses | Medium | [Open](#q135-unique-email-addresses) |
| 136 | Partition Pass and Fail | Hard | [Open](#q136-partition-pass-and-fail) |
| 137 | Count Words Longer Than K | Medium | [Open](#q137-count-words-longer-than-k) |
| 138 | Max Sum of Two Non-Overlapping Windows | Medium | [Open](#q138-max-sum-of-two-non-overlapping-windows) |
| 139 | Majority Element | Easy | [Open](#q139-majority-element) |
| 140 | Average of Every Window | Medium | [Open](#q140-average-of-every-window) |
| 141 | Spiral Number Square | Medium | [Open](#q141-spiral-number-square) |
| 142 | Merge K Sorted Arrays | Hard | [Open](#q142-merge-k-sorted-arrays) |
| 143 | Maximum Size Subarray Sum K | Medium | [Open](#q143-maximum-size-subarray-sum-k) |
| 144 | Count Nice Pairs | Medium | [Open](#q144-count-nice-pairs) |
| 145 | Integer Square Root | Easy | [Open](#q145-integer-square-root) |
| 146 | Remove Duplicate Characters | Easy | [Open](#q146-remove-duplicate-characters) |
| 147 | Find Nth Root | Easy | [Open](#q147-find-nth-root) |
| 148 | Sort by Frequency | Hard | [Open](#q148-sort-by-frequency) |
| 149 | Sort Objects by Multiple Fields | Hard | [Open](#q149-sort-objects-by-multiple-fields) |
| 150 | Count Subarrays with Sum K | Easy | [Open](#q150-count-subarrays-with-sum-k) |
| 151 | Longest Substring Without Repeating Characters | Medium | [Open](#q151-longest-substring-without-repeating-characters) |
| 152 | Product Except Self | Medium | [Open](#q152-product-except-self) |
| 153 | Two Sum | Medium | [Open](#q153-two-sum) |
| 154 | Count Pairs with Difference K | Hard | [Open](#q154-count-pairs-with-difference-k) |
| 155 | Transpose a Matrix | Hard | [Open](#q155-transpose-a-matrix) |
| 156 | Spiral Matrix Traversal | Hard | [Open](#q156-spiral-matrix-traversal) |
| 157 | Find All Anagrams | Hard | [Open](#q157-find-all-anagrams) |
| 158 | Trapping Water with Two Pointers | Easy | [Open](#q158-trapping-water-with-two-pointers) |
| 159 | Subarray Product Less Than K | Medium | [Open](#q159-subarray-product-less-than-k) |
| 160 | Group Records by Key | Easy | [Open](#q160-group-records-by-key) |
| 161 | Reverse a String | Medium | [Open](#q161-reverse-a-string) |
| 162 | Hollow Square | Hard | [Open](#q162-hollow-square) |
| 163 | Container Area | Hard | [Open](#q163-container-area) |
| 164 | Deduplicate Sorted List Values | Hard | [Open](#q164-deduplicate-sorted-list-values) |
| 165 | First Unique Number in Stream | Easy | [Open](#q165-first-unique-number-in-stream) |
| 166 | Meeting Rooms | Hard | [Open](#q166-meeting-rooms) |
| 167 | Inverted Number Pyramid | Hard | [Open](#q167-inverted-number-pyramid) |
| 168 | Quick Sort | Hard | [Open](#q168-quick-sort) |
| 169 | Allocate Books | Medium | [Open](#q169-allocate-books) |
| 170 | Subarray XOR Equals K | Medium | [Open](#q170-subarray-xor-equals-k) |
| 171 | Implement strStr | Easy | [Open](#q171-implement-strstr) |
| 172 | Isomorphic Strings | Easy | [Open](#q172-isomorphic-strings) |
| 173 | Count Occurrences of Anagrams | Medium | [Open](#q173-count-occurrences-of-anagrams) |
| 174 | Three Sum | Medium | [Open](#q174-three-sum) |
| 175 | Submatrix Sum Equals Target | Easy | [Open](#q175-submatrix-sum-equals-target) |
| 176 | Minimum Window Subsequence | Hard | [Open](#q176-minimum-window-subsequence) |
| 177 | Kth Smallest Pair Distance | Hard | [Open](#q177-kth-smallest-pair-distance) |
| 178 | Bubble Sort | Medium | [Open](#q178-bubble-sort) |
| 179 | Common Elements in Three Arrays | Easy | [Open](#q179-common-elements-in-three-arrays) |
| 180 | Minimum Additions for Valid Parentheses | Easy | [Open](#q180-minimum-additions-for-valid-parentheses) |
| 181 | Peak in Mountain Array | Easy | [Open](#q181-peak-in-mountain-array) |
| 182 | Three-Way Partition | Hard | [Open](#q182-three-way-partition) |
| 183 | Backspace String Compare | Easy | [Open](#q183-backspace-string-compare) |
| 184 | Boats to Save People | Hard | [Open](#q184-boats-to-save-people) |
| 185 | Minimum Number of Platforms | Easy | [Open](#q185-minimum-number-of-platforms) |
| 186 | Count Occurrences | Easy | [Open](#q186-count-occurrences) |
| 187 | Smallest Window Containing Pattern | Hard | [Open](#q187-smallest-window-containing-pattern) |
| 188 | Inverted Star Triangle | Hard | [Open](#q188-inverted-star-triangle) |
| 189 | Factorial | Hard | [Open](#q189-factorial) |
| 190 | Minimum Size Subarray Sum | Medium | [Open](#q190-minimum-size-subarray-sum) |
| 191 | Subarray Sum Equals K | Hard | [Open](#q191-subarray-sum-equals-k) |
| 192 | Four Sum | Easy | [Open](#q192-four-sum) |
| 193 | Count Subarrays Divisible by K | Easy | [Open](#q193-count-subarrays-divisible-by-k) |
| 194 | Diamond Star Pattern | Easy | [Open](#q194-diamond-star-pattern) |
| 195 | Longest Subarray Divisible by K | Easy | [Open](#q195-longest-subarray-divisible-by-k) |
| 196 | Find Maximum | Medium | [Open](#q196-find-maximum) |
| 197 | Count Inversions | Medium | [Open](#q197-count-inversions) |
| 198 | Sieve Prime Count | Easy | [Open](#q198-sieve-prime-count) |
| 199 | Sum of List | Medium | [Open](#q199-sum-of-list) |
| 200 | Armstrong Number | Easy | [Open](#q200-armstrong-number) |
| 201 | Remove Duplicates from Sorted Array | Medium | [Open](#q201-remove-duplicates-from-sorted-array) |
| 202 | Longest Subarray Sum K | Easy | [Open](#q202-longest-subarray-sum-k) |
| 203 | Maximum Minimum Distance | Hard | [Open](#q203-maximum-minimum-distance) |
| 204 | Koko Eating Bananas | Hard | [Open](#q204-koko-eating-bananas) |
| 205 | Fibonacci Series | Easy | [Open](#q205-fibonacci-series) |
| 206 | Largest Number from Array | Hard | [Open](#q206-largest-number-from-array) |
| 207 | Convert List to Map | Easy | [Open](#q207-convert-list-to-map) |
| 208 | Search in Rotated Array with Duplicates | Easy | [Open](#q208-search-in-rotated-array-with-duplicates) |
| 209 | Trapping Rain Water | Medium | [Open](#q209-trapping-rain-water) |
| 210 | Relative Sort Array | Easy | [Open](#q210-relative-sort-array) |
| 211 | Convert Names to Uppercase | Hard | [Open](#q211-convert-names-to-uppercase) |
| 212 | Set Matrix Zeroes | Easy | [Open](#q212-set-matrix-zeroes) |
| 213 | Find Duplicate Number by Value Range | Medium | [Open](#q213-find-duplicate-number-by-value-range) |
| 214 | Rearrange Positive and Negative | Easy | [Open](#q214-rearrange-positive-and-negative) |
| 215 | Container With Most Water | Hard | [Open](#q215-container-with-most-water) |
| 216 | Difference Array Updates | Medium | [Open](#q216-difference-array-updates) |
| 217 | Fibonacci Term | Easy | [Open](#q217-fibonacci-term) |
| 218 | Filter Names by Prefix | Medium | [Open](#q218-filter-names-by-prefix) |
| 219 | Intersection of Two Arrays | Hard | [Open](#q219-intersection-of-two-arrays) |
| 220 | Run-Length Decode | Hard | [Open](#q220-run-length-decode) |
| 221 | Minimum in Bitonic Array | Medium | [Open](#q221-minimum-in-bitonic-array) |
| 222 | First Repeating Character | Medium | [Open](#q222-first-repeating-character) |
| 223 | Remove Null Values | Medium | [Open](#q223-remove-null-values) |
| 224 | Isomorphic Mapping | Easy | [Open](#q224-isomorphic-mapping) |
| 225 | Merge Overlapping Intervals | Medium | [Open](#q225-merge-overlapping-intervals) |
| 226 | Binary Number Triangle | Hard | [Open](#q226-binary-number-triangle) |
| 227 | Reverse an Integer | Medium | [Open](#q227-reverse-an-integer) |
| 228 | Design a Frequency Tracker | Medium | [Open](#q228-design-a-frequency-tracker) |
| 229 | Pair with Given Difference | Medium | [Open](#q229-pair-with-given-difference) |
| 230 | 2D Prefix Sum Query | Easy | [Open](#q230-2d-prefix-sum-query) |
| 231 | Inverted Pyramid | Medium | [Open](#q231-inverted-pyramid) |
| 232 | Generate All Divisors | Hard | [Open](#q232-generate-all-divisors) |
| 233 | Longest Palindromic Substring | Easy | [Open](#q233-longest-palindromic-substring) |
| 234 | Next Permutation | Hard | [Open](#q234-next-permutation) |
| 235 | Find Minimum in Rotated Array | Medium | [Open](#q235-find-minimum-in-rotated-array) |
| 236 | Aggressive Cows | Easy | [Open](#q236-aggressive-cows) |
| 237 | Character Frequency | Hard | [Open](#q237-character-frequency) |
| 238 | Find Second Highest Distinct | Medium | [Open](#q238-find-second-highest-distinct) |
| 239 | Diagonal Traversal | Easy | [Open](#q239-diagonal-traversal) |
| 240 | Longest Common Prefix | Medium | [Open](#q240-longest-common-prefix) |
| 241 | Pascal's Triangle | Medium | [Open](#q241-pascals-triangle) |
| 242 | Reverse Words in a Sentence | Easy | [Open](#q242-reverse-words-in-a-sentence) |
| 243 | Union of Two Sorted Arrays | Easy | [Open](#q243-union-of-two-sorted-arrays) |
| 244 | Valid Parentheses | Easy | [Open](#q244-valid-parentheses) |
| 245 | Compare Sorted Squares | Hard | [Open](#q245-compare-sorted-squares) |
| 246 | Longest Subarray with Equal 0s 1s and 2s | Hard | [Open](#q246-longest-subarray-with-equal-0s-1s-and-2s) |
| 247 | Count Zero-Sum Subarrays | Easy | [Open](#q247-count-zero-sum-subarrays) |
| 248 | Subarray with Given Sum | Hard | [Open](#q248-subarray-with-given-sum) |
| 249 | Join Strings | Medium | [Open](#q249-join-strings) |
| 250 | Most Frequent Element | Medium | [Open](#q250-most-frequent-element) |

---

## Problem statements

### q001. Average Salary by Department

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Group employees by department and calculate average salary per department.

**Sample case 1 — input**
```text
employees = [(A,IT,60000),(B,IT,80000),(C,HR,50000)]
```

**Sample case 1 — expected output**
```text
{IT=70000, HR=50000}
```

---

### q002. Remove Element In-Place

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Remove all occurrences of a target value in-place and return the new logical length.

**Sample case 1 — input**
```text
arr = [3,2,2,3], val = 3
```

**Sample case 1 — expected output**
```text
length = 2, array prefix = [2,2]
```

---

### q003. Search in Rotated Sorted Array

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Find target in a rotated ascending array with distinct elements.

**Sample case 1 — input**
```text
arr = [4,5,6,7,0,1,2], target = 0
```

**Sample case 1 — expected output**
```text
4
```

**Sample case 2 — input**
```text
arr = [6,7,1,2,3,4,5], target = 4
```

**Sample case 2 — expected output**
```text
5
```

**Sample case 3 — input**
```text
arr = [1], target = 0
```

**Sample case 3 — expected output**
```text
-1
```

---

### q004. Search a 2D Matrix

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Search target in a matrix whose rows are sorted and whose first value in each row exceeds the previous row's last value.

**Sample case 1 — input**
```text
matrix = [[1,3,5],[7,9,11],[13,15,17]], target = 9
```

**Sample case 1 — expected output**
```text
true
```

---

### q005. Longest Repeating Character Replacement

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Find the longest substring that can be made of one repeated uppercase letter by replacing at most K characters.

**Sample case 1 — input**
```text
s = "AABABBA", k = 1
```

**Sample case 1 — expected output**
```text
4
```

---

### q006. Move Zeroes to End

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Move all zeroes to the end while preserving the relative order of non-zero elements.

**Sample case 1 — input**
```text
arr = [0, 1, 0, 3, 12]
```

**Sample case 1 — expected output**
```text
[1, 3, 12, 0, 0]
```

**Sample case 2 — input**
```text
arr = [0, 0, 1]
```

**Sample case 2 — expected output**
```text
[1, 0, 0]
```

**Sample case 3 — input**
```text
arr = [4, 2, 1]
```

**Sample case 3 — expected output**
```text
[4, 2, 1]
```

---

### q007. Even or Odd

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Determine whether the given integer is even or odd.

**Sample case 1 — input**
```text
n = 42
```

**Sample case 1 — expected output**
```text
Even
```

---

### q008. Right-Angled Star Triangle

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Print N rows where row i contains i stars.

**Sample case 1 — input**
```text
n = 4
```

**Sample case 1 — expected output**
```text
*
**
***
****
```

**Sample case 2 — input**
```text
n = 1
```

**Sample case 2 — expected output**
```text
*
```

**Sample case 3 — input**
```text
n = 5
```

**Sample case 3 — expected output**
```text
*
**
***
****
*****
```

---

### q009. Integer to Roman

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Convert an integer from 1 through 3999 to its Roman numeral representation.

**Sample case 1 — input**
```text
n = 58
```

**Sample case 1 — expected output**
```text
"LVIII"
```

---

### q010. Median of Two Sorted Arrays

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Find the median of two sorted arrays in O(log(min(N,M))) time.

**Sample case 1 — input**
```text
a = [1,3], b = [2]
```

**Sample case 1 — expected output**
```text
2.0
```

**Sample case 2 — input**
```text
a = [1,2], b = [3,4]
```

**Sample case 2 — expected output**
```text
2.5
```

**Sample case 3 — input**
```text
a = [], b = [5]
```

**Sample case 3 — expected output**
```text
5.0
```

---

### q011. Palindrome After One Deletion

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Check whether a string can become a palindrome after deleting at most one character.

**Sample case 1 — input**
```text
s = "abca"
```

**Sample case 1 — expected output**
```text
true
```

---

### q012. Squares of a Sorted Array

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Return the squares of a sorted integer array in non-decreasing order.

**Sample case 1 — input**
```text
arr = [-4,-1,0,3,10]
```

**Sample case 1 — expected output**
```text
[0,1,9,16,100]
```

---

### q013. Maximum Sum Subarray of Size K

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the maximum sum among all contiguous subarrays of exactly K elements.

**Sample case 1 — input**
```text
arr = [2,1,5,1,3,2], k = 3
```

**Sample case 1 — expected output**
```text
9
```

**Sample case 2 — input**
```text
arr = [-5,-2,-3], k = 2
```

**Sample case 2 — expected output**
```text
-5
```

**Sample case 3 — input**
```text
arr = [4,2,1], k = 1
```

**Sample case 3 — expected output**
```text
4
```

---

### q014. Square Every Number

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Use map to produce the square of each integer.

**Sample case 1 — input**
```text
numbers = [1,2,3,4]
```

**Sample case 1 — expected output**
```text
[1,4,9,16]
```

---

### q015. Find the Peak Element

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Return an index whose value is strictly greater than its neighbours; assume virtual boundary values are negative infinity.

**Sample case 1 — input**
```text
arr = [1, 2, 3, 1]
```

**Sample case 1 — expected output**
```text
2
```

---

### q016. Maximum Subarray Sum

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the maximum sum of any non-empty contiguous subarray.

**Sample case 1 — input**
```text
arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
```

**Sample case 1 — expected output**
```text
6
```

**Sample case 2 — input**
```text
arr = [-5, -2, -8]
```

**Sample case 2 — expected output**
```text
-2
```

**Sample case 3 — input**
```text
arr = [5, 4, -1, 7, 8]
```

**Sample case 3 — expected output**
```text
23
```

---

### q017. Longest Word in a Sentence

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Return the longest whitespace-separated word; choose the first in a tie.

**Sample case 1 — input**
```text
sentence = "Java makes coding enjoyable"
```

**Sample case 1 — expected output**
```text
"enjoyable"
```

---

### q018. Minimum Swaps to Group Ones

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the minimum swaps needed to group all ones together in a binary array.

**Sample case 1 — input**
```text
data = [1,0,1,0,1]
```

**Sample case 1 — expected output**
```text
1
```

---

### q019. First Occurrence

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Find the first index of target in a sorted array containing duplicates.

**Sample case 1 — input**
```text
arr = [1,2,2,2,3], target = 2
```

**Sample case 1 — expected output**
```text
1
```

**Sample case 2 — input**
```text
arr = [2,2,2], target = 2
```

**Sample case 2 — expected output**
```text
0
```

**Sample case 3 — input**
```text
arr = [1,3,5], target = 2
```

**Sample case 3 — expected output**
```text
-1
```

---

### q020. Top K Frequent Elements

- **Difficulty:** Hard

**Problem statement**

You are asked to write a Java method that solves the following task. Return the K most frequent values; break frequency ties by smaller numeric value.

**Sample case 1 — input**
```text
arr = [1,1,1,2,2,3], k = 2
```

**Sample case 1 — expected output**
```text
[1,2]
```

---

### q021. Split Array Largest Sum

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Split an array into M non-empty contiguous parts minimizing the largest part sum.

**Sample case 1 — input**
```text
nums = [7,2,5,10,8], m = 2
```

**Sample case 1 — expected output**
```text
18
```

**Sample case 2 — input**
```text
nums = [1,2,3,4,5], m = 2
```

**Sample case 2 — expected output**
```text
9
```

**Sample case 3 — input**
```text
nums = [1,4,4], m = 3
```

**Sample case 3 — expected output**
```text
4
```

---

### q022. Flatten Nested Lists

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Use flatMap to flatten a list of integer lists.

**Sample case 1 — input**
```text
lists = [[1,2],[3,4],[5]]
```

**Sample case 1 — expected output**
```text
[1,2,3,4,5]
```

**Sample case 2 — input**
```text
lists = [[],[1],[2,3],[]]
```

**Sample case 2 — expected output**
```text
[1,2,3]
```

**Sample case 3 — input**
```text
lists = []
```

**Sample case 3 — expected output**
```text
[]
```

---

### q023. Longest Zero-Sum Subarray

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Find the maximum length of a contiguous subarray whose sum is zero.

**Sample case 1 — input**
```text
arr = [15,-2,2,-8,1,7,10,23]
```

**Sample case 1 — expected output**
```text
5
```

**Sample case 2 — input**
```text
arr = [1,2,3]
```

**Sample case 2 — expected output**
```text
0
```

**Sample case 3 — input**
```text
arr = [1,-1,1,-1]
```

**Sample case 3 — expected output**
```text
4
```

---

### q024. Max Consecutive Ones III

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Find the longest subarray of ones after changing at most K zeroes to ones.

**Sample case 1 — input**
```text
nums = [1,0,1,1,0], k = 1
```

**Sample case 1 — expected output**
```text
4
```

---

### q025. Search Insert Position

- **Difficulty:** Hard

**Problem statement**

You are asked to write a Java method that solves the following task. Return the index where target exists or should be inserted to maintain sorted order.

**Sample case 1 — input**
```text
arr = [1,3,5,6], target = 2
```

**Sample case 1 — expected output**
```text
1
```

---

### q026. GCD of Two Numbers

- **Difficulty:** Medium

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Find the greatest common divisor of two positive integers.

**Sample case 1 — input**
```text
a = 48, b = 18
```

**Sample case 1 — expected output**
```text
6
```

**Sample case 2 — input**
```text
a = 7, b = 13
```

**Sample case 2 — expected output**
```text
1
```

**Sample case 3 — input**
```text
a = 54, b = 24
```

**Sample case 3 — expected output**
```text
6
```

---

### q027. Median of Row-Wise Sorted Matrix

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Find the median value in a matrix where every row is sorted and total element count is odd.

**Sample case 1 — input**
```text
matrix = [[1,3,5],[2,6,9],[3,6,9]]
```

**Sample case 1 — expected output**
```text
5
```

---

### q028. Running Sum

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Return an array where each position stores the sum of all values up to that position.

**Sample case 1 — input**
```text
arr = [1,2,3,4]
```

**Sample case 1 — expected output**
```text
[1,3,6,10]
```

---

### q029. Search Row and Column Sorted Matrix

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Search a target in a matrix sorted ascending across every row and column.

**Sample case 1 — input**
```text
matrix = [[1,4,7],[2,5,8],[3,6,9]], target = 6
```

**Sample case 1 — expected output**
```text
true
```

---

### q030. Missing Number

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. An array contains distinct values from 0 to N with one missing. Find the missing value.

**Sample case 1 — input**
```text
arr = [3, 0, 1]
```

**Sample case 1 — expected output**
```text
2
```

---

### q031. Rotate Array Left

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Rotate an array left by K positions.

**Sample case 1 — input**
```text
arr = [1, 2, 3, 4, 5], k = 2
```

**Sample case 1 — expected output**
```text
[3, 4, 5, 1, 2]
```

---

### q032. Ransom Note Construction

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Determine whether a note can be built from the available magazine characters, each used at most once.

**Sample case 1 — input**
```text
note = "aa", magazine = "aab"
```

**Sample case 1 — expected output**
```text
true
```

---

### q033. Merge Sort

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Sort an integer array using divide-and-conquer merge sort.

**Sample case 1 — input**
```text
arr = [38,27,43,3,9,82,10]
```

**Sample case 1 — expected output**
```text
[3,9,10,27,38,43,82]
```

**Sample case 2 — input**
```text
arr = []
```

**Sample case 2 — expected output**
```text
[]
```

**Sample case 3 — input**
```text
arr = [9,1,9,2]
```

**Sample case 3 — expected output**
```text
[1,2,9,9]
```

---

### q034. Count Pairs with Equal Remainder

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Count index pairs i less than j for which arr[i] and arr[j] have the same remainder when divided by K.

**Sample case 1 — input**
```text
arr = [2,4,6,8], k = 2
```

**Sample case 1 — expected output**
```text
6
```

---

### q035. Best Time to Buy and Sell Stock

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Choose one buy day followed by one sell day to maximize profit; return zero if no profit is possible.

**Sample case 1 — input**
```text
prices = [7, 1, 5, 3, 6, 4]
```

**Sample case 1 — expected output**
```text
5
```

**Sample case 2 — input**
```text
prices = [7, 6, 4, 3, 1]
```

**Sample case 2 — expected output**
```text
0
```

**Sample case 3 — input**
```text
prices = [1, 2]
```

**Sample case 3 — expected output**
```text
1
```

---

### q036. Sort Matrix Rows

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Sort each row of a matrix independently in ascending order.

**Sample case 1 — input**
```text
matrix = [[3,1,2],[9,7,8]]
```

**Sample case 1 — expected output**
```text
[[1,2,3],[7,8,9]]
```

---

### q037. Sum of Digits

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the sum of all digits in a non-negative integer.

**Sample case 1 — input**
```text
n = 5832
```

**Sample case 1 — expected output**
```text
18
```

**Sample case 2 — input**
```text
n = 0
```

**Sample case 2 — expected output**
```text
0
```

**Sample case 3 — input**
```text
n = 99999
```

**Sample case 3 — expected output**
```text
45
```

---

### q038. Frequency Map with Grouping

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Use groupingBy and counting to create a word-frequency map.

**Sample case 1 — input**
```text
words = ["java","sql","java","api"]
```

**Sample case 1 — expected output**
```text
{java=2, sql=1, api=1}
```

---

### q039. Longest Consecutive Sequence

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Find the length of the longest run of consecutive integer values, regardless of input order.

**Sample case 1 — input**
```text
arr = [100,4,200,1,3,2]
```

**Sample case 1 — expected output**
```text
4
```

---

### q040. Roman to Integer

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Convert a valid Roman numeral to its integer value.

**Sample case 1 — input**
```text
s = "MCMXCIV"
```

**Sample case 1 — expected output**
```text
1994
```

---

### q041. Prime Number Check

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Determine whether the given integer is prime.

**Sample case 1 — input**
```text
n = 29
```

**Sample case 1 — expected output**
```text
true
```

**Sample case 2 — input**
```text
n = 1
```

**Sample case 2 — expected output**
```text
false
```

**Sample case 3 — input**
```text
n = 97
```

**Sample case 3 — expected output**
```text
true
```

---

### q042. Longest Ones After K Flips

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the longest contiguous sequence of ones after flipping at most K zeroes.

**Sample case 1 — input**
```text
nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
```

**Sample case 1 — expected output**
```text
6
```

---

### q043. Sort Strings by Length

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Sort words by increasing length, preserving original order for equal lengths.

**Sample case 1 — input**
```text
words = ["pear","fig","banana","kiwi"]
```

**Sample case 1 — expected output**
```text
["fig","pear","kiwi","banana"]
```

---

### q044. Subarrays with K Different Integers

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Count contiguous subarrays containing exactly K distinct integers.

**Sample case 1 — input**
```text
arr = [1,2,1,2,3], k = 2
```

**Sample case 1 — expected output**
```text
7
```

---

### q045. Palindrome String

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Check whether a string is a palindrome, ignoring letter case and non-alphanumeric characters.

**Sample case 1 — input**
```text
s = "A man, a plan, a canal: Panama"
```

**Sample case 1 — expected output**
```text
true
```

**Sample case 2 — input**
```text
s = "race a car"
```

**Sample case 2 — expected output**
```text
false
```

**Sample case 3 — input**
```text
s = "No 'x' in Nixon"
```

**Sample case 3 — expected output**
```text
true
```

---

### q046. Word Pattern

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Check whether words in a sentence follow a one-to-one mapping described by a pattern.

**Sample case 1 — input**
```text
pattern = "abba", sentence = "dog cat cat dog"
```

**Sample case 1 — expected output**
```text
true
```

---

### q047. Find the Duplicate

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. An array of N+1 integers contains values from 1 to N. Find a repeated value.

**Sample case 1 — input**
```text
arr = [1, 3, 4, 2, 2]
```

**Sample case 1 — expected output**
```text
2
```

---

### q048. Leaders in an Array

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Return elements that are greater than or equal to every element to their right, preserving their original order.

**Sample case 1 — input**
```text
arr = [16, 17, 4, 3, 5, 2]
```

**Sample case 1 — expected output**
```text
[17, 5, 2]
```

---

### q049. Floor and Ceil

- **Difficulty:** Medium

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Find the greatest array value less than or equal to X and the smallest value greater than or equal to X.

**Sample case 1 — input**
```text
arr = [1,2,8,10,10,12,19], x = 5
```

**Sample case 1 — expected output**
```text
floor=2, ceil=8
```

---

### q050. Equilibrium Index

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Find an index where the sum of elements strictly left equals the sum strictly right; return -1 if absent.

**Sample case 1 — input**
```text
arr = [1, 3, 5, 2, 2]
```

**Sample case 1 — expected output**
```text
2
```

---

### q051. Kth Largest Element

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Find the Kth largest element, counting duplicates.

**Sample case 1 — input**
```text
arr = [3,2,1,5,6,4], k = 2
```

**Sample case 1 — expected output**
```text
5
```

---

### q052. Longest Ones with One Deletion

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Find the longest run of ones after deleting exactly one element.

**Sample case 1 — input**
```text
nums = [1,1,0,1]
```

**Sample case 1 — expected output**
```text
3
```

---

### q053. Count Palindromic Substrings

- **Difficulty:** Hard

**Problem statement**

You are asked to write a Java method that solves the following task. Count all non-empty contiguous substrings that are palindromes, including duplicates by position.

**Sample case 1 — input**
```text
s = "aaa"
```

**Sample case 1 — expected output**
```text
6
```

---

### q054. Floyd's Triangle

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Print consecutive integers in a triangle with row i containing i numbers.

**Sample case 1 — input**
```text
n = 4
```

**Sample case 1 — expected output**
```text
1
2 3
4 5 6
7 8 9 10
```

---

### q055. String Compression

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Compress consecutive repeated characters as character followed by count; return the original if compression is not shorter.

**Sample case 1 — input**
```text
s = "aabcccccaaa"
```

**Sample case 1 — expected output**
```text
"a2b1c5a3"
```

---

### q056. Kth Element of Two Sorted Arrays

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Find the Kth smallest value in the union of two sorted arrays without fully merging them.

**Sample case 1 — input**
```text
a = [2,3,6,7,9], b = [1,4,8,10], k = 5
```

**Sample case 1 — expected output**
```text
6
```

---

### q057. Filter Even Numbers

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Using Java Streams, return only even integers from a list.

**Sample case 1 — input**
```text
numbers = [1,2,3,4,5,6]
```

**Sample case 1 — expected output**
```text
[2,4,6]
```

**Sample case 2 — input**
```text
numbers = []
```

**Sample case 2 — expected output**
```text
[]
```

**Sample case 3 — input**
```text
numbers = [7,9,11]
```

**Sample case 3 — expected output**
```text
[]
```

---

### q058. Minimum Difference Pair

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Given two sorted arrays, find the pair with the smallest absolute difference.

**Sample case 1 — input**
```text
a = [1,3,15,20], b = [2,10,18,25]
```

**Sample case 1 — expected output**
```text
[20,18]
```

---

### q059. Decimal to Binary

- **Difficulty:** Medium

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Convert a non-negative decimal integer to its binary representation without leading zeroes.

**Sample case 1 — input**
```text
n = 13
```

**Sample case 1 — expected output**
```text
1101
```

---

### q060. Pair Sum in Sorted Array

- **Difficulty:** Hard

**Problem statement**

You are asked to write a Java method that solves the following task. Find 1-based indices of two values in a sorted array that add to target; return [-1,-1] if absent.

**Sample case 1 — input**
```text
arr = [2,7,11,15], target = 9
```

**Sample case 1 — expected output**
```text
[1,2]
```

**Sample case 2 — input**
```text
arr = [1,2,4,6], target = 10
```

**Sample case 2 — expected output**
```text
[2,4]
```

**Sample case 3 — input**
```text
arr = [1,3,5], target = 20
```

**Sample case 3 — expected output**
```text
[-1,-1]
```

---

### q061. Single Element in Sorted Array

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Every value appears twice except one. Find the single value in O(log N) time.

**Sample case 1 — input**
```text
arr = [1,1,2,3,3,4,4,8,8]
```

**Sample case 1 — expected output**
```text
2
```

---

### q062. Anagram Check

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Determine whether two strings contain the same characters with the same frequencies.

**Sample case 1 — input**
```text
s1 = "listen", s2 = "silent"
```

**Sample case 1 — expected output**
```text
true
```

**Sample case 2 — input**
```text
s1 = "aabb", s2 = "bbaa"
```

**Sample case 2 — expected output**
```text
true
```

**Sample case 3 — input**
```text
s1 = "rat", s2 = "car"
```

**Sample case 3 — expected output**
```text
false
```

---

### q063. Reorder Array by Parity

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Place all even values before odd values; any valid ordering is accepted.

**Sample case 1 — input**
```text
arr = [3,1,2,4]
```

**Sample case 1 — expected output**
```text
[2,4,3,1]
```

---

### q064. Closest Pair to Target

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. Find one pair, one value from each sorted array, whose sum is closest to target.

**Sample case 1 — input**
```text
a = [1,4,5,7], b = [10,20,30,40], target = 32
```

**Sample case 1 — expected output**
```text
[1,30]
```

---

### q065. Equal Row and Column Pairs

- **Difficulty:** Hard

**Problem statement**

You are asked to write a Java method that solves the following task. Count pairs where a matrix row equals a matrix column element by element.

**Sample case 1 — input**
```text
grid = [[3,2,1],[1,7,6],[2,7,7]]
```

**Sample case 1 — expected output**
```text
1
```

---

### q066. Selection Sort

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Sort an integer array in ascending order using selection sort.

**Sample case 1 — input**
```text
arr = [64,25,12,22,11]
```

**Sample case 1 — expected output**
```text
[11,12,22,25,64]
```

---

### q067. Alphabet Triangle

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Print row i as the first i uppercase letters.

**Sample case 1 — input**
```text
n = 4
```

**Sample case 1 — expected output**
```text
A
AB
ABC
ABCD
```

---

### q068. Last Occurrence

- **Difficulty:** Hard

**Problem statement**

You are asked to write a Java method that solves the following task. Find the last index of target in a sorted array containing duplicates.

**Sample case 1 — input**
```text
arr = [1,2,2,2,3], target = 2
```

**Sample case 1 — expected output**
```text
3
```

---

### q069. Compare Version Numbers

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Compare two dot-separated non-negative version strings, treating missing components as zero.

**Sample case 1 — input**
```text
v1 = "1.01", v2 = "1.001"
```

**Sample case 1 — expected output**
```text
0
```

---

### q070. Count Set Bits

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Count the number of 1 bits in the binary representation of a non-negative integer.

**Sample case 1 — input**
```text
n = 29
```

**Sample case 1 — expected output**
```text
4
```

---

### q071. Maximum Product Subarray

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Find the largest product of any non-empty contiguous subarray.

**Sample case 1 — input**
```text
arr = [2, 3, -2, 4]
```

**Sample case 1 — expected output**
```text
6
```

---

### q072. First Non-Repeating Character

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Return the index of the first character that occurs exactly once, or -1.

**Sample case 1 — input**
```text
s = "leetcode"
```

**Sample case 1 — expected output**
```text
0
```

**Sample case 2 — input**
```text
s = "aabb"
```

**Sample case 2 — expected output**
```text
-1
```

**Sample case 3 — input**
```text
s = "loveleetcode"
```

**Sample case 3 — expected output**
```text
2
```

---

### q073. Maximum of Every Window

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Return the maximum value in every contiguous window of size K.

**Sample case 1 — input**
```text
arr = [1,3,-1,-3,5,3,6,7], k = 3
```

**Sample case 1 — expected output**
```text
[3,3,5,5,6,7]
```

**Sample case 2 — input**
```text
arr = [1], k = 1
```

**Sample case 2 — expected output**
```text
[1]
```

**Sample case 3 — input**
```text
arr = [4,3,2,1], k = 2
```

**Sample case 3 — expected output**
```text
[4,3,2]
```

---

### q074. Largest of Three

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the largest among three integers without sorting them.

**Sample case 1 — input**
```text
a = 12, b = 7, c = 19
```

**Sample case 1 — expected output**
```text
19
```

---

### q075. Longest Substring K Distinct

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the longest substring containing at most K distinct characters.

**Sample case 1 — input**
```text
s = "araaci", k = 2
```

**Sample case 1 — expected output**
```text
4
```

---

### q076. Number Triangle

- **Difficulty:** Medium

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Print row i containing integers from 1 through i.

**Sample case 1 — input**
```text
n = 4
```

**Sample case 1 — expected output**
```text
1
12
123
1234
```

---

### q077. Range Sum Query

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Answer inclusive range-sum queries on an immutable array using preprocessing.

**Sample case 1 — input**
```text
arr = [2,4,6,8,10], query = [1,3]
```

**Sample case 1 — expected output**
```text
18
```

**Sample case 2 — input**
```text
arr = [-2,0,3,-5,2,-1], query = [0,2]
```

**Sample case 2 — expected output**
```text
1
```

**Sample case 3 — input**
```text
arr = [5], query = [0,0]
```

**Sample case 3 — expected output**
```text
5
```

---

### q078. Smallest Divisor Under Threshold

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Find the smallest positive divisor such that the sum of each value rounded up after division is at most threshold.

**Sample case 1 — input**
```text
nums = [1,2,5,9], threshold = 6
```

**Sample case 1 — expected output**
```text
5
```

---

### q079. Find Rotation Count

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find how many positions an ascending sorted array has been rotated.

**Sample case 1 — input**
```text
arr = [15,18,2,3,6,12]
```

**Sample case 1 — expected output**
```text
2
```

---

### q080. Custom Comparator Records

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Sort employees by salary descending, then name ascending.

**Sample case 1 — input**
```text
employees = [(Mia,500),(Ava,700),(Noah,700)]
```

**Sample case 1 — expected output**
```text
[(Ava,700),(Noah,700),(Mia,500)]
```

---

### q081. Count Substrings with All Vowels

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Count substrings containing each of a, e, i, o and u at least once.

**Sample case 1 — input**
```text
s = "aeiouu"
```

**Sample case 1 — expected output**
```text
2
```

---

### q082. LCM of Two Numbers

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Find the least common multiple of two positive integers.

**Sample case 1 — input**
```text
a = 12, b = 18
```

**Sample case 1 — expected output**
```text
36
```

---

### q083. Sort an Array of 0s 1s and 2s

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Sort an array containing only 0, 1 and 2 in linear time without a comparison sort.

**Sample case 1 — input**
```text
arr = [2, 0, 2, 1, 1, 0]
```

**Sample case 1 — expected output**
```text
[0, 0, 1, 1, 2, 2]
```

---

### q084. Permutation in String

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Check whether the text contains any permutation of the pattern as a contiguous substring.

**Sample case 1 — input**
```text
s1 = "ab", s2 = "eidbaooo"
```

**Sample case 1 — expected output**
```text
true
```

---

### q085. Top Three Scores

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Return the three highest distinct scores in descending order.

**Sample case 1 — input**
```text
scores = [70,95,80,95,88,70], k = 3
```

**Sample case 1 — expected output**
```text
[95,88,80]
```

---

### q086. Sort Array by Parity II

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Rearrange an even-length array so even values occupy even indices and odd values occupy odd indices.

**Sample case 1 — input**
```text
arr = [4,2,5,7]
```

**Sample case 1 — expected output**
```text
[4,5,2,7]
```

---

### q087. Binary Subarrays with Sum

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Count binary-array subarrays whose sum equals the goal.

**Sample case 1 — input**
```text
nums = [1,0,1,0,1], goal = 2
```

**Sample case 1 — expected output**
```text
4
```

---

### q088. Second Largest Element

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Find the second-largest distinct value in an integer array. Return -1 if it does not exist.

**Sample case 1 — input**
```text
arr = [4, 1, 7, 7, 3]
```

**Sample case 1 — expected output**
```text
4
```

**Sample case 2 — input**
```text
arr = [5, 5, 5]
```

**Sample case 2 — expected output**
```text
-1
```

**Sample case 3 — input**
```text
arr = [-8, -3, -5]
```

**Sample case 3 — expected output**
```text
-5
```

---

### q089. String Rotation Check

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Check whether one string is a rotation of another, with equal lengths required.

**Sample case 1 — input**
```text
s1 = "waterbottle", s2 = "erbottlewat"
```

**Sample case 1 — expected output**
```text
true
```

---

### q090. First Negative in Every Window

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. For each window of size K, return its first negative value or zero if none exists.

**Sample case 1 — input**
```text
arr = [12,-1,-7,8,-15,30,16,28], k = 3
```

**Sample case 1 — expected output**
```text
[-1,-1,-7,-15,-15,0]
```

---

### q091. Sort Nearly Sorted Array

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Sort an array where each element is at most K positions from its sorted position.

**Sample case 1 — input**
```text
arr = [6,5,3,2,8,10,9], k = 3
```

**Sample case 1 — expected output**
```text
[2,3,5,6,8,9,10]
```

---

### q092. Butterfly Pattern

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Print a 2N-row butterfly using two mirrored star wings separated by spaces.

**Sample case 1 — input**
```text
n = 3
```

**Sample case 1 — expected output**
```text
*    *
**  **
******
******
**  **
*    *
```

---

### q093. Clockwise Number Matrix

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Fill an N-by-N matrix in clockwise spiral order from 1 to N squared.

**Sample case 1 — input**
```text
n = 4
```

**Sample case 1 — expected output**
```text
1 2 3 4
12 13 14 5
11 16 15 6
10 9 8 7
```

---

### q094. Find First True

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Given a monotonic boolean predicate over integers 1..N, find the first value for which it is true.

**Sample case 1 — input**
```text
N = 10, predicate(x) = x >= 7
```

**Sample case 1 — expected output**
```text
7
```

---

### q095. Pyramid Pattern

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. Print a centered pyramid with N rows; row i has 2i-1 stars.

**Sample case 1 — input**
```text
n = 3
```

**Sample case 1 — expected output**
```text
*
 ***
*****
```

**Sample case 2 — input**
```text
n = 1
```

**Sample case 2 — expected output**
```text
*
```

**Sample case 3 — input**
```text
n = 4
```

**Sample case 3 — expected output**
```text
   *
  ***
 *****
*******
```

---

### q096. Longest Harmonious Subsequence

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Find the longest subsequence whose maximum and minimum values differ by exactly one.

**Sample case 1 — input**
```text
arr = [1,3,2,2,5,2,3,7]
```

**Sample case 1 — expected output**
```text
5
```

---

### q097. Rotate Array Right

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Rotate an array right by K positions; handle K larger than the array length.

**Sample case 1 — input**
```text
arr = [1, 2, 3, 4, 5], k = 2
```

**Sample case 1 — expected output**
```text
[4, 5, 1, 2, 3]
```

**Sample case 2 — input**
```text
arr = [1, 2, 3], k = 4
```

**Sample case 2 — expected output**
```text
[3, 1, 2]
```

**Sample case 3 — input**
```text
arr = [1], k = 10
```

**Sample case 3 — expected output**
```text
[1]
```

---

### q098. Swap Without Temporary Variable

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. Swap two integer values using arithmetic or bitwise operations, without a third variable.

**Sample case 1 — input**
```text
a = 8, b = 3
```

**Sample case 1 — expected output**
```text
a = 3, b = 8
```

---

### q099. Power Without Built-in Function

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. Calculate a raised to the power b for non-negative b.

**Sample case 1 — input**
```text
a = 3, b = 4
```

**Sample case 1 — expected output**
```text
81
```

---

### q100. Group Anagrams

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Group words that are anagrams; order of groups and words within groups may be arbitrary.

**Sample case 1 — input**
```text
words = ["eat","tea","tan","ate","nat","bat"]
```

**Sample case 1 — expected output**
```text
[["eat","tea","ate"],["tan","nat"],["bat"]]
```

---

### q101. Count Digits

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Count the number of decimal digits in a non-negative integer; zero has one digit.

**Sample case 1 — input**
```text
n = 90705
```

**Sample case 1 — expected output**
```text
5
```

---

### q102. Binary to Decimal

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Convert a valid binary string to its decimal value.

**Sample case 1 — input**
```text
binary = 101101
```

**Sample case 1 — expected output**
```text
45
```

---

### q103. Maximum Points from Cards

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Take exactly K cards from either end to maximize the sum.

**Sample case 1 — input**
```text
cards = [1,2,3,4,5,6,1], k = 3
```

**Sample case 1 — expected output**
```text
12
```

---

### q104. Maximum Sum of Distinct Window

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Find the maximum sum of a length-K subarray containing only distinct elements.

**Sample case 1 — input**
```text
nums = [1,5,4,2,9,9,9], k = 3
```

**Sample case 1 — expected output**
```text
15
```

---

### q105. Pivot Index

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Find an index where the sum to its left equals the sum to its right.

**Sample case 1 — input**
```text
arr = [1,7,3,6,5,6]
```

**Sample case 1 — expected output**
```text
3
```

---

### q106. Binary Search

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the index of target in an ascending sorted array, or -1 if absent.

**Sample case 1 — input**
```text
arr = [-1,0,3,5,9,12], target = 9
```

**Sample case 1 — expected output**
```text
4
```

**Sample case 2 — input**
```text
arr = [1,3,5,7], target = 4
```

**Sample case 2 — expected output**
```text
-1
```

**Sample case 3 — input**
```text
arr = [2], target = 2
```

**Sample case 3 — expected output**
```text
0
```

---

### q107. Is Subsequence

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Check whether all characters of one string appear in the same order in another string.

**Sample case 1 — input**
```text
s = "ace", t = "abcde"
```

**Sample case 1 — expected output**
```text
true
```

**Sample case 2 — input**
```text
s = "axc", t = "ahbgdc"
```

**Sample case 2 — expected output**
```text
false
```

**Sample case 3 — input**
```text
s = "", t = "abc"
```

**Sample case 3 — expected output**
```text
true
```

---

### q108. Maximum Subarray Sum with One Deletion

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the maximum non-empty contiguous subarray sum when at most one element may be deleted.

**Sample case 1 — input**
```text
arr = [1,-2,0,3]
```

**Sample case 1 — expected output**
```text
4
```

---

### q109. Insertion Sort

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Sort an integer array in ascending order using insertion sort.

**Sample case 1 — input**
```text
arr = [12,11,13,5,6]
```

**Sample case 1 — expected output**
```text
[5,6,11,12,13]
```

---

### q110. Summarize Statistics

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Use IntSummaryStatistics to report count, sum, minimum, maximum and average.

**Sample case 1 — input**
```text
numbers = [2,4,6,8]
```

**Sample case 1 — expected output**
```text
count=4, sum=20, min=2, max=8, average=5.0
```

---

### q111. Check Perfect Square

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Determine whether a non-negative integer is a perfect square without using floating-point square root.

**Sample case 1 — input**
```text
n = 144
```

**Sample case 1 — expected output**
```text
true
```

---

### q112. Unique Characters

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Return distinct characters from a string in encounter order using streams.

**Sample case 1 — input**
```text
s = "programming"
```

**Sample case 1 — expected output**
```text
[p,r,o,g,a,m,i,n]
```

---

### q113. Merge Two Sorted Arrays

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Merge two sorted arrays into the first array, which has enough trailing capacity.

**Sample case 1 — input**
```text
a = [1,2,3,0,0,0], m = 3, b = [2,5,6], n = 3
```

**Sample case 1 — expected output**
```text
[1,2,2,3,5,6]
```

---

### q114. Longest Substring with At Most Two Distinct

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Find the maximum length of a substring containing no more than two distinct characters.

**Sample case 1 — input**
```text
s = "eceba"
```

**Sample case 1 — expected output**
```text
3
```

---

### q115. Hollow Pyramid

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. Print a centered pyramid with only boundary stars and a filled base.

**Sample case 1 — input**
```text
n = 4
```

**Sample case 1 — expected output**
```text
*
  * *
 *   *
*******
```

---

### q116. Fruit Into Baskets

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the longest contiguous sequence containing at most two distinct values.

**Sample case 1 — input**
```text
fruits = [1,2,1,2,3]
```

**Sample case 1 — expected output**
```text
4
```

---

### q117. Product of Array Except Self

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Build products excluding each index without division.

**Sample case 1 — input**
```text
arr = [1,2,3,4]
```

**Sample case 1 — expected output**
```text
[24,12,8,6]
```

---

### q118. Find Duplicate Elements

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Use streams and frequency grouping to return values appearing more than once.

**Sample case 1 — input**
```text
numbers = [1,2,2,3,3,3,4]
```

**Sample case 1 — expected output**
```text
[2,3]
```

---

### q119. Ship Packages Within D Days

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. Find the minimum ship capacity needed to deliver weights in order within D days.

**Sample case 1 — input**
```text
weights = [1,2,3,4,5,6,7,8,9,10], days = 5
```

**Sample case 1 — expected output**
```text
15
```

**Sample case 2 — input**
```text
weights = [3,2,2,4,1,4], days = 3
```

**Sample case 2 — expected output**
```text
6
```

**Sample case 3 — input**
```text
weights = [1,2,3,1,1], days = 4
```

**Sample case 3 — expected output**
```text
3
```

---

### q120. Frequency of Elements

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Count occurrences of every integer and report each distinct value with its frequency.

**Sample case 1 — input**
```text
arr = [1,2,2,3,1,1]
```

**Sample case 1 — expected output**
```text
1:3, 2:2, 3:1
```

---

### q121. Palindrome Number

- **Difficulty:** Hard

**Problem statement**

You are asked to write a Java method that solves the following task. Check whether an integer reads the same forward and backward.

**Sample case 1 — input**
```text
n = 1221
```

**Sample case 1 — expected output**
```text
true
```

**Sample case 2 — input**
```text
n = 7
```

**Sample case 2 — expected output**
```text
true
```

**Sample case 3 — input**
```text
n = 123
```

**Sample case 3 — expected output**
```text
false
```

---

### q122. Longest Subarray with Sum at Most K

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. For positive array values, find the longest contiguous subarray whose sum is at most K.

**Sample case 1 — input**
```text
arr = [1,2,1,0,1,1,0], k = 4
```

**Sample case 1 — expected output**
```text
5
```

---

### q123. Minimum Swaps to Sort

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Find the minimum swaps required to sort an array of distinct values.

**Sample case 1 — input**
```text
arr = [4,3,2,1]
```

**Sample case 1 — expected output**
```text
2
```

---

### q124. Partition Around Pivot

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Rearrange values so elements less than pivot precede elements greater than or equal to pivot.

**Sample case 1 — input**
```text
arr = [9,12,5,10,14,3,10], pivot = 10
```

**Sample case 1 — expected output**
```text
[9,5,3,10,12,14,10]
```

---

### q125. Minimum Days to Make Bouquets

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Find the minimum day to make M bouquets of K adjacent flowers, or -1 if impossible.

**Sample case 1 — input**
```text
bloomDay = [1,10,3,10,2], m = 3, k = 1
```

**Sample case 1 — expected output**
```text
3
```

---

### q126. Print Primes in a Range

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Print all prime numbers from L through R, inclusive.

**Sample case 1 — input**
```text
L = 10, R = 20
```

**Sample case 1 — expected output**
```text
11 13 17 19
```

---

### q127. Count Distinct in Every Window

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. For each window of size K, return the number of distinct values.

**Sample case 1 — input**
```text
arr = [1,2,1,3,4,2,3], k = 4
```

**Sample case 1 — expected output**
```text
[3,4,4,3]
```

---

### q128. Zigzag Conversion

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Write a string in a zigzag across the given number of rows, then read row by row.

**Sample case 1 — input**
```text
s = "PAYPALISHIRING", rows = 3
```

**Sample case 1 — expected output**
```text
"PAHNAPLSIIGYIR"
```

---

### q129. Longest Subarray with Equal 0s and 1s

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Find the maximum length of a contiguous binary subarray with equal numbers of zeroes and ones.

**Sample case 1 — input**
```text
arr = [0,1,0,1,1,0]
```

**Sample case 1 — expected output**
```text
6
```

---

### q130. Strong Number

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Check whether a number equals the sum of the factorials of its digits.

**Sample case 1 — input**
```text
n = 145
```

**Sample case 1 — expected output**
```text
true
```

---

### q131. Sort Colors

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Sort an array containing only 0, 1 and 2 in linear time.

**Sample case 1 — input**
```text
arr = [2,0,2,1,1,0]
```

**Sample case 1 — expected output**
```text
[0,0,1,1,2,2]
```

---

### q132. Perfect Number

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. Check whether a positive integer equals the sum of its proper positive divisors.

**Sample case 1 — input**
```text
n = 28
```

**Sample case 1 — expected output**
```text
true
```

---

### q133. Find Repeated DNA Sequences

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. Return every length-10 substring that occurs more than once in a DNA string.

**Sample case 1 — input**
```text
s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"
```

**Sample case 1 — expected output**
```text
["AAAAACCCCC","CCCCCAAAAA"]
```

---

### q134. Range XOR Queries

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Answer XOR of values in each inclusive range using prefix XOR.

**Sample case 1 — input**
```text
arr = [1,3,4,8], query = [1,2]
```

**Sample case 1 — expected output**
```text
7
```

---

### q135. Unique Email Addresses

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Normalize email addresses by ignoring dots and plus-suffixes in the local part; count unique addresses.

**Sample case 1 — input**
```text
emails = ["a.b+c@x.com","ab@x.com","z@x.com"]
```

**Sample case 1 — expected output**
```text
2
```

---

### q136. Partition Pass and Fail

- **Difficulty:** Hard

**Problem statement**

You are asked to write a Java method that solves the following task. Partition student scores into pass (score at least 40) and fail groups.

**Sample case 1 — input**
```text
scores = [35,40,75,20,60]
```

**Sample case 1 — expected output**
```text
pass=[40,75,60], fail=[35,20]
```

---

### q137. Count Words Longer Than K

- **Difficulty:** Medium

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Count words whose length is greater than K.

**Sample case 1 — input**
```text
words = ["Java","is","powerful"], k = 3
```

**Sample case 1 — expected output**
```text
2
```

---

### q138. Max Sum of Two Non-Overlapping Windows

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Find the maximum combined sum of two non-overlapping windows of specified lengths.

**Sample case 1 — input**
```text
arr = [0,6,5,2,2,5,1,9,4], firstLen = 1, secondLen = 2
```

**Sample case 1 — expected output**
```text
20
```

---

### q139. Majority Element

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the element occurring more than N/2 times, or return -1 if none exists.

**Sample case 1 — input**
```text
arr = [2, 2, 1, 1, 2, 2, 2]
```

**Sample case 1 — expected output**
```text
2
```

**Sample case 2 — input**
```text
arr = [3, 3, 4]
```

**Sample case 2 — expected output**
```text
3
```

**Sample case 3 — input**
```text
arr = [1, 2, 3]
```

**Sample case 3 — expected output**
```text
-1
```

---

### q140. Average of Every Window

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Return the average of each contiguous window of size K.

**Sample case 1 — input**
```text
arr = [1,3,2,6,-1,4,1,8,2], k = 5
```

**Sample case 1 — expected output**
```text
[2.2,2.8,2.4,3.6,2.8]
```

---

### q141. Spiral Number Square

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Print an N-by-N square filled with numbers in clockwise spiral order.

**Sample case 1 — input**
```text
n = 3
```

**Sample case 1 — expected output**
```text
1 2 3
8 9 4
7 6 5
```

---

### q142. Merge K Sorted Arrays

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Merge K individually sorted arrays into one sorted array.

**Sample case 1 — input**
```text
arrays = [[1,4,7],[2,5,8],[3,6,9]]
```

**Sample case 1 — expected output**
```text
[1,2,3,4,5,6,7,8,9]
```

---

### q143. Maximum Size Subarray Sum K

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Return the largest length of a subarray summing to K, including negative values.

**Sample case 1 — input**
```text
arr = [1,-1,5,-2,3], k = 3
```

**Sample case 1 — expected output**
```text
4
```

---

### q144. Count Nice Pairs

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Count index pairs where num[i] + rev(num[j]) equals num[j] + rev(num[i]), modulo 1,000,000,007.

**Sample case 1 — input**
```text
nums = [42,11,1,97]
```

**Sample case 1 — expected output**
```text
2
```

---

### q145. Integer Square Root

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Return floor of the square root of a non-negative integer without floating-point math.

**Sample case 1 — input**
```text
x = 27
```

**Sample case 1 — expected output**
```text
5
```

**Sample case 2 — input**
```text
x = 0
```

**Sample case 2 — expected output**
```text
0
```

**Sample case 3 — input**
```text
x = 1000000
```

**Sample case 3 — expected output**
```text
1000
```

---

### q146. Remove Duplicate Characters

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Remove repeated characters while preserving the first occurrence order.

**Sample case 1 — input**
```text
s = "programming"
```

**Sample case 1 — expected output**
```text
"progamin"
```

---

### q147. Find Nth Root

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Find the integer Nth root of M, or -1 if no exact integer root exists.

**Sample case 1 — input**
```text
n = 3, m = 27
```

**Sample case 1 — expected output**
```text
3
```

---

### q148. Sort by Frequency

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Sort values by descending frequency; break ties by ascending numeric value.

**Sample case 1 — input**
```text
arr = [4,5,6,5,4,3]
```

**Sample case 1 — expected output**
```text
[4,4,5,5,3,6]
```

---

### q149. Sort Objects by Multiple Fields

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Sort employees by department ascending and salary descending using comparator composition.

**Sample case 1 — input**
```text
employees = [(Zoe,IT,90),(Ari,HR,80),(Bo,IT,95)]
```

**Sample case 1 — expected output**
```text
[(Ari,HR,80),(Bo,IT,95),(Zoe,IT,90)]
```

---

### q150. Count Subarrays with Sum K

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Count all contiguous subarrays whose sum is exactly K.

**Sample case 1 — input**
```text
arr = [1,2,3], k = 3
```

**Sample case 1 — expected output**
```text
2
```

---

### q151. Longest Substring Without Repeating Characters

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the length of the longest substring containing no repeated characters.

**Sample case 1 — input**
```text
s = "abcabcbb"
```

**Sample case 1 — expected output**
```text
3
```

---

### q152. Product Except Self

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. For each index, return the product of all array elements except the element at that index; do not use division.

**Sample case 1 — input**
```text
arr = [1, 2, 3, 4]
```

**Sample case 1 — expected output**
```text
[24, 12, 8, 6]
```

**Sample case 2 — input**
```text
arr = [0, 1, 2, 3]
```

**Sample case 2 — expected output**
```text
[6, 0, 0, 0]
```

**Sample case 3 — input**
```text
arr = [2, 3]
```

**Sample case 3 — expected output**
```text
[3, 2]
```

---

### q153. Two Sum

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Return indices of two array elements whose sum equals target; assume exactly one solution.

**Sample case 1 — input**
```text
arr = [2,7,11,15], target = 9
```

**Sample case 1 — expected output**
```text
[0,1]
```

**Sample case 2 — input**
```text
arr = [3,2,4], target = 6
```

**Sample case 2 — expected output**
```text
[1,2]
```

**Sample case 3 — input**
```text
arr = [3,3], target = 6
```

**Sample case 3 — expected output**
```text
[0,1]
```

---

### q154. Count Pairs with Difference K

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. Count unique value pairs whose absolute difference is K in a sorted array.

**Sample case 1 — input**
```text
arr = [1,1,2,2,3,4], k = 1
```

**Sample case 1 — expected output**
```text
3
```

---

### q155. Transpose a Matrix

- **Difficulty:** Hard

**Problem statement**

You are asked to write a Java method that solves the following task. Return the transpose of an M-by-N matrix.

**Sample case 1 — input**
```text
matrix = [[1,2,3],[4,5,6]]
```

**Sample case 1 — expected output**
```text
[[1,4],[2,5],[3,6]]
```

---

### q156. Spiral Matrix Traversal

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Return all matrix elements in clockwise spiral order.

**Sample case 1 — input**
```text
matrix = [[1,2,3],[4,5,6],[7,8,9]]
```

**Sample case 1 — expected output**
```text
[1,2,3,6,9,8,7,4,5]
```

**Sample case 2 — input**
```text
matrix = [[1,2],[3,4]]
```

**Sample case 2 — expected output**
```text
[1,2,4,3]
```

**Sample case 3 — input**
```text
matrix = [[7]]
```

**Sample case 3 — expected output**
```text
[7]
```

---

### q157. Find All Anagrams

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Return starting indices where an anagram of pattern occurs in text.

**Sample case 1 — input**
```text
text = "cbaebabacd", pattern = "abc"
```

**Sample case 1 — expected output**
```text
[0,6]
```

---

### q158. Trapping Water with Two Pointers

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Compute trapped water using left and right boundary scans.

**Sample case 1 — input**
```text
height = [4,2,0,3,2,5]
```

**Sample case 1 — expected output**
```text
9
```

---

### q159. Subarray Product Less Than K

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Count contiguous subarrays whose product is strictly less than K; values are positive integers.

**Sample case 1 — input**
```text
nums = [10,5,2,6], k = 100
```

**Sample case 1 — expected output**
```text
8
```

---

### q160. Group Records by Key

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Group employee names by department while preserving input order within each department.

**Sample case 1 — input**
```text
records = [(Ana,IT),(Ben,HR),(Kim,IT)]
```

**Sample case 1 — expected output**
```text
HR:[Ben], IT:[Ana,Kim]
```

---

### q161. Reverse a String

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Reverse the characters of a string without using a built-in reverse operation.

**Sample case 1 — input**
```text
s = "hello"
```

**Sample case 1 — expected output**
```text
"olleh"
```

**Sample case 2 — input**
```text
s = ""
```

**Sample case 2 — expected output**
```text
""
```

**Sample case 3 — input**
```text
s = "Java 18"
```

**Sample case 3 — expected output**
```text
"81 avaJ"
```

---

### q162. Hollow Square

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Print an N-by-N square with stars only on its border.

**Sample case 1 — input**
```text
n = 4
```

**Sample case 1 — expected output**
```text
****
*  *
*  *
****
```

---

### q163. Container Area

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Find the maximum water area formed by two array positions.

**Sample case 1 — input**
```text
height = [1,8,6,2,5,4,8,3,7]
```

**Sample case 1 — expected output**
```text
49
```

---

### q164. Deduplicate Sorted List Values

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Given a sorted linked-list value sequence, remove duplicate values using two pointers.

**Sample case 1 — input**
```text
values = [1,1,2,3,3]
```

**Sample case 1 — expected output**
```text
[1,2,3]
```

---

### q165. First Unique Number in Stream

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. After each inserted integer, report the earliest value seen exactly once, or -1.

**Sample case 1 — input**
```text
stream = [2,3,2,4,3]
```

**Sample case 1 — expected output**
```text
[2,2,3,3,4]
```

---

### q166. Meeting Rooms

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Determine whether a person can attend all meetings without overlap.

**Sample case 1 — input**
```text
intervals = [[0,30],[5,10],[15,20]]
```

**Sample case 1 — expected output**
```text
false
```

---

### q167. Inverted Number Pyramid

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Print rows of descending numbers with leading spaces to form an inverted shape.

**Sample case 1 — input**
```text
n = 4
```

**Sample case 1 — expected output**
```text
1234
 123
  12
   1
```

---

### q168. Quick Sort

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Sort an integer array using quick sort.

**Sample case 1 — input**
```text
arr = [10,7,8,9,1,5]
```

**Sample case 1 — expected output**
```text
[1,5,7,8,9,10]
```

**Sample case 2 — input**
```text
arr = [4]
```

**Sample case 2 — expected output**
```text
[4]
```

**Sample case 3 — input**
```text
arr = [3,3,1,2]
```

**Sample case 3 — expected output**
```text
[1,2,3,3]
```

---

### q169. Allocate Books

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Allocate contiguous book pages among M students minimizing the maximum pages assigned; each student gets at least one book.

**Sample case 1 — input**
```text
pages = [12,34,67,90], students = 2
```

**Sample case 1 — expected output**
```text
113
```

---

### q170. Subarray XOR Equals K

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Count contiguous subarrays whose bitwise XOR equals K.

**Sample case 1 — input**
```text
arr = [4,2,2,6,4], k = 6
```

**Sample case 1 — expected output**
```text
4
```

---

### q171. Implement strStr

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Return the first index of a pattern in a text, or -1 when it is absent.

**Sample case 1 — input**
```text
text = "sadbutsad", pattern = "sad"
```

**Sample case 1 — expected output**
```text
0
```

---

### q172. Isomorphic Strings

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Check whether characters in one string can be mapped one-to-one consistently to the other.

**Sample case 1 — input**
```text
s = "egg", t = "add"
```

**Sample case 1 — expected output**
```text
true
```

---

### q173. Count Occurrences of Anagrams

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Count windows in text that are anagrams of the pattern.

**Sample case 1 — input**
```text
text = "forxxorfxdofr", pattern = "for"
```

**Sample case 1 — expected output**
```text
3
```

---

### q174. Three Sum

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Return all unique triplets whose sum is zero.

**Sample case 1 — input**
```text
arr = [-1,0,1,2,-1,-4]
```

**Sample case 1 — expected output**
```text
[[-1,-1,2],[-1,0,1]]
```

**Sample case 2 — input**
```text
arr = [0,0,0,0]
```

**Sample case 2 — expected output**
```text
[[0,0,0]]
```

**Sample case 3 — input**
```text
arr = [1,2,-2,-1]
```

**Sample case 3 — expected output**
```text
[]
```

---

### q175. Submatrix Sum Equals Target

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Count rectangular submatrices whose element sum equals target.

**Sample case 1 — input**
```text
matrix = [[0,1,0],[1,1,1],[0,1,0]], target = 0
```

**Sample case 1 — expected output**
```text
4
```

---

### q176. Minimum Window Subsequence

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the shortest substring of S in which T appears as a subsequence; choose earliest if tied.

**Sample case 1 — input**
```text
S = "abcdebdde", T = "bde"
```

**Sample case 1 — expected output**
```text
"bcde"
```

---

### q177. Kth Smallest Pair Distance

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Find the Kth smallest absolute difference among all pairs.

**Sample case 1 — input**
```text
arr = [1,3,1], k = 1
```

**Sample case 1 — expected output**
```text
0
```

---

### q178. Bubble Sort

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Sort an integer array in ascending order using bubble sort.

**Sample case 1 — input**
```text
arr = [5,1,4,2,8]
```

**Sample case 1 — expected output**
```text
[1,2,4,5,8]
```

**Sample case 2 — input**
```text
arr = [1,2,3]
```

**Sample case 2 — expected output**
```text
[1,2,3]
```

**Sample case 3 — input**
```text
arr = [5,-1,0,5]
```

**Sample case 3 — expected output**
```text
[-1,0,5,5]
```

---

### q179. Common Elements in Three Arrays

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Return distinct values present in all three sorted arrays.

**Sample case 1 — input**
```text
a = [1,5,10,20,40,80], b = [6,7,20,80,100], c = [3,4,15,20,30,70,80,120]
```

**Sample case 1 — expected output**
```text
[20,80]
```

---

### q180. Minimum Additions for Valid Parentheses

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Given only '(' and ')', find the minimum insertions needed to make the string valid.

**Sample case 1 — input**
```text
s = "()))(("
```

**Sample case 1 — expected output**
```text
4
```

---

### q181. Peak in Mountain Array

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Find the index of the maximum element in a mountain array.

**Sample case 1 — input**
```text
arr = [0,2,5,3,1]
```

**Sample case 1 — expected output**
```text
2
```

---

### q182. Three-Way Partition

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Rearrange an array into values less than, equal to, and greater than a pivot.

**Sample case 1 — input**
```text
arr = [3,5,2,3,1,3,4], pivot = 3
```

**Sample case 1 — expected output**
```text
[2,1,3,3,3,5,4]
```

---

### q183. Backspace String Compare

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Compare two strings where '#' deletes the previous character; process without constructing full edited strings if possible.

**Sample case 1 — input**
```text
s = "ab#c", t = "ad#c"
```

**Sample case 1 — expected output**
```text
true
```

---

### q184. Boats to Save People

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Each boat carries at most two people and has a weight limit. Find the minimum boats required.

**Sample case 1 — input**
```text
weights = [3,2,2,1], limit = 3
```

**Sample case 1 — expected output**
```text
3
```

---

### q185. Minimum Number of Platforms

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Given train arrival and departure times, find the minimum platforms needed so no train waits.

**Sample case 1 — input**
```text
arrival = [900,940,950,1100,1500,1800], departure = [910,1200,1120,1130,1900,2000]
```

**Sample case 1 — expected output**
```text
3
```

---

### q186. Count Occurrences

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Count the number of occurrences of target in a sorted array.

**Sample case 1 — input**
```text
arr = [1,2,2,2,3], target = 2
```

**Sample case 1 — expected output**
```text
3
```

---

### q187. Smallest Window Containing Pattern

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the shortest substring containing all pattern characters with required multiplicities.

**Sample case 1 — input**
```text
s = "ADOBECODEBANC", t = "ABC"
```

**Sample case 1 — expected output**
```text
"BANC"
```

**Sample case 2 — input**
```text
s = "a", t = "a"
```

**Sample case 2 — expected output**
```text
"a"
```

**Sample case 3 — input**
```text
s = "a", t = "aa"
```

**Sample case 3 — expected output**
```text
""
```

---

### q188. Inverted Star Triangle

- **Difficulty:** Hard

**Problem statement**

You are asked to write a Java method that solves the following task. Print N rows with star counts decreasing from N to 1.

**Sample case 1 — input**
```text
n = 3
```

**Sample case 1 — expected output**
```text
***
**
*
```

**Sample case 2 — input**
```text
n = 1
```

**Sample case 2 — expected output**
```text
*
```

**Sample case 3 — input**
```text
n = 4
```

**Sample case 3 — expected output**
```text
****
***
**
*
```

---

### q189. Factorial

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. Calculate N factorial for a non-negative integer N.

**Sample case 1 — input**
```text
n = 5
```

**Sample case 1 — expected output**
```text
120
```

**Sample case 2 — input**
```text
n = 0
```

**Sample case 2 — expected output**
```text
1
```

**Sample case 3 — input**
```text
n = 6
```

**Sample case 3 — expected output**
```text
720
```

---

### q190. Minimum Size Subarray Sum

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Find the minimum length of a contiguous subarray whose sum is at least target; all values are positive.

**Sample case 1 — input**
```text
target = 7, arr = [2,3,1,2,4,3]
```

**Sample case 1 — expected output**
```text
2
```

**Sample case 2 — input**
```text
target = 4, arr = [1,1,1,1]
```

**Sample case 2 — expected output**
```text
4
```

**Sample case 3 — input**
```text
target = 15, arr = [1,2,3,4,5]
```

**Sample case 3 — expected output**
```text
5
```

---

### q191. Subarray Sum Equals K

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Count contiguous subarrays whose sum equals K, including arrays with negative values.

**Sample case 1 — input**
```text
arr = [1,1,1], k = 2
```

**Sample case 1 — expected output**
```text
2
```

**Sample case 2 — input**
```text
arr = [1,-1,0], k = 0
```

**Sample case 2 — expected output**
```text
3
```

**Sample case 3 — input**
```text
arr = [1,2,3], k = 6
```

**Sample case 3 — expected output**
```text
1
```

---

### q192. Four Sum

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Return all unique quadruplets whose sum equals target.

**Sample case 1 — input**
```text
arr = [1,0,-1,0,-2,2], target = 0
```

**Sample case 1 — expected output**
```text
[[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
```

---

### q193. Count Subarrays Divisible by K

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Count contiguous subarrays whose sum is divisible by K.

**Sample case 1 — input**
```text
arr = [4,5,0,-2,-3,1], k = 5
```

**Sample case 1 — expected output**
```text
7
```

**Sample case 2 — input**
```text
arr = [5], k = 9
```

**Sample case 2 — expected output**
```text
0
```

**Sample case 3 — input**
```text
arr = [5,10,15], k = 5
```

**Sample case 3 — expected output**
```text
6
```

---

### q194. Diamond Star Pattern

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Print a centered diamond with 2N-1 rows.

**Sample case 1 — input**
```text
n = 2
```

**Sample case 1 — expected output**
```text
*
***
 *
```

---

### q195. Longest Subarray Divisible by K

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the maximum length of a contiguous subarray whose sum is divisible by K.

**Sample case 1 — input**
```text
arr = [2,7,6,1,4,5], k = 3
```

**Sample case 1 — expected output**
```text
4
```

---

### q196. Find Maximum

- **Difficulty:** Medium

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Find the maximum integer in a list using streams; handle an empty list safely.

**Sample case 1 — input**
```text
numbers = [4,9,2,7]
```

**Sample case 1 — expected output**
```text
9
```

**Sample case 2 — input**
```text
numbers = [-8,-2,-10]
```

**Sample case 2 — expected output**
```text
-2
```

**Sample case 3 — input**
```text
numbers = [5]
```

**Sample case 3 — expected output**
```text
5
```

---

### q197. Count Inversions

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Count index pairs i less than j where arr[i] is greater than arr[j].

**Sample case 1 — input**
```text
arr = [2,4,1,3,5]
```

**Sample case 1 — expected output**
```text
3
```

---

### q198. Sieve Prime Count

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Count the prime numbers less than or equal to N using the Sieve of Eratosthenes.

**Sample case 1 — input**
```text
n = 10
```

**Sample case 1 — expected output**
```text
4
```

---

### q199. Sum of List

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Calculate the sum of integer values using a stream reduction or sum operation.

**Sample case 1 — input**
```text
numbers = [10,20,30]
```

**Sample case 1 — expected output**
```text
60
```

---

### q200. Armstrong Number

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Check whether a three-digit number equals the sum of the cubes of its digits.

**Sample case 1 — input**
```text
n = 153
```

**Sample case 1 — expected output**
```text
true
```

---

### q201. Remove Duplicates from Sorted Array

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Remove duplicates in-place from a sorted array and return the new logical length.

**Sample case 1 — input**
```text
arr = [1, 1, 2, 2, 3]
```

**Sample case 1 — expected output**
```text
length = 3, array = [1, 2, 3]
```

---

### q202. Longest Subarray Sum K

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Find the longest contiguous subarray whose sum equals K; values may be negative.

**Sample case 1 — input**
```text
arr = [10,5,2,7,1,9], k = 15
```

**Sample case 1 — expected output**
```text
4
```

---

### q203. Maximum Minimum Distance

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Place K items in sorted positions to maximize the minimum pairwise distance.

**Sample case 1 — input**
```text
positions = [1,2,8,4,9], k = 3
```

**Sample case 1 — expected output**
```text
3
```

---

### q204. Koko Eating Bananas

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Find the minimum integer eating speed that finishes all piles within H hours.

**Sample case 1 — input**
```text
piles = [3,6,7,11], h = 8
```

**Sample case 1 — expected output**
```text
4
```

**Sample case 2 — input**
```text
piles = [30,11,23,4,20], h = 5
```

**Sample case 2 — expected output**
```text
30
```

**Sample case 3 — input**
```text
piles = [3,6,7,11], h = 4
```

**Sample case 3 — expected output**
```text
-1
```

---

### q205. Fibonacci Series

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Print the first N Fibonacci numbers, starting with 0.

**Sample case 1 — input**
```text
n = 8
```

**Sample case 1 — expected output**
```text
0 1 1 2 3 5 8 13
```

---

### q206. Largest Number from Array

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. Arrange non-negative integers to form the largest possible concatenated number.

**Sample case 1 — input**
```text
nums = [3,30,34,5,9]
```

**Sample case 1 — expected output**
```text
"9534330"
```

---

### q207. Convert List to Map

- **Difficulty:** Easy

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Convert records with unique IDs into an ID-to-name map.

**Sample case 1 — input**
```text
records = [(1,Ana),(2,Ben)]
```

**Sample case 1 — expected output**
```text
{1=Ana, 2=Ben}
```

---

### q208. Search in Rotated Array with Duplicates

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Determine whether target exists in a rotated sorted array that may contain duplicates.

**Sample case 1 — input**
```text
arr = [2,5,6,0,0,1,2], target = 0
```

**Sample case 1 — expected output**
```text
true
```

---

### q209. Trapping Rain Water

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Given non-negative bar heights, calculate how much rainwater can be trapped.

**Sample case 1 — input**
```text
height = [0,1,0,2,1,0,1,3,2,1,2,1]
```

**Sample case 1 — expected output**
```text
6
```

---

### q210. Relative Sort Array

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Sort the first array so values appearing in the second follow its order; remaining values go ascending.

**Sample case 1 — input**
```text
arr1 = [2,3,1,3,2,4,6,7,9,2,19], arr2 = [2,1,4,3,9,6]
```

**Sample case 1 — expected output**
```text
[2,2,2,1,4,3,3,9,6,7,19]
```

---

### q211. Convert Names to Uppercase

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Transform every name to uppercase using map.

**Sample case 1 — input**
```text
names = ["ana","ben","kim"]
```

**Sample case 1 — expected output**
```text
["ANA","BEN","KIM"]
```

---

### q212. Set Matrix Zeroes

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. If a matrix cell is zero, set its entire row and column to zero in-place.

**Sample case 1 — input**
```text
matrix = [[1,1,1],[1,0,1],[1,1,1]]
```

**Sample case 1 — expected output**
```text
[[1,0,1],[0,0,0],[1,0,1]]
```

---

### q213. Find Duplicate Number by Value Range

- **Difficulty:** Medium

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Find the repeated number in an array of N+1 values from 1..N using value-domain binary search.

**Sample case 1 — input**
```text
nums = [1,3,4,2,2]
```

**Sample case 1 — expected output**
```text
2
```

---

### q214. Rearrange Positive and Negative

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Rearrange an array so positive and negative values alternate, starting positive; state how leftovers are handled.

**Sample case 1 — input**
```text
arr = [1, 2, -3, -1, -2, 3]
```

**Sample case 1 — expected output**
```text
[1, -3, 2, -1, 3, -2]
```

---

### q215. Container With Most Water

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Choose two vertical lines that form a container holding the maximum possible water.

**Sample case 1 — input**
```text
height = [1,8,6,2,5,4,8,3,7]
```

**Sample case 1 — expected output**
```text
49
```

---

### q216. Difference Array Updates

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Apply multiple inclusive range increment operations efficiently, then output the final array.

**Sample case 1 — input**
```text
n = 5, updates = [(1,3,+2),(2,4,+1)]
```

**Sample case 1 — expected output**
```text
[0,2,3,3,1]
```

---

### q217. Fibonacci Term

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Return the Nth Fibonacci number using F(0)=0 and F(1)=1.

**Sample case 1 — input**
```text
n = 7
```

**Sample case 1 — expected output**
```text
13
```

---

### q218. Filter Names by Prefix

- **Difficulty:** Medium

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Return names beginning with the given prefix, ignoring case.

**Sample case 1 — input**
```text
names = ["Anu","Amit","Ben"], prefix = "a"
```

**Sample case 1 — expected output**
```text
["Anu","Amit"]
```

---

### q219. Intersection of Two Arrays

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Return the distinct values common to two arrays in ascending order.

**Sample case 1 — input**
```text
a = [1, 2, 2, 3], b = [2, 2, 4]
```

**Sample case 1 — expected output**
```text
[2]
```

---

### q220. Run-Length Decode

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Decode a string encoded as character followed by a single-digit repetition count.

**Sample case 1 — input**
```text
encoded = "a3b2c1"
```

**Sample case 1 — expected output**
```text
"aaabbc"
```

---

### q221. Minimum in Bitonic Array

- **Difficulty:** Medium

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Find the maximum value in an array that strictly increases then strictly decreases.

**Sample case 1 — input**
```text
arr = [1,3,8,12,4,2]
```

**Sample case 1 — expected output**
```text
12
```

---

### q222. First Repeating Character

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Return the first character whose second occurrence appears earliest while scanning left to right.

**Sample case 1 — input**
```text
s = "abcaad"
```

**Sample case 1 — expected output**
```text
a
```

---

### q223. Remove Null Values

- **Difficulty:** Medium

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Filter null elements from a list using streams.

**Sample case 1 — input**
```text
values = ["A",null,"B",null]
```

**Sample case 1 — expected output**
```text
["A","B"]
```

---

### q224. Isomorphic Mapping

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Check whether two strings have a consistent one-to-one character mapping.

**Sample case 1 — input**
```text
s = "paper", t = "title"
```

**Sample case 1 — expected output**
```text
true
```

---

### q225. Merge Overlapping Intervals

- **Difficulty:** Medium

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Merge all intervals that overlap and return the merged intervals sorted by start.

**Sample case 1 — input**
```text
intervals = [[1,3],[2,6],[8,10],[15,18]]
```

**Sample case 1 — expected output**
```text
[[1,6],[8,10],[15,18]]
```

---

### q226. Binary Number Triangle

- **Difficulty:** Hard

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Print row i as i binary digits alternating 1 and 0, starting with 1.

**Sample case 1 — input**
```text
n = 4
```

**Sample case 1 — expected output**
```text
1
10
101
1010
```

---

### q227. Reverse an Integer

- **Difficulty:** Medium

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Reverse the digits of an integer while preserving its sign.

**Sample case 1 — input**
```text
n = -4207
```

**Sample case 1 — expected output**
```text
-7024
```

**Sample case 2 — input**
```text
n = 1200
```

**Sample case 2 — expected output**
```text
21
```

**Sample case 3 — input**
```text
n = 0
```

**Sample case 3 — expected output**
```text
0
```

---

### q228. Design a Frequency Tracker

- **Difficulty:** Medium

**Problem statement**

Consider the following problem from a backend coding round. Support add, delete-one and has-frequency queries; report answers for the query sequence.

**Sample case 1 — input**
```text
operations = [add(5),add(5),hasFrequency(2),deleteOne(5),hasFrequency(1)]
```

**Sample case 1 — expected output**
```text
[true,true]
```

---

### q229. Pair with Given Difference

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Determine whether two array values differ by exactly K.

**Sample case 1 — input**
```text
arr = [5,20,3,2,50,80], k = 78
```

**Sample case 1 — expected output**
```text
true
```

---

### q230. 2D Prefix Sum Query

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Preprocess a matrix and answer the sum of any inclusive rectangular region.

**Sample case 1 — input**
```text
matrix = [[1,2,3],[4,5,6],[7,8,9]], query = (0,1)-(2,2)
```

**Sample case 1 — expected output**
```text
25
```

---

### q231. Inverted Pyramid

- **Difficulty:** Medium

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Print a centered inverted pyramid with N rows.

**Sample case 1 — input**
```text
n = 3
```

**Sample case 1 — expected output**
```text
*****
 ***
  *
```

---

### q232. Generate All Divisors

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. Print all positive divisors of N in ascending order.

**Sample case 1 — input**
```text
n = 12
```

**Sample case 1 — expected output**
```text
1 2 3 4 6 12
```

---

### q233. Longest Palindromic Substring

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Return the longest contiguous palindromic substring; return the earliest one when tied.

**Sample case 1 — input**
```text
s = "babad"
```

**Sample case 1 — expected output**
```text
"bab"
```

**Sample case 2 — input**
```text
s = "cbbd"
```

**Sample case 2 — expected output**
```text
"bb"
```

**Sample case 3 — input**
```text
s = "racecar"
```

**Sample case 3 — expected output**
```text
"racecar"
```

---

### q234. Next Permutation

- **Difficulty:** Hard

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Transform the array into its next lexicographically greater permutation; wrap to ascending order if none exists.

**Sample case 1 — input**
```text
arr = [1, 2, 3]
```

**Sample case 1 — expected output**
```text
[1, 3, 2]
```

---

### q235. Find Minimum in Rotated Array

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Find the minimum value in a rotated ascending array with distinct elements.

**Sample case 1 — input**
```text
arr = [3,4,5,1,2]
```

**Sample case 1 — expected output**
```text
1
```

**Sample case 2 — input**
```text
arr = [1,2,3,4]
```

**Sample case 2 — expected output**
```text
1
```

**Sample case 3 — input**
```text
arr = [2,1]
```

**Sample case 3 — expected output**
```text
1
```

---

### q236. Aggressive Cows

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Place C cows in stalls to maximize the minimum distance between any two cows.

**Sample case 1 — input**
```text
stalls = [1,2,4,8,9], cows = 3
```

**Sample case 1 — expected output**
```text
3
```

---

### q237. Character Frequency

- **Difficulty:** Hard

**Problem statement**

Consider the following problem from a backend coding round. Print the frequency of each character in order of first appearance.

**Sample case 1 — input**
```text
s = "banana"
```

**Sample case 1 — expected output**
```text
b:1, a:3, n:2
```

---

### q238. Find Second Highest Distinct

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Find the second-highest distinct number using streams.

**Sample case 1 — input**
```text
numbers = [10,20,20,8,15]
```

**Sample case 1 — expected output**
```text
15
```

---

### q239. Diagonal Traversal

- **Difficulty:** Easy

**Problem statement**

You are asked to write a Java method that solves the following task. Return the elements of a square matrix in primary-diagonal then secondary-diagonal order, avoiding duplicate centre.

**Sample case 1 — input**
```text
matrix = [[1,2,3],[4,5,6],[7,8,9]]
```

**Sample case 1 — expected output**
```text
[1,5,9,3,7]
```

---

### q240. Longest Common Prefix

- **Difficulty:** Medium

**Problem statement**

You are given the following input as part of a coding interview. Find the longest prefix shared by every string in the input list.

**Sample case 1 — input**
```text
words = ["flower","flow","flight"]
```

**Sample case 1 — expected output**
```text
"fl"
```

**Sample case 2 — input**
```text
words = ["dog","racecar","car"]
```

**Sample case 2 — expected output**
```text
""
```

**Sample case 3 — input**
```text
words = ["interview","internet","internal"]
```

**Sample case 3 — expected output**
```text
"inte"
```

---

### q241. Pascal's Triangle

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Print the first N rows of Pascal's triangle.

**Sample case 1 — input**
```text
n = 5
```

**Sample case 1 — expected output**
```text
1
1 1
1 2 1
1 3 3 1
1 4 6 4 1
```

**Sample case 2 — input**
```text
n = 1
```

**Sample case 2 — expected output**
```text
1
```

**Sample case 3 — input**
```text
n = 4
```

**Sample case 3 — expected output**
```text
1
1 1
1 2 1
1 3 3 1
```

---

### q242. Reverse Words in a Sentence

- **Difficulty:** Easy

**Problem statement**

You are given the following input as part of a coding interview. Reverse word order and normalize whitespace to one space between words.

**Sample case 1 — input**
```text
s = "  learn Java daily  "
```

**Sample case 1 — expected output**
```text
"daily Java learn"
```

---

### q243. Union of Two Sorted Arrays

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Return the sorted union of two sorted arrays without duplicate values.

**Sample case 1 — input**
```text
a = [1, 2, 2, 4], b = [2, 3, 4, 5]
```

**Sample case 1 — expected output**
```text
[1, 2, 3, 4, 5]
```

---

### q244. Valid Parentheses

- **Difficulty:** Easy

**Problem statement**

Consider the following problem from a backend coding round. Check whether brackets (), [] and {} are balanced and correctly nested.

**Sample case 1 — input**
```text
s = "{[()]}"
```

**Sample case 1 — expected output**
```text
true
```

**Sample case 2 — input**
```text
s = "([)]"
```

**Sample case 2 — expected output**
```text
false
```

**Sample case 3 — input**
```text
s = ""
```

**Sample case 3 — expected output**
```text
true
```

---

### q245. Compare Sorted Squares

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. Given two sorted arrays, determine whether their multisets of squared values are equal.

**Sample case 1 — input**
```text
a = [-3,-1,2], b = [1,4,3]
```

**Sample case 1 — expected output**
```text
true
```

---

### q246. Longest Subarray with Equal 0s 1s and 2s

- **Difficulty:** Hard

**Problem statement**

You are asked to write a Java method that solves the following task. Find the longest contiguous subarray containing equal counts of 0, 1 and 2.

**Sample case 1 — input**
```text
arr = [0,1,2,0,1,2]
```

**Sample case 1 — expected output**
```text
6
```

---

### q247. Count Zero-Sum Subarrays

- **Difficulty:** Easy

**Problem statement**

In an interview, you are asked to implement a solution for the following requirement. Count all contiguous subarrays whose sum is zero.

**Sample case 1 — input**
```text
arr = [0,0,0]
```

**Sample case 1 — expected output**
```text
6
```

---

### q248. Subarray with Given Sum

- **Difficulty:** Hard

**Problem statement**

You are given the following input as part of a coding interview. For an array of positive integers, find a contiguous subarray whose sum equals the target; return its 1-based boundaries or -1.

**Sample case 1 — input**
```text
arr = [1,2,3,7,5], target = 12
```

**Sample case 1 — expected output**
```text
[2, 4]
```

---

### q249. Join Strings

- **Difficulty:** Medium

**Problem statement**

A system needs the following behaviour. Design and implement a function that satisfies it. Join a list of words using comma and space as delimiter.

**Sample case 1 — input**
```text
words = ["Java","Streams","API"]
```

**Sample case 1 — expected output**
```text
"Java, Streams, API"
```

---

### q250. Most Frequent Element

- **Difficulty:** Medium

**Problem statement**

You are asked to write a Java method that solves the following task. Find the value with highest frequency; choose the smallest value when tied.

**Sample case 1 — input**
```text
arr = [4,4,2,2,2,3]
```

**Sample case 1 — expected output**
```text
2
```

---

## Progress tracker

| # | Problem | Completed |
|---:|---|:---:|
| 1 | [Average Salary by Department](#q001-average-salary-by-department) | [ ] |
| 2 | [Remove Element In-Place](#q002-remove-element-in-place) | [ ] |
| 3 | [Search in Rotated Sorted Array](#q003-search-in-rotated-sorted-array) | [ ] |
| 4 | [Search a 2D Matrix](#q004-search-a-2d-matrix) | [ ] |
| 5 | [Longest Repeating Character Replacement](#q005-longest-repeating-character-replacement) | [ ] |
| 6 | [Move Zeroes to End](#q006-move-zeroes-to-end) | [ ] |
| 7 | [Even or Odd](#q007-even-or-odd) | [ ] |
| 8 | [Right-Angled Star Triangle](#q008-right-angled-star-triangle) | [ ] |
| 9 | [Integer to Roman](#q009-integer-to-roman) | [ ] |
| 10 | [Median of Two Sorted Arrays](#q010-median-of-two-sorted-arrays) | [ ] |
| 11 | [Palindrome After One Deletion](#q011-palindrome-after-one-deletion) | [ ] |
| 12 | [Squares of a Sorted Array](#q012-squares-of-a-sorted-array) | [ ] |
| 13 | [Maximum Sum Subarray of Size K](#q013-maximum-sum-subarray-of-size-k) | [ ] |
| 14 | [Square Every Number](#q014-square-every-number) | [ ] |
| 15 | [Find the Peak Element](#q015-find-the-peak-element) | [ ] |
| 16 | [Maximum Subarray Sum](#q016-maximum-subarray-sum) | [ ] |
| 17 | [Longest Word in a Sentence](#q017-longest-word-in-a-sentence) | [ ] |
| 18 | [Minimum Swaps to Group Ones](#q018-minimum-swaps-to-group-ones) | [ ] |
| 19 | [First Occurrence](#q019-first-occurrence) | [ ] |
| 20 | [Top K Frequent Elements](#q020-top-k-frequent-elements) | [ ] |
| 21 | [Split Array Largest Sum](#q021-split-array-largest-sum) | [ ] |
| 22 | [Flatten Nested Lists](#q022-flatten-nested-lists) | [ ] |
| 23 | [Longest Zero-Sum Subarray](#q023-longest-zero-sum-subarray) | [ ] |
| 24 | [Max Consecutive Ones III](#q024-max-consecutive-ones-iii) | [ ] |
| 25 | [Search Insert Position](#q025-search-insert-position) | [ ] |
| 26 | [GCD of Two Numbers](#q026-gcd-of-two-numbers) | [ ] |
| 27 | [Median of Row-Wise Sorted Matrix](#q027-median-of-row-wise-sorted-matrix) | [ ] |
| 28 | [Running Sum](#q028-running-sum) | [ ] |
| 29 | [Search Row and Column Sorted Matrix](#q029-search-row-and-column-sorted-matrix) | [ ] |
| 30 | [Missing Number](#q030-missing-number) | [ ] |
| 31 | [Rotate Array Left](#q031-rotate-array-left) | [ ] |
| 32 | [Ransom Note Construction](#q032-ransom-note-construction) | [ ] |
| 33 | [Merge Sort](#q033-merge-sort) | [ ] |
| 34 | [Count Pairs with Equal Remainder](#q034-count-pairs-with-equal-remainder) | [ ] |
| 35 | [Best Time to Buy and Sell Stock](#q035-best-time-to-buy-and-sell-stock) | [ ] |
| 36 | [Sort Matrix Rows](#q036-sort-matrix-rows) | [ ] |
| 37 | [Sum of Digits](#q037-sum-of-digits) | [ ] |
| 38 | [Frequency Map with Grouping](#q038-frequency-map-with-grouping) | [ ] |
| 39 | [Longest Consecutive Sequence](#q039-longest-consecutive-sequence) | [ ] |
| 40 | [Roman to Integer](#q040-roman-to-integer) | [ ] |
| 41 | [Prime Number Check](#q041-prime-number-check) | [ ] |
| 42 | [Longest Ones After K Flips](#q042-longest-ones-after-k-flips) | [ ] |
| 43 | [Sort Strings by Length](#q043-sort-strings-by-length) | [ ] |
| 44 | [Subarrays with K Different Integers](#q044-subarrays-with-k-different-integers) | [ ] |
| 45 | [Palindrome String](#q045-palindrome-string) | [ ] |
| 46 | [Word Pattern](#q046-word-pattern) | [ ] |
| 47 | [Find the Duplicate](#q047-find-the-duplicate) | [ ] |
| 48 | [Leaders in an Array](#q048-leaders-in-an-array) | [ ] |
| 49 | [Floor and Ceil](#q049-floor-and-ceil) | [ ] |
| 50 | [Equilibrium Index](#q050-equilibrium-index) | [ ] |
| 51 | [Kth Largest Element](#q051-kth-largest-element) | [ ] |
| 52 | [Longest Ones with One Deletion](#q052-longest-ones-with-one-deletion) | [ ] |
| 53 | [Count Palindromic Substrings](#q053-count-palindromic-substrings) | [ ] |
| 54 | [Floyd's Triangle](#q054-floyd-s-triangle) | [ ] |
| 55 | [String Compression](#q055-string-compression) | [ ] |
| 56 | [Kth Element of Two Sorted Arrays](#q056-kth-element-of-two-sorted-arrays) | [ ] |
| 57 | [Filter Even Numbers](#q057-filter-even-numbers) | [ ] |
| 58 | [Minimum Difference Pair](#q058-minimum-difference-pair) | [ ] |
| 59 | [Decimal to Binary](#q059-decimal-to-binary) | [ ] |
| 60 | [Pair Sum in Sorted Array](#q060-pair-sum-in-sorted-array) | [ ] |
| 61 | [Single Element in Sorted Array](#q061-single-element-in-sorted-array) | [ ] |
| 62 | [Anagram Check](#q062-anagram-check) | [ ] |
| 63 | [Reorder Array by Parity](#q063-reorder-array-by-parity) | [ ] |
| 64 | [Closest Pair to Target](#q064-closest-pair-to-target) | [ ] |
| 65 | [Equal Row and Column Pairs](#q065-equal-row-and-column-pairs) | [ ] |
| 66 | [Selection Sort](#q066-selection-sort) | [ ] |
| 67 | [Alphabet Triangle](#q067-alphabet-triangle) | [ ] |
| 68 | [Last Occurrence](#q068-last-occurrence) | [ ] |
| 69 | [Compare Version Numbers](#q069-compare-version-numbers) | [ ] |
| 70 | [Count Set Bits](#q070-count-set-bits) | [ ] |
| 71 | [Maximum Product Subarray](#q071-maximum-product-subarray) | [ ] |
| 72 | [First Non-Repeating Character](#q072-first-non-repeating-character) | [ ] |
| 73 | [Maximum of Every Window](#q073-maximum-of-every-window) | [ ] |
| 74 | [Largest of Three](#q074-largest-of-three) | [ ] |
| 75 | [Longest Substring K Distinct](#q075-longest-substring-k-distinct) | [ ] |
| 76 | [Number Triangle](#q076-number-triangle) | [ ] |
| 77 | [Range Sum Query](#q077-range-sum-query) | [ ] |
| 78 | [Smallest Divisor Under Threshold](#q078-smallest-divisor-under-threshold) | [ ] |
| 79 | [Find Rotation Count](#q079-find-rotation-count) | [ ] |
| 80 | [Custom Comparator Records](#q080-custom-comparator-records) | [ ] |
| 81 | [Count Substrings with All Vowels](#q081-count-substrings-with-all-vowels) | [ ] |
| 82 | [LCM of Two Numbers](#q082-lcm-of-two-numbers) | [ ] |
| 83 | [Sort an Array of 0s 1s and 2s](#q083-sort-an-array-of-0s-1s-and-2s) | [ ] |
| 84 | [Permutation in String](#q084-permutation-in-string) | [ ] |
| 85 | [Top Three Scores](#q085-top-three-scores) | [ ] |
| 86 | [Sort Array by Parity II](#q086-sort-array-by-parity-ii) | [ ] |
| 87 | [Binary Subarrays with Sum](#q087-binary-subarrays-with-sum) | [ ] |
| 88 | [Second Largest Element](#q088-second-largest-element) | [ ] |
| 89 | [String Rotation Check](#q089-string-rotation-check) | [ ] |
| 90 | [First Negative in Every Window](#q090-first-negative-in-every-window) | [ ] |
| 91 | [Sort Nearly Sorted Array](#q091-sort-nearly-sorted-array) | [ ] |
| 92 | [Butterfly Pattern](#q092-butterfly-pattern) | [ ] |
| 93 | [Clockwise Number Matrix](#q093-clockwise-number-matrix) | [ ] |
| 94 | [Find First True](#q094-find-first-true) | [ ] |
| 95 | [Pyramid Pattern](#q095-pyramid-pattern) | [ ] |
| 96 | [Longest Harmonious Subsequence](#q096-longest-harmonious-subsequence) | [ ] |
| 97 | [Rotate Array Right](#q097-rotate-array-right) | [ ] |
| 98 | [Swap Without Temporary Variable](#q098-swap-without-temporary-variable) | [ ] |
| 99 | [Power Without Built-in Function](#q099-power-without-built-in-function) | [ ] |
| 100 | [Group Anagrams](#q100-group-anagrams) | [ ] |
| 101 | [Count Digits](#q101-count-digits) | [ ] |
| 102 | [Binary to Decimal](#q102-binary-to-decimal) | [ ] |
| 103 | [Maximum Points from Cards](#q103-maximum-points-from-cards) | [ ] |
| 104 | [Maximum Sum of Distinct Window](#q104-maximum-sum-of-distinct-window) | [ ] |
| 105 | [Pivot Index](#q105-pivot-index) | [ ] |
| 106 | [Binary Search](#q106-binary-search) | [ ] |
| 107 | [Is Subsequence](#q107-is-subsequence) | [ ] |
| 108 | [Maximum Subarray Sum with One Deletion](#q108-maximum-subarray-sum-with-one-deletion) | [ ] |
| 109 | [Insertion Sort](#q109-insertion-sort) | [ ] |
| 110 | [Summarize Statistics](#q110-summarize-statistics) | [ ] |
| 111 | [Check Perfect Square](#q111-check-perfect-square) | [ ] |
| 112 | [Unique Characters](#q112-unique-characters) | [ ] |
| 113 | [Merge Two Sorted Arrays](#q113-merge-two-sorted-arrays) | [ ] |
| 114 | [Longest Substring with At Most Two Distinct](#q114-longest-substring-with-at-most-two-distinct) | [ ] |
| 115 | [Hollow Pyramid](#q115-hollow-pyramid) | [ ] |
| 116 | [Fruit Into Baskets](#q116-fruit-into-baskets) | [ ] |
| 117 | [Product of Array Except Self](#q117-product-of-array-except-self) | [ ] |
| 118 | [Find Duplicate Elements](#q118-find-duplicate-elements) | [ ] |
| 119 | [Ship Packages Within D Days](#q119-ship-packages-within-d-days) | [ ] |
| 120 | [Frequency of Elements](#q120-frequency-of-elements) | [ ] |
| 121 | [Palindrome Number](#q121-palindrome-number) | [ ] |
| 122 | [Longest Subarray with Sum at Most K](#q122-longest-subarray-with-sum-at-most-k) | [ ] |
| 123 | [Minimum Swaps to Sort](#q123-minimum-swaps-to-sort) | [ ] |
| 124 | [Partition Around Pivot](#q124-partition-around-pivot) | [ ] |
| 125 | [Minimum Days to Make Bouquets](#q125-minimum-days-to-make-bouquets) | [ ] |
| 126 | [Print Primes in a Range](#q126-print-primes-in-a-range) | [ ] |
| 127 | [Count Distinct in Every Window](#q127-count-distinct-in-every-window) | [ ] |
| 128 | [Zigzag Conversion](#q128-zigzag-conversion) | [ ] |
| 129 | [Longest Subarray with Equal 0s and 1s](#q129-longest-subarray-with-equal-0s-and-1s) | [ ] |
| 130 | [Strong Number](#q130-strong-number) | [ ] |
| 131 | [Sort Colors](#q131-sort-colors) | [ ] |
| 132 | [Perfect Number](#q132-perfect-number) | [ ] |
| 133 | [Find Repeated DNA Sequences](#q133-find-repeated-dna-sequences) | [ ] |
| 134 | [Range XOR Queries](#q134-range-xor-queries) | [ ] |
| 135 | [Unique Email Addresses](#q135-unique-email-addresses) | [ ] |
| 136 | [Partition Pass and Fail](#q136-partition-pass-and-fail) | [ ] |
| 137 | [Count Words Longer Than K](#q137-count-words-longer-than-k) | [ ] |
| 138 | [Max Sum of Two Non-Overlapping Windows](#q138-max-sum-of-two-non-overlapping-windows) | [ ] |
| 139 | [Majority Element](#q139-majority-element) | [ ] |
| 140 | [Average of Every Window](#q140-average-of-every-window) | [ ] |
| 141 | [Spiral Number Square](#q141-spiral-number-square) | [ ] |
| 142 | [Merge K Sorted Arrays](#q142-merge-k-sorted-arrays) | [ ] |
| 143 | [Maximum Size Subarray Sum K](#q143-maximum-size-subarray-sum-k) | [ ] |
| 144 | [Count Nice Pairs](#q144-count-nice-pairs) | [ ] |
| 145 | [Integer Square Root](#q145-integer-square-root) | [ ] |
| 146 | [Remove Duplicate Characters](#q146-remove-duplicate-characters) | [ ] |
| 147 | [Find Nth Root](#q147-find-nth-root) | [ ] |
| 148 | [Sort by Frequency](#q148-sort-by-frequency) | [ ] |
| 149 | [Sort Objects by Multiple Fields](#q149-sort-objects-by-multiple-fields) | [ ] |
| 150 | [Count Subarrays with Sum K](#q150-count-subarrays-with-sum-k) | [ ] |
| 151 | [Longest Substring Without Repeating Characters](#q151-longest-substring-without-repeating-characters) | [ ] |
| 152 | [Product Except Self](#q152-product-except-self) | [ ] |
| 153 | [Two Sum](#q153-two-sum) | [ ] |
| 154 | [Count Pairs with Difference K](#q154-count-pairs-with-difference-k) | [ ] |
| 155 | [Transpose a Matrix](#q155-transpose-a-matrix) | [ ] |
| 156 | [Spiral Matrix Traversal](#q156-spiral-matrix-traversal) | [ ] |
| 157 | [Find All Anagrams](#q157-find-all-anagrams) | [ ] |
| 158 | [Trapping Water with Two Pointers](#q158-trapping-water-with-two-pointers) | [ ] |
| 159 | [Subarray Product Less Than K](#q159-subarray-product-less-than-k) | [ ] |
| 160 | [Group Records by Key](#q160-group-records-by-key) | [ ] |
| 161 | [Reverse a String](#q161-reverse-a-string) | [ ] |
| 162 | [Hollow Square](#q162-hollow-square) | [ ] |
| 163 | [Container Area](#q163-container-area) | [ ] |
| 164 | [Deduplicate Sorted List Values](#q164-deduplicate-sorted-list-values) | [ ] |
| 165 | [First Unique Number in Stream](#q165-first-unique-number-in-stream) | [ ] |
| 166 | [Meeting Rooms](#q166-meeting-rooms) | [ ] |
| 167 | [Inverted Number Pyramid](#q167-inverted-number-pyramid) | [ ] |
| 168 | [Quick Sort](#q168-quick-sort) | [ ] |
| 169 | [Allocate Books](#q169-allocate-books) | [ ] |
| 170 | [Subarray XOR Equals K](#q170-subarray-xor-equals-k) | [ ] |
| 171 | [Implement strStr](#q171-implement-strstr) | [ ] |
| 172 | [Isomorphic Strings](#q172-isomorphic-strings) | [ ] |
| 173 | [Count Occurrences of Anagrams](#q173-count-occurrences-of-anagrams) | [ ] |
| 174 | [Three Sum](#q174-three-sum) | [ ] |
| 175 | [Submatrix Sum Equals Target](#q175-submatrix-sum-equals-target) | [ ] |
| 176 | [Minimum Window Subsequence](#q176-minimum-window-subsequence) | [ ] |
| 177 | [Kth Smallest Pair Distance](#q177-kth-smallest-pair-distance) | [ ] |
| 178 | [Bubble Sort](#q178-bubble-sort) | [ ] |
| 179 | [Common Elements in Three Arrays](#q179-common-elements-in-three-arrays) | [ ] |
| 180 | [Minimum Additions for Valid Parentheses](#q180-minimum-additions-for-valid-parentheses) | [ ] |
| 181 | [Peak in Mountain Array](#q181-peak-in-mountain-array) | [ ] |
| 182 | [Three-Way Partition](#q182-three-way-partition) | [ ] |
| 183 | [Backspace String Compare](#q183-backspace-string-compare) | [ ] |
| 184 | [Boats to Save People](#q184-boats-to-save-people) | [ ] |
| 185 | [Minimum Number of Platforms](#q185-minimum-number-of-platforms) | [ ] |
| 186 | [Count Occurrences](#q186-count-occurrences) | [ ] |
| 187 | [Smallest Window Containing Pattern](#q187-smallest-window-containing-pattern) | [ ] |
| 188 | [Inverted Star Triangle](#q188-inverted-star-triangle) | [ ] |
| 189 | [Factorial](#q189-factorial) | [ ] |
| 190 | [Minimum Size Subarray Sum](#q190-minimum-size-subarray-sum) | [ ] |
| 191 | [Subarray Sum Equals K](#q191-subarray-sum-equals-k) | [ ] |
| 192 | [Four Sum](#q192-four-sum) | [ ] |
| 193 | [Count Subarrays Divisible by K](#q193-count-subarrays-divisible-by-k) | [ ] |
| 194 | [Diamond Star Pattern](#q194-diamond-star-pattern) | [ ] |
| 195 | [Longest Subarray Divisible by K](#q195-longest-subarray-divisible-by-k) | [ ] |
| 196 | [Find Maximum](#q196-find-maximum) | [ ] |
| 197 | [Count Inversions](#q197-count-inversions) | [ ] |
| 198 | [Sieve Prime Count](#q198-sieve-prime-count) | [ ] |
| 199 | [Sum of List](#q199-sum-of-list) | [ ] |
| 200 | [Armstrong Number](#q200-armstrong-number) | [ ] |
| 201 | [Remove Duplicates from Sorted Array](#q201-remove-duplicates-from-sorted-array) | [ ] |
| 202 | [Longest Subarray Sum K](#q202-longest-subarray-sum-k) | [ ] |
| 203 | [Maximum Minimum Distance](#q203-maximum-minimum-distance) | [ ] |
| 204 | [Koko Eating Bananas](#q204-koko-eating-bananas) | [ ] |
| 205 | [Fibonacci Series](#q205-fibonacci-series) | [ ] |
| 206 | [Largest Number from Array](#q206-largest-number-from-array) | [ ] |
| 207 | [Convert List to Map](#q207-convert-list-to-map) | [ ] |
| 208 | [Search in Rotated Array with Duplicates](#q208-search-in-rotated-array-with-duplicates) | [ ] |
| 209 | [Trapping Rain Water](#q209-trapping-rain-water) | [ ] |
| 210 | [Relative Sort Array](#q210-relative-sort-array) | [ ] |
| 211 | [Convert Names to Uppercase](#q211-convert-names-to-uppercase) | [ ] |
| 212 | [Set Matrix Zeroes](#q212-set-matrix-zeroes) | [ ] |
| 213 | [Find Duplicate Number by Value Range](#q213-find-duplicate-number-by-value-range) | [ ] |
| 214 | [Rearrange Positive and Negative](#q214-rearrange-positive-and-negative) | [ ] |
| 215 | [Container With Most Water](#q215-container-with-most-water) | [ ] |
| 216 | [Difference Array Updates](#q216-difference-array-updates) | [ ] |
| 217 | [Fibonacci Term](#q217-fibonacci-term) | [ ] |
| 218 | [Filter Names by Prefix](#q218-filter-names-by-prefix) | [ ] |
| 219 | [Intersection of Two Arrays](#q219-intersection-of-two-arrays) | [ ] |
| 220 | [Run-Length Decode](#q220-run-length-decode) | [ ] |
| 221 | [Minimum in Bitonic Array](#q221-minimum-in-bitonic-array) | [ ] |
| 222 | [First Repeating Character](#q222-first-repeating-character) | [ ] |
| 223 | [Remove Null Values](#q223-remove-null-values) | [ ] |
| 224 | [Isomorphic Mapping](#q224-isomorphic-mapping) | [ ] |
| 225 | [Merge Overlapping Intervals](#q225-merge-overlapping-intervals) | [ ] |
| 226 | [Binary Number Triangle](#q226-binary-number-triangle) | [ ] |
| 227 | [Reverse an Integer](#q227-reverse-an-integer) | [ ] |
| 228 | [Design a Frequency Tracker](#q228-design-a-frequency-tracker) | [ ] |
| 229 | [Pair with Given Difference](#q229-pair-with-given-difference) | [ ] |
| 230 | [2D Prefix Sum Query](#q230-2d-prefix-sum-query) | [ ] |
| 231 | [Inverted Pyramid](#q231-inverted-pyramid) | [ ] |
| 232 | [Generate All Divisors](#q232-generate-all-divisors) | [ ] |
| 233 | [Longest Palindromic Substring](#q233-longest-palindromic-substring) | [ ] |
| 234 | [Next Permutation](#q234-next-permutation) | [ ] |
| 235 | [Find Minimum in Rotated Array](#q235-find-minimum-in-rotated-array) | [ ] |
| 236 | [Aggressive Cows](#q236-aggressive-cows) | [ ] |
| 237 | [Character Frequency](#q237-character-frequency) | [ ] |
| 238 | [Find Second Highest Distinct](#q238-find-second-highest-distinct) | [ ] |
| 239 | [Diagonal Traversal](#q239-diagonal-traversal) | [ ] |
| 240 | [Longest Common Prefix](#q240-longest-common-prefix) | [ ] |
| 241 | [Pascal's Triangle](#q241-pascal-s-triangle) | [ ] |
| 242 | [Reverse Words in a Sentence](#q242-reverse-words-in-a-sentence) | [ ] |
| 243 | [Union of Two Sorted Arrays](#q243-union-of-two-sorted-arrays) | [ ] |
| 244 | [Valid Parentheses](#q244-valid-parentheses) | [ ] |
| 245 | [Compare Sorted Squares](#q245-compare-sorted-squares) | [ ] |
| 246 | [Longest Subarray with Equal 0s 1s and 2s](#q246-longest-subarray-with-equal-0s-1s-and-2s) | [ ] |
| 247 | [Count Zero-Sum Subarrays](#q247-count-zero-sum-subarrays) | [ ] |
| 248 | [Subarray with Given Sum](#q248-subarray-with-given-sum) | [ ] |
| 249 | [Join Strings](#q249-join-strings) | [ ] |
| 250 | [Most Frequent Element](#q250-most-frequent-element) | [ ] |

---

# EPAM — Second Technical Round Preparation (5 YOE)

> A focused practice set for a typical second technical interview at EPAM for a Java/backend engineer with around five years of experience. These are preparation prompts, not a claim to reproduce EPAM's private or fixed interview question bank.

## How to prepare for this round

- Explain your current project end-to-end and distinguish your own contribution from the team's work.
- For coding tasks, clarify constraints, explain a brute-force approach, optimize it, code in Java, dry-run edge cases, and state complexity.
- For Java/Spring topics, explain internals and give a production example rather than only definitions.
- For SQL and microservices, discuss correctness, performance, failure handling, and operational trade-offs.
- Expect follow-up questions that challenge assumptions in your first answer.

## EPAM round 2 — navigable question index

| # | Interview question | Focus | Navigate |
|---:|---|---|---|
| 1 | Explain your current project architecture | Project & architecture | [Open](#epam-01-explain-your-current-project-architecture) |
| 2 | Design an order placement workflow | Project & architecture | [Open](#epam-02-design-an-order-placement-workflow) |
| 3 | Java HashMap internals | Java & collections | [Open](#epam-03-java-hashmap-internals) |
| 4 | equals and hashCode contract | Java & collections | [Open](#epam-04-equals-and-hashcode-contract) |
| 5 | ConcurrentHashMap versus HashMap | Java & collections | [Open](#epam-05-concurrenthashmap-versus-hashmap) |
| 6 | ArrayList versus LinkedList | Java & collections | [Open](#epam-06-arraylist-versus-linkedlist) |
| 7 | Fail-fast versus fail-safe iteration | Java & collections | [Open](#epam-07-fail-fast-versus-fail-safe-iteration) |
| 8 | Stream pipeline debugging | Streams & functional Java | [Open](#epam-08-stream-pipeline-debugging) |
| 9 | Find second-highest salary using Streams | Streams & functional Java | [Open](#epam-09-find-second-highest-salary-using-streams) |
| 10 | Group employees by department | Streams & functional Java | [Open](#epam-10-group-employees-by-department) |
| 11 | Find duplicate values using Streams | Streams & functional Java | [Open](#epam-11-find-duplicate-values-using-streams) |
| 12 | flatMap versus map | Streams & functional Java | [Open](#epam-12-flatmap-versus-map) |
| 13 | Optional best practices | Streams & functional Java | [Open](#epam-13-optional-best-practices) |
| 14 | CompletableFuture orchestration | Concurrency & JVM | [Open](#epam-14-completablefuture-orchestration) |
| 15 | Thread pool sizing | Concurrency & JVM | [Open](#epam-15-thread-pool-sizing) |
| 16 | Deadlock investigation | Concurrency & JVM | [Open](#epam-16-deadlock-investigation) |
| 17 | volatile versus synchronized | Concurrency & JVM | [Open](#epam-17-volatile-versus-synchronized) |
| 18 | JVM memory areas | Concurrency & JVM | [Open](#epam-18-jvm-memory-areas) |
| 19 | Garbage collection troubleshooting | Concurrency & JVM | [Open](#epam-19-garbage-collection-troubleshooting) |
| 20 | Immutable class design | Concurrency & JVM | [Open](#epam-20-immutable-class-design) |
| 21 | Spring Bean lifecycle | Spring & transactions | [Open](#epam-21-spring-bean-lifecycle) |
| 22 | Constructor injection versus field injection | Spring & transactions | [Open](#epam-22-constructor-injection-versus-field-injection) |
| 23 | Bean scopes and thread safety | Spring & transactions | [Open](#epam-23-bean-scopes-and-thread-safety) |
| 24 | @Transactional proxy limitations | Spring & transactions | [Open](#epam-24-transactional-proxy-limitations) |
| 25 | Transaction propagation | Spring & transactions | [Open](#epam-25-transaction-propagation) |
| 26 | Isolation levels and dirty reads | Spring & transactions | [Open](#epam-26-isolation-levels-and-dirty-reads) |
| 27 | REST API versioning | Spring & transactions | [Open](#epam-27-rest-api-versioning) |
| 28 | Global exception handling | REST & security | [Open](#epam-28-global-exception-handling) |
| 29 | JWT authentication flow | REST & security | [Open](#epam-29-jwt-authentication-flow) |
| 30 | Microservices communication | REST & security | [Open](#epam-30-microservices-communication) |
| 31 | Kafka delivery semantics | Microservices & Kafka | [Open](#epam-31-kafka-delivery-semantics) |
| 32 | Kafka consumer lag | Microservices & Kafka | [Open](#epam-32-kafka-consumer-lag) |
| 33 | Retry and circuit breaker design | Microservices & Kafka | [Open](#epam-33-retry-and-circuit-breaker-design) |
| 34 | Idempotent payment API | Microservices & Kafka | [Open](#epam-34-idempotent-payment-api) |
| 35 | Database index selection | Microservices & Kafka | [Open](#epam-35-database-index-selection) |
| 36 | SQL second-highest salary | Microservices & Kafka | [Open](#epam-36-sql-second-highest-salary) |
| 37 | SQL duplicate detection | SQL & persistence | [Open](#epam-37-sql-duplicate-detection) |
| 38 | SQL latest record per customer | SQL & persistence | [Open](#epam-38-sql-latest-record-per-customer) |
| 39 | Pagination at scale | SQL & persistence | [Open](#epam-39-pagination-at-scale) |
| 40 | N+1 query problem | SQL & persistence | [Open](#epam-40-n1-query-problem) |
| 41 | Hibernate entity states | SQL & persistence | [Open](#epam-41-hibernate-entity-states) |
| 42 | Caching strategy | SQL & persistence | [Open](#epam-42-caching-strategy) |
| 43 | Production incident: latency spike | SQL & persistence | [Open](#epam-43-production-incident-latency-spike) |
| 44 | Production incident: memory leak | Production & system design | [Open](#epam-44-production-incident-memory-leak) |
| 45 | Design rate limiting | Production & system design | [Open](#epam-45-design-rate-limiting) |
| 46 | Design notification service | Production & system design | [Open](#epam-46-design-notification-service) |
| 47 | Project deep-dive and trade-offs | Production & system design | [Open](#epam-47-project-deep-dive-and-trade-offs) |

## EPAM question details

### EPAM 01 — Explain your current project architecture

Walk through your current project from client request to database response. Explain service boundaries, deployment topology, key design decisions, and your personal contribution.

**What a strong answer should cover**

Prepare a clear architecture walkthrough; no sample input/output.

---

### EPAM 02 — Design an order placement workflow

Design an order workflow that validates inventory, reserves stock, collects payment, and confirms an order across multiple services.

**What a strong answer should cover**

Expected discussion: API contract, state transitions, idempotency, saga/compensation, retries, and observability.

---

### EPAM 03 — Java HashMap internals

Explain how HashMap stores entries, calculates bucket indices, handles collisions, resizes, and behaves under concurrent access.

**What a strong answer should cover**

Expected discussion: hash spreading, equals/hashCode contract, buckets, tree bins, load factor, resize, and why HashMap is not thread-safe.

---

### EPAM 04 — equals and hashCode contract

A developer overrides equals but not hashCode and then uses objects as HashMap keys. Explain the failure and correct implementation.

**What a strong answer should cover**

Expected result: equal objects must have equal hash codes; otherwise lookups can fail.

---

### EPAM 05 — ConcurrentHashMap versus HashMap

Compare both maps and explain how you would choose one for a highly concurrent request-processing service.

**What a strong answer should cover**

Expected discussion: thread safety, concurrency control, atomic methods, null restrictions, and iteration semantics.

---

### EPAM 06 — ArrayList versus LinkedList

Compare memory layout, random access, insertion/deletion costs, iteration performance, and practical usage.

**What a strong answer should cover**

Expected discussion: contiguous backing array versus node links; Big-O plus real-world locality.

---

### EPAM 07 — Fail-fast versus fail-safe iteration

Explain what happens when a collection is structurally modified during iteration and compare common Java collection behaviours.

**What a strong answer should cover**

Expected discussion: ConcurrentModificationException is best-effort fail-fast behaviour; weakly consistent/concurrent iterators.

---

### EPAM 08 — Stream pipeline debugging

Given a stream pipeline with filter, map, sorted, distinct and collect, explain intermediate versus terminal operations and lazy execution.

**What a strong answer should cover**

Expected discussion: pipeline evaluation, encounter order, short-circuiting, side effects, and terminal operation.

---

### EPAM 09 — Find second-highest salary using Streams

Given employee records, return the second-highest distinct salary using Java Streams.

**Sample input**
```text
employees = [(A,50000),(B,70000),(C,70000),(D,60000)]
```

**Expected output**
```text
60000
```

---

### EPAM 10 — Group employees by department

Use Java Streams to group employees by department and return the employee count for each department.

**Sample input**
```text
employees = [(Ana,IT),(Ben,HR),(Kim,IT)]
```

**Expected output**
```text
{IT=2, HR=1}
```

---

### EPAM 11 — Find duplicate values using Streams

Use Streams and collectors to return values that occur more than once, without returning duplicates repeatedly.

**Sample input**
```text
numbers = [1,2,2,3,3,3,4]
```

**Expected output**
```text
[2,3]
```

---

### EPAM 12 — flatMap versus map

Explain the difference between map and flatMap and give a real example involving orders and line items.

**What a strong answer should cover**

Expected discussion: one-to-one transformation versus flattening nested streams.

---

### EPAM 13 — Optional best practices

Explain how Optional should be used in service-layer code and why get() without checking is risky.

**What a strong answer should cover**

Expected discussion: return type use, map/flatMap, orElse versus orElseGet, avoiding Optional fields/parameters in many APIs.

---

### EPAM 14 — CompletableFuture orchestration

A dashboard needs customer, order, and recommendation data from independent services. Explain how to call them concurrently and combine the results.

**What a strong answer should cover**

Expected discussion: supplyAsync, thenCombine/allOf, executor choice, timeout, exception handling, and cancellation.

---

### EPAM 15 — Thread pool sizing

A Spring Boot service performs both CPU-heavy and I/O-heavy tasks. How would you configure executor pools?

**What a strong answer should cover**

Expected discussion: workload type, bounded queues, pool sizing, rejection policy, metrics, and avoiding unbounded thread creation.

---

### EPAM 16 — Deadlock investigation

Two threads intermittently hang while acquiring multiple locks. Explain how you would identify and prevent the deadlock.

**What a strong answer should cover**

Expected discussion: thread dump, lock ordering, timeout/tryLock, reducing lock scope.

---

### EPAM 17 — volatile versus synchronized

Explain visibility, atomicity, and ordering guarantees. Is volatile enough for count++?

**What a strong answer should cover**

Expected answer: volatile provides visibility/order guarantees but count++ is not atomic.

---

### EPAM 18 — JVM memory areas

Explain heap, Java stacks, metaspace, program counter, and native method stack, and identify common failure types.

**What a strong answer should cover**

Expected discussion: object allocation, per-thread frames, class metadata, StackOverflowError, OutOfMemoryError.

---

### EPAM 19 — Garbage collection troubleshooting

A production service has frequent long GC pauses and rising memory usage. Describe your investigation.

**What a strong answer should cover**

Expected discussion: GC logs, heap dump, allocation rate, retained objects, leak suspects, collector and heap tuning.

---

### EPAM 20 — Immutable class design

Design an immutable Employee class containing a mutable Date or List field.

**What a strong answer should cover**

Expected discussion: final class/fields, defensive copies, no setters, safe exposure of mutable state.

---

### EPAM 21 — Spring Bean lifecycle

Explain how a Spring bean is created, dependency-injected, initialized, used, and destroyed.

**What a strong answer should cover**

Expected discussion: instantiation, populate properties, aware callbacks, post-processors, init callbacks, destruction callbacks.

---

### EPAM 22 — Constructor injection versus field injection

Why is constructor injection generally preferred in Spring applications?

**What a strong answer should cover**

Expected discussion: required dependencies, immutability, testability, circular dependencies, and explicit object construction.

---

### EPAM 23 — Bean scopes and thread safety

A singleton Spring bean stores request-specific data in an instance field. Explain the risk and propose a correction.

**What a strong answer should cover**

Expected answer: singleton is shared across requests; avoid mutable request state or use appropriate scoped/context-managed state.

---

### EPAM 24 — @Transactional proxy limitations

Explain why calling a transactional method from another method in the same class may not start a transaction.

**What a strong answer should cover**

Expected discussion: proxy-based interception and self-invocation; alternatives include refactoring or AspectJ where appropriate.

---

### EPAM 25 — Transaction propagation

Compare REQUIRED, REQUIRES_NEW, and NESTED with a practical payment/order example.

**What a strong answer should cover**

Expected discussion: transaction joining, independent transaction, savepoints, rollback behaviour.

---

### EPAM 26 — Isolation levels and dirty reads

Explain READ COMMITTED, REPEATABLE READ, and SERIALIZABLE, including anomalies they prevent.

**What a strong answer should cover**

Expected discussion: dirty/non-repeatable/phantom reads and database-specific implementation details.

---

### EPAM 27 — REST API versioning

Design an API evolution strategy when mobile clients cannot all upgrade at once.

**What a strong answer should cover**

Expected discussion: URI/header versioning, backward compatibility, deprecation, contract tests.

---

### EPAM 28 — Global exception handling

Design consistent error responses for validation failures, missing resources, conflicts, and unexpected exceptions in Spring Boot.

**What a strong answer should cover**

Expected discussion: @RestControllerAdvice, @ExceptionHandler, status codes, error schema, correlation ID.

---

### EPAM 29 — JWT authentication flow

Explain access-token and refresh-token flows, validation, expiry, revocation considerations, and secure storage.

**What a strong answer should cover**

Expected discussion: signature, issuer/audience, expiry, key rotation, refresh-token rotation, TLS.

---

### EPAM 30 — Microservices communication

When would you choose synchronous REST versus asynchronous messaging between services?

**What a strong answer should cover**

Expected discussion: latency, coupling, delivery guarantees, eventual consistency, failure isolation.

---

### EPAM 31 — Kafka delivery semantics

Explain at-most-once, at-least-once, and exactly-once processing claims and their practical limits.

**What a strong answer should cover**

Expected discussion: offsets, idempotent producer, transactions, consumer retries, deduplication, side effects.

---

### EPAM 32 — Kafka consumer lag

Consumer lag is increasing continuously. Explain how you would troubleshoot and scale the consumer group.

**What a strong answer should cover**

Expected discussion: partition count, processing time, downstream bottleneck, rebalances, batch/poll settings, metrics.

---

### EPAM 33 — Retry and circuit breaker design

A downstream payment service intermittently times out. Design safe retries and a circuit breaker policy.

**What a strong answer should cover**

Expected discussion: bounded retries, exponential backoff/jitter, retryable errors, idempotency, open/half-open/closed states.

---

### EPAM 34 — Idempotent payment API

Clients may retry a payment request after a timeout. Design the API so the customer is not charged twice.

**What a strong answer should cover**

Expected discussion: idempotency key, durable request/result record, unique constraint, state machine.

---

### EPAM 35 — Database index selection

A query filters by customer_id and created_at and sorts by created_at. Explain what index you would evaluate and why.

**What a strong answer should cover**

Expected discussion: composite index order, selectivity, covering index, explain plan, write overhead.

---

### EPAM 36 — SQL second-highest salary

Write a query to return the second-highest distinct salary from an Employee table.

**Sample input**
```text
Employee(id, name, salary): (1,A,500),(2,B,700),(3,C,700),(4,D,600)
```

**Expected output**
```text
600
```

---

### EPAM 37 — SQL duplicate detection

Write a query to find email addresses appearing more than once in a Users table.

**Sample input**
```text
Users(email): a@x.com, b@x.com, a@x.com
```

**Expected output**
```text
a@x.com
```

---

### EPAM 38 — SQL latest record per customer

Return the most recent order for each customer, including ties only if the requirement says so.

**Sample input**
```text
Orders(customer_id, order_id, created_at): (1,10,09:00),(1,11,10:00),(2,20,08:00)
```

**Expected output**
```text
(1,11,10:00), (2,20,08:00)
```

---

### EPAM 39 — Pagination at scale

Explain offset pagination versus keyset pagination for a large orders table.

**What a strong answer should cover**

Expected discussion: deep offset cost, stable ordering, cursor/last-seen key, index support.

---

### EPAM 40 — N+1 query problem

An endpoint returns 100 orders and executes one query per order to load its items. Explain the cause and fixes.

**What a strong answer should cover**

Expected discussion: fetch join, entity graph, batch fetching, DTO projection; avoid blindly eager-loading.

---

### EPAM 41 — Hibernate entity states

Explain transient, managed, detached, and removed entity states and how changes are persisted.

**What a strong answer should cover**

Expected discussion: persistence context, dirty checking, flush, merge, detach.

---

### EPAM 42 — Caching strategy

Design caching for product details where reads are frequent but updates must become visible quickly.

**What a strong answer should cover**

Expected discussion: cache-aside, TTL, invalidation, write-through trade-offs, stampede protection.

---

### EPAM 43 — Production incident: latency spike

A service's p95 latency rises from 150 ms to 2 seconds after deployment. Explain your first 15 minutes of investigation.

**What a strong answer should cover**

Expected discussion: compare release/config/traffic, traces, saturation, DB, downstream calls, rollback/mitigation.

---

### EPAM 44 — Production incident: memory leak

A pod restarts every few hours due to memory limits. Explain the evidence you collect and how you isolate the leak.

**What a strong answer should cover**

Expected discussion: container metrics, heap dump, GC logs, dominator/retained-size analysis, load reproduction.

---

### EPAM 45 — Design rate limiting

Design a distributed rate limiter for an API gateway with per-user quotas across multiple instances.

**What a strong answer should cover**

Expected discussion: token bucket/leaky bucket, Redis atomicity, TTL, clock considerations, fail-open/closed.

---

### EPAM 46 — Design notification service

Design a notification service supporting email, SMS and push with retries and user preferences.

**What a strong answer should cover**

Expected discussion: event-driven workflow, queue, provider adapters, retries/DLQ, deduplication, observability.

---

### EPAM 47 — Project deep-dive and trade-offs

Choose one feature you personally delivered. Explain requirements, alternatives, design trade-offs, testing, rollout, metrics, and a production issue.

**What a strong answer should cover**

Prepare a specific STAR-style example with measurable impact and clear ownership.

---

## Suggested second-round mock interview flow

| Time | Activity | What the interviewer may evaluate |
|---:|---|---|
| 5–10 min | Project walkthrough | Ownership, architecture clarity, communication |
| 20–25 min | Java / coding problem | Problem solving, Java fluency, complexity |
| 15–20 min | Java + Spring deep dive | Internals, correctness, practical experience |
| 10–15 min | SQL / database | Query reasoning, indexes, transaction knowledge |
| 10–15 min | Microservices / production scenario | Resilience, debugging, trade-offs |

## Final preparation checklist

- [ ] Explain one project architecture with a request-flow diagram.
- [ ] Prepare two production incidents and your specific role in resolving them.
- [ ] Practise 2–3 medium DSA problems aloud in Java.
- [ ] Revise HashMap, Collections, Streams, concurrency, JVM and exception handling.
- [ ] Revise Spring DI, bean lifecycle, transactions, REST and security.
- [ ] Practise SQL joins, grouping, window functions, indexes and execution plans.
- [ ] Prepare trade-offs for Kafka, caching, retries, circuit breakers and idempotency.
