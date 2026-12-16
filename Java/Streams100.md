# Java 17 Stream API – 100 Coding Interview Questions with Answers

**Level:** Beginner to Advanced  
**Target experience:** 3–6 Years  
**Java Version:** Java 17  
**Focus:** Java Full Stack Developer Interviews (EPAM, Deloitte, Product-Based Companies)

---

## Table of Contents

1. Basic Stream Operations (1–10)
2. Intermediate Stream Operations (11–20)
3. String-Based Questions (21–30)
4. Character Frequency Questions (31–40)
5. Employee-Based Questions (41–55)
6. Advanced Grouping and Collectors (56–65)
7. FlatMap, Reduce and Optional (66–70)
8. Additional Number-Based Questions (71–80)
9. Additional String and Collection Questions (81–90)
10. Advanced Employee and Real-World Questions (91–100)

---

# Section 1: Basic Stream Operations (1–10)

Assume the following input:

```java
List<Integer> numbers = Arrays.asList(
    10, 20, 30, 40, 50, 10, 20
);
```

### 1. Find all even numbers

**Output:** `[10, 20, 30, 40, 50, 10, 20]`

```java
List<Integer> result = numbers.stream()
        .filter(n -> n % 2 == 0)
        .toList();
```

### 2. Find all odd numbers

```java
List<Integer> result = numbers.stream()
        .filter(n -> n % 2 != 0)
        .toList();
```

### 3. Find numbers greater than 25

```java
List<Integer> result = numbers.stream()
        .filter(n -> n > 25)
        .toList();
```

### 4. Convert all numbers into squares

```java
List<Integer> result = numbers.stream()
        .map(n -> n * n)
        .toList();
```

### 5. Find the sum of all numbers

```java
int sum = numbers.stream()
        .mapToInt(Integer::intValue)
        .sum();
```

### 6. Find the maximum number

```java
Optional<Integer> result = numbers.stream()
        .max(Integer::compareTo);
```

### 7. Find the minimum number

```java
Optional<Integer> result = numbers.stream()
        .min(Integer::compareTo);
```

### 8. Count numbers greater than 20

```java
long count = numbers.stream()
        .filter(n -> n > 20)
        .count();
```

### 9. Remove duplicate elements

```java
List<Integer> result = numbers.stream()
        .distinct()
        .toList();
```

### 10. Sort numbers in ascending and descending order

```java
List<Integer> ascending = numbers.stream()
        .sorted()
        .toList();

List<Integer> descending = numbers.stream()
        .sorted(Comparator.reverseOrder())
        .toList();
```

---

# Section 2: Intermediate Stream Operations (11–20)

### 11. Find the first element greater than 25

```java
Optional<Integer> result = numbers.stream()
        .filter(n -> n > 25)
        .findFirst();
```

### 12. Find any even number

```java
Optional<Integer> result = numbers.stream()
        .filter(n -> n % 2 == 0)
        .findAny();
```

### 13. Check whether all numbers are positive

```java
boolean result = numbers.stream()
        .allMatch(n -> n > 0);
```

### 14. Check whether any number is divisible by 3

```java
boolean result = numbers.stream()
        .anyMatch(n -> n % 3 == 0);
```

### 15. Check whether no number is negative

```java
boolean result = numbers.stream()
        .noneMatch(n -> n < 0);
```

### 16. Skip the first three elements

```java
List<Integer> result = numbers.stream()
        .skip(3)
        .toList();
```

### 17. Get the first three elements

```java
List<Integer> result = numbers.stream()
        .limit(3)
        .toList();
```

### 18. Find the second-highest distinct number

```java
Optional<Integer> result = numbers.stream()
        .distinct()
        .sorted(Comparator.reverseOrder())
        .skip(1)
        .findFirst();
```

### 19. Find the third-highest distinct number

```java
Optional<Integer> result = numbers.stream()
        .distinct()
        .sorted(Comparator.reverseOrder())
        .skip(2)
        .findFirst();
```

### 20. Find the top three highest distinct numbers

```java
List<Integer> result = numbers.stream()
        .distinct()
        .sorted(Comparator.reverseOrder())
        .limit(3)
        .toList();
```

---

# Section 3: String-Based Questions (21–30)

Input:

```java
List<String> names = Arrays.asList(
    "Naren", "Rahul", "Amit", "Naren",
    "John", "Anil", "Ravi"
);
```

### 21. Convert all names to uppercase

```java
List<String> result = names.stream()
        .map(String::toUpperCase)
        .toList();
```

### 22. Find names starting with A

```java
List<String> result = names.stream()
        .filter(s -> s.startsWith("A"))
        .toList();
```

### 23. Find names ending with l

```java
List<String> result = names.stream()
        .filter(s -> s.endsWith("l"))
        .toList();
```

### 24. Find names whose length is greater than 4

```java
List<String> result = names.stream()
        .filter(s -> s.length() > 4)
        .toList();
```

### 25. Sort names alphabetically

```java
List<String> result = names.stream()
        .sorted()
        .toList();
```

### 26. Find the longest name

```java
Optional<String> result = names.stream()
        .max(Comparator.comparingInt(String::length));
```

### 27. Find the shortest name

```java
Optional<String> result = names.stream()
        .min(Comparator.comparingInt(String::length));
```

### 28. Remove duplicate names

```java
List<String> result = names.stream()
        .distinct()
        .toList();
```

### 29. Join all names using commas

```java
String result = names.stream()
        .collect(Collectors.joining(", "));
```

### 30. Count names starting with A

```java
long count = names.stream()
        .filter(s -> s.startsWith("A"))
        .count();
```

---

# Section 4: Character Frequency Questions (31–40)

### 31. Count the frequency of each character

Input: `"banana"`

Output: `{b=1, a=3, n=2}`

```java
String input = "banana";

Map<Character, Long> result = input.chars()
        .mapToObj(c -> (char) c)
        .collect(Collectors.groupingBy(
                Function.identity(),
                LinkedHashMap::new,
                Collectors.counting()
        ));
```

### 32. Find duplicate characters

Input: `"programming"`

Output: `[r, g, m]`

```java
List<Character> result = input.chars()
        .mapToObj(c -> (char) c)
        .collect(Collectors.groupingBy(
                Function.identity(),
                LinkedHashMap::new,
                Collectors.counting()
        ))
        .entrySet()
        .stream()
        .filter(e -> e.getValue() > 1)
        .map(Map.Entry::getKey)
        .toList();
```

### 33. Find the first non-repeating character

Input: `"swiss"`

Output: `w`

```java
Optional<Character> result = input.chars()
        .mapToObj(c -> (char) c)
        .collect(Collectors.groupingBy(
                Function.identity(),
                LinkedHashMap::new,
                Collectors.counting()
        ))
        .entrySet()
        .stream()
        .filter(e -> e.getValue() == 1)
        .map(Map.Entry::getKey)
        .findFirst();
```

### 34. Find the first repeating character

Input: `"swiss"`

Output: `s`

```java
Set<Character> seen = new HashSet<>();

Optional<Character> result = input.chars()
        .mapToObj(c -> (char) c)
        .filter(c -> !seen.add(c))
        .findFirst();
```

### 35. Find the character with the highest frequency

Input: `"success"`

Output: `s = 3`

```java
Optional<Map.Entry<Character, Long>> result =
        input.chars()
        .mapToObj(c -> (char) c)
        .collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
        ))
        .entrySet()
        .stream()
        .max(Map.Entry.comparingByValue());
```

### 36. Find the character with the lowest frequency

```java
Optional<Map.Entry<Character, Long>> result =
        input.chars()
        .mapToObj(c -> (char) c)
        .collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
        ))
        .entrySet()
        .stream()
        .min(Map.Entry.comparingByValue());
```

### 37. Count vowels in a string

Input: `"programming"`

Output: `3`

```java
long count = input.toLowerCase()
        .chars()
        .filter(c -> "aeiou".indexOf(c) >= 0)
        .count();
```

### 38. Remove duplicate characters while maintaining order

Input: `"programming"`

Output: `"progamin"`

```java
String result = input.chars()
        .distinct()
        .mapToObj(c -> String.valueOf((char) c))
        .collect(Collectors.joining());
```

### 39. Find characters appearing exactly twice

```java
List<Character> result = input.chars()
        .mapToObj(c -> (char) c)
        .collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
        ))
        .entrySet()
        .stream()
        .filter(e -> e.getValue() == 2)
        .map(Map.Entry::getKey)
        .toList();
```

### 40. Check whether two strings are anagrams

Input: `"listen"`, `"silent"`

Output: `true`

```java
boolean result = s1.chars().sorted().boxed().toList()
        .equals(s2.chars().sorted().boxed().toList());
```

For case-insensitive comparison, convert both strings to lowercase first.

---

# Section 5: Employee-Based Real-World Questions (41–55)

Use this Employee class for the following questions.

```java
class Employee {

    private int id;
    private String name;
    private String department;
    private double salary;
    private int age;

    public Employee(int id, String name,
                    String department,
                    double salary, int age) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public int getAge() {
        return age;
    }
}
```

Assume `employees` is a `List<Employee>`.

### 41. Find employees earning more than 50,000

```java
List<Employee> result = employees.stream()
        .filter(e -> e.getSalary() > 50000)
        .toList();
```

### 42. Sort employees by salary ascending

```java
List<Employee> result = employees.stream()
        .sorted(Comparator.comparingDouble(
                Employee::getSalary))
        .toList();
```

### 43. Sort employees by salary descending

```java
List<Employee> result = employees.stream()
        .sorted(Comparator.comparingDouble(
                Employee::getSalary).reversed())
        .toList();
```

### 44. Find the highest-paid employee

```java
Optional<Employee> result = employees.stream()
        .max(Comparator.comparingDouble(
                Employee::getSalary));
```

### 45. Find the second-highest-paid employee

```java
Optional<Employee> result = employees.stream()
        .sorted(Comparator.comparingDouble(
                Employee::getSalary).reversed())
        .skip(1)
        .findFirst();
```

For the second-highest distinct salary:

```java
Optional<Double> result = employees.stream()
        .map(Employee::getSalary)
        .distinct()
        .sorted(Comparator.reverseOrder())
        .skip(1)
        .findFirst();
```

### 46. Find the highest-paid employee in each department

```java
Map<String, Optional<Employee>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.maxBy(
                        Comparator.comparingDouble(
                                Employee::getSalary))
        ));
```

### 47. Group employees by department

```java
Map<String, List<Employee>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment));
```

### 48. Count employees in each department

```java
Map<String, Long> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.counting()));
```

### 49. Calculate average salary

```java
double average = employees.stream()
        .mapToDouble(Employee::getSalary)
        .average()
        .orElse(0.0);
```

### 50. Calculate average salary department-wise

```java
Map<String, Double> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.averagingDouble(
                        Employee::getSalary)));
```

### 51. Calculate total salary department-wise

```java
Map<String, Double> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.summingDouble(
                        Employee::getSalary)));
```

### 52. Find employees older than 30 earning more than 60,000

```java
List<Employee> result = employees.stream()
        .filter(e -> e.getAge() > 30)
        .filter(e -> e.getSalary() > 60000)
        .toList();
```

### 53. Get only employee names

```java
List<String> result = employees.stream()
        .map(Employee::getName)
        .toList();
```

### 54. Convert employee list into Map using employee ID

```java
Map<Integer, Employee> result =
        employees.stream()
        .collect(Collectors.toMap(
                Employee::getId,
                Function.identity()));
```

Handle duplicate IDs:

```java
Map<Integer, Employee> result =
        employees.stream()
        .collect(Collectors.toMap(
                Employee::getId,
                Function.identity(),
                (existing, replacement) -> existing));
```

### 55. Increment every employee's salary by 20%

```java
List<Employee> result = employees.stream()
        .map(e -> new Employee(
                e.getId(),
                e.getName(),
                e.getDepartment(),
                e.getSalary() * 1.20,
                e.getAge()
        ))
        .toList();
```

This creates new Employee objects without modifying the original employees.

---

# Section 6: Advanced Grouping and Collectors (56–65)

### 56. Group employees by department and age

```java
Map<String, Map<Integer, List<Employee>>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.groupingBy(Employee::getAge)
        ));
```

### 57. Partition employees based on salary greater than 50,000

```java
Map<Boolean, List<Employee>> result =
        employees.stream()
        .collect(Collectors.partitioningBy(
                e -> e.getSalary() > 50000));
```

### 58. Find the highest-paid employee in each department without Optional

```java
Map<String, Employee> result =
        employees.stream()
        .collect(Collectors.toMap(
                Employee::getDepartment,
                Function.identity(),
                BinaryOperator.maxBy(
                        Comparator.comparingDouble(
                                Employee::getSalary))
        ));
```

### 59. Find the top three highest-paid employees

```java
List<Employee> result = employees.stream()
        .sorted(Comparator.comparingDouble(
                Employee::getSalary).reversed())
        .limit(3)
        .toList();
```

### 60. Find the second-highest-paid employee in each department

```java
Map<String, Optional<Employee>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        list -> list.stream()
                                .sorted(Comparator.comparingDouble(
                                        Employee::getSalary)
                                        .reversed())
                                .skip(1)
                                .findFirst()
                )
        ));
```

### 61. Count employees by department and gender

Assume Employee has a `gender` field and `getGender()`.

```java
Map<String, Map<String, Long>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.groupingBy(
                        Employee::getGender,
                        Collectors.counting()
                )
        ));
```

### 62. Get employee names department-wise as comma-separated strings

```java
Map<String, String> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.mapping(
                        Employee::getName,
                        Collectors.joining(", ")
                )
        ));
```

### 63. Find the department with the highest average salary

```java
Optional<Map.Entry<String, Double>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.averagingDouble(
                        Employee::getSalary)
        ))
        .entrySet()
        .stream()
        .max(Map.Entry.comparingByValue());
```

### 64. Find the department having the maximum number of employees

```java
Optional<Map.Entry<String, Long>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.counting()
        ))
        .entrySet()
        .stream()
        .max(Map.Entry.comparingByValue());
```

### 65. Get employee names with salary greater than 50,000, grouped by department

```java
Map<String, List<String>> result =
        employees.stream()
        .filter(e -> e.getSalary() > 50000)
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.mapping(
                        Employee::getName,
                        Collectors.toList()
                )
        ));
```

---

# Section 7: FlatMap, Reduce and Optional (66–70)

### 66. Flatten a list of lists

Input:

```java
List<List<Integer>> lists = List.of(
        List.of(1, 2, 3),
        List.of(4, 5),
        List.of(6, 7)
);
```

Output: `[1, 2, 3, 4, 5, 6, 7]`

```java
List<Integer> result = lists.stream()
        .flatMap(List::stream)
        .toList();
```

### 67. Find all unique skills from employees

Assume Employee has `List<String> skills` and `getSkills()`.

```java
List<String> result = employees.stream()
        .flatMap(e -> e.getSkills().stream())
        .distinct()
        .toList();
```

### 68. Calculate product of all numbers using reduce

Input: `[1, 2, 3, 4, 5]`

Output: `120`

```java
int result = numbers.stream()
        .reduce(1, (a, b) -> a * b);
```

### 69. Calculate total employee salary using reduce

```java
double totalSalary = employees.stream()
        .map(Employee::getSalary)
        .reduce(0.0, Double::sum);
```

### 70. Find the first employee whose name starts with N and salary is greater than 50,000

Return a default employee if not found.

```java
Employee result = employees.stream()
        .filter(e -> e.getName().startsWith("N"))
        .filter(e -> e.getSalary() > 50000)
        .findFirst()
        .orElse(new Employee(
                0, "Not Found", "N/A", 0, 0
        ));
```

---

# Section 8: Additional Number-Based Questions (71–80)

### 71. Find the second-smallest distinct number

Input: `[10, 5, 20, 5, 30, 2]`

Output: `5`

```java
Optional<Integer> result = numbers.stream()
        .distinct()
        .sorted()
        .skip(1)
        .findFirst();
```

### 72. Find the sum of even numbers

Input: `[1, 2, 3, 4, 5, 6]`

Output: `12`

```java
int result = numbers.stream()
        .filter(n -> n % 2 == 0)
        .mapToInt(Integer::intValue)
        .sum();
```

### 73. Find the sum of odd numbers

Output: `9`

```java
int result = numbers.stream()
        .filter(n -> n % 2 != 0)
        .mapToInt(Integer::intValue)
        .sum();
```

### 74. Find numbers starting with digit 1

Input: `[10, 15, 23, 100, 200, 145, 56]`

Output: `[10, 15, 100, 145]`

```java
List<Integer> result = numbers.stream()
        .filter(n -> String.valueOf(n).startsWith("1"))
        .toList();
```

### 75. Find numbers whose last digit is 5

Input: `[15, 25, 32, 45, 60]`

Output: `[15, 25, 45]`

```java
List<Integer> result = numbers.stream()
        .filter(n -> n % 10 == 5)
        .toList();
```

### 76. Find the average of even numbers

Input: `[1, 2, 3, 4, 5, 6]`

Output: `4.0`

```java
double result = numbers.stream()
        .filter(n -> n % 2 == 0)
        .mapToInt(Integer::intValue)
        .average()
        .orElse(0.0);
```

### 77. Separate positive, negative and zero numbers

Input: `[-2, 0, 5, -7, 8, 0]`

```java
Map<Boolean, List<Integer>> positiveAndNonPositive =
        numbers.stream()
        .collect(Collectors.partitioningBy(n -> n > 0));
```

For three groups:

```java
Map<String, List<Integer>> result = numbers.stream()
        .collect(Collectors.groupingBy(n ->
                n > 0 ? "Positive" :
                n < 0 ? "Negative" : "Zero"
        ));
```

### 78. Find the frequency of each number

Input: `[1, 2, 2, 3, 3, 3, 4]`

Output: `{1=1, 2=2, 3=3, 4=1}`

```java
Map<Integer, Long> result = numbers.stream()
        .collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
        ));
```

### 79. Find duplicate numbers

Input: `[1, 2, 2, 3, 3, 3, 4]`

Output: `[2, 3]`

```java
List<Integer> result = numbers.stream()
        .collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
        ))
        .entrySet()
        .stream()
        .filter(e -> e.getValue() > 1)
        .map(Map.Entry::getKey)
        .toList();
```

### 80. Find numbers that occur exactly once

Input: `[1, 2, 2, 3, 3, 4]`

Output: `[1, 4]`

```java
List<Integer> result = numbers.stream()
        .collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
        ))
        .entrySet()
        .stream()
        .filter(e -> e.getValue() == 1)
        .map(Map.Entry::getKey)
        .toList();
```

---

# Section 9: Additional String and Collection Questions (81–90)

### 81. Reverse every word in a list of strings

Input: `["Java", "Spring", "Angular"]`

Output: `["avaJ", "gnirpS", "ralugnA"]`

```java
List<String> result = names.stream()
        .map(s -> new StringBuilder(s).reverse().toString())
        .toList();
```

### 82. Find strings containing a particular substring

Input: `["Java Developer", "Angular Developer", "Spring Boot"]`

Find strings containing `"Developer"`.

```java
List<String> result = names.stream()
        .filter(s -> s.contains("Developer"))
        .toList();
```

### 83. Sort strings by length

```java
List<String> result = names.stream()
        .sorted(Comparator.comparingInt(String::length))
        .toList();
```

### 84. Sort strings by length in descending order

```java
List<String> result = names.stream()
        .sorted(Comparator.comparingInt(String::length)
                .reversed())
        .toList();
```

### 85. Find strings with duplicate values

Input: `["Java", "Python", "Java", "Angular", "Python"]`

Output: `[Java, Python]`

```java
List<String> result = names.stream()
        .collect(Collectors.groupingBy(
                Function.identity(),
                LinkedHashMap::new,
                Collectors.counting()
        ))
        .entrySet()
        .stream()
        .filter(e -> e.getValue() > 1)
        .map(Map.Entry::getKey)
        .toList();
```

### 86. Convert a sentence into individual words

Input: `"Java Spring Boot Angular"`

Output: `["Java", "Spring", "Boot", "Angular"]`

```java
List<String> result = Arrays.stream(input.split("\\s+"))
        .toList();
```

### 87. Find the frequency of each word in a sentence

Input: `"java spring java angular spring java"`

Output: `{java=3, spring=2, angular=1}`

```java
Map<String, Long> result =
        Arrays.stream(input.split("\\s+"))
        .collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
        ));
```

### 88. Find the longest word in a sentence

Input: `"Java developer builds applications"`

Output: `"applications"`

```java
Optional<String> result = Arrays.stream(input.split("\\s+"))
        .max(Comparator.comparingInt(String::length));
```

### 89. Find common elements between two lists

Input:

```java
List<Integer> list1 = List.of(1, 2, 3, 4, 5);
List<Integer> list2 = List.of(3, 4, 5, 6, 7);
```

Output: `[3, 4, 5]`

```java
Set<Integer> set = new HashSet<>(list2);

List<Integer> result = list1.stream()
        .filter(set::contains)
        .distinct()
        .toList();
```

### 90. Find elements present in the first list but not in the second

Input:

```java
List<Integer> list1 = List.of(1, 2, 3, 4, 5);
List<Integer> list2 = List.of(3, 4, 5);
```

Output: `[1, 2]`

```java
Set<Integer> set = new HashSet<>(list2);

List<Integer> result = list1.stream()
        .filter(n -> !set.contains(n))
        .toList();
```

---

# Section 10: Advanced Employee and Real-World Questions (91–100)

### 91. Find the top two highest-paid employees in each department

```java
Map<String, List<Employee>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        list -> list.stream()
                                .sorted(Comparator.comparingDouble(
                                        Employee::getSalary)
                                        .reversed())
                                .limit(2)
                                .toList()
                )
        ));
```

### 92. Find the total number of employees earning more than 50,000 in each department

```java
Map<String, Long> result =
        employees.stream()
        .filter(e -> e.getSalary() > 50000)
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.counting()
        ));
```

### 93. Find the youngest employee in each department

```java
Map<String, Optional<Employee>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.minBy(
                        Comparator.comparingInt(Employee::getAge)
                )
        ));
```

### 94. Find the oldest employee in each department

```java
Map<String, Optional<Employee>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.maxBy(
                        Comparator.comparingInt(Employee::getAge)
                )
        ));
```

### 95. Group employees by department and calculate total, average and maximum salary

```java
Map<String, DoubleSummaryStatistics> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.summarizingDouble(
                        Employee::getSalary)
        ));
```

Retrieve the statistics:

```java
result.forEach((department, stats) -> {
    System.out.println("Department: " + department);
    System.out.println("Total: " + stats.getSum());
    System.out.println("Average: " + stats.getAverage());
    System.out.println("Maximum: " + stats.getMax());
    System.out.println("Count: " + stats.getCount());
});
```

### 96. Find departments where average salary is greater than 60,000

```java
Map<String, Double> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.averagingDouble(
                        Employee::getSalary)
        ))
        .entrySet()
        .stream()
        .filter(e -> e.getValue() > 60000)
        .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue
        ));
```

### 97. Find employees having the same salary

```java
Map<Double, List<Employee>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getSalary
        ))
        .entrySet()
        .stream()
        .filter(e -> e.getValue().size() > 1)
        .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue
        ));
```

### 98. Find the highest-paid employee's name in each department

```java
Map<String, String> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.collectingAndThen(
                        Collectors.maxBy(
                                Comparator.comparingDouble(
                                        Employee::getSalary)
                        ),
                        optional -> optional
                                .map(Employee::getName)
                                .orElse("Not Found")
                )
        ));
```

### 99. Group employees by department and sort employees by salary descending

```java
Map<String, List<Employee>> result =
        employees.stream()
        .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        list -> list.stream()
                                .sorted(Comparator.comparingDouble(
                                        Employee::getSalary)
                                        .reversed())
                                .toList()
                )
        ));
```

### 100. Calculate salary increment based on department

**Requirement:**

- IT department → 20% increment.
- HR department → 10% increment.
- Finance department → 15% increment.
- Other departments → 5% increment.

```java
List<Employee> result = employees.stream()
        .map(e -> {
            double increment = switch (e.getDepartment()) {
                case "IT" -> 0.20;
                case "HR" -> 0.10;
                case "Finance" -> 0.15;
                default -> 0.05;
            };

            double updatedSalary =
                    e.getSalary() * (1 + increment);

            return new Employee(
                    e.getId(),
                    e.getName(),
                    e.getDepartment(),
                    updatedSalary,
                    e.getAge()
            );
        })
        .toList();
```

**Concepts tested:**

- `map()`
- Lambda expressions
- Switch expressions in Java 17
- Conditional business logic
- Object transformation

---

# Important Stream API Methods – Revision Table

| Method | Purpose |
|---|---|
| filter() | Filter elements |
| map() | Transform elements |
| flatMap() | Flatten nested streams |
| distinct() | Remove duplicates |
| sorted() | Sort elements |
| limit() | Restrict elements |
| skip() | Skip elements |
| reduce() | Aggregate into one result |
| collect() | Collect results |
| groupingBy() | Group elements |
| partitioningBy() | Split into true/false groups |
| mapping() | Transform downstream elements |
| counting() | Count elements |
| joining() | Join strings |
| summingInt() | Calculate sum |
| averagingDouble() | Calculate average |
| maxBy() | Find maximum |
| minBy() | Find minimum |
| collectingAndThen() | Apply a finishing transformation |
| summarizingDouble() | Calculate statistics |
| peek() | Inspect elements during processing |
| mapToInt() | Convert to IntStream |
| findFirst() | Find first element |
| findAny() | Find any element |
| allMatch() | Check all elements |
| anyMatch() | Check any element |
| noneMatch() | Check no elements |
| toList() | Collect into an unmodifiable list |

---

# Important Interview Questions – Stream API Concepts

### 1. What is Stream API?

Stream API was introduced in Java 8 to process collections of objects in a functional programming style.

It supports filtering, mapping, sorting, grouping and aggregation.

### 2. What are intermediate and terminal operations?

**Intermediate operations:**

- filter()
- map()
- sorted()
- distinct()
- flatMap()
- peek()

They return another stream and are generally lazy.

**Terminal operations:**

- collect()
- forEach()
- count()
- reduce()
- findFirst()
- max()
- min()

They trigger stream processing.

### 3. What is lazy evaluation?

Intermediate operations are not executed immediately. They execute when a terminal operation is invoked.

### 4. Can we reuse a Stream?

No. A Stream cannot be reused after a terminal operation.

### 5. Difference between map() and flatMap()?

- map() transforms one element into another.
- flatMap() transforms one element into a stream and flattens the resulting streams.

### 6. Difference between findFirst() and findAny()?

- findFirst() returns the first element according to encounter order.
- findAny() can return any element, particularly useful with parallel streams.

### 7. Difference between reduce() and collect()?

- reduce() combines values into a single result.
- collect() accumulates elements into a result container, such as a List, Map or String.

### 8. Difference between groupingBy() and partitioningBy()?

- groupingBy() groups elements based on a classification function.
- partitioningBy() splits elements into two Boolean groups.

### 9. Difference between orElse() and orElseGet()?

- orElse() evaluates the default argument eagerly.
- orElseGet() evaluates the supplier only when the Optional is empty.

### 10. Difference between Stream.toList() and Collectors.toList()?

- Stream.toList() returns an unmodifiable list.
- Collectors.toList() does not guarantee mutability or a particular implementation.

### 11. What is parallelStream()?

It processes elements using parallel execution, typically through the common ForkJoinPool.

It can improve performance for suitable workloads but is not automatically faster.

### 12. What is the difference between peek() and map()?

- peek() is mainly used for inspecting elements during pipeline execution.
- map() transforms elements.

### 13. What is the difference between map() and mapToInt()?

- map() generally returns a Stream of objects.
- mapToInt() returns an IntStream, which provides numeric operations such as sum(), average() and max().

### 14. What is the difference between sequential and parallel streams?

Sequential streams process elements sequentially in one execution flow. Parallel streams divide work across multiple execution threads.

### 15. Can we modify the source collection while processing a stream?

Avoid structural modification of the source during stream processing. It can lead to unpredictable results or ConcurrentModificationException.

---

# Recommended Interview Preparation Order

| Priority | Questions | Focus |
|---|---|---|
| Very High | 31–40 | Character frequency and grouping |
| Very High | 45–51 | Employee salary and department operations |
| Very High | 56–65 | Advanced Collectors |
| Very High | 66–70 | FlatMap, Reduce, Optional |
| Very High | 91–100 | Real-world employee scenarios |
| High | 71–80 | Number-based variations |
| High | 81–90 | Strings and collections |
| Medium | 1–30 | Fundamentals |

## Final Practice Checklist

- [ ] Solve all 100 questions without looking at answers.
- [ ] Understand groupingBy() with counting().
- [ ] Understand groupingBy() with mapping().
- [ ] Practise nested groupingBy().
- [ ] Practise groupingBy() with maxBy() and minBy().
- [ ] Understand flatMap() with nested lists.
- [ ] Practise duplicate keys in toMap().
- [ ] Understand reduce() with different identity values.
- [ ] Practise Optional and its methods.
- [ ] Practise sorting with multiple Comparator conditions.
- [ ] Practise parallelStream() and its limitations.
- [ ] Explain the time and space complexity of your solutions.

**Important:** Use this document as a coding workbook. Try solving each problem independently before checking its solution. For interviews, focus on explaining why you chose a particular Stream operation, not just writing the syntax.

**Target:** Complete 100 questions with a strong understanding of Java 17 Stream API before your next technical interview.