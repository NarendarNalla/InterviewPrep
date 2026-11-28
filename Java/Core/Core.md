
# Core Java — Complete Notes

**Target:** Java 17 | Java Full Stack Developer | Interview Preparation  
**Scope:** Core Java fundamentals, OOP, language features, JVM basics, and supporting concepts  
**Excluded:** Collections Framework, Streams, Multithreading, and Exception Handling

---

## Table of Contents

1. [Java Overview](#1-java-overview)
2. [JDK, JRE, and JVM](#2-jdk-jre-and-jvm)
3. [Java Program Execution](#3-java-program-execution)
4. [Variables and Data Types](#4-variables-and-data-types)
5. [Type Conversion and Casting](#5-type-conversion-and-casting)
6. [Operators](#6-operators)
7. [Control Flow](#7-control-flow)
8. [Methods](#8-methods)
9. [Arrays](#9-arrays)
10. [Object-Oriented Programming](#10-object-oriented-programming)
11. [Classes and Objects](#11-classes-and-objects)
12. [Encapsulation](#12-encapsulation)
13. [Inheritance](#13-inheritance)
14. [Polymorphism](#14-polymorphism)
15. [Abstraction](#15-abstraction)
16. [Interfaces](#16-interfaces)
17. [Constructors and Initialization](#17-constructors-and-initialization)
18. [`this` and `super`](#18-this-and-super)
19. [Access Modifiers](#19-access-modifiers)
20. [Static Members](#20-static-members)
21. [Final Keyword](#21-final-keyword)
22. [Object Class Methods](#22-object-class-methods)
23. [Equality and Object Comparison](#23-equality-and-object-comparison)
24. [Strings](#24-strings)
25. [StringBuilder and StringBuffer](#25-stringbuilder-and-stringbuffer)
26. [Wrapper Classes and Boxing](#26-wrapper-classes-and-boxing)
27. [Enums](#27-enums)
28. [Nested and Inner Classes](#28-nested-and-inner-classes)
29. [Records](#29-records)
30. [Sealed Classes](#30-sealed-classes)
31. [Packages and Imports](#31-packages-and-imports)
32. [Generics Fundamentals](#32-generics-fundamentals)
33. [Annotations](#33-annotations)
34. [Reflection](#34-reflection)
35. [Java Date and Time API](#35-java-date-and-time-api)
36. [Regular Expressions](#36-regular-expressions)
37. [Input and Output Basics](#37-input-and-output-basics)
38. [JVM Memory and Garbage Collection](#38-jvm-memory-and-garbage-collection)
39. [Class Loading](#39-class-loading)
40. [Java 8–17 Language Features](#40-java-817-language-features)
41. [Common Interview Traps](#41-common-interview-traps)
42. [Interview Questions and Answers](#42-interview-questions-and-answers)
43. [Revision Checklist](#43-revision-checklist)

---

# 1. Java Overview

Java is a high-level, statically typed, class-based programming language. Java source code is compiled into bytecode, which is executed by a compatible Java Virtual Machine (JVM).

## Main characteristics

- **Platform independent:** Bytecode can run on any platform with a compatible JVM.
- **Object-oriented:** Supports encapsulation, inheritance, polymorphism, and abstraction.
- **Statically typed:** Types are checked at compile time.
- **Strongly typed:** Operations must follow Java’s type rules.
- **Automatic memory management:** The JVM manages object memory and garbage collection.
- **Portable runtime:** JVM implementations exist for different operating systems and architectures.

## Is Java fully object-oriented?

No. Java is not considered purely object-oriented because it supports primitive types such as `int`, `char`, and `boolean`, which are not objects.

## Java source, bytecode, and machine code

```mermaid
flowchart LR
    A["Java source (.java)"] --> B["Compiler (javac)"]
    B --> C["Bytecode (.class)"]
    C --> D["JVM"]
    D --> E["Interpreter / JIT compiler"]
    E --> F["Native machine instructions"]
```

Bytecode is an intermediate instruction format. It is not native machine code.

---

# 2. JDK, JRE, and JVM

## JVM — Java Virtual Machine

The JVM executes Java bytecode and provides runtime services such as:

- Class loading
- Bytecode verification
- Runtime memory management
- Garbage collection
- JIT compilation

The JVM implementation is platform-dependent.

## JRE — Java Runtime Environment

Traditionally, the JRE consists of the JVM and runtime libraries required to run Java applications.

Modern Java distributions commonly provide a JDK rather than a separately installed JRE. Custom runtime images can be created with `jlink`.

## JDK — Java Development Kit

The JDK includes development tools such as:

| Tool | Purpose |
|---|---|
| `javac` | Compiles Java source code |
| `java` | Launches Java applications |
| `javadoc` | Generates API documentation |
| `jar` | Creates and manages JAR files |
| `jdb` | Debugger |
| `jshell` | Interactive Java shell |

```mermaid
flowchart TB
    JDK["JDK"]
    JDK --> Tools["Development tools"]
    JDK --> Runtime["Runtime environment"]
    Runtime --> JVM["JVM"]
    Runtime --> Libraries["Java runtime libraries"]
```

---

# 3. Java Program Execution

```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, Java");
    }
}
```

Compile and run:

```bash
javac Hello.java
java Hello
```

## `main` method

```java
public static void main(String[] args)
```

- `public`: The launcher can access the method.
- `static`: The launcher can invoke it without creating an object.
- `void`: It does not return a value.
- `String[] args`: Receives command-line arguments.

The name `args` is conventional; another valid parameter name can be used.

## Command-line arguments

```java
public class App {
    public static void main(String[] args) {
        for (String arg : args) {
            System.out.println(arg);
        }
    }
}
```

Run:

```bash
java App hello 42
```

Output:

```text
hello
42
```

Since Java 11, a simple source file can also be launched directly:

```bash
java Hello.java
```

---

# 4. Variables and Data Types

## Variable categories

| Category | Declared in | Scope or lifetime |
|---|---|---|
| Local variable | Method or block | Within that scope |
| Instance variable | Class, outside methods | Associated with an object |
| Static variable | Class with `static` | Associated with the class |
| Parameter | Method or constructor declaration | During that invocation |

## Primitive types

| Type | Size | Example |
|---|---:|---|
| `byte` | 8-bit | `byte age = 25;` |
| `short` | 16-bit | `short year = 2026;` |
| `int` | 32-bit | `int count = 100;` |
| `long` | 64-bit | `long population = 8_000_000_000L;` |
| `float` | 32-bit | `float rate = 2.5F;` |
| `double` | 64-bit | `double price = 99.99;` |
| `char` | 16-bit | `char grade = 'A';` |
| `boolean` | JVM-dependent representation | `boolean active = true;` |

`char` represents a UTF-16 code unit. Some Unicode characters require two `char` values.

## Reference types

Reference variables can refer to objects or arrays.

```java
String name = "Naren";
int[] numbers = {1, 2, 3};
```

A reference can also contain `null`, meaning it does not currently refer to an object.

## Default values

Fields and array elements receive default values.

| Type | Default |
|---|---|
| Numeric primitives | `0` or `0.0` |
| `char` | `'\u0000'` |
| `boolean` | `false` |
| Reference types | `null` |

Local variables do **not** receive default values. They must be definitely assigned before use.

```java
int value;
// System.out.println(value); // Compile-time error
```

## `var` — local variable type inference

```java
var message = "Hello";
var count = 10;
```

The compiler infers a static type from the initializer.

- Available for local variables.
- Requires an initializer.
- Cannot be used for fields or method parameters.
- Does not make Java dynamically typed.

```java
var number = 10;
// number = "hello"; // Compile-time error
```

---

# 5. Type Conversion and Casting

## Widening conversion

A compatible smaller numeric type can be converted to a larger type automatically.

```java
int number = 100;
long result = number;
double decimal = result;
```

Typical numeric widening path:

```text
byte → short → int → long → float → double
          char → int
```

Some widening conversions, such as `long` to `float`, may lose precision.

## Narrowing conversion

A conversion that may lose information requires an explicit cast.

```java
double price = 99.99;
int whole = (int) price;

System.out.println(whole); // 99
```

Floating-point to integer conversion truncates toward zero; it does not round.

```java
int value = (int) -3.8; // -3
```

## Numeric promotion

In arithmetic expressions, `byte`, `short`, and `char` are generally promoted to `int`.

```java
byte a = 10;
byte b = 20;

// byte c = a + b; // Compile-time error
int c = a + b;
```

## Reference casting

```java
class Animal {}
class Dog extends Animal {}

Animal animal = new Dog(); // Upcasting
Dog dog = (Dog) animal;    // Downcasting
```

Downcasting is valid only if the actual object is compatible with the target type.

```java
if (animal instanceof Dog dog) {
    dog.toString();
}
```

Pattern matching for `instanceof` became permanent in Java 16.

---

# 6. Operators

## Arithmetic operators

```java
int a = 10;
int b = 3;

System.out.println(a + b); // 13
System.out.println(a - b); // 7
System.out.println(a * b); // 30
System.out.println(a / b); // 3
System.out.println(a % b); // 1
```

Integer division discards the fractional part.

## Relational and equality operators

```java
a > b
a >= b
a < b
a <= b
a == b
a != b
```

For primitives, `==` compares values. For references, it compares object identity.

## Logical operators

```java
&&  // Short-circuit AND
||  // Short-circuit OR
!   // Logical NOT
```

Short-circuit operators skip evaluation of the right side when the result is already known.

```java
if (name != null && name.length() > 3) {
    // Safe from null dereference in this condition
}
```

## Bitwise operators

```java
&  |  ^  ~
<<  >>  >>>
```

- `&`, `|`, and `^` operate bit by bit.
- `<<` shifts left.
- `>>` preserves the sign bit.
- `>>>` shifts right with zero-fill.

## Ternary operator

```java
int max = (a > b) ? a : b;
```

Use parentheses when they improve readability or clarify precedence.

---

# 7. Control Flow

## `if`, `else if`, and `else`

```java
if (score >= 90) {
    System.out.println("A");
} else if (score >= 75) {
    System.out.println("B");
} else {
    System.out.println("C");
}
```

## Traditional `switch`

```java
switch (day) {
    case 1:
        System.out.println("Monday");
        break;
    case 2:
        System.out.println("Tuesday");
        break;
    default:
        System.out.println("Unknown");
}
```

Without `break`, traditional switch cases may fall through.

## Switch expression

```java
String type = switch (day) {
    case 1 -> "Monday";
    case 2 -> "Tuesday";
    default -> "Unknown";
};
```

For multiple statements, use a block and `yield`:

```java
String result = switch (score) {
    case 1, 2 -> "Low";
    case 3 -> {
        System.out.println("Medium score");
        yield "Medium";
    }
    default -> "Other";
};
```

## Loops

```java
for (int i = 0; i < 5; i++) {
    System.out.println(i);
}
```

```java
int i = 0;
while (i < 5) {
    i++;
}
```

```java
do {
    System.out.println("Runs at least once");
} while (false);
```

Enhanced `for` loop:

```java
int[] values = {10, 20, 30};

for (int value : values) {
    System.out.println(value);
}
```

## `break` and `continue`

- `break` exits the nearest loop or switch.
- `continue` skips to the next loop iteration.
- Labeled forms can affect an outer loop.

```java
outer:
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        if (i == 1 && j == 1) {
            break outer;
        }
    }
}
```

---

# 8. Methods

A method defines behavior that can be invoked.

```java
public int add(int a, int b) {
    return a + b;
}
```

## Method overloading

Methods can share a name if their parameter lists differ.

```java
int add(int a, int b) {
    return a + b;
}

double add(double a, double b) {
    return a + b;
}

int add(int a, int b, int c) {
    return a + b + c;
}
```

Overloading cannot be achieved by changing only the return type.

## Varargs

```java
int sum(int... numbers) {
    int total = 0;

    for (int number : numbers) {
        total += number;
    }

    return total;
}
```

A method can have only one varargs parameter, and it must be the final parameter.

## Java is pass-by-value

Java always passes arguments by value.

- For primitives, the primitive value is copied.
- For objects, the reference value is copied.
- A method can mutate the object through its copied reference.
- Reassigning the parameter does not reassign the caller’s variable.

```java
class Person {
    String name;
}

static void update(Person person) {
    person.name = "Updated"; // Changes the shared object
    person = new Person();   // Changes only the local reference
    person.name = "New object";
}
```

## Recursion

A method calls itself.

```java
static int factorial(int n) {
    if (n <= 1) {
        return 1;
    }

    return n * factorial(n - 1);
}
```

A recursive method needs a base case and progress toward that case. Deep recursion can exhaust the call stack.

---

# 9. Arrays

An array is a fixed-length object containing elements of one declared type.

```java
int[] numbers = new int[5];
int[] values = {10, 20, 30};
```

## Properties

- Fixed length after creation.
- Indexing starts at `0`.
- Elements receive default values.
- Arrays are objects.
- `length` is a field, not a method.

```java
System.out.println(values.length);
```

## Multidimensional arrays

Java supports arrays of arrays.

```java
int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6}
};
```

Rows can have different lengths:

```java
int[][] jagged = new int[3][];
jagged[0] = new int[2];
jagged[1] = new int[4];
jagged[2] = new int[1];
```

## Array copying

```java
int[] source = {1, 2, 3};

int[] copy1 = source.clone();
int[] copy2 = java.util.Arrays.copyOf(source, source.length);
int[] copy3 = new int[source.length];

System.arraycopy(source, 0, copy3, 0, source.length);
```

Copying an array of object references is shallow: the referenced objects are not cloned.

## Array utilities

```java
import java.util.Arrays;

int[] numbers = {3, 1, 2};

Arrays.sort(numbers);
System.out.println(Arrays.toString(numbers));
System.out.println(Arrays.binarySearch(numbers, 2));
```

`binarySearch` requires the array to be sorted according to the same ordering used for the search.

---

# 10. Object-Oriented Programming

OOP organizes software around objects that combine state and behavior.

## Four major principles

| Principle | Main idea |
|---|---|
| Encapsulation | Protect internal state and control access |
| Inheritance | Derive a type from another type |
| Polymorphism | Use a common type for different implementations |
| Abstraction | Expose essential behavior while hiding implementation details |

```mermaid
flowchart TB
    OOP["Object-Oriented Programming"]
    OOP --> E["Encapsulation"]
    OOP --> I["Inheritance"]
    OOP --> P["Polymorphism"]
    OOP --> A["Abstraction"]
    E --> E1["Protect state"]
    I --> I1["Reuse and specialize"]
    P --> P1["One interface, many implementations"]
    A --> A1["Expose what; hide how"]
```

## Example: payment system

```mermaid
classDiagram
    class Payment {
        <<interface>>
        +pay(amount)
    }

    class CardPayment {
        +pay(amount)
    }

    class UpiPayment {
        +pay(amount)
    }

    Payment <|.. CardPayment
    Payment <|.. UpiPayment
```

```java
interface Payment {
    void pay(double amount);
}

class CardPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid by card: " + amount);
    }
}

class UpiPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid by UPI: " + amount);
    }
}
```

Client code can depend on the abstraction:

```java
Payment payment = new UpiPayment();
payment.pay(500);
```

The variable is typed as `Payment`, while the actual object is `UpiPayment`. This supports polymorphism and reduces coupling to a concrete implementation.

---

# 11. Classes and Objects

A **class** defines the structure and behavior of objects. An **object** is an instance of a class.

```java
class Employee {
    String name;
    int employeeId;

    void display() {
        System.out.println(employeeId + " " + name);
    }
}

Employee employee = new Employee();
employee.name = "Ravi";
employee.employeeId = 101;
employee.display();
```

## State, behavior, and identity

- **State:** Data stored in fields.
- **Behavior:** Operations implemented by methods.
- **Identity:** Distinguishes one object from another, even if their data is equal.

## Object creation

```java
Employee employee = new Employee();
```

Conceptually, memory is allocated, fields receive default values, initialization code runs, and the constructor completes. The JVM implementation may optimize the physical allocation, so this is a conceptual model.

---

# 12. Encapsulation

Encapsulation combines data and behavior while controlling access to internal state.

```java
class BankAccount {
    private double balance;

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}
```

## Why encapsulation matters

- Prevents uncontrolled modification.
- Allows validation at the boundary.
- Keeps implementation details private.
- Makes internal changes less likely to break callers.
- Helps maintain class invariants.

A getter and setter for every field is not automatically good encapsulation. Expose only operations that make sense for the object.

---

# 13. Inheritance

Inheritance models an **is-a** relationship.

```java
class Vehicle {
    void start() {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle {
    void drive() {
        System.out.println("Car is driving");
    }
}
```

```mermaid
classDiagram
    Vehicle <|-- Car
    Vehicle : +start()
    Car : +drive()
```

```java
Car car = new Car();
car.start();
car.drive();
```

## Java inheritance rules

- A class can extend only one class.
- A class can implement multiple interfaces.
- Constructors are not inherited.
- Private members are not directly accessible in subclasses.
- A subclass can override eligible inherited instance methods.
- Every class ultimately derives from `Object`, except `Object` itself.

## Why Java does not support multiple class inheritance

Multiple class inheritance can create ambiguity when parent classes define conflicting state or behavior. Java uses single class inheritance and multiple interfaces to provide multiple type contracts.

## Inheritance versus composition

Inheritance:

```java
class ElectricCar extends Car {
}
```

Composition:

```java
class Car {
    private final Engine engine;

    Car(Engine engine) {
        this.engine = engine;
    }
}
```

Use inheritance when the subtype truly satisfies the parent type’s contract. Prefer composition when one object uses or owns another object’s functionality.

```mermaid
flowchart LR
    A["Inheritance"] --> B["Car is a Vehicle"]
    C["Composition"] --> D["Car has an Engine"]
```

---

# 14. Polymorphism

Polymorphism means that a common type can represent objects with different behaviors.

## Compile-time polymorphism: overloading

The compiler selects an overloaded method based on the declared argument types.

```java
class Printer {
    void print(int value) {
        System.out.println("int");
    }

    void print(String value) {
        System.out.println("String");
    }
}
```

## Runtime polymorphism: overriding

The method implementation is selected based on the actual object type.

```java
class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}

Animal animal = new Dog();
animal.sound(); // Bark
```

```mermaid
sequenceDiagram
    participant Client
    participant Ref as Animal reference
    participant Obj as Dog object
    Client->>Ref: sound()
    Ref->>Obj: Dynamic dispatch
    Obj-->>Client: Bark
```

## Overriding rules

- Method name and parameter types must match.
- Return type must be the same or covariant.
- Access cannot be more restrictive.
- A `final` method cannot be overridden.
- A `private` method is not overridden.
- Static methods are hidden, not overridden.

## Fields are not dynamically dispatched

```java
class Parent {
    String name = "Parent";
}

class Child extends Parent {
    String name = "Child";
}

Parent obj = new Child();
System.out.println(obj.name); // Parent
```

The field is selected using the reference’s declared type.

---

# 15. Abstraction

Abstraction exposes what an object can do while hiding how it does it.

Java supports abstraction through:

- Abstract classes
- Interfaces

## Abstract class

```java
abstract class Shape {
    abstract double area();

    void describe() {
        System.out.println("This is a shape");
    }
}
```

A subclass must implement inherited abstract methods unless it is also abstract.

```java
class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}
```

## Abstract class versus interface

| Abstract class | Interface |
|---|---|
| Can hold instance state | Fields are implicitly `public static final` |
| Can have constructors | Cannot have constructors |
| Can have abstract and concrete methods | Can have abstract, default, static, and private methods |
| A class can extend one class | A class can implement multiple interfaces |
| Useful for shared base state and behavior | Useful for defining a capability or contract |

---

# 16. Interfaces

An interface defines a contract that implementing classes agree to provide.

```java
interface Drawable {
    void draw();
}

class Circle implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing circle");
    }
}
```

Interface methods declared without a body are implicitly `public abstract`.

## Default methods

```java
interface Logger {
    default void log(String message) {
        System.out.println(message);
    }
}
```

Default methods allow interfaces to evolve by adding behavior without requiring every existing implementation to immediately define it.

## Static methods

```java
interface MathHelper {
    static int square(int value) {
        return value * value;
    }
}

int result = MathHelper.square(5);
```

Static interface methods are called through the interface name.

## Private interface methods

Private methods can share implementation among default or static methods.

```java
interface Formatter {
    private String normalize(String value) {
        return value.trim();
    }

    default String format(String value) {
        return normalize(value).toUpperCase();
    }
}
```

## Multiple interfaces

```java
interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class Machine implements Printable, Scannable {
    public void print() {}
    public void scan() {}
}
```

## Default-method conflict

If two unrelated interfaces provide the same default method, the implementing class must resolve the conflict.

```java
interface A {
    default void show() {
        System.out.println("A");
    }
}

interface B {
    default void show() {
        System.out.println("B");
    }
}

class C implements A, B {
    @Override
    public void show() {
        A.super.show();
    }
}
```

---

# 17. Constructors and Initialization

A constructor initializes a new object.

```java
class Employee {
    private final int id;
    private final String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}
```

## Constructor rules

- Constructor name matches the class name.
- Constructors have no return type, not even `void`.
- Constructors can be overloaded.
- Constructors are not inherited.
- If no constructor is declared, the compiler provides a default no-argument constructor.
- If any constructor is declared, the compiler does not provide that default constructor.

## Constructor chaining

```java
class Employee {
    private int id;
    private String name;

    Employee() {
        this(0, "Unknown");
    }

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}
```

`this(...)` calls another constructor in the same class. It must be the first constructor statement in Java 17.

## Initialization order

For a new object, the general order is:

1. Static field initializers and static initializer blocks, when the class is initialized.
2. Instance fields receive default values.
3. Superclass instance initialization and constructor execution.
4. Subclass instance field initializers and instance initializer blocks.
5. Constructor body.

```java
class Parent {
    Parent() {
        System.out.println("Parent constructor");
    }
}

class Child extends Parent {
    {
        System.out.println("Child initializer");
    }

    Child() {
        System.out.println("Child constructor");
    }
}
```

Output:

```text
Parent constructor
Child initializer
Child constructor
```

---

# 18. `this` and `super`

## `this`

Refers to the current object.

```java
class Employee {
    private String name;

    Employee(String name) {
        this.name = name;
    }
}
```

Uses:

- Distinguish fields from parameters.
- Call another constructor using `this(...)`.
- Pass the current object as an argument.
- Return the current object from a method.

## `super`

Refers to the superclass portion of the current object.

```java
class Parent {
    void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    @Override
    void show() {
        super.show();
        System.out.println("Child");
    }
}
```

Uses:

- Call a superclass constructor with `super(...)`.
- Access an accessible superclass method or field.
- Invoke a superclass implementation that has been overridden.

`super(...)` must be the first constructor statement in Java 17.

---

# 19. Access Modifiers

| Modifier | Same class | Same package | Subclass in another package | Other package |
|---|---:|---:|---:|---:|
| `private` | Yes | No | No | No |
| package-private | Yes | Yes | No | No |
| `protected` | Yes | Yes | Yes, subject to protected-access rules | No |
| `public` | Yes | Yes | Yes | Yes |

## Package-private

No modifier means package-private access.

```java
class Example {
    void doWork() {
    }
}
```

## `protected` nuance

A subclass in another package can access a protected member through inheritance, but access is constrained by the qualifying reference type. It cannot freely access that member through an arbitrary superclass object.

## Top-level types

Top-level classes and interfaces can be `public` or package-private. They cannot be declared `private` or `protected`.

---

# 20. Static Members

A static member belongs to the class rather than to an individual instance.

```java
class Employee {
    static String company = "ABC";
    String name;
}
```

```java
System.out.println(Employee.company);
```

## Static methods

- Can be called using the class name.
- Cannot directly access instance members without an object.
- Cannot use `this` or `super`.
- Are resolved by the declared type and are not dynamically overridden.

## Static initialization block

```java
class Config {
    static final String ENVIRONMENT;

    static {
        ENVIRONMENT = "DEV";
    }
}
```

Static initialization runs when the class is initialized, normally before its first active use.

## Static nested classes

```java
class Outer {
    static class Nested {
        void show() {}
    }
}

Outer.Nested nested = new Outer.Nested();
```

A static nested class does not require an instance of the outer class.

---

# 21. Final Keyword

## Final variable

A final variable can be assigned only once.

```java
final int MAX = 100;
```

A final reference cannot be reassigned, but the referenced object may still be mutable.

```java
final StringBuilder builder = new StringBuilder("A");
builder.append("B"); // Allowed
// builder = new StringBuilder(); // Not allowed
```

## Final method

A final method cannot be overridden by a subclass.

## Final class

A final class cannot be subclassed.

```java
final class Utility {
}
```

`String` is a final class.

## Blank final field

A blank final field must be assigned exactly once, typically in a constructor or initializer.

```java
class Employee {
    private final int id;

    Employee(int id) {
        this.id = id;
    }
}
```

---

# 22. Object Class Methods

Every Java class ultimately inherits from `Object`.

| Method | Purpose |
|---|---|
| `toString()` | Text representation |
| `equals(Object)` | Logical equality |
| `hashCode()` | Hash value consistent with equality contract |
| `getClass()` | Runtime class |
| `clone()` | Protected cloning mechanism |
| `finalize()` | Deprecated; should not be used |

## `toString()`

```java
class Employee {
    int id;
    String name;

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "'}";
    }
}
```

## `equals()` contract

A well-behaved `equals()` method should be:

- **Reflexive:** `x.equals(x)` is true.
- **Symmetric:** If `x.equals(y)`, then `y.equals(x)`.
- **Transitive:** If `x.equals(y)` and `y.equals(z)`, then `x.equals(z)`.
- **Consistent:** Repeated calls produce the same result while relevant state is unchanged.
- **Null-safe:** `x.equals(null)` is false.

## `hashCode()` contract

- Equal objects must have equal hash codes.
- Unequal objects may have the same hash code.
- A hash code should remain consistent during an execution while equality-relevant state is unchanged.

---

# 23. Equality and Object Comparison

## `==` versus `equals()`

| Expression | Meaning |
|---|---|
| Primitive `a == b` | Compares primitive values |
| Reference `a == b` | Checks whether references point to the same object |
| `a.equals(b)` | Uses the class’s equality implementation |

```java
String a = new String("java");
String b = new String("java");

System.out.println(a == b);      // false
System.out.println(a.equals(b)); // true
```

## `Comparable`

Defines a type’s natural ordering.

```java
class Employee implements Comparable<Employee> {
    private final int id;

    Employee(int id) {
        this.id = id;
    }

    @Override
    public int compareTo(Employee other) {
        return Integer.compare(this.id, other.id);
    }
}
```

`compareTo` should return a negative value, zero, or a positive value depending on the relative ordering.

## `Comparator`

Defines an external or alternative ordering.

```java
import java.util.Comparator;

Comparator<String> byLength =
        Comparator.comparingInt(String::length);
```

`Comparable` defines a natural order within the class. `Comparator` allows multiple orderings without changing the class.

---

# 24. Strings

`String` is an immutable sequence of UTF-16 code units.

```java
String name = "Java";
```

## Why is `String` immutable?

- String literals can be safely shared.
- Hash values can be cached.
- Strings are safer to use as values and configuration data.
- Immutability reduces accidental state changes.
- It supports security-sensitive uses, although validation is still necessary.

## String pool

String literals are interned.

```java
String a = "Java";
String b = "Java";

System.out.println(a == b); // true for these literals
```

Using `new` creates a distinct object:

```java
String c = new String("Java");

System.out.println(a == c);      // false
System.out.println(a.equals(c)); // true
```

`intern()` returns the canonical pooled representation:

```java
String pooled = c.intern();
```

Do not rely on `==` for string content comparison.

## Common methods

```java
String text = " Java Programming ";

text.length();
text.charAt(0);
text.substring(1, 5);
text.contains("Java");
text.startsWith("Java");
text.endsWith("ing");
text.trim();
text.strip();
text.toUpperCase();
text.toLowerCase();
text.replace("Java", "Kotlin");
text.split(" ");
```

### `trim()` versus `strip()`

- `trim()` removes leading and trailing characters whose code points are at most U+0020.
- `strip()` uses Unicode whitespace rules and was introduced in Java 11.

### String concatenation

```java
String result = "Java" + "17";
```

The compiler may optimize constant concatenation. For repeated concatenation in a loop, prefer `StringBuilder`.

## String formatting

```java
String message = String.format("Name: %s, Age: %d", "Ravi", 25);
```

---

# 25. StringBuilder and StringBuffer

Both provide mutable character sequences.

| Feature | `StringBuilder` | `StringBuffer` |
|---|---|---|
| Mutable | Yes | Yes |
| Synchronized methods | No | Yes |
| Typical use | Local string construction | Legacy synchronized use cases |
| Performance | Usually faster in single-threaded code | Synchronization overhead may apply |

```java
StringBuilder builder = new StringBuilder();

builder.append("Java");
builder.append(" ");
builder.append(17);

String result = builder.toString();
```

Useful methods:

```java
builder.append("text");
builder.insert(0, "prefix");
builder.delete(0, 2);
builder.reverse();
builder.length();
builder.capacity();
```

---

# 26. Wrapper Classes and Boxing

Each primitive has a corresponding wrapper class.

| Primitive | Wrapper |
|---|---|
| `byte` | `Byte` |
| `short` | `Short` |
| `int` | `Integer` |
| `long` | `Long` |
| `float` | `Float` |
| `double` | `Double` |
| `char` | `Character` |
| `boolean` | `Boolean` |

## Autoboxing and unboxing

```java
Integer boxed = 10; // Autoboxing
int primitive = boxed; // Unboxing
```

Conceptually:

```java
Integer boxed = Integer.valueOf(10);
int primitive = boxed.intValue();
```

## Wrapper comparison

Do not use `==` to compare wrapper values when logical numeric equality is intended.

```java
Integer a = 1000;
Integer b = 1000;

System.out.println(a == b);      // Not a reliable value comparison
System.out.println(a.equals(b)); // true
```

Some wrapper values may be cached, but code should not depend on object identity for numeric equality.

## Null unboxing

```java
Integer value = null;
// int result = value; // Runtime NullPointerException
```

---

# 27. Enums

An enum defines a fixed set of constants.

```java
enum Status {
    NEW,
    IN_PROGRESS,
    COMPLETED
}
```

```java
Status status = Status.NEW;
```

## Enum with fields and methods

```java
enum Priority {
    LOW(1),
    MEDIUM(2),
    HIGH(3);

    private final int level;

    Priority(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }
}
```

Enums can have constructors, fields, methods, and constant-specific class bodies.

Useful methods:

```java
Status.values();
Status.valueOf("NEW");
status.name();
status.ordinal();
```

Avoid using `ordinal()` as a persistent business identifier because changing enum declaration order changes ordinal values.

---

# 28. Nested and Inner Classes

Java supports several nested class forms.

| Type | Requires outer instance? | Can access outer instance members directly? |
|---|---:|---:|
| Static nested class | No | No |
| Member inner class | Yes | Yes |
| Local class | Depends on enclosing context | Can access effectively final local variables |
| Anonymous class | Created inline | Can access enclosing members and effectively final locals |

## Member inner class

```java
class Outer {
    private String message = "Hello";

    class Inner {
        void show() {
            System.out.println(message);
        }
    }
}
```

Create it:

```java
Outer outer = new Outer();
Outer.Inner inner = outer.new Inner();
```

## Local class

```java
void process() {
    int value = 10;

    class Local {
        void show() {
            System.out.println(value);
        }
    }

    new Local().show();
}
```

A captured local variable must be final or effectively final.

## Anonymous class

```java
RunnableLike action = new RunnableLike() {
    @Override
    public void run() {
        System.out.println("Running");
    }
};
```

`RunnableLike` must be a declared interface or class with a compatible method. Anonymous classes are useful for one-off implementations; lambdas are often clearer for functional interfaces.

---

# 29. Records

Records are concise classes intended primarily to model transparent data carriers.

```java
record Employee(int id, String name) {
}
```

The compiler provides:

- Private final component fields.
- Accessor methods such as `id()` and `name()`.
- `equals()`
- `hashCode()`
- `toString()`
- A canonical constructor.

```java
Employee employee = new Employee(101, "Ravi");
System.out.println(employee.id());
```

## Compact constructor

```java
record Employee(int id, String name) {
    Employee {
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid id");
        }

        name = name.strip();
    }
}
```

Records are shallowly immutable: component fields cannot be reassigned, but a component may refer to a mutable object.

Records became a permanent feature in Java 16.

---

# 30. Sealed Classes

Sealed classes restrict which classes can directly extend or implement them.

```java
sealed interface Result
        permits Success, Failure {
}

final class Success implements Result {
}

final class Failure implements Result {
}
```

A permitted direct subtype must declare one of:

- `final`
- `sealed`
- `non-sealed`

```mermaid
classDiagram
    Result <|.. Success
    Result <|.. Failure
    class Result {
        <<sealed interface>>
    }
    class Success {
        <<final>>
    }
    class Failure {
        <<final>>
    }
```

Sealed types are useful when a domain has a known, controlled set of variants.

Sealed classes and interfaces became permanent in Java 17.

---

# 31. Packages and Imports

Packages organize related types and help avoid naming conflicts.

```java
package com.example.employee;
```

The package declaration must appear before imports and type declarations.

## Import statements

```java
import java.time.LocalDate;
import java.util.Objects;
```

Wildcard import:

```java
import java.util.*;
```

A wildcard import does not import subpackages.

## Static import

```java
import static java.lang.Math.PI;
import static java.lang.Math.max;

double circumference = 2 * PI * 10;
int larger = max(10, 20);
```

Static imports should be used selectively to preserve readability.

## Fully qualified name

```java
java.time.LocalDate date = java.time.LocalDate.now();
```

---

# 32. Generics Fundamentals

Generics allow types to be parameterized, improving compile-time type safety.

```java
class Box<T> {
    private T value;

    void set(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}
```

```java
Box<String> box = new Box<>();
box.set("Java");
String value = box.get();
```

## Generic methods

```java
static <T> T identity(T value) {
    return value;
}
```

## Bounded type parameters

```java
static <T extends Number> double doubleValue(T value) {
    return value.doubleValue();
}
```

`extends` is used for both class and interface bounds.

## Type erasure

Most generic type information is erased at runtime.

Consequences:

- Primitive types cannot be used as type arguments; use wrappers.
- Cannot use `new T()`.
- Cannot create arrays of a non-reifiable type such as `new T[10]`.
- Cannot overload methods only by generic type arguments that erase to the same signature.

## Wildcards

```java
void readNumbers(List<? extends Number> values) {
    // Read Number values
}
```

```java
void addIntegers(List<? super Integer> values) {
    values.add(10);
}
```

PECS:

- **Producer extends:** Read values from `? extends T`.
- **Consumer super:** Write values to `? super T`.

This section covers generic language syntax only; it does not cover the Collections Framework.

---

# 33. Annotations

Annotations provide metadata about program elements.

```java
@Override
public String toString() {
    return "Example";
}
```

Common built-in annotations:

| Annotation | Purpose |
|---|---|
| `@Override` | Marks an overridden method |
| `@Deprecated` | Marks an API as deprecated |
| `@SuppressWarnings` | Suppresses selected compiler warnings |
| `@FunctionalInterface` | Documents and checks a functional interface |

## Custom annotation

```java
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Auditable {
    String value();
}
```

```java
@Auditable("employee")
class EmployeeService {
}
```

### Retention policies

- `SOURCE`: Available in source only.
- `CLASS`: Stored in the class file; not necessarily available at runtime.
- `RUNTIME`: Available through reflection at runtime.

`@Target` specifies where an annotation can be applied, such as a type, method, field, parameter, or constructor.

---

# 34. Reflection

Reflection allows code to inspect classes and members at runtime.

```java
Class<?> clazz = Employee.class;
```

Obtain a class dynamically:

```java
Class<?> clazz = Class.forName("com.example.Employee");
```

Inspect methods:

```java
import java.lang.reflect.Method;

for (Method method : clazz.getDeclaredMethods()) {
    System.out.println(method.getName());
}
```

Create an instance using a no-argument constructor:

```java
Object instance = clazz.getDeclaredConstructor().newInstance();
```

## Common reflection APIs

- `Class`
- `Method`
- `Field`
- `Constructor`
- `Modifier`

## Uses

- Framework dependency injection
- Serialization and deserialization
- Test frameworks
- Runtime inspection
- Annotation processing at runtime

## Limitations

- Less compile-time safety.
- Can be harder to understand and debug.
- May have performance overhead.
- Access to encapsulated members is restricted by Java’s access rules and module boundaries.

---

# 35. Java Date and Time API

The modern date/time API is in `java.time`.

| Type | Represents |
|---|---|
| `LocalDate` | Date without time or timezone |
| `LocalTime` | Time without date or timezone |
| `LocalDateTime` | Date and time without timezone |
| `Instant` | Point on the UTC timeline |
| `ZonedDateTime` | Date and time with timezone |
| `OffsetDateTime` | Date and time with UTC offset |
| `Duration` | Time-based amount |
| `Period` | Date-based amount |

## Examples

```java
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

LocalDate today = LocalDate.now();
LocalDateTime now = LocalDateTime.now();
Instant timestamp = Instant.now();

ZonedDateTime indiaTime =
        ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
```

## Parsing and formatting

```java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

LocalDate date = LocalDate.parse("2026-11-29");

DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("dd-MM-yyyy");

String formatted = date.format(formatter);
```

`LocalDateTime` does not identify a unique instant because it contains no timezone or UTC offset. Use `Instant`, `OffsetDateTime`, or `ZonedDateTime` when representing an actual point in time across zones.

---

# 36. Regular Expressions

Regular expressions describe patterns in text.

Java regex APIs are in `java.util.regex`.

```java
import java.util.regex.Pattern;
import java.util.regex.Matcher;

Pattern pattern = Pattern.compile("\\d+");
Matcher matcher = pattern.matcher("Order 123");

while (matcher.find()) {
    System.out.println(matcher.group());
}
```

## Common tokens

| Pattern | Meaning |
|---|---|
| `.` | Any character, subject to flags |
| `\d` | Digit |
| `\w` | Word character |
| `\s` | Whitespace |
| `+` | One or more |
| `*` | Zero or more |
| `?` | Zero or one |
| `^` | Start of input |
| `$` | End of input |
| `[A-Z]` | Character range |
| `(abc)` | Capturing group |

In Java string literals, backslashes must be escaped, so regex `\d+` is written as `"\\d+"`.

## `matches()` versus `find()`

- `matches()` checks whether the entire input matches the pattern.
- `find()` searches for the next matching subsequence.

```java
Pattern pattern = Pattern.compile("\\d+");

pattern.matcher("123").matches();       // true
pattern.matcher("Order 123").matches(); // false
pattern.matcher("Order 123").find();    // true
```

---

# 37. Input and Output Basics

## Console input with `Scanner`

```java
import java.util.Scanner;

Scanner scanner = new Scanner(System.in);

String name = scanner.nextLine();
int age = scanner.nextInt();
```

Be careful when mixing `nextInt()` and `nextLine()`: `nextInt()` leaves the line separator unread.

## Console output

```java
System.out.print("Hello");
System.out.println("Java");
System.out.printf("Value: %d%n", 10);
```

## File paths

Use `Path` and `Files` for modern path-based file operations.

```java
import java.nio.file.Path;
import java.nio.file.Files;

Path path = Path.of("notes.txt");
```

Read a small text file:

```java
String content = Files.readString(path);
```

Write text:

```java
Files.writeString(path, "Java notes");
```

---

# 38. JVM Memory and Garbage Collection

The JVM manages memory for Java applications.

```mermaid
flowchart TB
    JVM["JVM Runtime"]
    JVM --> Shared["Shared runtime areas"]
    JVM --> PerThread["Per-thread runtime areas"]

    Shared --> Heap["Heap"]
    Shared --> MethodArea["Method area / class metadata"]

    PerThread --> Stack["JVM stack"]
    PerThread --> PC["Program counter"]
    PerThread --> NativeStack["Native method stack"]

    Heap --> Objects["Objects and arrays"]
    Stack --> Frames["Method frames and local variables"]
```

## Heap

- Stores objects and arrays.
- Shared among application threads.
- Managed by garbage collection.

## JVM stack

Each thread has its own JVM stack. A method invocation creates a stack frame containing information such as local variables and operand-stack state.

## Method area

The JVM specification defines a logical method area for class-level structures. HotSpot commonly uses **Metaspace** for class metadata, which is native memory.

## Program counter

Tracks the current JVM instruction for a thread.

## Garbage collection

Garbage collection reclaims memory occupied by objects that are no longer reachable.

```mermaid
flowchart LR
    Roots["GC roots"] --> A["Reachable object A"]
    A --> B["Reachable object B"]
    Roots -.-> C["Unreachable object C"]
    C -.-> D["Unreachable object D"]
```

Objects reachable from GC roots are considered live. Unreachable objects are eligible for collection, but collection timing is not guaranteed.

### Common GC roots

Examples include:

- Active thread stack references
- Static references
- JNI references
- Other JVM-maintained references

## `System.gc()`

```java
System.gc();
```

This requests garbage collection; it does not guarantee that collection will occur immediately.

## Memory leak in Java

A Java memory leak occurs when objects remain reachable even though the application no longer needs them.

Examples:

- Unintentionally retained references in long-lived objects.
- Static fields holding objects indefinitely.
- Listeners or callbacks that are never released.
- Caches without appropriate eviction.

Garbage collection cannot reclaim an object that is still reachable.

---

# 39. Class Loading

Class loading makes class definitions available to the JVM.

```mermaid
flowchart TD
    A["Loading"] --> B["Linking"]
    B --> C["Verification"]
    B --> D["Preparation"]
    B --> E["Resolution"]
    C --> F["Initialization"]
    D --> F
    E --> F
```

## Loading

The JVM finds the binary representation of a class and creates its runtime representation.

## Linking

Includes:

- **Verification:** Checks bytecode validity and safety constraints.
- **Preparation:** Allocates class-level storage and assigns default values.
- **Resolution:** Converts symbolic references into direct references as required.

## Initialization

Executes static initializers and static field initializers in the prescribed order.

## Class loaders

Common loader categories in modern JVMs:

- Bootstrap class loader
- Platform class loader
- Application class loader

Class loading commonly follows a parent-delegation model: a loader asks its parent to load a class before attempting to load it itself. Custom class loaders can change this behavior.

---

# 40. Java 8–17 Language Features

| Version | Important features |
|---|---|
| Java 8 | Lambda expressions, method references, default and static interface methods, `java.time` |
| Java 9 | Private interface methods, module system, factory methods such as `List.of` |
| Java 10 | Local variable type inference with `var` |
| Java 11 | `String.isBlank`, `strip`, `lines`, `Files.readString`, single-file source launch |
| Java 14 | Switch expressions finalized |
| Java 15 | Text blocks finalized |
| Java 16 | Records and pattern matching for `instanceof` finalized |
| Java 17 | Sealed classes and interfaces finalized |

## Lambda expressions

A lambda provides an implementation for a functional interface.

```java
@FunctionalInterface
interface Greeting {
    void sayHello(String name);
}

Greeting greeting = name -> System.out.println("Hello " + name);
```

A functional interface has exactly one abstract method, though it may also contain default, static, or `Object`-method-compatible declarations.

## Method references

```java
Greeting greeting = System.out::println;
```

Common forms:

```java
ClassName::staticMethod
object::instanceMethod
ClassName::instanceMethod
ClassName::new
```

## Text blocks

```java
String json = """
        {
          "name": "Ravi",
          "active": true
        }
        """;
```

Text blocks became permanent in Java 15.

## Pattern matching for `instanceof`

```java
if (obj instanceof String text) {
    System.out.println(text.length());
}
```

This avoids a separate explicit cast after the type check.

---

# 41. Common Interview Traps

1. **Java is pass-by-value.** For objects, the copied value is the reference.
2. **`==` on references checks identity**, not logical equality.
3. **Strings are immutable.** Methods such as `replace()` return a new string.
4. **Local variables have no default value.** Fields and array elements do.
5. **Overloading is resolved at compile time.** Overriding uses runtime dispatch.
6. **Static methods are hidden, not overridden.**
7. **Fields are not polymorphic.** Field access is based on the reference’s declared type.
8. **Constructors are not inherited.**
9. **A class can extend one class but implement multiple interfaces.**
10. **A final reference cannot be reassigned**, but its object may still be mutable.
11. **`char` is a UTF-16 code unit**, not always a complete Unicode character.
12. **`var` is compile-time type inference**, not dynamic typing.
13. **Integer division truncates toward zero.**
14. **`StringBuilder` is mutable; `String` is immutable.**
15. **`LocalDateTime` has no timezone.**
16. **GC timing is not guaranteed.** `System.gc()` is only a request.
17. **Records are shallowly immutable.**
18. **`compareTo()` returning zero means equal in that ordering**, which may differ from `equals()`.
19. **`finalize()` is deprecated and should not be used.**
20. **Static initialization happens once per class initialization**, not once per object.

---

# 42. Interview Questions and Answers

## A. Java Fundamentals

### Q1. What is Java, and how does it achieve platform independence?

**Answer:**

Java is a statically typed, class-based programming language. A Java compiler converts source code into bytecode, which is stored in `.class` files.

The bytecode is not tied to a particular operating system or processor. A compatible JVM for the target platform loads and executes it. The JVM may interpret bytecode or use a Just-In-Time (JIT) compiler to translate frequently executed code into native machine instructions.

The portability comes from the combination of **platform-neutral bytecode and platform-specific JVM implementations**. It does not mean the JVM itself is platform independent.

### Q2. Explain the difference between JDK, JRE, and JVM.

**Answer:**

- **JVM:** Executes bytecode and provides runtime services such as class loading, memory management, and garbage collection.
- **JRE:** Traditionally includes the JVM and runtime libraries required to run Java applications.
- **JDK:** Includes development tools, such as the compiler and launcher, along with the runtime.

A developer generally installs a JDK to compile and run Java applications. A user who only needs to run an application needs a suitable runtime, which may be distributed with the application.

### Q3. What happens when you compile and run a Java program?

**Answer:**

1. The developer writes source code in a `.java` file.
2. `javac` checks the source for language and type errors.
3. The compiler produces bytecode in `.class` files.
4. The JVM loads the required classes.
5. The JVM verifies bytecode before execution.
6. The runtime executes bytecode through interpretation and/or JIT compilation.

For example:

```bash
javac Hello.java
java Hello
```

The `java` command launches the JVM and invokes the application’s entry point.

### Q4. What is bytecode, and why is it useful?

**Answer:**

Bytecode is the intermediate instruction format produced by the Java compiler. It is designed for execution by the JVM rather than directly by a processor.

It allows the same compiled class file to run on different platforms that provide compatible JVMs. Bytecode also gives the JVM an opportunity to verify instructions and optimize execution at runtime.

### Q5. What is the JIT compiler?

**Answer:**

The Just-In-Time compiler is part of the JVM runtime. It compiles bytecode into native machine code, often focusing on code that executes frequently.

This can improve performance because native code avoids repeatedly interpreting the same instructions. The JVM can also use runtime profiling information to optimize code based on observed execution behavior.

JIT compilation is a runtime optimization; Java code does not need to be manually compiled into native code by the developer.

### Q6. Is Java purely object-oriented? Why or why not?

**Answer:**

No. Java supports object-oriented programming, but it also has primitive types such as `int`, `char`, and `boolean`.

Primitive values are not objects and do not have methods. Wrapper classes such as `Integer` and `Character` provide object representations when an object is needed.

Java is therefore strongly object-oriented, but not purely object-oriented.

### Q7. Is Java pass-by-value or pass-by-reference?

**Answer:**

Java is always **pass-by-value**.

When a primitive is passed to a method, the method receives a copy of the primitive value. When an object is passed, the method receives a copy of the reference value.

Both the caller and method parameter can refer to the same object, so the method can mutate that object. However, assigning a new object to the parameter does not change the caller’s reference.

```java
class Person {
    String name;
}

static void update(Person person) {
    person.name = "Updated"; // Mutates the shared object
    person = new Person();   // Reassigns only the local parameter
}
```

This is why Java can appear to behave like pass-by-reference for object mutation, but it is still pass-by-value.

---

## B. Variables, Types, and Operators

### Q8. What is the difference between primitive and reference types?

**Answer:**

A primitive variable stores a primitive value, such as an integer or boolean. A reference variable stores a reference to an object or array.

For example:

```java
int count = 10;
String name = "Java";
```

`count` contains the integer value. `name` contains a reference to a `String` object.

A reference can also be `null`, which means it does not refer to an object. Primitive variables cannot be assigned `null`.

### Q9. What is the difference between local, instance, and static variables?

**Answer:**

- **Local variable:** Declared inside a method or block. It is usable only within that scope and must be assigned before use.
- **Instance variable:** Declared in a class outside methods and without `static`. Each object has its own instance state.
- **Static variable:** Declared with `static`. It belongs to the class and is shared by instances of that class.

For example, an employee’s `name` is usually instance state, while a company name shared by all employees may be represented as a static field.

### Q10. Do local variables receive default values?

**Answer:**

No. Java requires local variables to be definitely assigned before they are read.

```java
int value;
// System.out.println(value); // Compile-time error
```

Instance fields and array elements do receive default values, such as `0` for numeric primitives and `null` for reference types.

This distinction helps prevent accidental use of uninitialized local data.

### Q11. What is the difference between widening and narrowing conversion?

**Answer:**

**Widening** converts a value to a compatible type with a broader range and is generally implicit:

```java
int number = 10;
long result = number;
```

**Narrowing** converts to a type that may not represent the original value or precision, so it requires an explicit cast:

```java
double value = 9.8;
int whole = (int) value; // 9
```

Narrowing a floating-point value to an integer truncates toward zero; it does not round to the nearest integer.

### Q12. Why does `byte + byte` produce an `int`?

**Answer:**

Java applies binary numeric promotion to arithmetic operands. The `byte`, `short`, and `char` types are promoted to `int` before most arithmetic operations.

```java
byte a = 10;
byte b = 20;

// byte result = a + b; // Compile-time error
int result = a + b;
```

The result must be stored in an `int`, or explicitly cast back if the programmer can ensure the value fits.

### Q13. What is the difference between `&&` and `&`?

**Answer:**

For boolean expressions:

- `&&` is short-circuit AND. If the left side is `false`, the right side is not evaluated.
- `&` evaluates both sides.

```java
if (name != null && name.length() > 3) {
    // Safe because the second condition runs only when name is not null
}
```

The `&` operator is also used for bitwise AND on integral values. Prefer `&&` for ordinary conditional logic when short-circuit behavior is intended.

### Q14. What does `var` mean in Java?

**Answer:**

`var` lets the compiler infer the type of a local variable from its initializer.

```java
var message = "Hello"; // Inferred as String
```

The variable remains statically typed. It cannot later be assigned a value of an unrelated type.

`var` is not available for fields or method parameters and must have an initializer.

---

## C. Methods and OOP

### Q15. What is method overloading? How does Java choose the method?

**Answer:**

Method overloading means declaring multiple methods with the same name but different parameter lists.

```java
int add(int a, int b) { ... }
double add(double a, double b) { ... }
int add(int a, int b, int c) { ... }
```

The compiler selects an overload using the argument types and Java’s method-invocation rules. The return type alone is not enough to distinguish overloaded methods.

Overloading is called compile-time polymorphism because the compiler determines which signature is invoked.

### Q16. What is method overriding?

**Answer:**

Method overriding occurs when a subclass provides a compatible implementation of an inherited instance method.

```java
class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}
```

When an overridden method is called through a superclass reference, the implementation is selected according to the actual object type at runtime.

This is the basis of runtime polymorphism.

### Q17. What is the difference between overloading and overriding?

**Answer:**

| Overloading | Overriding |
|---|---|
| Same method name, different parameter list | Subclass provides compatible implementation of inherited instance method |
| Usually within the same class, but can occur across inheritance | Requires inheritance |
| Selected at compile time | Implementation selected at runtime |
| Return type alone cannot distinguish overloads | Return type must be same or covariant |
| Static methods can be overloaded | Static methods are hidden, not overridden |

### Q18. Explain encapsulation with a practical example.

**Answer:**

Encapsulation means keeping an object’s state controlled by the class rather than allowing callers to modify it arbitrarily.

For example, a bank account should not expose its balance as a public field. Instead, it can provide a `deposit()` method that validates the amount and a `getBalance()` method to read the balance.

This ensures that callers cannot bypass the account’s rules. Encapsulation also allows the internal representation to change without requiring callers to change their code.

### Q19. What is inheritance, and when should it be used?

**Answer:**

Inheritance allows a subclass to derive behavior and type compatibility from a superclass. It models an **is-a** relationship.

For example, `Car extends Vehicle` means a car is a vehicle and should be usable wherever a vehicle is expected.

Inheritance is appropriate when the subclass genuinely satisfies the superclass contract. It should not be used only to reuse a few methods. If one class merely uses another class’s functionality, composition may be a better design.

### Q20. Why does Java not support multiple inheritance of classes?

**Answer:**

If a class inherited from two classes that defined the same method or state, it could be unclear which implementation or member should be used. This is often described as the diamond problem.

Java avoids this ambiguity by allowing a class to extend only one class. It supports implementing multiple interfaces, which provide multiple type contracts. If interface default methods conflict, the implementing class must resolve the conflict explicitly.

### Q21. What is polymorphism? Explain with an example.

**Answer:**

Polymorphism allows code to work with a common parent type or interface while the actual object provides different behavior.

```java
Payment payment = new UpiPayment();
payment.pay(500);
```

The variable is declared as `Payment`, but the object is `UpiPayment`. Calling `pay()` executes the implementation provided by `UpiPayment`.

This allows new implementations, such as `CardPayment`, to be added without changing client code that depends only on the `Payment` interface.

### Q22. What is abstraction, and how is it different from encapsulation?

**Answer:**

**Abstraction** focuses on exposing essential operations while hiding implementation details. A caller knows what an object can do, but does not need to know how it does it.

**Encapsulation** focuses on protecting internal state and controlling access to it.

For example, a `Payment` interface abstracts the operation of making a payment. A concrete payment class encapsulates its internal data and implementation.

They are related but solve different design concerns: abstraction simplifies what a caller sees; encapsulation protects how an object is implemented.

### Q23. What is the difference between an abstract class and an interface?

**Answer:**

An abstract class is useful when related classes need shared state, constructors, or common implementation. It can contain both abstract and concrete methods.

An interface is useful for defining a contract or capability that different classes can implement. A class can implement multiple interfaces, but it can extend only one class.

Use an abstract class when there is a meaningful shared base implementation. Use an interface when you want to define behavior that can be implemented by otherwise unrelated classes.

### Q24. Can an abstract class have a constructor?

**Answer:**

Yes. An abstract class can define constructors, and those constructors execute when a concrete subclass object is created.

The abstract class itself cannot be instantiated directly, but its constructor can initialize fields shared by subclasses.

```java
abstract class Vehicle {
    private final String model;

    Vehicle(String model) {
        this.model = model;
    }
}
```

A concrete subclass must call an appropriate superclass constructor.

### Q25. Can an interface have implemented methods?

**Answer:**

Yes. Modern Java interfaces can contain:

- **Default methods:** Instance methods with a body.
- **Static methods:** Called through the interface name.
- **Private methods:** Helper methods used within the interface’s implementation.

These features allow interfaces to provide shared behavior while remaining primarily a contract for implementing classes.

### Q26. What is composition, and how does it differ from inheritance?

**Answer:**

Composition means one object contains or uses another object to provide functionality. It models a **has-a** relationship.

For example, a `Car` has an `Engine`. A car does not need to inherit from `Engine`.

Inheritance models **is-a**, such as `Car` being a `Vehicle`. Composition often gives more flexibility because the contained implementation can be replaced without changing the inheritance hierarchy.

### Q27. What is the Liskov Substitution Principle?

**Answer:**

The Liskov Substitution Principle states that an object of a subtype should be usable wherever its parent type is expected without breaking the correctness of the program.

A subclass should preserve the behavioral expectations of the superclass. It should not unexpectedly strengthen preconditions, weaken postconditions, or violate invariants.

For example, if a method accepts a `Vehicle` and expects `start()` to start the vehicle, every subtype should honor that behavior.

---

## D. Constructors, Access, and Modifiers

### Q28. What is a constructor? How is it different from a method?

**Answer:**

A constructor initializes a newly created object. Its name matches the class name, and it has no return type.

A method represents behavior and is invoked using a method call. A constructor is invoked as part of object creation and cannot be called like an ordinary method.

Constructors can be overloaded, but they are not inherited or overridden.

### Q29. What is the difference between a default constructor and a no-argument constructor?

**Answer:**

A **default constructor** is the no-argument constructor generated by the compiler when the class declares no constructors.

A **no-argument constructor** is any constructor that takes no parameters, whether written by the developer or generated by the compiler.

If a class declares any constructor, the compiler does not generate the default constructor automatically.

### Q30. Explain constructor chaining.

**Answer:**

Constructor chaining means one constructor invokes another constructor.

- `this(...)` invokes another constructor in the same class.
- `super(...)` invokes a superclass constructor.

This avoids duplicating initialization logic and ensures superclass state is initialized before subclass-specific initialization completes.

In Java 17, an explicit `this(...)` or `super(...)` constructor invocation must be the first statement in the constructor.

### Q31. What is the difference between `this` and `super`?

**Answer:**

`this` refers to the current object. It is commonly used to distinguish a field from a parameter or to invoke another constructor in the same class.

`super` is used to access an accessible superclass member or invoke a superclass constructor. It is especially useful when a subclass overrides a method but still needs to call the superclass implementation.

### Q32. Explain Java access modifiers.

**Answer:**

- `private`: Accessible only within the declaring top-level class’s enclosing access context.
- Package-private: Accessible by types in the same package.
- `protected`: Accessible in the same package and by subclasses, subject to protected-access rules.
- `public`: Accessible wherever the declaring type is accessible.

Access modifiers support encapsulation by limiting which parts of a program can use a member.

### Q33. What is the difference between `static` and instance members?

**Answer:**

A static member belongs to the class and is shared rather than stored separately in every object.

An instance member belongs to an individual object, so each object has its own instance field values.

A static method does not have a `this` reference and cannot directly access instance members. It must use an object reference to access instance state.

### Q34. What does `final` mean for a variable, method, and class?

**Answer:**

- A **final variable** can be assigned only once.
- A **final method** cannot be overridden.
- A **final class** cannot be subclassed.

A final reference does not make the referenced object immutable. It only prevents the reference from being reassigned.

### Q35. Can a static method be overridden?

**Answer:**

No. Static methods belong to classes and are resolved using the declared type rather than the runtime object type.

A subclass can declare a static method with the same signature, but that is called **method hiding**, not overriding.

This is different from instance-method overriding, where runtime dispatch selects the implementation based on the actual object.

---

## E. Strings and Object Contracts

### Q36. Why is `String` immutable in Java?

**Answer:**

Once created, a `String` object’s content cannot be changed. Operations such as `replace()` or `toUpperCase()` return a new string rather than modifying the original.

Immutability allows strings to be safely shared, supports string pooling, and allows implementations to cache information such as hash codes. It also reduces the risk of accidental changes to values used in configuration or security-sensitive operations.

### Q37. What is the String pool?

**Answer:**

The String pool stores canonical string instances. String literals with the same content can refer to the same pooled object.

```java
String a = "Java";
String b = "Java";
```

For these literals, `a` and `b` refer to the same pooled string. However, code should use `equals()` to compare string content, not `==`, because `==` compares reference identity.

### Q38. What is the difference between `String`, `StringBuilder`, and `StringBuffer`?

**Answer:**

- `String` is immutable. Operations that appear to modify it return a new string.
- `StringBuilder` is mutable and is commonly used for repeated string construction.
- `StringBuffer` is also mutable, but its methods are synchronized.

For ordinary local string construction, `StringBuilder` is generally the preferred choice. `StringBuffer` is mainly relevant to legacy or specific synchronized use cases.

### Q39. Why is `==` not recommended for comparing strings?

**Answer:**

For references, `==` checks whether both references point to the same object. It does not compare the characters.

Two separate `String` objects can contain the same text but have different identities.

```java
String a = new String("Java");
String b = new String("Java");

System.out.println(a == b);      // false
System.out.println(a.equals(b)); // true
```

Use `equals()` for content comparison.

### Q40. What is the contract between `equals()` and `hashCode()`?

**Answer:**

If two objects are equal according to `equals()`, they must return the same `hashCode()` value.

The reverse is not required: two unequal objects can have the same hash code.

When overriding `equals()`, the class should also override `hashCode()` so that both methods describe the same equality-relevant state. Otherwise, hashing-based algorithms may behave incorrectly.

### Q41. What is the difference between `Comparable` and `Comparator`?

**Answer:**

`Comparable` defines a type’s natural ordering through its `compareTo()` method. The class itself implements the ordering.

`Comparator` defines an external comparison strategy. It is useful when the same type needs multiple orderings, such as sorting employees by ID, name, or salary.

A comparison should consistently return a negative value, zero, or a positive value according to the intended ordering.

---

## F. Wrappers, Enums, and Nested Types

### Q42. What are wrapper classes?

**Answer:**

Wrapper classes represent primitive values as objects. Examples include `Integer` for `int`, `Double` for `double`, and `Boolean` for `boolean`.

They are useful when an API requires an object or when a value may need to represent absence using `null`. Wrapper classes are immutable.

### Q43. What are autoboxing and unboxing?

**Answer:**

Autoboxing is the automatic conversion from a primitive to its wrapper type:

```java
Integer value = 10;
```

Unboxing is the reverse conversion:

```java
int number = value;
```

Unboxing a `null` wrapper causes a `NullPointerException`, because there is no primitive value to extract.

### Q44. Why should wrapper objects not generally be compared with `==`?

**Answer:**

`==` compares object identity when used with references. Wrapper implementations may cache some values, so two variables can sometimes refer to the same wrapper object and sometimes to different objects.

This behavior should not be used to determine numeric equality. Use `equals()` or compare the unboxed primitive values.

### Q45. What is an enum, and when should it be used?

**Answer:**

An enum defines a fixed set of named constants, such as order statuses or priority levels.

Enums are safer and more expressive than using arbitrary strings or numeric codes because the compiler can restrict values to the declared constants.

Enums can also contain fields, constructors, and methods, allowing each constant to carry additional behavior or data.

### Q46. What is the difference between a static nested class and an inner class?

**Answer:**

A static nested class does not require an instance of the outer class. It behaves like a class nested for organizational purposes.

A non-static inner class is associated with an instance of the outer class and can directly access that instance’s members.

Use a static nested class when the nested type does not need access to a particular outer object.

### Q47. What is an anonymous class?

**Answer:**

An anonymous class is a class declared and instantiated in a single expression, usually to provide a one-off implementation of an interface or abstract class.

It is useful when a named class would add unnecessary structure. For a functional interface, a lambda is often more concise, but anonymous classes can still be useful when additional fields or multiple methods are required.

---

## G. Modern Java Features

### Q48. What is a record, and why was it introduced?

**Answer:**

A record is a concise class form intended primarily for transparent data carriers.

```java
record Employee(int id, String name) {
}
```

The compiler generates component fields, accessors, `equals()`, `hashCode()`, and `toString()`.

Records reduce boilerplate for data-oriented types. They are shallowly immutable: their component fields are final, but a component may refer to a mutable object.

### Q49. What is a sealed class?

**Answer:**

A sealed class or interface restricts which types can directly extend or implement it.

The permitted subclasses are declared using `permits`. Each permitted direct subtype must be declared `final`, `sealed`, or `non-sealed`.

Sealed types are useful when a domain has a controlled set of variants, such as a result type that can be either success or failure.

### Q50. What is pattern matching for `instanceof`?

**Answer:**

Pattern matching for `instanceof` combines a type check with a variable declaration.

```java
if (obj instanceof String text) {
    System.out.println(text.length());
}
```

If the condition is true, `text` is available as a `String` in the permitted scope. This removes the need for a separate cast and makes the code clearer.

### Q51. What is a text block?

**Answer:**

A text block is a multiline string literal delimited by triple quotes.

```java
String json = """
        {
          "name": "Ravi",
          "active": true
        }
        """;
```

Text blocks are useful for multiline content such as JSON, SQL, or formatted text because they reduce escaping and concatenation.

---

## H. JVM, Memory, and Class Loading

### Q52. Explain the main JVM memory areas.

**Answer:**

The JVM has several runtime memory areas:

- **Heap:** Stores objects and arrays. It is shared among application threads and managed by garbage collection.
- **JVM stack:** Each thread has its own stack, containing method frames and local execution state.
- **Method area:** A logical JVM area for class-level structures and metadata. HotSpot commonly stores class metadata in native-memory Metaspace.
- **Program counter:** Tracks the current JVM instruction for a thread.
- **Native method stack:** Supports execution of native methods.

The heap is where most Java objects are allocated, while stack frames hold method execution state.

### Q53. What is a stack frame?

**Answer:**

A stack frame is created for a method invocation. It stores information required to execute that method, including local variables, intermediate computation state, and return information.

When the method completes, its frame is removed from the thread’s JVM stack.

A method’s local reference may point to an object on the heap, but the reference itself is part of the method’s local execution state.

### Q54. How does garbage collection work?

**Answer:**

Garbage collection identifies objects that are no longer reachable from GC roots and reclaims their memory.

GC roots can include active stack references, static references, and references maintained by the JVM or native code.

An object is eligible for collection when it is unreachable, but eligibility does not mean it will be collected immediately. The JVM decides when collection occurs.

### Q55. Can Java applications have memory leaks?

**Answer:**

Yes. Java memory leaks occur when objects remain reachable even though the application no longer needs them.

For example, a long-lived static field may keep an object graph reachable indefinitely. A cache that retains entries without a removal strategy can also cause memory usage to grow.

Garbage collection cannot reclaim objects that are still reachable, even if the application has no practical use for them.

### Q56. Does calling `System.gc()` guarantee garbage collection?

**Answer:**

No. `System.gc()` requests that the JVM perform garbage collection, but the JVM is not required to perform it immediately—or at all in response to that request.

Applications should not depend on explicit GC calls for correctness. Memory management should be designed around object reachability and appropriate resource usage.

### Q57. What is class loading?

**Answer:**

Class loading is the process by which the JVM locates a class’s binary representation and makes its runtime representation available.

The JVM then links and initializes the class as required.

Class loading is important because Java applications do not necessarily load every class at startup. Classes can be loaded when they are first needed.

### Q58. Explain loading, linking, and initialization.

**Answer:**

- **Loading:** Finds the class bytecode and creates its runtime representation.
- **Linking:** Includes verification, preparation, and resolution.
  - Verification checks bytecode validity.
  - Preparation allocates class-level storage and assigns default values.
  - Resolution converts symbolic references into direct references as required.
- **Initialization:** Executes static field initializers and static initializer blocks.

This process makes the class ready for use by the application.

### Q59. What is the parent-delegation model in class loading?

**Answer:**

In the parent-delegation model, a class loader asks its parent to load a class before attempting to load it itself.

This helps avoid loading duplicate definitions of core Java classes and supports a consistent class-loading hierarchy.

Custom class loaders may alter the delegation behavior for specialized needs, such as application servers or plugin systems.

---

## I. Practical and Scenario-Based Questions

### Q60. You need to represent a payment method that may be a card, UPI, or wallet. Which OOP concepts would you use?

**Answer:**

I would define a `Payment` interface with a method such as `pay(amount)`. Each payment method would implement that interface.

The interface provides **abstraction** by exposing the payment operation without exposing implementation details. The concrete classes provide **polymorphism**, because client code can invoke `pay()` through the `Payment` reference and get the correct implementation at runtime.

This design also reduces coupling: the client depends on the contract rather than a specific payment implementation.

### Q61. A subclass overrides a method, but a superclass reference points to the subclass object. Which implementation runs?

**Answer:**

The overridden implementation in the actual object runs.

```java
Animal animal = new Dog();
animal.sound();
```

If `Dog` overrides `sound()`, the JVM dispatches the call to `Dog.sound()`.

The declared reference type determines which methods are available at compile time. The actual object type determines the overridden instance-method implementation at runtime.

### Q62. A method receives an object and assigns a new object to its parameter. Will the caller’s reference change?

**Answer:**

No. The method receives a copy of the reference value.

Reassigning the parameter changes only that local copy. The caller’s variable continues to refer to its original object.

However, if the method modifies the object through the parameter before reassigning it, the caller can observe those mutations because both references initially point to the same object.

### Q63. You need a class whose instances should not be extended. Which modifier would you use?

**Answer:**

Use `final` on the class.

```java
final class Utility {
}
```

This prevents subclasses from extending it. A final class can still be instantiated unless its constructors prevent that.

This is useful for types whose design or invariants should not be altered through inheritance.

### Q64. You need a data-transfer type containing an ID and name with minimal boilerplate. What would you use?

**Answer:**

For Java 17, a record is a good fit:

```java
record EmployeeDto(int id, String name) {
}
```

The compiler generates accessors and value-oriented methods such as `equals()`, `hashCode()`, and `toString()`.

Records are appropriate when the primary purpose of the type is to carry data rather than maintain complex mutable state.

### Q65. You need to represent a result that can only be success or failure. What Java feature can help?

**Answer:**

A sealed interface can restrict the permitted implementations.

```java
sealed interface Result permits Success, Failure {
}

record Success(String value) implements Result {
}

record Failure(String message) implements Result {
}
```

This makes the set of supported result variants explicit and controlled. It can improve readability and help ensure that callers consider the known cases.

### Q66. A `String` variable is reassigned after calling `replace()`. Why does the original string not change?

**Answer:**

`String` is immutable. The `replace()` method returns a new string containing the modified content; it does not alter the existing object.

```java
String text = "Java";
text.replace("J", "K"); // Returned value is ignored
System.out.println(text); // Java
```

To use the result, assign it:

```java
text = text.replace("J", "K");
```

The variable now refers to the new string, while the original string remains unchanged.

### Q67. Why might `Integer a = 1000; Integer b = 1000; a == b` return `false`?

**Answer:**

Because `==` compares the references, not the numeric values.

Wrapper implementations may cache some values, but code should not depend on wrapper identity. Values outside a typical cache range may be represented by separate wrapper objects.

Use:

```java
a.equals(b)
```

or compare primitive values after unboxing when numeric equality is intended.

### Q68. A class has a static initializer and an instance initializer. Which runs first?

**Answer:**

The static initializer runs when the class is initialized, before the instance is initialized.

For object creation, instance field initializers and instance initializer blocks execute as part of the object initialization process, after superclass construction and before the constructor body for that class.

Static initialization occurs once per class initialization; instance initialization occurs for each new object.

### Q69. Why should `LocalDateTime` not be used alone to store a globally meaningful event timestamp?

**Answer:**

`LocalDateTime` contains a date and time but no timezone or UTC offset. The same local date and time can correspond to different instants in different regions.

For a globally meaningful timestamp, use `Instant` or a timezone-aware type such as `ZonedDateTime` or `OffsetDateTime`, depending on whether the original timezone or offset must be preserved.

### Q70. What is the difference between a compile-time error and a runtime error?

**Answer:**

A compile-time error is detected by the compiler before the program runs. Examples include assigning a `String` to an `int` variable or calling a method that does not exist for the declared type.

A runtime error occurs while the program is executing. Examples include accessing an array with an invalid index or unboxing a `null` wrapper.

Compile-time checks catch many invalid operations before execution, but they cannot prevent every runtime failure.

---

# 43. Revision Checklist

## Fundamentals
- [ ] JDK, JRE, JVM
- [ ] Bytecode and JIT
- [ ] Primitive and reference types
- [ ] Default values and local-variable initialization
- [ ] Widening, narrowing, and numeric promotion
- [ ] Operators and control flow
- [ ] Methods, overloading, varargs, recursion
- [ ] Java pass-by-value

## OOP
- [ ] Class and object
- [ ] Encapsulation
- [ ] Inheritance and composition
- [ ] Compile-time and runtime polymorphism
- [ ] Abstraction
- [ ] Abstract classes and interfaces
- [ ] Constructors and initialization order
- [ ] `this`, `super`, access modifiers
- [ ] `static` and `final`

## Language and APIs
- [ ] `Object` methods
- [ ] `equals()` and `hashCode()` contracts
- [ ] String immutability and pool
- [ ] `StringBuilder` and `StringBuffer`
- [ ] Wrapper classes and boxing
- [ ] Enums
- [ ] Nested and inner classes
- [ ] Records and sealed types
- [ ] Packages and imports
- [ ] Generics and type erasure
- [ ] Annotations and reflection
- [ ] Date/time API
- [ ] Regular expressions
- [ ] Basic file I/O

## JVM
- [ ] Heap, stack, and class metadata
- [ ] Garbage collection and reachability
- [ ] Memory leaks
- [ ] Class loading and initialization
- [ ] Java 8–17 feature timeline

**Suggested interview practice:** For each OOP principle, explain the definition, draw the relationship, provide a small code example, and describe one real application design where it helps.
