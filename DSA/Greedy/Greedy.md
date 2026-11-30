
# Greedy Algorithms — Identification and Thinking Checklist

## 1. Greedy Usually Has a "Sorting Signal"

A huge number of greedy problems contain a sorting step.

For example:

- Sort by end time
- Sort by price
- Sort by profit
- Sort by deadline
- Sort by ratio
- Sort by weight

Then:

```text
for each item:
    make the best possible choice
```

So when you see:

> "Sort the input and then select elements..."

Consider whether a greedy approach might work.

---

## 8. How Do We Identify a Greedy Problem?

This is extremely useful in interviews.

When you see a problem, ask these questions.

### Question 1: Is it an optimization problem?

Look for words like:

- Maximum
- Minimum
- Largest
- Smallest
- Fewest
- Most
- Earliest
- Latest
- Best

Example:

> Find the maximum number of activities.

Potentially greedy.

### Question 2: Can I make a decision one step at a time?

For example:

```text
Choose one activity
Choose another
Choose another
...
```

If yes, greedy might be possible.

---

## 13. General Greedy Template

A typical greedy algorithm looks like this:

1. Understand what we're optimizing.
2. Identify the locally optimal choice.
3. Sort the candidates if necessary.
4. Start with an empty solution.
5. Repeatedly:
   - Choose the best available option.
   - Check whether it is valid.
   - Take it if valid.
6. Return the solution.

In Java, it often becomes something like:

```java
Arrays.sort(arr, comparator);

for (Item item : arr) {
    if (canTake(item)) {
        take(item);
    }
}
```

The hard part isn't the loop.

The hard part is:

> Why is this choice safe?

---

## 18. One Important Warning

Don't conclude:

> "Whenever I see intervals, sort by end time."

That's not always correct.

For example:

| Problem | Typical sorting criterion |
|---|---|
| Merge Intervals | Sort by start |
| Meeting Rooms | Sort by start |
| Activity Selection | Sort by end |
| Non-overlapping Intervals | Sort by end |

The correct sorting criterion depends on what you're optimizing.

That's why we learn the reasoning rather than memorizing patterns.

---

## 19. Your Greedy Thinking Checklist

For every problem, go through:

1. What am I optimizing?
2. What is my local best choice?
3. Why is that choice safe?
4. Can I commit to it permanently?
5. What smaller problem remains?
6. Repeat.




# Greedy Algorithms — Complete Problem-Solving Guide

**Target:** Java DSA Interviews | Beginner to Advanced  
**Goal:** Learn to identify, reason about, implement, and prove greedy solutions.

---

# Table of Contents

1. What is Greedy?
2. Greedy vs Brute Force vs Dynamic Programming
3. Core Greedy Intuition
4. How to Identify Greedy Problems
5. The Sorting Signal
6. How to Decide the Sorting Criteria
7. Common Greedy Patterns
8. The Greedy Decision-Making Process
9. How to Prove a Greedy Algorithm
10. General Greedy Templates in Java
11. Important Greedy Problem Patterns
12. When Greedy Fails
13. Greedy vs Dynamic Programming
14. Common Mistakes
15. Problem-Solving Checklist
16. Recommended Problem-Solving Roadmap

---

# 1. What is Greedy?

A **Greedy Algorithm** makes the best possible choice at the current step, hoping that these local choices lead to the globally optimal solution.

In simple words:

> Choose the best available option now without reconsidering previous decisions.

### Example: Activity Selection

Suppose we have activities with start and end times.

| Activity | Start | End |
|---|---:|---:|
| A | 1 | 3 |
| B | 2 | 5 |
| C | 3 | 4 |
| D | 5 | 7 |
| E | 6 | 9 |

**Goal:** Select the maximum number of non-overlapping activities.

Greedy idea:

1. Select the activity that finishes earliest.
2. Select the next activity that starts after or when the previous activity finishes.
3. Repeat.

Sort by ending time:

| Activity | Start | End | Decision |
|---|---:|---:|---|
| A | 1 | 3 | Select |
| C | 3 | 4 | Select |
| B | 2 | 5 | Reject |
| D | 5 | 7 | Select |
| E | 6 | 9 | Reject |

<text>
</text>

<text weight="semibold">Selected activities: A → C → D</text>

<text color="success" weight="semibold">Maximum number of activities = 3</text>

The greedy choice is to select the activity that finishes earliest because it leaves the maximum possible remaining time for future activities.

---

# 2. Greedy vs Brute Force vs Dynamic Programming

Consider an optimization problem where we need to find the maximum or minimum result.

| Approach | How it works |
|---|---|
| Brute Force | Try all possible combinations |
| Greedy | Make the best local choice at every step |
| Dynamic Programming | Explore states and store optimal subproblem results |

### Example: Coin Change

Coins: `[1, 3, 4]`

Target amount: `6`

**Greedy approach:**

Always select the largest coin that does not exceed the remaining amount.

```text
Amount = 6

Choose 4 → Remaining = 2
Choose 1 → Remaining = 1
Choose 1 → Remaining = 0

Coins used = 3
```

**Optimal approach:**

```text
Choose 3 → Remaining = 3
Choose 3 → Remaining = 0

Coins used = 2
```

<text color="danger" weight="semibold">Greedy does not always produce the optimal solution.</text>

This example teaches an important lesson:

> A locally optimal choice does not automatically guarantee a globally optimal result.

---

# 3. Core Greedy Intuition

There are three important concepts to understand.

## 3.1 Local Optimal Choice

At every step, choose the best option according to the problem's objective.

Examples:

| Problem objective | Possible greedy choice |
|---|---|
| Maximum activities | Finish earliest |
| Minimum platforms | Process earliest arrival/departure |
| Maximum profit with deadlines | Schedule high-profit jobs first, subject to feasibility |
| Minimum cost to connect ropes | Combine two smallest ropes |
| Maximum meetings | Select earliest finishing meeting |
| Fractional knapsack | Select highest value/weight ratio |

## 3.2 Greedy Choice Property

A problem has the greedy-choice property when there is an optimal solution that starts with the greedy choice.

In other words:

> Making the greedy choice does not prevent us from reaching an optimal solution.

## 3.3 Optimal Substructure

After making a greedy choice, the remaining problem should retain the structure needed to obtain an optimal solution.

For example:

```text
Original problem
       |
       v
Make the best choice
       |
       v
Reduce the problem
       |
       v
Solve the remaining problem
```

Both concepts are important when establishing that greedy is correct.

---

# 4. How to Identify Greedy Problems

When reading a problem, ask the following questions.

## Question 1: Is it an optimization problem?

Look for words like:

- Maximum
- Minimum
- Largest
- Smallest
- Fewest
- Most
- Earliest
- Latest
- Best
- Minimum cost
- Maximum profit

Example:

"Find the maximum number of non-overlapping activities."

Potential greedy problem.

## Question 2: Can I make decisions one at a time?

For example:

```text
Choose one activity
      |
      v
Choose another activity
      |
      v
Choose another activity
      |
      v
Complete the solution
```

If yes, greedy might be possible.

## Question 3: Can I identify a locally optimal choice?

Ask:

- Should I select the smallest element?
- Should I select the largest element?
- Should I select the earliest finishing element?
- Should I select the highest profit?
- Should I select the minimum cost?
- Should I select the highest ratio?

If a natural choice emerges, investigate whether it is safe.

## Question 4: Can I permanently commit to this decision?

This is an important question.

After selecting an element, can I safely remove it from consideration?

If future decisions might require changing an earlier decision, a simple greedy approach may fail.

## Question 5: Can I prove that this choice is safe?

Ask:

> Can I show that choosing this option never makes the final answer worse than an optimal solution?

If you cannot establish this, do not assume greedy is correct.

---

# 5. The Sorting Signal

A huge number of greedy problems contain a sorting step.

Common sorting criteria:

- Sort by start time.
- Sort by end time.
- Sort by price.
- Sort by profit.
- Sort by deadline.
- Sort by ratio.
- Sort by weight.
- Sort in ascending order.
- Sort in descending order.

Typical structure:

```text
Sort the input
      |
      v
Initialize the answer
      |
      v
Iterate through elements
      |
      v
Check whether the current choice is valid
      |
      +------ Yes ------> Select the element
      |
      +------ No -------> Skip the element
      |
      v
Return the answer
```

### Important

Sorting is only a way to organize the choices.

The actual greedy logic is the reason behind the sorting criterion.

For example:

- Activity Selection → Sort by end time.
- Merge Intervals → Sort by start time.
- Fractional Knapsack → Sort by value/weight ratio.
- Job Sequencing → Sort by profit, then schedule within deadlines.

Do not memorize sorting criteria without understanding their purpose.

---

# 6. How to Decide the Sorting Criteria

This is one of the most important skills for solving greedy problems.

Instead of asking:

"What should I sort by?"

Ask:

"What should I prioritize to maximize or minimize the required result?"

## 6.1 Sort by End Time

**When to use:**

When selecting the maximum number of non-overlapping intervals or activities.

Intuition:

An activity that finishes earlier leaves more time for future activities.

Examples:

- Activity Selection
- Maximum Meetings in One Room
- Non-overlapping Intervals

```java
Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
```

## 6.2 Sort by Start Time

**When to use:**

When processing intervals in chronological order and checking overlap or merging.

Examples:

- Merge Intervals
- Meeting Rooms
- Insert Interval

```java
Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
```

Intuition:

Processing the earliest starting interval first makes it easier to identify overlapping or consecutive intervals.

## 6.3 Sort by Descending Profit

**When to use:**

When high-profit choices should be considered first, subject to feasibility.

Example:

Job Sequencing with Deadlines.

```java
Arrays.sort(jobs, (a, b) -> Integer.compare(b.profit, a.profit));
```

Important: Selecting the highest-profit job is not sufficient by itself. You must also place it in a valid available time slot.

## 6.4 Sort by Ascending Cost or Weight

**When to use:**

When repeatedly choosing the cheapest or lightest available option is optimal.

Examples:

- Minimum Cost to Connect Ropes
- Huffman Coding

For repeated minimum extraction, a min-heap is often better than sorting once.

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();
```

## 6.5 Sort by Ratio

**When to use:**

When the objective depends on value per unit of a resource.

Example:

Fractional Knapsack.

\[
ratio = \frac{value}{weight}
\]

Choose the highest value/weight ratio first.

```java
Arrays.sort(items, (a, b) ->
    Double.compare(
        (double) b.value / b.weight,
        (double) a.value / a.weight
    )
);
```

**Important:** Ratio-based greedy is correct for Fractional Knapsack, but not generally for 0/1 Knapsack.

---

# 7. Common Greedy Patterns

Learn to recognize these patterns instead of memorizing individual problems.

## Pattern 1: Interval Scheduling

**Core idea:** Select or process intervals based on their start/end times.

Typical sorting:

- Start time ascending
- End time ascending

Problems:

- Activity Selection
- Maximum Meetings in One Room
- Non-overlapping Intervals
- Meeting Rooms
- Merge Intervals
- Minimum Number of Arrows to Burst Balloons

**Recognition signal:**

The problem contains start and end times, overlapping intervals, or scheduling constraints.

## Pattern 2: Two Pointers + Greedy

**Core idea:** Process elements from two ends or maintain two moving positions while making a locally optimal choice.

Examples:

- Assign Cookies
- Boats to Save People
- Container-related greedy variants

Example: Assign Cookies.

```text
Sort children greed factors.
Sort cookie sizes.

Use the smallest cookie that can satisfy
the current least-demanding child.
```

## Pattern 3: Sorting + Selection

**Core idea:** Sort candidates according to the objective and select valid candidates.

Examples:

- Maximum Units on a Truck
- Assign Cookies
- Minimum Number of Coins for canonical denominations
- Maximum Length of Pair Chain

## Pattern 4: Priority Queue / Heap Greedy

**Core idea:** Repeatedly extract the currently best available option.

Examples:

- Minimum Cost to Connect Ropes
- Huffman Coding
- IPO
- Reorganize String
- Task Scheduler

Typical Java code:

```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();

while (minHeap.size() > 1) {

    int first = minHeap.poll();
    int second = minHeap.poll();

    int combined = first + second;

    minHeap.offer(combined);
}
```

## Pattern 5: Greedy + Frequency Counting

**Core idea:** Use frequencies to determine the best next choice.

Examples:

- Reorganize String
- Task Scheduler
- Remove Duplicate Letters (more advanced monotonic greedy)

## Pattern 6: Greedy + Graphs

**Core idea:** Choose the minimum-cost or maximum-benefit edge while preserving required graph properties.

Examples:

- Kruskal's Algorithm
- Prim's Algorithm
- Minimum Spanning Tree

## Pattern 7: Greedy + Stack

**Core idea:** Remove previous choices when the current choice makes them suboptimal.

Examples:

- Remove K Digits
- Create Maximum Number
- Remove Duplicate Letters

Typical condition:

```java
while (!stack.isEmpty()
        && stack.peek() > current
        && removals > 0) {

    stack.pop();
    removals--;
}
```

This is often called monotonic stack + greedy.

## Pattern 8: Greedy + Binary Search

**Core idea:** Greedily check whether a candidate answer is feasible, then binary search the answer space.

Examples:

- Capacity to Ship Packages Within D Days
- Split Array Largest Sum
- Minimum Days to Make Bouquets

Here, greedy is usually used as a feasibility checker.

---

# 8. The Greedy Decision-Making Process

For every problem, follow this sequence.

```text
                  Read the problem
                         |
                         v
               Identify the objective
                  /              \
               Maximize         Minimize
                  \              /
                         |
                         v
             Identify available choices
                         |
                         v
            Find the locally best choice
                         |
                         v
              Is sorting required?
                  /           \
                Yes            No
                 |              |
           Sort candidates     Continue
                 |              |
                 +-------+------+
                         |
                         v
             Check choice feasibility
                         |
                  +------+------+
                  |             |
                Valid         Invalid
                  |             |
                Select         Skip
                  |             |
                  +------+------+
                         |
                         v
                Update the state
                         |
                         v
               Process next choice
                         |
                         v
                   Final answer
```

### Example: Activity Selection

```text
Objective:
Maximum number of activities.

Local choice:
Select the activity that finishes earliest.

Sorting:
Sort by end time.

Validity:
start >= lastSelectedEnd.

Action:
Select if valid.

State:
Update lastSelectedEnd.

Repeat.
```

---

# 9. How to Prove a Greedy Algorithm

This is what separates a correct greedy solution from a guess.

You should be able to explain why the local choice is safe.

There are three common proof techniques.

## 9.1 Exchange Argument

This is one of the most useful techniques for greedy problems.

Idea:

1. Assume an optimal solution exists.
2. Compare its first choice with your greedy choice.
3. If they differ, replace the optimal solution's choice with the greedy choice.
4. Show that the replacement does not make the solution worse.
5. Repeat for the remaining choices.

### Example: Activity Selection

Greedy choice:

Select the activity that finishes earliest.

Suppose an optimal solution selects activity X first, while greedy selects activity G.

Since G finishes earlier or at the same time:

\[
end(G) \leq end(X)
\]

Replace X with G.

The remaining activities that were compatible with X are also compatible with G because G finishes no later.

Therefore, the replacement does not reduce the number of selected activities.

So an optimal solution exists that starts with the greedy choice.

This justifies the greedy decision.

## 9.2 Staying Ahead Argument

Idea:

After every step, show that the greedy solution is at least as good as any competing solution according to some measurable property.

Example:

In activity selection, after selecting the same number of activities, greedy finishes no later than an alternative optimal selection.

This leaves at least as much time for future activities.

## 9.3 Cut Property

Commonly used in Minimum Spanning Tree algorithms.

The minimum-weight edge crossing a cut is safe to include in an MST, under the standard cut-property conditions.

Used in:

- Kruskal's Algorithm
- Prim's Algorithm

---

# 10. General Greedy Templates in Java

## Template 1: Sorting + Greedy Selection

```java
Arrays.sort(arr, comparator);

int answer = 0;

for (int[] item : arr) {

    if (isValid(item)) {

        // Select current item
        answer++;

        // Update state
        updateState(item);
    }
}

return answer;
```

Use when:

- Candidates can be sorted.
- Each candidate can be selected or rejected.
- Selection depends on the previously selected elements.

## Template 2: Sorting + Two Pointers

```java
Arrays.sort(arr);

int left = 0;
int right = arr.length - 1;

while (left <= right) {

    if (canCombine(arr[left], arr[right])) {

        // Use both elements
        left++;
        right--;

    } else {

        // Use the larger or more constrained element
        right--;
    }
}
```

Use when:

- Elements can be paired.
- Sorting reveals useful relationships.
- A two-ended choice can be justified.

## Template 3: Priority Queue Greedy

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();

for (int num : arr) {
    pq.offer(num);
}

while (pq.size() > 1) {

    int first = pq.poll();
    int second = pq.poll();

    int result = combine(first, second);

    pq.offer(result);
}
```

Use when:

- The smallest or largest element must be selected repeatedly.
- The candidate set changes after each operation.

For maximum extraction:

```java
PriorityQueue<Integer> maxHeap =
    new PriorityQueue<>(Collections.reverseOrder());
```

## Template 4: Greedy + Stack

```java
Deque<Integer> stack = new ArrayDeque<>();

for (int current : arr) {

    while (!stack.isEmpty()
            && shouldRemove(stack.peek(), current)) {

        stack.pop();
    }

    stack.push(current);
}
```

Use when:

- A current element can make previous choices suboptimal.
- Previous elements may need to be removed.
- The required order must be preserved.

## Template 5: Greedy + Feasibility Check

```java
int low = minimumPossible;
int high = maximumPossible;

while (low < high) {

    int mid = low + (high - low) / 2;

    if (isPossible(mid)) {
        high = mid;
    } else {
        low = mid + 1;
    }
}

return low;
```

Use when:

- You are searching for a minimum feasible or maximum feasible answer.
- Feasibility can be checked greedily.
- The feasibility condition is monotonic.

---

# 11. Important Greedy Problem Patterns

## 11.1 Activity Selection

**Problem:** Select maximum non-overlapping activities.

Greedy choice: Earliest finishing activity.

```java
Arrays.sort(activities,
    (a, b) -> Integer.compare(a[1], b[1]));

int count = 0;
int lastEnd = Integer.MIN_VALUE;

for (int[] activity : activities) {

    int start = activity[0];
    int end = activity[1];

    if (start >= lastEnd) {
        count++;
        lastEnd = end;
    }
}
```

Time: \(O(n \log n)\)

## 11.2 Non-overlapping Intervals

**Problem:** Remove the minimum number of intervals to eliminate overlaps.

Equivalent perspective:

Keep the maximum number of non-overlapping intervals.

Greedy choice: Keep the interval with the earliest end time.

```java
Arrays.sort(intervals,
    (a, b) -> Integer.compare(a[1], b[1]));

int removals = 0;
int lastEnd = Integer.MIN_VALUE;

for (int[] interval : intervals) {

    if (interval[0] < lastEnd) {
        removals++;
    } else {
        lastEnd = interval[1];
    }
}
```

Time: \(O(n \log n)\)

## 11.3 Fractional Knapsack

**Problem:** Maximize total value with a limited capacity. Fractions of items are allowed.

Greedy choice: Highest value/weight ratio.

```java
Arrays.sort(items, (a, b) ->
    Double.compare(
        (double) b.value / b.weight,
        (double) a.value / a.weight
    )
);

double totalValue = 0;
int capacity = W;

for (Item item : items) {

    if (item.weight <= capacity) {

        totalValue += item.value;
        capacity -= item.weight;

    } else {

        totalValue +=
            ((double) capacity / item.weight) * item.value;

        break;
    }
}
```

Time: \(O(n \log n)\)

Important: This greedy strategy does not solve general 0/1 Knapsack optimally.

## 11.4 Job Sequencing with Deadlines

**Problem:** Maximize profit by scheduling jobs before their deadlines, with each job taking one unit of time.

Greedy choice:

1. Sort jobs by descending profit.
2. Place each job in the latest available slot on or before its deadline.

The latest available slot preserves earlier slots for jobs with tighter deadlines.

```java
Arrays.sort(jobs,
    (a, b) -> Integer.compare(b.profit, a.profit));

int[] slots = new int[maxDeadline + 1];
Arrays.fill(slots, -1);

int totalProfit = 0;

for (Job job : jobs) {

    for (int slot = Math.min(job.deadline, maxDeadline);
         slot >= 1;
         slot--) {

        if (slots[slot] == -1) {

            slots[slot] = job.id;
            totalProfit += job.profit;
            break;
        }
    }
}
```

This simple implementation takes up to \(O(nD)\) after sorting, where D is the maximum deadline. Disjoint Set Union can optimize slot allocation.

## 11.5 Minimum Cost to Connect Ropes

**Problem:** Connect all ropes with minimum total cost. Connecting two ropes costs the sum of their lengths.

Greedy choice: Always combine the two smallest ropes.

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();

for (int rope : ropes) {
    pq.offer(rope);
}

int totalCost = 0;

while (pq.size() > 1) {

    int first = pq.poll();
    int second = pq.poll();

    int cost = first + second;

    totalCost += cost;

    pq.offer(cost);
}
```

Time: \(O(n \log n)\)

---

# 12. When Greedy Fails

A problem can look like greedy but still require DP or another approach.

## Example 1: Coin Change

Coins: `[1, 3, 4]`

Amount: `6`

Greedy:

```text
4 + 1 + 1 = 6
3 coins
```

Optimal:

```text
3 + 3 = 6
2 coins
```

Greedy fails.

## Example 2: 0/1 Knapsack

Items cannot be divided.

Greedy by value/weight ratio is not guaranteed to find the optimal combination.

Use Dynamic Programming for the general 0/1 Knapsack problem.

## Warning signs that simple greedy may fail

- A choice has a large impact on multiple future decisions.
- Choosing the locally best option can block a better combination.
- The best choice depends on the remaining capacity or state.
- You need to reconsider previous decisions.
- A locally optimal choice cannot be proven safe.

In such cases, investigate:

- Dynamic Programming
- Backtracking
- Binary Search on Answer
- Graph Algorithms
- Greedy with a more advanced data structure

---

# 13. Greedy vs Dynamic Programming

| Greedy | Dynamic Programming |
|---|---|
| Makes a locally optimal choice | Evaluates alternative states |
| Usually commits to a choice | Stores results of subproblems |
| Often simpler and faster | May require more time and memory |
| Requires greedy-choice property | Uses optimal substructure and overlapping subproblems |
| Does not generally reconsider choices | Combines results from multiple possible choices |

### How to decide?

Ask:

1. Can I make one choice that is provably safe?
2. Can I discard all other choices permanently?
3. Does the remaining problem become a smaller version of the original?
4. Can I prove that my choice preserves an optimal solution?

If yes, investigate greedy.

If the best result depends on comparing several possible choices at each state, investigate DP.

**Important:** These are clues, not strict rules. Some problems use greedy and DP together.

---

# 14. Common Greedy Mistakes

### Mistake 1: Sorting without understanding why

Wrong thinking:

"Greedy means sorting first."

Correct thinking:

"What property should I prioritize, and why?"

### Mistake 2: Choosing the largest element every time

The best choice depends on the objective.

Examples:

- Activity Selection → Earliest ending.
- Fractional Knapsack → Highest ratio.
- Rope Connection → Two smallest.
- Job Sequencing → Highest profit with deadline feasibility.

### Mistake 3: Assuming all interval problems use end-time sorting

| Problem | Typical approach |
|---|---|
| Activity Selection | Sort by end |
| Non-overlapping Intervals | Sort by end |
| Merge Intervals | Sort by start |
| Meeting Rooms | Sort by start |
| Minimum Arrows to Burst Balloons | Sort by end |
| Insert Interval | Process by start |

### Mistake 4: Ignoring edge cases

Always check:

- Empty input
- One element
- Duplicate values
- Equal start/end times
- Negative values
- Already sorted input
- Reverse-sorted input
- No valid selection
- Integer overflow

### Mistake 5: Not proving the choice

Just because a greedy solution passes a few examples does not make it correct.

Always try to justify the choice with an exchange argument or another correctness proof.

### Mistake 6: Integer overflow in comparators

Avoid:

```java
return a[1] - b[1];
```

Prefer:

```java
return Integer.compare(a[1], b[1]);
```

For ratios, avoid integer division:

```java
(double) a.value / a.weight
```

---

# 15. Problem-Solving Checklist

Use this checklist for every greedy problem.

## Step 1: Understand the objective

```text
What am I optimizing?

Maximum?
Minimum?
Profit?
Cost?
Number of selections?
Time?
Distance?
```

## Step 2: Identify the choices

```text
What decisions can I make?

Select or reject?
Pair elements?
Remove elements?
Schedule jobs?
Combine elements?
Move left or right?
```

## Step 3: Find the local best choice

```text
What should I prioritize?

Smallest?
Largest?
Earliest?
Latest?
Highest profit?
Lowest cost?
Highest ratio?
```

## Step 4: Decide the sorting/data structure

```text
Do I need sorting?

Do I need a min-heap?
Do I need a max-heap?
Do I need two pointers?
Do I need a stack?
```

## Step 5: Define the validity condition

```text
When can I accept the current choice?

What makes it invalid?

What condition allows me to skip it?
```

## Step 6: Define the state

```text
What information must I maintain?

Last selected end time?
Remaining capacity?
Current profit?
Available time slots?
Current minimum/maximum?
```

## Step 7: Prove the choice is safe

```text
Why does this choice not reduce the optimal answer?

Can I use an exchange argument?

Can I show that greedy stays ahead?
```

## Step 8: Dry run

Try:

- Normal example
- Edge case
- Counterexample to a possible incorrect greedy choice

## Step 9: Analyze complexity

```text
Sorting: O(n log n)
Single traversal: O(n)
Heap operation: O(log n)
Two-pointer traversal: O(n)
```

## Step 10: Implement and test

Write clean Java code and verify the boundary conditions.

---

# 16. Recommended Problem-Solving Roadmap

Learn greedy patterns in this order.

| Order | Pattern | Problems to practice |
|---|---|---|
| 1 | Basic Greedy | Assign Cookies, Lemonade Change |
| 2 | Sorting + Greedy | Maximum Units on a Truck, Minimum Coins |
| 3 | Interval Greedy | Activity Selection, Non-overlapping Intervals |
| 4 | Interval Processing | Merge Intervals, Insert Interval |
| 5 | Two Pointers + Greedy | Boats to Save People, Assign Cookies |
| 6 | Greedy + Heap | Connect Ropes, IPO |
| 7 | Deadline + Profit | Job Sequencing |
| 8 | Ratio Greedy | Fractional Knapsack |
| 9 | Greedy + Stack | Remove K Digits, Remove Duplicate Letters |
| 10 | Greedy + Graph | Kruskal, Prim |
| 11 | Greedy + Binary Search | Capacity to Ship Packages, Split Array Largest Sum |
| 12 | Advanced Greedy | Jump Game II, Candy, Gas Station |

---

# 17. Final Greedy Thinking Framework

Remember this sequence when solving any greedy problem:

```text
1. What am I optimizing?
          |
          v
2. What are my available choices?
          |
          v
3. What is the locally best choice?
          |
          v
4. Why is that choice safe?
          |
          v
5. Do I need sorting or a data structure?
          |
          v
6. What condition makes a choice valid?
          |
          v
7. Can I commit to the choice permanently?
          |
          v
8. What smaller problem remains?
          |
          v
9. Repeat until completion.
```

## The 5 Most Important Rules

1. **Identify the objective first:** Maximum, minimum, cost, profit, or count.
2. **Find the greedy choice:** Decide what should be prioritized at each step.
3. **Understand sorting:** Sort according to the objective, not by habit.
4. **Maintain the right state:** Track only what is necessary to make the next decision.
5. **Prove correctness:** Explain why a local choice leads to a globally optimal solution.

> The hard part of Greedy is not writing the loop. The hard part is identifying the correct choice and proving why it is safe.

