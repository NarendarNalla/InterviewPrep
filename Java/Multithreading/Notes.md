## **1. Synchronous Execution**

**Synchronous execution means tasks execute one after another.** The next task waits until the current task finishes.

### **Real-time example**

Imagine you are at a restaurant:

1. You place an order.
2. The waiter sends the order to the kitchen.
3. You wait until the food is prepared.
4. You receive your food.
5. Then you place another order.

You cannot proceed with the next step until the current operation completes.

### **Java example**

```java

public class SynchronousExample {

    public static void task1() {
        System.out.println("Task 1 Started");
        System.out.println("Task 1 Completed");
    }

    public static void task2() {
        System.out.println("Task 2 Started");
        System.out.println("Task 2 Completed");
    }

    public static void main(String[] args) {

        task1();
        task2();

        System.out.println("Main Completed");
    }
}
```

**Output:**

```text

Task 1 Started
Task 1 Completed
Task 2 Started
Task 2 Completed
Main Completed
```

Task 2 starts only after Task 1 completes.

## **2. Asynchronous Execution**

**Asynchronous execution means a task can start executing without making the caller wait for it to finish.**

The caller can continue doing other work while the task executes in the background.

### **Real-time example**

Imagine ordering food through Swiggy:

1. You place an order.
2. The restaurant receives the order.
3. You continue watching a movie.
4. The restaurant prepares your food in the background.
5. You receive a notification when the food is ready.

You don't need to wait on the ordering screen.

### **Java example using Thread**

```java

public class AsynchronousExample {

    public static void task1() {
        System.out.println("Task 1 Started");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Task 1 Completed");
    }

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> task1());

        t1.start();

        System.out.println("Main Completed");
    }
}
```

**Possible output:**

```text

Task 1 Started
Main Completed
Task 1 Completed
```

Here:

- `t1.start()` starts a separate thread.
- The main thread doesn't wait for Task 1.
- Main continues executing.
- Task 1 completes independently.

## **3. Synchronous vs Asynchronous**

| Synchronous                       | Asynchronous                                 |
| --------------------------------- | -------------------------------------------- |
| Blocking execution (caller waits) | Non-blocking execution (caller can continue) |
| Usually sequential                | Can execute concurrently                     |
| Simple to understand              | Requires handling coordination               |
| Caller waits for result           | Result can be received later                 |
| Example: Normal method call       | Example: Thread, CompletableFuture           |

## **4. Java CompletableFuture Example**

A common way to implement asynchronous programming in modern Java is `CompletableFuture`.

```java

import java.util.concurrent.CompletableFuture;

public class Main {

    public static void main(String[] args) {

        CompletableFuture<Void> future =
                CompletableFuture.runAsync(() -> {

                    System.out.println("Task Started");

                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    System.out.println("Task Completed");
                });

        System.out.println("Main Thread Continues");

        future.join();
    }
}
```

Here:

- `runAsync()` executes the task asynchronously.
- Main thread continues execution.
- `join()` waits until the asynchronous task completes.

## **5. Real-world backend examples**

| Scenario                                       | Execution    |
| ---------------------------------------------- | ------------ |
| User login and password validation             | Synchronous  |
| REST API waiting for database response         | Synchronous  |
| Sending email after registration               | Asynchronous |
| Processing Kafka messages                      | Asynchronous |
| Generating reports in background               | Asynchronous |
| Calling multiple independent APIs concurrently | Asynchronous |

**Important interview point:**

- Synchronous does not necessarily mean single-threaded.
- Asynchronous does not necessarily mean multithreaded.
- Synchronous/asynchronous describes how execution and completion are coordinated.
- Blocking/non-blocking describes whether the caller waits.

**Interview question:** Can asynchronous execution happen in a single-threaded environment?

Yes. JavaScript's event loop is a common example. Asynchronous operations can be handled without creating a new thread for every operation.

### This might also interest you.

Ad

Ad options

[Learn more](https://www.dynatrace.com/info/ebooks/kubernetes-platform-observability-best-practices-guide/?utm_source=chatgpt\&utm_medium=cpc\&utm_term=ebook-kubernetes-best-practices\&utm_campaign=apac-p1-all-en-non-brand\&utm_content=copy_1-image_icon_container&%6Fppref=gAAAAABrKryQLOrYw9WtznP9CbLMFxzcMxPve1T8JMtv-qhaROu9XiPOy8m5NO7YC2yEJGZB302yjPLyLG3s7yJDyriBSsFDVvzswz7V-UbubzYQWDs4bvYw\&olref=gAAAAABrKryQkT5gKwjOSttxTK_AMihAA-taKfHCAwjOhp5p6Hp07XeML66zpEi9YJRNpijI1E6-atSleA9YDKRJBkOALKENcUbNcnmegj1msYOlmoYRF4ExcvCw4Jh_63amFbefPrGRwsomPdvrb5DKLDf-9IiNRww)

explain completable future in more with other examples and methods usages and also for the Future too

# **Java Future and CompletableFuture**

In Java, `Future` and `CompletableFuture` are used to handle asynchronous tasks and retrieve their results.

Both belong to Java's concurrency API, but `CompletableFuture` provides much more functionality.

Let's understand them from a Java backend interview perspective, with code examples and commonly used methods.

## **1. What is Future?**

`Future` represents the result of an asynchronous computation.

Imagine you are calling an external payment service. Instead of waiting for the response immediately, you submit the task and receive a `Future` object.

Later, you can retrieve the result.

### **Example: Future using ExecutorService**

```java

import java.util.concurrent.*;

public class FutureExample {

    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<Integer> future = executor.submit(() -> {

            System.out.println("Task Started");

            Thread.sleep(3000);

            System.out.println("Task Completed");

            return 100;
        });

        System.out.println("Main thread continues");

        Integer result = future.get();

        System.out.println("Result: " + result);

        executor.shutdown();
    }
}
```

**Possible output:**

```text

Task Started
Main thread continues
Task Completed
Result: 100
```

### **Execution flow**

1. `submit()` submits the task to the executor.
2. Executor executes the task in a worker thread.
3. Main thread continues.
4. `future.get()` waits until the result becomes available.
5. Once completed, the result is returned.

**Important:** `future.get()` is a blocking operation.

## **2. Important Future methods**

| Method               | Purpose                                                 |
| -------------------- | ------------------------------------------------------- |
| `get()`              | Gets result; blocks until completion                    |
| `get(timeout, unit)` | Waits for a specified duration                          |
| `isDone()`           | Checks whether task is completed                        |
| `isCancelled()`      | Checks whether task was cancelled                       |
| `cancel(true)`       | Attempts to cancel and interrupt running task           |
| `cancel(false)`      | Attempts cancellation without interrupting running task |

### **Example: isDone()**

```java

Future<Integer> future = executor.submit(() -> {

    Thread.sleep(3000);

    return 100;
});

System.out.println(future.isDone());

Thread.sleep(4000);

System.out.println(future.isDone());

System.out.println(future.get());
```

Output:

```text

false
true
100
```

### **Example: get with timeout**

```java

Integer result = future.get(2, TimeUnit.SECONDS);
```

If the task doesn't complete within two seconds, Java throws:

```text

TimeoutException
```

### **Limitations of Future**

This is where `CompletableFuture` becomes useful.

- Cannot easily chain multiple asynchronous tasks.
- Cannot easily combine multiple Future results.
- No built-in callback mechanism such as `thenApply()`.
- Calling `get()` blocks the current thread.
- Exception handling and task composition are less convenient.

## **3. What is CompletableFuture?**

`CompletableFuture` was introduced in **Java 8**.

It implements both:

- `Future`
- `CompletionStage`

It allows us to execute asynchronous tasks, process their results, chain operations, combine multiple tasks and handle exceptions without manually blocking the calling thread at every step.

### **Basic syntax**

```java

CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> 100);
```

Here:

- `supplyAsync()` executes a task asynchronously.
- It returns a `CompletableFuture`.
- The task returns `100`.
- We can process the result when it becomes available.

### **Two important methods to create CompletableFuture**

**1. runAsync()**

Use it when your asynchronous task does not return anything.

```java

CompletableFuture<Void> future =
        CompletableFuture.runAsync(() -> {

            System.out.println("Sending Email");

        });
```

**2. supplyAsync()**

Use it when your asynchronous task returns a value.

```java

CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> {

            return 100;

        });
```

| Method          | Return type               | Usage           |
| --------------- | ------------------------- | --------------- |
| `runAsync()`    | `CompletableFuture<Void>` | No return value |
| `supplyAsync()` | `CompletableFuture<T>`    | Returns a value |

Both have overloads that accept a custom `Executor`.

## **4. Important CompletableFuture methods**

This is the most important section for interviews.

### **A. thenApply()**

**Purpose:** Transform the result of the previous asynchronous task.

Example: Fetch employee salary and increase it by 20%.

```java

CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> 50000)
                .thenApply(salary -> salary + (salary * 20 / 100));

System.out.println(future.join());
```

Output:

```text

60000
```

Execution:

```text

supplyAsync()
     |
     v
  50000
     |
     v
 thenApply()
     |
     v
  60000
```

Use `thenApply()` when you want to transform a result.

### **B. thenAccept()**

**Purpose:** Consume the result without returning another value.

```java

CompletableFuture.supplyAsync(() -> 50000)
        .thenAccept(salary -> {

            System.out.println("Employee Salary: " + salary);

        });
```

Output:

```text

Employee Salary: 50000
```

Return type: `CompletableFuture<Void>`.

**Difference:**

- `thenApply()` transforms and returns a value.
- `thenAccept()` consumes a value but doesn't return a result.

### **C. thenRun()**

**Purpose:** Execute another task after the previous task completes.

It does not receive the previous task's result.

```java

CompletableFuture.supplyAsync(() -> {

    System.out.println("Fetching Employee");

    return 100;

}).thenRun(() -> {

    System.out.println("Employee Fetch Completed");

});
```

Output:

```text

Fetching Employee
Employee Fetch Completed
```

**Difference between the three:**

| Method         | Receives previous result? | Returns a new result? |
| -------------- | ------------------------- | --------------------- |
| `thenApply()`  | Yes                       | Yes                   |
| `thenAccept()` | Yes                       | No                    |
| `thenRun()`    | No                        | No                    |

### **D. thenCompose()**

**Purpose:** Chain two dependent asynchronous operations.

This is particularly useful in microservices.

Example:

1. Fetch employee details.
2. Use employee ID to fetch department details.

```java

import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {

        CompletableFuture<String> future =
                CompletableFuture.supplyAsync(() -> {

                    return "Employee-101";

                }).thenCompose(employee ->

                        CompletableFuture.supplyAsync(() ->

                                employee + " - IT Department"

                        )
                );

        System.out.println(future.join());
    }
}
```

Output:

```text

Employee-101 - IT Department
```

**Why thenCompose?**

The second task depends on the first task's result.

It avoids creating a nested `CompletableFuture<CompletableFuture<T>>`.

### **E. thenCombine()**

**Purpose:** Combine results from two independent asynchronous tasks.

Example: Fetch employee details and salary independently, then combine them.

```java

CompletableFuture<String> employeeFuture =
        CompletableFuture.supplyAsync(() -> "John");

CompletableFuture<Integer> salaryFuture =
        CompletableFuture.supplyAsync(() -> 50000);

CompletableFuture<String> result =
        employeeFuture.thenCombine(salaryFuture,

                (employee, salary) ->
                        employee + " : " + salary
        );

System.out.println(result.join());
```

Output:

```text

John : 50000
```

Execution:

```text

Employee API --------\
                      \
                       thenCombine() ---> Final Result
                      /
Salary API ----------/
```

### **F. allOf()**

**Purpose:** Wait for multiple CompletableFuture tasks to complete.

Example: Call three independent services.

```java

CompletableFuture<String> user =
        CompletableFuture.supplyAsync(() -> "User Details");

CompletableFuture<String> orders =
        CompletableFuture.supplyAsync(() -> "Order Details");

CompletableFuture<String> payments =
        CompletableFuture.supplyAsync(() -> "Payment Details");

CompletableFuture<Void> all =
        CompletableFuture.allOf(user, orders, payments);

all.join();

System.out.println(user.join());
System.out.println(orders.join());
System.out.println(payments.join());
```

Output:

```text

User Details
Order Details
Payment Details
```

Important: `allOf()` returns `CompletableFuture<Void>`, not a collection of results. You retrieve individual results from their respective futures.

### **G. anyOf()**

**Purpose:** Complete when the first supplied CompletableFuture completes.

```java

CompletableFuture<String> api1 =
        CompletableFuture.supplyAsync(() -> {

            sleep(2000);
            return "API 1 Response";
        });

CompletableFuture<String> api2 =
        CompletableFuture.supplyAsync(() -> {

            sleep(1000);
            return "API 2 Response";
        });

CompletableFuture<Object> result =
        CompletableFuture.anyOf(api1, api2);

System.out.println(result.join());
```

Output:

```text

API 2 Response
```

Here API 2 finishes first.

Note: `anyOf()` waits for the first completion, not necessarily the first successful completion. If the first completion is exceptional, the resulting future completes exceptionally.

### **Difference between allOf() and anyOf()**

| allOf()                              | anyOf()                                      |
| ------------------------------------ | -------------------------------------------- |
| Waits for all tasks                  | Waits for the first completion               |
| Useful when all results are required | Useful when the first response is sufficient |
| Returns `CompletableFuture<Void>`    | Returns `CompletableFuture<Object>`          |

## **5. Exception handling in CompletableFuture**

This is another important interview topic.

### **A. exceptionally()**

**Purpose:** Handle an exception and provide a fallback result.

```java

CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> {

            if (true) {
                throw new RuntimeException("Something went wrong");
            }

            return 100;

        }).exceptionally(ex -> {

            System.out.println(ex.getMessage());

            return 0;
        });

System.out.println(future.join());
```

Output:

```text

Something went wrong
0
```

If the previous operation fails, `exceptionally()` handles the exception and returns a fallback value.

### **B. handle()**

**Purpose:** Handle both successful and exceptional execution.

```java

CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> {

            return 100;

        }).handle((result, exception) -> {

            if (exception != null) {
                return 0;
            }

            return result * 2;
        });

System.out.println(future.join());
```

Output:

```text

200
```

Here:

- `result` contains the successful result.
- `exception` contains the exception if something fails.

### **C. whenComplete()**

**Purpose:** Execute an action when the task completes, whether successfully or exceptionally.

```java

CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> 100)
                .whenComplete((result, exception) -> {

                    if (exception == null) {
                        System.out.println("Success: " + result);
                    } else {
                        System.out.println("Failed: " + exception);
                    }
                });

System.out.println(future.join());
```

Output:

```text

Success: 100
100
```

Unlike `handle()`, `whenComplete()` does not transform the result. It generally preserves the original outcome.

### **Difference between exception handling methods**

| Method            | Purpose                         | Can recover with a new value? |
| ----------------- | ------------------------------- | ----------------------------- |
| `exceptionally()` | Handles failure                 | Yes                           |
| `handle()`        | Handles success and failure     | Yes                           |
| `whenComplete()`  | Performs completion-side action | No, preserves the outcome     |

## **6. Other important CompletableFuture methods**

| Method                       | Purpose                                                          |
| ---------------------------- | ---------------------------------------------------------------- |
| `get()`                      | Retrieves result; blocks                                         |
| `join()`                     | Retrieves result; blocks, throws unchecked `CompletionException` |
| `getNow(value)`              | Returns result if available, otherwise fallback                  |
| `complete(value)`            | Manually completes the future                                    |
| `completeExceptionally(ex)`  | Manually completes it exceptionally                              |
| `isDone()`                   | Checks completion                                                |
| `isCompletedExceptionally()` | Checks exceptional completion                                    |
| `cancel(true)`               | Attempts cancellation                                            |
| `thenApplyAsync()`           | Applies transformation asynchronously                            |
| `thenAcceptAsync()`          | Consumes result asynchronously                                   |
| `thenRunAsync()`             | Runs next task asynchronously                                    |
| `orTimeout()`                | Completes exceptionally if timeout expires                       |
| `completeOnTimeout()`        | Completes with a fallback value on timeout                       |

### **Example: join() vs get()**

```java

CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> 100);

System.out.println(future.get());
System.out.println(future.join());
```

Both wait for the result.

The important difference:

- `get()` throws checked exceptions such as `InterruptedException` and `ExecutionException`.
- `join()` throws unchecked `CompletionException` when the computation fails.

### **Example: getNow()**

```java

CompletableFuture<Integer> future =
        new CompletableFuture<>();

System.out.println(future.getNow(0));

future.complete(100);

System.out.println(future.getNow(0));
```

Output:

```text

0
100
```

### **Example: complete()**

```java

CompletableFuture<Integer> future =
        new CompletableFuture<>();

future.complete(500);

System.out.println(future.join());
```

Output:

```text

500
```

This manually supplies the result.

### **Example: orTimeout()**

```java

CompletableFuture<String> future =
        CompletableFuture.supplyAsync(() -> {

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            return "Success";

        }).orTimeout(2, TimeUnit.SECONDS);

System.out.println(future.join());
```

The future completes exceptionally after the timeout if it hasn't completed already.

### **Example: completeOnTimeout()**

```java

CompletableFuture<String> future =
        CompletableFuture.supplyAsync(() -> {

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            return "Success";

        }).completeOnTimeout(
                "Default Response",
                2,
                TimeUnit.SECONDS
        );

System.out.println(future.join());
```

Possible output:

```text

Default Response
```

Unlike `orTimeout()`, this completes normally with a fallback value.

## **7. thenApply() vs thenApplyAsync()**

This is a common interview question.

Both transform the previous result, but they differ in execution scheduling.

**thenApply():**

```java

CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> 100)
                .thenApply(result -> result * 2);
```

The continuation may execute on the thread that completes the previous stage.

**thenApplyAsync():**

```java

CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> 100)
                .thenApplyAsync(result -> result * 2);
```

The continuation is scheduled asynchronously using the default executor (normally `ForkJoinPool.commonPool()`).

You can also supply your own executor:

```java

ExecutorService executor =
        Executors.newFixedThreadPool(5);

CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> 100, executor)
                .thenApplyAsync(result -> result * 2, executor);

System.out.println(future.join());

executor.shutdown();
```

| thenApply()                      | thenApplyAsync()                                      |
| -------------------------------- | ----------------------------------------------------- |
| May execute on completing thread | Schedules asynchronous execution                      |
| No separate executor required    | Uses default executor or supplied executor            |
| Useful for short transformations | Useful when you want explicit asynchronous scheduling |

Note: `Async` does not guarantee a new thread for every operation.

## **8. Future vs CompletableFuture**

This is a very important interview comparison.

| Feature                | Future                 | CompletableFuture                    |
| ---------------------- | ---------------------- | ------------------------------------ |
| Introduced             | Java 5                 | Java 8                               |
| Asynchronous execution | Yes                    | Yes                                  |
| Get result             | `get()`                | `get()`, `join()`                    |
| Non-blocking callbacks | No built-in callbacks  | Yes                                  |
| Chaining               | Not directly supported | `thenApply()`, `thenCompose()`       |
| Combining tasks        | Not directly supported | `thenCombine()`, `allOf()`           |
| Exception handling     | Limited                | `exceptionally()`, `handle()`        |
| Manual completion      | No                     | `complete()`                         |
| Timeout                | `get(timeout, unit)`   | `orTimeout()`, `completeOnTimeout()` |

## **9. Real-world Spring Boot microservices example**

Imagine you are building an e-commerce application.

When a user opens the order details page, you need to fetch:

1. User information from User Service.
2. Order information from Order Service.
3. Payment information from Payment Service.

These three API calls are independent.

Instead of calling them sequentially, you can call them asynchronously.

```java

@Service
public class OrderService {

    public CompletableFuture<String> getUser() {

        return CompletableFuture.supplyAsync(
                () -> "User Details"
        );
    }

    public CompletableFuture<String> getOrders() {

        return CompletableFuture.supplyAsync(
                () -> "Order Details"
        );
    }

    public CompletableFuture<String> getPayments() {

        return CompletableFuture.supplyAsync(
                () -> "Payment Details"
        );
    }

    public String getOrderDashboard() {

        CompletableFuture<String> user = getUser();

        CompletableFuture<String> orders = getOrders();

        CompletableFuture<String> payments = getPayments();

        CompletableFuture.allOf(
                user, orders, payments
        ).join();

        return user.join() + "\n"
                + orders.join() + "\n"
                + payments.join();
    }
}
```

This illustrates parallel execution of independent tasks.

**Production consideration:** For Spring Boot applications, prefer configuring a dedicated `ThreadPoolTaskExecutor` or another managed executor rather than relying blindly on the common ForkJoinPool. Also configure API timeouts, error handling and concurrency limits.

## **10. Interview revision cheat sheet**

**Creating asynchronous tasks**

| Method          | Usage          |
| --------------- | -------------- |
| `runAsync()`    | No result      |
| `supplyAsync()` | Returns result |

**Processing results**

| Method          | Usage                       |
| --------------- | --------------------------- |
| `thenApply()`   | Transform result            |
| `thenAccept()`  | Consume result              |
| `thenRun()`     | Execute next task           |
| `thenCompose()` | Chain dependent futures     |
| `thenCombine()` | Combine independent futures |

**Combining multiple tasks**

| Method    | Usage                  |
| --------- | ---------------------- |
| `allOf()` | Wait for all           |
| `anyOf()` | First completed future |

**Exception handling**

| Method            | Usage                     |
| ----------------- | ------------------------- |
| `exceptionally()` | Recover from failure      |
| `handle()`        | Handle success or failure |
| `whenComplete()`  | Perform completion action |

**Execution and timeout**

| Method                | Usage                            |
| --------------------- | -------------------------------- |
| `thenApplyAsync()`    | Async transformation             |
| `join()`              | Wait for result                  |
| `getNow()`            | Get available result or fallback |
| `orTimeout()`         | Timeout with exception           |
| `completeOnTimeout()` | Timeout with fallback            |

## **11. Practice interview questions**

Try answering these without looking at the explanation.

1. What is the difference between Future and CompletableFuture?
2. Why is `get()` considered a blocking operation?
3. What is the difference between `runAsync()` and `supplyAsync()`?
4. What is the difference between `thenApply()` and `thenCompose()`?
5. What is the difference between `thenApply()` and `thenApplyAsync()`?
6. What is the difference between `thenAccept()` and `thenRun()`?
7. How do you execute three independent API calls concurrently?
8. What is the difference between `allOf()` and `anyOf()`?
9. How do you handle exceptions in CompletableFuture?
10. What happens if one task fails inside `CompletableFuture.allOf()`?
11. Can we manually complete a CompletableFuture?
12. Does CompletableFuture always create a new thread?

**My recommendation for interview preparation:** Focus especially on `thenApply`, `thenCompose`, `thenCombine`, `allOf`, `exceptionally`, `handle`, and `thenApplyAsync`. These are particularly important for Java backend and microservices interviews.

callable, runnable , executorservice, Executor, submit and execut eusing this also give me examples suage and explain

# **Java Multithreading: Runnable, Callable, Executor, ExecutorService, submit() and execute()**

These are fundamental concepts in Java Multithreading and are closely related to `Future` and `CompletableFuture`.

Let's understand them in the order in which they are used in real Java backend applications.

## **1. Runnable**

`Runnable` is a functional interface used to represent a task that needs to be executed by a thread.

**Important characteristics:**

- Does not return any value.
- Cannot declare checked exceptions in its `run()` method.
- Has one abstract method: `run()`.

### **Example 1: Using Runnable**

```java

public class RunnableExample {

    public static void main(String[] args) {

        Runnable task = () -> {

            System.out.println("Task Started");

            System.out.println("Thread: "
                    + Thread.currentThread().getName());

            System.out.println("Task Completed");
        };

        Thread thread = new Thread(task);

        thread.start();
    }
}
```

Output:

```text

Task Started
Thread: Thread-0
Task Completed
```

### **Example 2: Runnable with Thread**

```java

public class Main {

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            System.out.println("Task 1");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Task 2");
        });

        t1.start();
        t2.start();
    }
}
```

Both threads can execute independently.

**Interview point:** Calling `start()` creates a new thread of execution. Calling `run()` directly is just a normal method call on the current thread.

## **2. Callable**

`Callable` is similar to `Runnable`, but it can return a value and throw checked exceptions.

**Important characteristics:**

- Returns a value.
- Can throw checked exceptions.
- Has one abstract method: `call()`.
- Introduced in Java 5.

### **Example: Callable**

```java

import java.util.concurrent.Callable;

public class CallableExample {

    public static void main(String[] args) throws Exception {

        Callable<Integer> task = () -> {

            System.out.println("Task Started");

            return 100;
        };

        Integer result = task.call();

        System.out.println("Result: " + result);
    }
}
```

Output:

```text

Task Started
Result: 100
```

Notice that this example directly invokes `call()`. It does not execute asynchronously.

To execute Callable asynchronously, we generally use `ExecutorService`.

### **Runnable vs Callable**

| Feature           | Runnable                | Callable        |
| ----------------- | ----------------------- | --------------- |
| Method            | `run()`                 | `call()`        |
| Return value      | No                      | Yes             |
| Checked exception | Cannot declare          | Can declare     |
| Introduced        | Java 1.0                | Java 5          |
| Used with         | Thread, ExecutorService | ExecutorService |

## **3. Executor**

`Executor` is an interface introduced in Java 5.

Its main purpose is to separate task submission from task execution.

Instead of manually creating threads using `new Thread()`, we can submit tasks to an Executor.

It has one method:

```java

void execute(Runnable command);
```

### **Example: Executor**

```java

import java.util.concurrent.Executor;

public class ExecutorExample {

    public static void main(String[] args) {

        Executor executor = command -> {

            new Thread(command).start();

        };

        executor.execute(() -> {

            System.out.println("Task Executed");

            System.out.println(
                    Thread.currentThread().getName()
            );

        });
    }
}
```

Output:

```text

Task Executed
Thread-0
```

Here, the Executor decides how the task gets executed.

**Important:** `Executor` is just an interface. It does not guarantee asynchronous execution. An implementation could execute the task in the caller's thread or in another thread.

For example:

```java

Executor executor = Runnable::run;

executor.execute(() ->
        System.out.println("Executed in current thread")
);
```

This executes synchronously.

## **4. ExecutorService**

`ExecutorService` extends the `Executor` interface.

It provides additional capabilities such as:

- Managing a pool of threads.
- Submitting Runnable and Callable tasks.
- Retrieving results using Future.
- Shutting down the executor.
- Managing multiple tasks.

Instead of creating a new thread for every task, we can reuse existing threads through a thread pool.

### **Why do we need ExecutorService?**

Imagine you have 100 tasks.

**Without ExecutorService:**

```java

for (int i = 1; i <= 100; i++) {

    Thread thread = new Thread(() -> {
        System.out.println("Task Executed");
    });

    thread.start();
}
```

This creates 100 threads, which can consume considerable resources.

**With ExecutorService:**

```java

ExecutorService executor =
        Executors.newFixedThreadPool(5);
```

Now you have a pool of 5 worker threads that can execute the 100 tasks.

### **Different ways to create ExecutorService**

| Method                      | Purpose                                |
| --------------------------- | -------------------------------------- |
| `newFixedThreadPool(5)`     | Fixed number of worker threads         |
| `newSingleThreadExecutor()` | Executes tasks using one worker thread |
| `newCachedThreadPool()`     | Creates and reuses threads dynamically |
| `newScheduledThreadPool(3)` | Executes scheduled and periodic tasks  |
| `newWorkStealingPool()`     | Uses work-stealing scheduling          |

### **Example 1: Fixed Thread Pool**

```java

import java.util.concurrent.*;

public class ExecutorServiceExample {

    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 5; i++) {

            int taskId = i;

            executor.execute(() -> {

                System.out.println(
                        "Task " + taskId +
                        " executed by " +
                        Thread.currentThread().getName()
                );

            });
        }

        executor.shutdown();
    }
}
```

Possible output:

```text

Task 1 executed by pool-1-thread-1
Task 2 executed by pool-1-thread-2
Task 3 executed by pool-1-thread-3
Task 4 executed by pool-1-thread-1
Task 5 executed by pool-1-thread-2
```

The exact execution order may vary.

**What happens here?**

1. We create a pool containing three worker threads.
2. We submit five tasks.
3. Three tasks can execute concurrently.
4. The remaining tasks wait in the executor's queue.
5. When a thread becomes available, it picks up another task.
6. `shutdown()` stops accepting new tasks but allows submitted tasks to finish.

## **5. execute() vs submit()**

This is one of the most important interview questions.

Both methods are used to submit tasks to an ExecutorService.

### **A. execute()**

- Accepts only Runnable.
- Does not return anything (`void`).
- Cannot directly retrieve the task result.
- Does not provide a Future to track the task.

Example:

```java

ExecutorService executor =
        Executors.newFixedThreadPool(2);

executor.execute(() -> {

    System.out.println("Task Started");

    System.out.println("Task Completed");

});

executor.shutdown();
```

### **B. submit()**

- Accepts Runnable and Callable.
- Returns a Future.
- Can retrieve the result of a Callable.
- Can check task completion and attempt cancellation.

Example 1: submit() with Runnable

```java

ExecutorService executor =
        Executors.newSingleThreadExecutor();

Future<?> future = executor.submit(() -> {

    System.out.println("Task Executed");

});

System.out.println(future.get());

executor.shutdown();
```

Output:

```text

Task Executed
null
```

Why `null`?

Because Runnable does not return a value. The Future returned by this overload completes with `null` when the task finishes successfully.

Example 2: submit() with Callable

```java

ExecutorService executor =
        Executors.newSingleThreadExecutor();

Callable<Integer> task = () -> {

    System.out.println("Calculating Salary");

    return 50000;
};

Future<Integer> future = executor.submit(task);

Integer salary = future.get();

System.out.println("Salary: " + salary);

executor.shutdown();
```

Output:

```text

Calculating Salary
Salary: 50000
```

Here:

1. Callable performs the calculation.
2. `submit()` schedules the task.
3. A Future is returned immediately.
4. `get()` waits for the result.
5. Salary is retrieved.

### **execute() vs submit() comparison**

| Feature            | execute()                        | submit()                                 |
| ------------------ | -------------------------------- | ---------------------------------------- |
| Accepts Runnable   | Yes                              | Yes                                      |
| Accepts Callable   | No                               | Yes                                      |
| Return type        | void                             | Future                                   |
| Retrieve result    | No                               | Yes, for Callable                        |
| Track completion   | No Future                        | Yes                                      |
| Cancel task        | No Future                        | Yes, through Future                      |
| Exception handling | Uncaught task exception handling | Exception available through Future.get() |

**Important interview point:** When a task submitted through `submit()` throws an exception, the exception is captured by its Future. It is generally surfaced when you call `get()`, wrapped in `ExecutionException`.

## **6. Runnable + ExecutorService + Future**

Let's combine these concepts.

```java

import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) throws Exception {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        Runnable task = () -> {

            System.out.println("Task Started");

            System.out.println(
                    Thread.currentThread().getName()
            );

            System.out.println("Task Completed");
        };

        Future<?> future = executor.submit(task);

        System.out.println("Main Thread");

        future.get();

        executor.shutdown();
    }
}
```

Possible output:

```text

Task Started
pool-1-thread-1
Main Thread
Task Completed
```

The exact order can vary.

Notice that:

- `submit()` schedules the task.
- Main thread continues.
- `future.get()` blocks until the task completes.

## **7. Callable + ExecutorService + Future**

This is a common real-world combination.

Imagine fetching employee salary from a database.

```java

import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) throws Exception {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        Callable<Integer> task = () -> {

            System.out.println("Fetching Salary");

            Thread.sleep(2000);

            return 75000;
        };

        Future<Integer> future = executor.submit(task);

        System.out.println("Main thread continues");

        Integer salary = future.get();

        System.out.println("Salary: " + salary);

        executor.shutdown();
    }
}
```

Output:

```text

Fetching Salary
Main thread continues
Salary: 75000
```

This demonstrates asynchronous execution using Callable and Future.

## **8. shutdown() vs shutdownNow()**

These methods are important when working with ExecutorService.

| Method               | Behaviour                                                                |
| -------------------- | ------------------------------------------------------------------------ |
| `shutdown()`         | Stops accepting new tasks; allows submitted tasks to finish              |
| `shutdownNow()`      | Attempts to interrupt running tasks and returns tasks that never started |
| `isShutdown()`       | Checks whether shutdown was initiated                                    |
| `isTerminated()`     | Checks whether all tasks have completed after shutdown                   |
| `awaitTermination()` | Waits for termination up to a specified time                             |

Example:

```java

ExecutorService executor =
        Executors.newFixedThreadPool(2);

executor.submit(() -> {

    System.out.println("Task 1");

});

executor.shutdown();

if (executor.isShutdown()) {
    System.out.println("Executor is shutting down");
}
```

For production code, `shutdownNow()` is only an interruption attempt. Tasks that ignore interruption might continue running.

## **9. invokeAll() and invokeAny()**

ExecutorService provides two useful methods for executing multiple Callable tasks.

### **A. invokeAll()**

Executes a collection of tasks and waits until all tasks complete.

```java

import java.util.*;
import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) throws Exception {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        List<Callable<Integer>> tasks = Arrays.asList(

                () -> 100,
                () -> 200,
                () -> 300

        );

        List<Future<Integer>> results =
                executor.invokeAll(tasks);

        for (Future<Integer> future : results) {

            System.out.println(future.get());

        }

        executor.shutdown();
    }
}
```

Output:

```text

100
200
300
```

**Remember:** `invokeAll()` returns a list of Future objects, in the same order as the submitted tasks.

### **B. invokeAny()**

Executes multiple tasks and returns the result of one successfully completed task.

```java

import java.util.*;
import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) throws Exception {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        List<Callable<String>> tasks = Arrays.asList(

                () -> {
                    Thread.sleep(3000);
                    return "API 1";
                },

                () -> {
                    Thread.sleep(1000);
                    return "API 2";
                },

                () -> {
                    Thread.sleep(2000);
                    return "API 3";
                }

        );

        String result = executor.invokeAny(tasks);

        System.out.println(result);

        executor.shutdown();
    }
}
```

Output:

```text

API 2
```

The first successfully completed task wins. The other unfinished tasks are cancelled.

## **10. ScheduledExecutorService**

Suppose you want to execute a task:

- After 5 seconds.
- Every 10 seconds.
- At a fixed interval.

You can use `ScheduledExecutorService`.

### **Example 1: schedule()**

Execute a task after a delay.

```java

ScheduledExecutorService executor =
        Executors.newScheduledThreadPool(2);

executor.schedule(() -> {

    System.out.println("Task Executed");

}, 5, TimeUnit.SECONDS);

executor.shutdown();
```

### **Example 2: scheduleAtFixedRate()**

Execute a task repeatedly at a fixed rate.

```java

ScheduledExecutorService executor =
        Executors.newScheduledThreadPool(2);

executor.scheduleAtFixedRate(() -> {

    System.out.println("Scheduled Task");

}, 0, 5, TimeUnit.SECONDS);
```

This executes immediately and then attempts to execute every five seconds.

Remember to shut down the scheduler when it is no longer needed.

## **11. Complete relationship between these concepts**

Understand this hierarchy for interviews.

**Executor (Interface)**

Defines execute(Runnable)

**ExecutorService (Interface)**

Adds submit(), invokeAll(), shutdown(), etc.

**Thread Pool Implementations**

ThreadPoolExecutor · ScheduledThreadPoolExecutor

**Runnable**

No return value

**Callable**

Returns a value

submit() returns

**Future**

Represents the result of an asynchronous task

Advanced asynchronous composition

**CompletableFuture**

Chaining · Combining · Exception handling · Async execution

One clarification: `CompletableFuture` is not a subclass of `ExecutorService`. It implements `Future` and `CompletionStage` and can use an Executor for task execution.

## **12. Quick interview comparison**

| Concept           | Main responsibility                             |
| ----------------- | ----------------------------------------------- |
| Thread            | Actual execution thread                         |
| Runnable          | Defines a task without a return value           |
| Callable          | Defines a task with a return value              |
| Executor          | Executes submitted tasks                        |
| ExecutorService   | Manages task execution and thread pools         |
| execute()         | Submits a Runnable without returning a Future   |
| submit()          | Submits a task and returns a Future             |
| Future            | Retrieves the asynchronous result               |
| CompletableFuture | Supports asynchronous composition and callbacks |

## **13. Interview questions to practice**

These are the questions I recommend preparing for Java backend interviews.

1. What is the difference between Runnable and Callable?
2. Can we execute Callable using Thread directly?
3. What is the difference between Executor and ExecutorService?
4. Why should we use ExecutorService instead of creating threads manually?
5. What is the difference between execute() and submit()?
6. What happens when an exception occurs inside a Runnable submitted using submit()?
7. What is the difference between `shutdown()` and `shutdownNow()`?
8. What is the difference between `invokeAll()` and `invokeAny()`?
9. What happens if we don't call shutdown()?
10. What is a thread pool? How does ThreadPoolExecutor work?
11. What happens if all worker threads are busy?
12. What is the difference between Future and CompletableFuture?
13. Can we execute multiple Callable tasks concurrently?
14. What is the difference between fixed and cached thread pools?
15. How would you configure a thread pool in Spring Boot?

**Suggested learning sequence:**

Runnable → Callable → Executor → ExecutorService → ThreadPoolExecutor → execute vs submit → Future → CompletableFuture.