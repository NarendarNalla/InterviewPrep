# **Binary Search Cheat Sheet — Java**

**Target:** 5+ Years Java Developer | DSA Interview Preparation

This cheat sheet covers binary search patterns from basic to advanced, with special focus on:

- Identifying whether the left or right half is sorted.
- Eliminating the search space correctly.
- Storing the answer while continuing the search.
- Finding first/last occurrences and boundary-based answers.
- Searching in rotated sorted arrays.
- Binary search on the answer.

All code examples use Java.

## **Table of Contents**

1. Binary Search Fundamentals
2. Basic Binary Search
3. First and Last Occurrence
4. Lower Bound and Upper Bound
5. Search in Rotated Sorted Array
6. Search in Rotated Array with Duplicates
7. Find Minimum in Rotated Sorted Array
8. Peak Element
9. Binary Search on Answer
10. Matrix Binary Search
11. Binary Search Templates
12. Pattern Recognition and Complexity

## **1. Binary Search Fundamentals**

### **When should you use binary search?**

Use binary search when:

1. The array is sorted, or some portion of it is sorted.
2. The search space can be divided into two halves.
3. You can determine which half contains the answer.
4. A condition changes monotonically from false to true or true to false.

### **Core idea**

Instead of checking every element, eliminate half of the remaining search space in every iteration.

For an array of size `n`:

- Linear search: `O(n)`
- Binary search: `O(log n)`

### **Important variables**

```
int left = 0;
int right = nums.length - 1;

while (left <= right) {
    int mid = left + (right - left) / 2;
}
```

Why use this midpoint calculation?

```
int mid = left + (right - left) / 2;
```

It avoids potential integer overflow from:

```
int mid = (left + right) / 2;
```

### **Two main loop conditions**

| Condition       | Use case                                              |
| --------------- | ----------------------------------------------------- |
| `left <= right` | Searching for an exact element in a closed interval   |
| `left < right`  | Finding a boundary or minimum in a shrinking interval |

## **2. Basic Binary Search**

### **Problem: Search in a Sorted Array**

Given a sorted array of integers and a target, return the index of the target. Return `-1` if it does not exist.

Example:

```
nums = [1, 3, 5, 7, 9]
target = 7

Output: 3
```

### **Approach**

- If `nums[mid] == target`, return `mid`.
- If `nums[mid] < target`, search the right half.
- Otherwise, search the left half.

```
public int binarySearch(int[] nums, int target) {

    int left = 0;
    int right = nums.length - 1;

    while (left <= right) {

        int mid = left + (right - left) / 2;

        if (nums[mid] == target) {
            return mid;
        }

        if (nums[mid] < target) {
            left = mid + 1;
        } else {
            right = mid - 1;
        }
    }

    return -1;
}
```

**Time:** `O(log n)`\
**Space:** `O(1)`

## **3. First and Last Occurrence**

### **Problem: Find First and Last Position of an Element**

Given a sorted array with duplicates, return the first and last index of the target.

```
nums = [1, 2, 2, 2, 3, 4]
target = 2

Output: [1, 3]
```

### **Pattern: Store answer and continue searching**

Instead of returning immediately when the target is found:

1. Store the current index.
2. Continue searching for a better answer.
3. Move left or right based on the required boundary.

### **3.1 First Occurrence**

When the target is found, store the index and continue searching the left half.

```
public int firstOccurrence(int[] nums, int target) {

    int left = 0;
    int right = nums.length - 1;

    int ans = -1;

    while (left <= right) {

        int mid = left + (right - left) / 2;

        if (nums[mid] == target) {

            ans = mid;

            // Search for an earlier occurrence
            right = mid - 1;

        } else if (nums[mid] < target) {

            left = mid + 1;

        } else {

            right = mid - 1;
        }
    }

    return ans;
}
```

### **3.2 Last Occurrence**

When the target is found, store the index and continue searching the right half.

```
public int lastOccurrence(int[] nums, int target) {

    int left = 0;
    int right = nums.length - 1;

    int ans = -1;

    while (left <= right) {

        int mid = left + (right - left) / 2;

        if (nums[mid] == target) {

            ans = mid;

            // Search for a later occurrence
            left = mid + 1;

        } else if (nums[mid] < target) {

            left = mid + 1;

        } else {

            right = mid - 1;
        }
    }

    return ans;
}
```

### **Interview pattern to remember**

```
if (condition) {
    ans = mid;
    // Continue searching for a better answer
}
```

| Required answer      | Store answer | Continue searching    |
| -------------------- | ------------ | --------------------- |
| First occurrence     | `ans = mid`  | `right = mid - 1`     |
| Last occurrence      | `ans = mid`  | `left = mid + 1`      |
| Smallest valid value | `ans = mid`  | Search smaller values |
| Largest valid value  | `ans = mid`  | Search larger values  |

## **4. Lower Bound and Upper Bound**

These patterns are frequently used in interviews and form the foundation of many binary search problems.

### **4.1 Lower Bound**

**Definition:** First index where `nums[i] >= target`.

If no such index exists, return `nums.length`.

Example:

```
nums = [1, 3, 3, 5, 7]
target = 3

Output: 1
```

```
public int lowerBound(int[] nums, int target) {

    int left = 0;
    int right = nums.length;

    while (left < right) {

        int mid = left + (right - left) / 2;

        if (nums[mid] >= target) {

            // mid could be the answer
            right = mid;

        } else {

            left = mid + 1;
        }
    }

    return left;
}
```

### **4.2 Upper Bound**

**Definition:** First index where `nums[i] > target`.

Example:

```
nums = [1, 3, 3, 5, 7]
target = 3

Output: 3
```

```
public int upperBound(int[] nums, int target) {

    int left = 0;
    int right = nums.length;

    while (left < right) {

        int mid = left + (right - left) / 2;

        if (nums[mid] > target) {

            // mid could be the answer
            right = mid;

        } else {

            left = mid + 1;
        }
    }

    return left;
}
```

### **4.3 Count Occurrences**

```
public int countOccurrences(int[] nums, int target) {

    return upperBound(nums, target)
         - lowerBound(nums, target);
}
```

Example:

```
nums = [1, 2, 2, 2, 3, 4]
target = 2

lowerBound = 1
upperBound = 4

count = 4 - 1 = 3
```

### **Quick comparison**

| Pattern     | Condition               | Move             |
| ----------- | ----------------------- | ---------------- |
| Lower bound | `nums[mid] >= target`   | `right = mid`    |
| Upper bound | `nums[mid] > target`    | `right = mid`    |
| Otherwise   | Condition not satisfied | `left = mid + 1` |

## **5. Search in Rotated Sorted Array**

This is the important pattern you mentioned: **check whether the left half or right half is sorted, then decide which half to eliminate.**

### **Problem**

A sorted array has been rotated at an unknown pivot.

Find the target in `O(log n)` time.

```
nums = [4, 5, 6, 7, 0, 1, 2]
target = 0

Output: 4
```

### **Key observation**

At every iteration, at least one half is sorted.

```
[4, 5, 6, 7, 0, 1, 2]
       ^       ^
      left    right
```

Compare:

```
nums[left] <= nums[mid]
```

If true, the left half is sorted.

Otherwise, the right half is sorted.

### **Pattern 1: Left half is sorted**

```
if (nums[left] <= nums[mid]) {

    // Left half is sorted

    if (target >= nums[left] && target < nums[mid]) {

        // Target lies inside the sorted left half
        right = mid - 1;

    } else {

        // Target lies in the other half
        left = mid + 1;
    }
}
```

### **Pattern 2: Right half is sorted**

```
else {

    // Right half is sorted

    if (target > nums[mid] && target <= nums[right]) {

        // Target lies inside the sorted right half
        left = mid + 1;

    } else {

        // Target lies in the other half
        right = mid - 1;
    }
}
```

### **Complete Java solution**

```
public int search(int[] nums, int target) {

    int left = 0;
    int right = nums.length - 1;

    while (left <= right) {

        int mid = left + (right - left) / 2;

        if (nums[mid] == target) {
            return mid;
        }

        // Check whether the left half is sorted
        if (nums[left] <= nums[mid]) {

            // Target lies inside the sorted left half
            if (target >= nums[left] && target < nums[mid]) {

                right = mid - 1;

            } else {

                left = mid + 1;
            }

        } else {

            // Right half is sorted
            if (target > nums[mid] && target <= nums[right]) {

                left = mid + 1;

            } else {

                right = mid - 1;
            }
        }
    }

    return -1;
}
```

**Time:** `O(log n)`\
**Space:** `O(1)`

### **Dry run**

```
nums = [4, 5, 6, 7, 0, 1, 2]
target = 0
```

| left | right | mid | nums[mid] | Sorted half | Decision     |
| ---- | ----- | --- | --------- | ----------- | ------------ |
| 0    | 6     | 3   | 7         | Left        | Search right |
| 4    | 6     | 5   | 1         | Right       | Search left  |
| 4    | 4     | 4   | 0         | Found       | Return 4     |

### **Interview explanation**

> At each iteration, I identify which half is sorted. I then check whether the target falls within the range of that sorted half. If it does, I continue searching there; otherwise, I eliminate that half and search the other one.

This is the explanation you should be comfortable giving in an interview.

## **6. Search in Rotated Array with Duplicates**

### **Problem**

Same as the previous problem, but duplicates are allowed.

```
nums = [2, 5, 6, 0, 0, 1, 2]
target = 0

Output: true
```

### **Important difference**

When:

```
nums[left] == nums[mid] && nums[mid] == nums[right]
```

We cannot determine which half is sorted reliably.

We eliminate the duplicate boundary elements.

```
public boolean searchWithDuplicates(int[] nums, int target) {

    int left = 0;
    int right = nums.length - 1;

    while (left <= right) {

        int mid = left + (right - left) / 2;

        if (nums[mid] == target) {
            return true;
        }

        // Cannot identify the sorted half
        if (nums[left] == nums[mid] &&
            nums[mid] == nums[right]) {

            left++;
            right--;

        } else if (nums[left] <= nums[mid]) {

            // Left half is sorted
            if (target >= nums[left] &&
                target < nums[mid]) {

                right = mid - 1;

            } else {

                left = mid + 1;
            }

        } else {

            // Right half is sorted
            if (target > nums[mid] &&
                target <= nums[right]) {

                left = mid + 1;

            } else {

                right = mid - 1;
            }
        }
    }

    return false;
}
```

**Average:** `O(log n)`\
**Worst case:** `O(n)` when duplicates prevent identifying the sorted half.

## **7. Find Minimum in Rotated Sorted Array**

### **Problem**

Find the minimum element in a rotated sorted array with unique values.

```
nums = [4, 5, 6, 7, 0, 1, 2]

Output: 0
```

### **Approach**

Compare `nums[mid]` with `nums[right]`.

- If `nums[mid] > nums[right]`, minimum is in the right half.
- Otherwise, minimum is at `mid` or in the left half.

### **Code**

```
public int findMin(int[] nums) {

    int left = 0;
    int right = nums.length - 1;

    while (left < right) {

        int mid = left + (right - left) / 2;

        if (nums[mid] > nums[right]) {

            // Minimum lies in the right half
            left = mid + 1;

        } else {

            // Minimum is at mid or in the left half
            right = mid;
        }
    }

    return nums[left];
}
```

### **Find Rotation Count**

The index of the minimum element is the number of rotations.

```
public int findRotationCount(int[] nums) {

    int left = 0;
    int right = nums.length - 1;

    while (left < right) {

        int mid = left + (right - left) / 2;

        if (nums[mid] > nums[right]) {

            left = mid + 1;

        } else {

            right = mid;
        }
    }

    return left;
}
```

## **8. Peak Element**

### **Problem**

Find any peak element, where an element is greater than its neighbors.

Assume the array has virtual boundary values of negative infinity.

```
nums = [1, 2, 3, 1]

Output: 2
```

### **Approach**

Compare `nums[mid]` with `nums[mid + 1]`.

- If `nums[mid] < nums[mid + 1]`, a peak exists on the right.
- Otherwise, a peak exists at `mid` or on the left.

```
public int findPeakElement(int[] nums) {

    int left = 0;
    int right = nums.length - 1;

    while (left < right) {

        int mid = left + (right - left) / 2;

        if (nums[mid] < nums[mid + 1]) {

            // Increasing slope: peak is on the right
            left = mid + 1;

        } else {

            // Decreasing slope: peak is at mid or left
            right = mid;
        }
    }

    return left;
}
```

**Time:** `O(log n)`

## **9. Binary Search on Answer**

This is one of the most important advanced binary search patterns.

### **When to use it?**

When the problem asks for:

- Minimum possible maximum.
- Maximum possible minimum.
- Minimum capacity or speed.
- Minimum days or time.
- Smallest value satisfying a condition.

The answer is not necessarily an element of the array. Instead, binary search is performed over a range of possible answers.

### **General pattern**

```
int left = minimumPossibleAnswer;
int right = maximumPossibleAnswer;

while (left < right) {

    int mid = left + (right - left) / 2;

    if (isPossible(mid)) {

        // mid is valid; search for a smaller answer
        right = mid;

    } else {

        // mid is invalid; need a larger answer
        left = mid + 1;
    }
}

return left;
```

### **9.1 Koko Eating Bananas**

Find the minimum eating speed `k` such that Koko can finish all piles within `h` hours.

```
piles = [3, 6, 7, 11]
h = 8

Output: 4
```

### **Code**

```
public int minEatingSpeed(int[] piles, int h) {

    int left = 1;
    int right = 0;

    for (int pile : piles) {
        right = Math.max(right, pile);
    }

    while (left < right) {

        int mid = left + (right - left) / 2;

        if (canFinish(piles, h, mid)) {

            // Speed is sufficient; try a smaller speed
            right = mid;

        } else {

            // Speed is too slow
            left = mid + 1;
        }
    }

    return left;
}

private boolean canFinish(int[] piles, int h, int speed) {

    long hours = 0;

    for (int pile : piles) {

        hours += (pile + (long) speed - 1) / speed;
    }

    return hours <= h;
}
```

### **Why store no answer variable here?**

Because the search uses a closed-open boundary style:

```
while (left < right)
```

When the loop finishes:

```
left == right
```

That remaining value is the smallest valid answer.

### **9.2 Capacity to Ship Packages Within D Days**

Find the minimum ship capacity required to ship all packages within `days`.

```
public int shipWithinDays(int[] weights, int days) {

    int left = 0;
    int right = 0;

    for (int weight : weights) {

        left = Math.max(left, weight);
        right += weight;
    }

    while (left < right) {

        int mid = left + (right - left) / 2;

        if (canShip(weights, days, mid)) {

            right = mid;

        } else {

            left = mid + 1;
        }
    }

    return left;
}

private boolean canShip(int[] weights, int days, int capacity) {

    int requiredDays = 1;
    int currentLoad = 0;

    for (int weight : weights) {

        if (currentLoad + weight > capacity) {

            requiredDays++;
            currentLoad = 0;
        }

        currentLoad += weight;
    }

    return requiredDays <= days;
}
```

**Time:** `O(n log(sum(weights)))`

### **9.3 Aggressive Cows — Maximum Minimum Distance**

Given sorted stall positions, place `k` cows so that the minimum distance between any two cows is maximized.

This is the opposite direction of the previous examples.

```
public int maxMinDistance(int[] stalls, int k) {

    Arrays.sort(stalls);

    int left = 1;
    int right = stalls[stalls.length - 1] - stalls[0];

    int ans = 0;

    while (left <= right) {

        int mid = left + (right - left) / 2;

        if (canPlace(stalls, k, mid)) {

            // Distance is possible; try a larger distance
            ans = mid;
            left = mid + 1;

        } else {

            // Distance is too large
            right = mid - 1;
        }
    }

    return ans;
}

private boolean canPlace(int[] stalls, int k, int distance) {

    int cowsPlaced = 1;
    int lastPosition = stalls[0];

    for (int i = 1; i < stalls.length; i++) {

        if (stalls[i] - lastPosition >= distance) {

            cowsPlaced++;
            lastPosition = stalls[i];

            if (cowsPlaced == k) {
                return true;
            }
        }
    }

    return false;
}
```

Remember:

- Minimum valid answer → move left when possible.
- Maximum valid answer → move right when possible.

## **10. Matrix Binary Search**

### **10.1 Search a 2D Matrix**

The matrix is sorted row-wise, and the first element of each row is greater than the last element of the previous row.

Treat the matrix as a flattened sorted array.

```
public boolean searchMatrix(int[][] matrix, int target) {

    int rows = matrix.length;
    int cols = matrix[0].length;

    int left = 0;
    int right = rows * cols - 1;

    while (left <= right) {

        int mid = left + (right - left) / 2;

        int row = mid / cols;
        int col = mid % cols;

        int value = matrix[row][col];

        if (value == target) {
            return true;
        }

        if (value < target) {

            left = mid + 1;

        } else {

            right = mid - 1;
        }
    }

    return false;
}
```

### **10.2 Search a Row and Column Sorted Matrix**

Rows and columns are individually sorted, but the matrix is not necessarily globally sorted.

Start at the top-right corner:

- If current value is greater than target, move left.
- If current value is smaller than target, move down.

```
public boolean searchMatrixII(int[][] matrix, int target) {

    int rows = matrix.length;
    int cols = matrix[0].length;

    int row = 0;
    int col = cols - 1;

    while (row < rows && col >= 0) {

        int value = matrix[row][col];

        if (value == target) {
            return true;
        }

        if (value > target) {

            col--;

        } else {

            row++;
        }
    }

    return false;
}
```

**Time:** `O(rows + cols)`

## **11. Binary Search Templates**

### **Template A — Exact Search**

Use when you need to find a target.

```
while (left <= right) {

    int mid = left + (right - left) / 2;

    if (nums[mid] == target) {
        return mid;
    }

    if (nums[mid] < target) {
        left = mid + 1;
    } else {
        right = mid - 1;
    }
}
```

### **Template B — Store Answer and Search Left**

Use when you need the first/smallest valid answer.

```
int ans = -1;

while (left <= right) {

    int mid = left + (right - left) / 2;

    if (isValid(mid)) {

        ans = mid;

        // Search for a smaller valid answer
        right = mid - 1;

    } else {

        left = mid + 1;
    }
}
```

### **Template C — Store Answer and Search Right**

Use when you need the last/largest valid answer.

```
int ans = -1;

while (left <= right) {

    int mid = left + (right - left) / 2;

    if (isValid(mid)) {

        ans = mid;

        // Search for a larger valid answer
        left = mid + 1;

    } else {

        right = mid - 1;
    }
}
```

### **Template D — Boundary Search**

Use when you need the first position satisfying a condition.

```
while (left < right) {

    int mid = left + (right - left) / 2;

    if (isValid(mid)) {

        right = mid;

    } else {

        left = mid + 1;
    }
}

return left;
```

### **Template E — Rotated Sorted Array**

```
if (nums[left] <= nums[mid]) {

    // Left half is sorted

    if (target >= nums[left] &&
        target < nums[mid]) {

        right = mid - 1;

    } else {

        left = mid + 1;
    }

} else {

    // Right half is sorted

    if (target > nums[mid] &&
        target <= nums[right]) {

        left = mid + 1;

    } else {

        right = mid - 1;
    }
}
```

## **12. Pattern Recognition and Complexity**

### **Pattern recognition table**

| Problem statement                  | Pattern                      |
| ---------------------------------- | ---------------------------- |
| Find an element in sorted array    | Basic binary search          |
| Find first occurrence              | Store answer, search left    |
| Find last occurrence               | Store answer, search right   |
| Find first element `>= target`     | Lower bound                  |
| Find first element `> target`      | Upper bound                  |
| Search in rotated sorted array     | Identify sorted half         |
| Find minimum in rotated array      | Compare `mid` with `right`   |
| Find peak element                  | Compare `mid` with `mid + 1` |
| Minimum capacity/speed/time        | Binary search on answer      |
| Maximum minimum distance           | Binary search on answer      |
| Search in globally sorted matrix   | Flattened binary search      |
| Search in row/column sorted matrix | Staircase search             |

### **Complexity cheat sheet**

| Algorithm                        | Time                  | Space                        |
| -------------------------------- | --------------------- | ---------------------------- |
| Basic binary search              | `O(log n)`            | `O(1)`                       |
| First/last occurrence            | `O(log n)`            | `O(1)`                       |
| Lower/upper bound                | `O(log n)`            | `O(1)`                       |
| Rotated array search, unique     | `O(log n)`            | `O(1)`                       |
| Rotated array search, duplicates | Worst `O(n)`          | `O(1)`                       |
| Find minimum in rotated array    | `O(log n)`            | `O(1)`                       |
| Peak element                     | `O(log n)`            | `O(1)`                       |
| Binary search on answer          | `O(n log R)`          | Depends on feasibility check |
| Flattened matrix search          | `O(log(rows × cols))` | `O(1)`                       |
| Staircase matrix search          | `O(rows + cols)`      | `O(1)`                       |

Here, `R` is the range of possible answers.

### **Final revision: Five rules to remember**

1. **Exact search:** `left <= right`.
2. **Boundary search:** `left < right`.
3. **First/smallest answer:** store it and search left.
4. **Last/largest answer:** store it and search right.
5. **Rotated array:** identify the sorted half, check whether the target belongs to it, and eliminate the other half.

### **Practice problems**

| Level  | Problem                                 |
| ------ | --------------------------------------- |
| Easy   | Binary Search                           |
| Easy   | Search Insert Position                  |
| Easy   | First Bad Version                       |
| Medium | Find First and Last Position of Element |
| Medium | Search in Rotated Sorted Array          |
| Medium | Find Minimum in Rotated Sorted Array    |
| Medium | Find Peak Element                       |
| Medium | Search a 2D Matrix                      |
| Medium | Koko Eating Bananas                     |
| Medium | Capacity to Ship Packages Within D Days |
| Hard   | Median of Two Sorted Arrays             |
| Hard   | Split Array Largest Sum                 |

**Best practice order:** Basic Search → First/Last Occurrence → Lower/Upper Bound → Rotated Array → Minimum in Rotated Array → Binary Search on Answer.

This progression builds the exact intuition needed to recognize binary search patterns during interviews.