# Section 11: Java Stream API – Theory and Interview Questions

**Target:** 5-Year Java Developer Interviews  
**Java Version:** Java 17  
**Level:** Beginner to Advanced

These are phrased the way interviewers commonly ask them, including follow-up questions.

---

## A. Stream API Fundamentals (101–110)

### 101. What is Stream API in Java? Why do we need it?

**Answer:**

Stream API was introduced in Java 8 to process collections of data in a functional programming style.

It provides operations such as:
- Filtering
- Mapping
- Sorting
- Grouping
- Aggregation
- Reduction

**Without Streams:**

```java
List<Integer> result = new ArrayList<>();

for (Integer n : numbers) {
    if (n % 2 == 0) {
        result.add(n);
    }
}
```

**With Streams:**

```java
List<Integer> result = numbers.stream()
        .filter(n -> n % 2 == 0)
        .toList();
```

**Why use Streams?**

- Reduces boilerplate code.
- Improves readability for data-processing pipelines.
- Supports functional programming.
- Supports parallel processing.
- Provides reusable operations for collections and other data sources.

### 102. What is the difference between Collection and Stream?

| Collection | Stream |
|---|---|
| Stores data | Processes data |
| Can be reused | Cannot be reused after consumption |
| Eagerly maintains elements | Intermediate operations are lazy |
| Supports adding/removing elements | Does not directly modify source |
| Can access elements repeatedly | Processes elements through a pipeline |

**Interviewer follow-up:** Does Stream store data?

No. A Stream does not store elements. It processes elements from a source such as a Collection, array or I/O channel.

### 103. What are the different ways to create a Stream?

**From a Collection:**

```java
List<Integer> list = List.of(1, 2, 3);

Stream<Integer> stream = list.stream();
```

**From an Array:**

```java
Integer[] arr = {1, 2, 3};

Stream<Integer> stream = Arrays.stream(arr);
```

**Using Stream.of():**

```java
Stream<Integer> stream = Stream.of(1, 2, 3);
```

**Using Stream.iterate():**

```java
Stream<Integer> stream = Stream.iterate(
        1, n -> n + 1
).limit(5);
```

Output: `[1, 2, 3, 4, 5]`

**Using Stream.generate():**

```java
Stream<Double> stream = Stream.generate(
        Math::random
).limit(5);
```

### 104. What are intermediate and terminal operations?

**Intermediate operations:**

Return another Stream and are generally lazy.

Examples:

```java
filter()
map()
flatMap()
distinct()
sorted()
limit()
skip()
peek()
```

**Terminal operations:**

Trigger processing and produce a result or side effect.

Examples:

```java
collect()
toList()
forEach()
count()
reduce()
findFirst()
findAny()
min()
max()
```

### 105. What is lazy evaluation in Stream API?

Intermediate operations are not executed immediately.

Example:

```java
Stream<Integer> stream = numbers.stream()
        .filter(n -> {
            System.out.println(n);
            return n > 10;
        });
```

Nothing is printed until a terminal operation is called.

```java
stream.toList();
```

Now the filtering operation executes.

### 106. Can we reuse a Stream?

No. A Stream can be consumed only once.

```java
Stream<Integer> stream = numbers.stream();

stream.count();

// Invalid: stream has already been consumed.
stream.toList();
```

This causes:

```text
IllegalStateException:
stream has already been operated upon or closed
```

**Interviewer follow-up:** How can we process the same collection multiple times?

Create a new Stream from the source collection each time.

```java
long count = numbers.stream().count();

List<Integer> result = numbers.stream()
        .filter(n -> n > 10)
        .toList();
```

### 107. Does Stream API modify the original collection?

No. Stream operations generally produce results without modifying the source collection.

```java
List<Integer> numbers = List.of(1, 2, 3);

List<Integer> result = numbers.stream()
        .map(n -> n * 2)
        .toList();
```

Original:

```text
[1, 2, 3]
```

Result:

```text
[2, 4, 6]
```

### 108. What is a Stream pipeline?

A Stream pipeline consists of three stages:

1. Source – Collection, Array, etc.
2. Intermediate operations – filter(), map(), sorted().
3. Terminal operation – collect(), count(), reduce().

Example:

```java
List<Integer> result = numbers.stream()
        .filter(n -> n > 10)
        .map(n -> n * 2)
        .sorted()
        .toList();
```

### 109. What is the difference between sequential and parallel streams?

**Sequential Stream:**

```java
numbers.stream()
        .filter(n -> n > 10)
        .toList();
```

Processes elements sequentially.

**Parallel Stream:**

```java
numbers.parallelStream()
        .filter(n -> n > 10)
        .toList();
```

Allows processing across multiple threads.

Parallel streams generally use the common ForkJoinPool.

### 110. Is Stream API part of Java 8 or Java 17?

Stream API was introduced in Java 8.

Java 17 includes additional Stream-related features introduced in subsequent Java versions, including:

- `Stream.toList()` – Java 16.
- `mapMulti()` – Java 16.
- `takeWhile()` and `dropWhile()` – Java 9.
- `ofNullable()` – Java 9.

---

## B. map(), filter(), flatMap() and Transformation (111–120)

### 111. What is the difference between map() and filter()?

**map():** Transforms each element.

```java
List<Integer> result = numbers.stream()
        .map(n -> n * 2)
        .toList();
```

**filter():** Selects elements based on a condition.

```java
List<Integer> result = numbers.stream()
        .filter(n -> n > 10)
        .toList();
```

### 112. What is the difference between map() and flatMap()?

**map():** One input element produces one output element.

```java
List<String> names = List.of("Java", "Spring");

List<Integer> result = names.stream()
        .map(String::length)
        .toList();
```

Output:

```text
[4, 6]
```

**flatMap():** One input element can produce multiple output elements, which are flattened into a single Stream.

```java
List<List<Integer>> lists = List.of(
        List.of(1, 2),
        List.of(3, 4)
);

List<Integer> result = lists.stream()
        .flatMap(List::stream)
        .toList();
```

Output:

```text
[1, 2, 3, 4]
```

### 113. Can we use multiple filter() operations in one Stream?

Yes.

```java
List<Employee> result = employees.stream()
        .filter(e -> e.getAge() > 25)
        .filter(e -> e.getSalary() > 50000)
        .toList();
```

You can also combine the conditions:

```java
List<Employee> result = employees.stream()
        .filter(e -> e.getAge() > 25 &&
                     e.getSalary() > 50000)
        .toList();
```

### 114. What happens if map() returns null?

The resulting Stream can contain null elements.

Example:

```java
List<String> result = names.stream()
        .map(s -> s.equals("Java") ? null : s)
        .toList();
```

If you want to eliminate nulls:

```java
List<String> result = names.stream()
        .map(s -> s.equals("Java") ? null : s)
        .filter(Objects::nonNull)
        .toList();
```

### 115. What is the difference between map() and mapToInt()?

`map()` produces an object Stream.

```java
Stream<Integer> result = numbers.stream()
        .map(n -> n * 2);
```

`mapToInt()` produces a primitive `IntStream`.

```java
IntStream result = numbers.stream()
        .mapToInt(Integer::intValue);
```

Primitive streams provide operations such as:

```java
sum()
average()
min()
max()
```

### 116. What are IntStream, LongStream and DoubleStream?

They are specialized Stream types for primitive values.

```java
int sum = numbers.stream()
        .mapToInt(Integer::intValue)
        .sum();
```

```java
long count = LongStream.rangeClosed(1, 100)
        .count();
```

```java
double average = DoubleStream.of(10, 20, 30)
        .average()
        .orElse(0);
```

They help avoid unnecessary boxing and unboxing.

### 117. What is the difference between peek() and forEach()?

**peek():**

An intermediate operation, primarily used for debugging or inspecting elements.

```java
List<Integer> result = numbers.stream()
        .peek(System.out::println)
        .filter(n -> n > 10)
        .toList();
```

**forEach():**

A terminal operation used to perform an action on elements.

```java
numbers.stream()
        .forEach(System.out::println);
```

### 118. What is the difference between limit() and skip()?

```java
numbers.stream()
        .limit(3)
        .toList();
```

Takes the first three elements.

```java
numbers.stream()
        .skip(3)
        .toList();
```

Skips the first three elements.

### 119. What are takeWhile() and dropWhile()?

Introduced in Java 9.

**takeWhile():** Takes elements while the condition remains true.

```java
List<Integer> result = Stream.of(2, 4, 6, 7, 8)
        .takeWhile(n -> n % 2 == 0)
        .toList();
```

Output:

```text
[2, 4, 6]
```

**dropWhile():** Drops elements while the condition remains true.

```java
List<Integer> result = Stream.of(2, 4, 6, 7, 8)
        .dropWhile(n -> n % 2 == 0)
        .toList();
```

Output:

```text
[7, 8]
```

### 120. What is mapMulti() in Java?

Introduced in Java 16.

It provides another way to transform one element into zero or more elements, without explicitly creating a nested Stream for every input.

```java
List<Integer> result = Stream.of(1, 2, 3)
        .<Integer>mapMulti((n, consumer) -> {
            consumer.accept(n);
            consumer.accept(n * 10);
        })
        .toList();
```

Output:

```text
[1, 10, 2, 20, 3, 30]
```

---

## C. Collectors and Grouping (121–135)

### 121. What is the difference between collect() and reduce()?

**collect():**

Used to accumulate elements into mutable result containers.

```java
List<Integer> result = numbers.stream()
        .filter(n -> n > 10)
        .collect(Collectors.toList());
```

**reduce():**

Used to combine elements into a single result.

```java
int sum = numbers.stream()
        .reduce(0, Integer::sum);
```

### 122. What is Collectors.groupingBy()?

It groups Stream elements based on a classification function.

```java
Map<String, List<Employee>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment
        ));
```

### 123. What is Collectors.partitioningBy()?

It divides elements into two groups based on a Boolean condition.

```java
Map<Boolean, List<Integer>> result =
        numbers.stream()
        .collect(Collectors.partitioningBy(
                n -> n % 2 == 0
        ));
```

### 124. Difference between groupingBy() and partitioningBy()?

| groupingBy() | partitioningBy() |
|---|---|
| Groups using a classifier | Divides using a predicate |
| Can have multiple groups | Always has true and false groups |
| Returns Map<K, List<T>> by default | Returns Map<Boolean, List<T>> |

### 125. What is Collectors.mapping()?

It transforms elements before collecting them.

Example: Get employee names department-wise.

```java
Map<String, List<String>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.mapping(
                        Employee::getName,
                        Collectors.toList()
                )
        ));
```

### 126. What is Collectors.counting()?

It counts the elements in a Stream or downstream group.

```java
Map<String, Long> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.counting()
        ));
```

### 127. What is Collectors.joining()?

It joins strings into one String.

```java
String result = names.stream()
        .collect(Collectors.joining(", "));
```

You can provide a delimiter, prefix and suffix:

```java
String result = names.stream()
        .collect(Collectors.joining(
                ", ", "[", "]"
        ));
```

### 128. What is Collectors.toMap()?

It converts Stream elements into a Map.

```java
Map<Integer, String> result =
        employees.stream()
        .collect(Collectors.toMap(
                Employee::getId,
                Employee::getName
        ));
```

### 129. What happens if duplicate keys exist in toMap()?

Without a merge function, it throws `IllegalStateException`.

Handle duplicates:

```java
Map<Integer, Employee> result =
        employees.stream()
        .collect(Collectors.toMap(
                Employee::getId,
                Function.identity(),
                (oldValue, newValue) -> oldValue
        ));
```

### 130. What is Collectors.collectingAndThen()?

It applies a finishing transformation after collecting.

Example: Collect elements into an unmodifiable List.

```java
List<Integer> result = numbers.stream()
        .collect(Collectors.collectingAndThen(
                Collectors.toList(),
                Collections::unmodifiableList
        ));
```

### 131. What is Collectors.summarizingDouble()?

It calculates multiple statistics together.

```java
DoubleSummaryStatistics stats =
        employees.stream()
        .collect(Collectors.summarizingDouble(
                Employee::getSalary
        ));
```

Available methods:

```java
stats.getCount();
stats.getSum();
stats.getAverage();
stats.getMin();
stats.getMax();
```

### 132. What is Collectors.averagingDouble()?

It calculates the average of numeric values.

```java
double average = employees.stream()
        .collect(Collectors.averagingDouble(
                Employee::getSalary
        ));
```

### 133. What is Collectors.summingDouble()?

It calculates the sum of double values.

```java
double total = employees.stream()
        .collect(Collectors.summingDouble(
                Employee::getSalary
        ));
```

### 134. Can we use multiple groupingBy() operations?

Yes. Nested grouping is supported.

```java
Map<String, Map<Integer, List<Employee>>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.groupingBy(
                        Employee::getAge
                )
        ));
```

### 135. What is the difference between max() and maxBy()?

`Stream.max()` is a terminal operation that returns an Optional.

```java
Optional<Integer> max = numbers.stream()
        .max(Integer::compareTo);
```

`Collectors.maxBy()` is a downstream collector, often used with groupingBy().

```java
Map<String, Optional<Employee>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.maxBy(
                        Comparator.comparingDouble(
                                Employee::getSalary
                        )
                )
        ));
```

---

## D. Optional and Null Handling (136–145)

### 136. What is Optional in Java?

Optional is a container object that may or may not contain a non-null value.

It helps represent potentially missing values and makes absence explicit.

```java
Optional<String> name = Optional.of("Naren");
```

### 137. What is the difference between Optional.of(), ofNullable() and empty()?

```java
Optional.of("Java");
```

Creates an Optional containing a non-null value. Throws NullPointerException for null.

```java
Optional.ofNullable(null);
```

Creates an empty Optional when the value is null.

```java
Optional.empty();
```

Creates an empty Optional explicitly.

### 138. What is the difference between orElse(), orElseGet() and orElseThrow()?

```java
String result = optional.orElse("Default");
```

Returns the default value if empty.

```java
String result = optional.orElseGet(
        () -> "Default"
);
```

Evaluates the supplier only when empty.

```java
String result = optional.orElseThrow(
        () -> new RuntimeException("Not found")
);
```

Throws an exception when empty.

### 139. How do you avoid NullPointerException in Stream API?

Use filtering and null-safe operations.

```java
List<String> result = names.stream()
        .filter(Objects::nonNull)
        .map(String::toUpperCase)
        .toList();
```

For a nullable list:

```java
List<String> result = Optional.ofNullable(names)
        .orElse(Collections.emptyList())
        .stream()
        .toList();
```

### 140. What is Optional.map()?

It transforms a value if present.

```java
Optional<String> name = Optional.of("naren");

Optional<String> result = name.map(
        String::toUpperCase
);
```

### 141. What is Optional.flatMap()?

It avoids nested Optional objects when the mapping function already returns an Optional.

```java
Optional<String> result = Optional.of("Java")
        .flatMap(s -> Optional.of(s.toUpperCase()));
```

### 142. Difference between Stream.findFirst() and findAny()?

Both return Optional.

`findFirst()` respects encounter order.

`findAny()` does not guarantee which matching element is returned, especially in parallel processing.

### 143. What happens when findFirst() is called on an empty Stream?

It returns `Optional.empty()`.

```java
Optional<Integer> result = Stream.<Integer>empty()
        .findFirst();
```

### 144. Can Optional contain null?

No. `Optional.of(null)` throws NullPointerException.

`Optional.ofNullable(null)` returns an empty Optional.

### 145. Can we use Optional as a method return type?

Yes. It is commonly used when a method may not find a result.

```java
public Optional<Employee> findEmployee(int id) {
    return employees.stream()
            .filter(e -> e.getId() == id)
            .findFirst();
}
```

---

## E. Sorting, Comparators and Reduction (146–155)

### 146. How do you sort objects using Stream API?

```java
List<Employee> result = employees.stream()
        .sorted(Comparator.comparing(
                Employee::getName
        ))
        .toList();
```

### 147. How do you sort using multiple fields?

Sort by department, then salary descending.

```java
List<Employee> result = employees.stream()
        .sorted(
                Comparator.comparing(Employee::getDepartment)
                .thenComparing(
                        Comparator.comparingDouble(
                                Employee::getSalary
                        ).reversed()
                )
        )
        .toList();
```

### 148. What is Comparator.comparing()?

It creates a Comparator based on a key extracted from an object.

```java
Comparator<Employee> comparator =
        Comparator.comparing(Employee::getName);
```

### 149. What is thenComparing()?

It adds a secondary sorting condition.

```java
Comparator<Employee> comparator =
        Comparator.comparing(Employee::getDepartment)
        .thenComparing(Employee::getName);
```

### 150. What is reversed()?

It reverses the ordering of a Comparator.

```java
employees.stream()
        .sorted(
                Comparator.comparingDouble(
                        Employee::getSalary
                ).reversed()
        )
        .toList();
```

### 151. What is reduce()?

It combines elements into a single result using an accumulation function.

```java
int sum = numbers.stream()
        .reduce(0, Integer::sum);
```

### 152. What are the three overloaded forms of reduce()?

**First form:**

```java
Optional<Integer> result = numbers.stream()
        .reduce(Integer::sum);
```

**Second form:**

```java
int result = numbers.stream()
        .reduce(0, Integer::sum);
```

**Third form:**

```java
int result = numbers.stream()
        .reduce(
                0,
                (a, b) -> a + b,
                Integer::sum
        );
```

The third form accepts an identity, accumulator and combiner. The combiner is important for parallel reduction.

### 153. What is the identity value in reduce()?

It is the initial value used in reduction.

Examples:

- Sum: `0`
- Product: `1`
- String concatenation: `""`

The identity must be compatible with the accumulator operation.

### 154. Can reduce() be used to find the maximum number?

Yes.

```java
Optional<Integer> max = numbers.stream()
        .reduce(Integer::max);
```

Alternatively, use `max()` directly.

### 155. Why should reduce() operations be associative and stateless?

Associative operations produce consistent results regardless of how elements are grouped.

For parallel reduction, this is especially important because partial results are combined in different orders.

Avoid stateful or side-effecting accumulator functions.

---

## F. Parallel Streams and Performance (156–165)

### 156. What is a Parallel Stream?

A Parallel Stream divides processing into multiple tasks that can execute on multiple threads.

```java
numbers.parallelStream()
        .filter(n -> n > 10)
        .toList();
```

### 157. How does a Parallel Stream work internally?

It commonly uses:

1. Spliterator to divide the source.
2. ForkJoin framework to execute tasks.
3. Multiple worker threads.
4. Combination of partial results.

### 158. What is ForkJoinPool?

ForkJoinPool is a framework for executing tasks that can be divided into smaller subtasks.

Parallel Streams normally use the common ForkJoinPool.

### 159. Is parallelStream() always faster than stream()?

No.

Parallel processing has overhead:

- Task creation.
- Thread scheduling.
- Splitting and combining results.
- Synchronization where required.

For small datasets or inexpensive operations, sequential processing may be faster.

### 160. Can parallel streams change the order of elements?

Some operations preserve encounter order, but processing order is not guaranteed.

For example:

```java
numbers.parallelStream()
        .forEach(System.out::println);
```

Output order may differ.

Use `forEachOrdered()` when encounter-order processing is required:

```java
numbers.parallelStream()
        .forEachOrdered(System.out::println);
```

### 161. Is parallelStream() thread-safe?

Not automatically.

Avoid modifying shared mutable state.

Unsafe example:

```java
List<Integer> result = new ArrayList<>();

numbers.parallelStream()
        .forEach(result::add);
```

Safer:

```java
List<Integer> result = numbers.parallelStream()
        .filter(n -> n > 10)
        .toList();
```

### 162. Can we use synchronized collections with parallel streams?

Yes, but synchronization can reduce performance. Prefer proper collectors and avoid shared mutable state.

### 163. What is a Spliterator?

Spliterator means Splittable Iterator.

It supports traversing and splitting elements for sequential and parallel processing.

Important methods:

```java
tryAdvance()
forEachRemaining()
trySplit()
estimateSize()
characteristics()
```

### 164. What is short-circuiting in Stream API?

A short-circuiting operation can complete without processing every element.

Examples:

- findFirst()
- findAny()
- anyMatch()
- allMatch()
- noneMatch()
- limit()

### 165. What is the difference between sequential and parallel performance?

It depends on:

- Dataset size.
- CPU cores.
- Cost of each operation.
- Splitting efficiency.
- Combining overhead.
- Shared-state contention.

Always benchmark using realistic workloads.

---

## G. Advanced and Tricky Interview Questions (166–180)

### 166. What happens when an intermediate operation is not followed by a terminal operation?

The intermediate operation is not executed because Stream processing is lazy.

### 167. Can we call sorted() without a terminal operation?

Yes, but the sorting will not execute until a terminal operation triggers the pipeline.

### 168. What is a stateless intermediate operation?

An operation whose result for an element does not depend on other elements or previously processed elements.

Examples:

- filter()
- map()

### 169. What is a stateful intermediate operation?

An operation that may need information about multiple elements.

Examples:

- sorted()
- distinct()

### 170. Can we use a Stream on an empty collection?

Yes.

```java
List<Integer> result = Collections.<Integer>emptyList()
        .stream()
        .filter(n -> n > 10)
        .toList();
```

It returns an empty List.

### 171. What happens if we call get() on an empty Optional?

It throws `NoSuchElementException`.

Prefer `orElse()`, `orElseGet()` or `orElseThrow()`.

### 172. Can we use break or continue inside a Stream?

No, not like a traditional loop.

Use filter(), limit(), takeWhile() or other suitable operations.

### 173. What is the difference between forEach() and forEachOrdered()?

- `forEach()` does not guarantee encounter order in parallel streams.
- `forEachOrdered()` respects encounter order when one exists.

### 174. What happens if a Stream operation throws an exception?

The exception propagates to the caller unless handled inside the pipeline.

Streams do not automatically recover from exceptions.

### 175. Can we handle checked exceptions directly in a Stream lambda?

Not directly when the functional interface does not declare the checked exception.

You generally need to handle or wrap the exception inside the lambda.

### 176. What is Stream.ofNullable()?

Introduced in Java 9.

It returns an empty Stream for null or a single-element Stream for a non-null value.

```java
List<String> result = Stream.ofNullable("Java")
        .toList();
```

For null:

```java
List<String> result = Stream.ofNullable(null)
        .toList();
```

### 177. What is the difference between Stream.of() and Arrays.stream()?

Both can create Streams from arrays or values.

```java
Stream<Integer> s1 = Stream.of(1, 2, 3);

Integer[] arr = {1, 2, 3};

Stream<Integer> s2 = Arrays.stream(arr);
```

For primitive arrays, `Arrays.stream(intArray)` produces an `IntStream`.

### 178. What is the difference between toList() and Collectors.toList()?

```java
List<Integer> a = numbers.stream().toList();
```

Returns an unmodifiable List.

```java
List<Integer> b = numbers.stream()
        .collect(Collectors.toList());
```

The collector does not guarantee a particular list implementation or mutability.

### 179. What is the difference between Stream and parallelStream in terms of thread execution?

Sequential Stream normally executes in the calling thread.

Parallel Stream generally uses multiple worker threads from the common ForkJoinPool.

### 180. How do you improve Stream API performance?

- Avoid unnecessary intermediate operations.
- Use primitive streams for primitive numeric processing.
- Avoid sorting if sorting is not required.
- Avoid unnecessary boxing and unboxing.
- Use appropriate data structures.
- Avoid expensive operations inside repeated pipeline stages.
- Avoid shared mutable state.
- Use parallel streams only after measuring performance.

---

# Section 12: Scenario-Based Stream Interview Questions

These are useful when the interviewer asks you to explain the output, identify a bug or suggest an optimization.

### Scenario 1: What will happen in this code?

```java
Stream<Integer> stream = Stream.of(1, 2, 3);

stream.forEach(System.out::println);

stream.count();
```

**Answer:** It throws IllegalStateException because the Stream was already consumed by forEach().

### Scenario 2: Why is nothing printed?

```java
Stream.of(1, 2, 3)
        .filter(n -> {
            System.out.println(n);
            return n > 1;
        });
```

**Answer:** There is no terminal operation. Intermediate operations are lazy.

### Scenario 3: What is the output?

```java
List<Integer> result = Stream.of(1, 2, 3, 4, 5)
        .filter(n -> n > 2)
        .map(n -> n * 2)
        .limit(2)
        .toList();
```

**Output:**

```text
[6, 8]
```

### Scenario 4: Why does this code throw an exception?

```java
List<Integer> result = numbers.stream()
        .collect(Collectors.toMap(
                n -> n,
                n -> n
        ));
```

**Answer:** It throws IllegalStateException if the source contains duplicate keys.

Use a merge function to handle duplicates.

### Scenario 5: What is the issue with this code?

```java
List<Integer> result = new ArrayList<>();

numbers.parallelStream()
        .forEach(result::add);
```

**Answer:** ArrayList is not thread-safe for concurrent modifications. Use a collector instead.

### Scenario 6: What is the output?

```java
List<Integer> result = Stream.of(1, 2, 3, 4)
        .peek(System.out::println)
        .count();
```

**Answer:** The count is 4. Do not rely on peek() being executed for every element: stream implementations may optimize away traversal for operations whose result can be determined directly from the source size.

### Scenario 7: How do you find the first employee with a salary greater than 1 lakh?

```java
Optional<Employee> result = employees.stream()
        .filter(e -> e.getSalary() > 100000)
        .findFirst();
```

### Scenario 8: How do you find the maximum salary without using max()?

```java
Optional<Double> result = employees.stream()
        .map(Employee::getSalary)
        .reduce(Double::max);
```

### Scenario 9: How do you group employees and return only department names?

```java
Set<String> result = employees.stream()
        .map(Employee::getDepartment)
        .collect(Collectors.toSet());
```

### Scenario 10: How do you get a list of unique employee departments in sorted order?

```java
List<String> result = employees.stream()
        .map(Employee::getDepartment)
        .distinct()
        .sorted()
        .toList();
```

---

# Final Java Stream API Interview Checklist

| Topic | Priority |
|---|---|
| Stream fundamentals | High |
| Intermediate and terminal operations | Very High |
| Lazy evaluation | Very High |
| map() vs flatMap() | Very High |
| filter() | Very High |
| reduce() vs collect() | Very High |
| groupingBy() | Very High |
| partitioningBy() | High |
| Collectors.mapping() | High |
| Collectors.toMap() | Very High |
| Optional | High |
| Comparator and sorting | Very High |
| Parallel streams | High |
| Spliterator and ForkJoinPool | Medium |
| Java 9–17 Stream additions | Medium |
| Stream performance and optimization | High |
| Exception handling | Medium |
| Scenario-based output questions | Very High |

## Overall Preparation Target

- **100 coding questions:** Hands-on programming practice.
- **80 theory questions:** Conceptual interview preparation.
- **10 scenario questions:** Tricky follow-up practice.

**Total: 190 Stream API practice questions.**

For a 5-year Java Full Stack Developer interview, be prepared to write the code, explain the execution flow, discuss time and space complexity where relevant, and justify why you selected a particular Stream operation.