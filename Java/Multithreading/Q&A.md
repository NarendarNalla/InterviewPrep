# Java Multithreading — Complete Interview Preparation Guide

**Target:** 5 Years Experience | Java 17 | Spring Boot | Microservices | Product-Based Companies

**Coverage:** Fundamentals, thread lifecycle, synchronization, concurrency utilities, thread pools, CompletableFuture, Java Memory Model, real-world scenarios, coding questions, and interview answers.

> Java 17 is the primary target. Virtual threads are covered separately as Java 21+ knowledge.

---

# Table of Contents

1. Multithreading Fundamentals
2. When and Why to Use Multithreading
3. Creating Threads
4. Thread Lifecycle and Thread Methods
5. Synchronization and Thread Safety
6. Inter-Thread Communication
7. Deadlock and Concurrency Problems
8. Executor Framework and Thread Pools
9. Future and CompletableFuture
10. Advanced Concurrency Utilities
11. Concurrent Collections
12. Java Memory Model and Advanced Concepts
13. Virtual Threads — Java 21+
14. Spring Boot and Microservices Scenarios
15. Scenario-Based Interview Questions
16. Output-Based Questions
17. Coding Interview Questions
18. Interview Revision Checklist

---

# 1. Multithreading Fundamentals

## Q1. What is multithreading in Java?

Multithreading allows multiple threads to execute concurrently within a single process.

A thread is an independent path of execution within a Java application.

### Advantages

- Improves application responsiveness.
- Enables concurrent task execution.
- Improves CPU utilization for suitable workloads.
- Supports asynchronous processing.
- Improves throughput for I/O-bound applications.

### Example

```java
public class Main {

    public static void main(String[] args) {

        Thread t1 = new Thread(() ->
                System.out.println("Thread 1"));

        Thread t2 = new Thread(() ->
                System.out.println("Thread 2"));

        t1.start();
        t2.start();
    }
}
```

The execution order is not guaranteed.

---

## Q2. What is the difference between a process and a thread?

| Process | Thread |
|---|---|
| Independent executing program | Execution unit within a process |
| Has its own memory space | Shares process memory |
| Communication is comparatively expensive | Can communicate through shared memory |
| Context switching is generally more expensive | Context switching is generally lighter |
| More isolated | Requires synchronization for shared mutable data |

### Example

- Process: Running a browser.
- Threads: Browser rendering, network, and background tasks.

### Diagram

```mermaid
flowchart TD
    P[Java Process / JVM]
    P --> H[Shared Heap]
    P --> T1[Thread 1]
    P --> T2[Thread 2]
    P --> T3[Thread 3]

    T1 --> S1[Stack 1]
    T2 --> S2[Stack 2]
    T3 --> S3[Stack 3]
```

Each thread has its own stack, but heap objects can be shared.

---

## Q3. What is the difference between concurrency and parallelism?

**Concurrency:** Multiple tasks make progress during overlapping time periods.

**Parallelism:** Multiple tasks execute simultaneously.

| Concurrency | Parallelism |
|---|---|
| Tasks can take turns | Tasks execute simultaneously |
| Can occur on one CPU core | Requires multiple execution units |
| Focuses on managing multiple tasks | Focuses on simultaneous execution |

```mermaid
flowchart TD
    A[Multiple Tasks] --> B{Execution Model}
    B --> C[Concurrency]
    B --> D[Parallelism]

    C --> E[Tasks take turns]
    D --> F[Tasks execute simultaneously]
```

A multithreaded application can be concurrent without being parallel.

---

## Q4. What is the difference between CPU-bound and I/O-bound tasks?

### CPU-bound

The task spends most of its time performing calculations.

Examples:
- Image processing.
- Data compression.
- Cryptographic calculations.
- Complex mathematical computations.

### I/O-bound

The task spends most of its time waiting for external resources.

Examples:
- Calling REST APIs.
- Database queries.
- Reading files.
- Waiting for Kafka messages.

| CPU-bound | I/O-bound |
|---|---|
| CPU is the bottleneck | Waiting is the bottleneck |
| Limited benefit from excess threads | More concurrency can improve throughput |
| Often uses a bounded CPU thread pool | May use a larger bounded pool or virtual threads |

---

## Q5. Does multithreading always improve performance?

No.

Multithreading introduces overhead from:
- Thread creation and management.
- Context switching.
- Synchronization.
- Lock contention.
- Communication between threads.

It is useful when tasks are independent and can execute concurrently.

It may reduce performance when tasks are small, heavily synchronized, or competing for the same resource.

---

## Q6. What is the difference between synchronous and asynchronous execution?

### Synchronous

The caller waits for the operation to complete.

```java
String result = service.fetchData();

System.out.println(result);
```

### Asynchronous

The caller can continue doing other work while the operation executes.

```java
import java.util.concurrent.CompletableFuture;

CompletableFuture<String> future =
        CompletableFuture.supplyAsync(service::fetchData);

System.out.println("Continuing other work");

String result = future.join();
```

Asynchronous execution does not necessarily mean parallel execution.

---

# 2. When and Why to Use Multithreading

## Q7. What are the real-world scenarios where multithreading is useful?

| Scenario | Why it is useful |
|---|---|
| Multiple HTTP requests | Requests can execute concurrently |
| Multiple microservice calls | Independent calls can overlap |
| File processing | Different files or chunks can be processed independently |
| Sending notifications | Background execution avoids blocking the main workflow |
| Kafka message processing | Multiple messages can be processed concurrently |
| Scheduled jobs | Independent jobs can execute concurrently |
| Image/video processing | Independent frames or chunks can be processed in parallel |
| Batch processing | Large datasets can be divided into smaller tasks |
| Concurrent database reads | Independent queries can execute concurrently |
| Background calculations | Improves responsiveness of the main application |

---

## Q8. How would you execute multiple independent microservice calls concurrently?

Suppose an order dashboard requires:

- Customer details.
- Order details.
- Payment history.

If the calls are independent, they can execute concurrently.

### Sequential execution

```text
Customer API: 500 ms
Order API:    700 ms
Payment API:  600 ms

Total:       1800 ms
```

### Concurrent execution

```text
Customer API: 500 ms
Order API:    700 ms
Payment API:  600 ms

Total: approximately 700 ms
```

```mermaid
flowchart TD
    A[Incoming Request] --> B[Fetch Customer]
    A --> C[Fetch Orders]
    A --> D[Fetch Payments]

    B --> E[Combine Results]
    C --> E
    D --> E

    E --> F[Return Response]
```

The concurrent duration is approximately the duration of the slowest call, plus coordination overhead.

---

## Q9. When should we avoid multithreading?

Avoid unnecessary multithreading when:

1. The task is extremely small.
2. Tasks must execute sequentially.
3. Threads compete for the same shared resource.
4. Thread-management overhead exceeds the benefit.
5. The external service cannot handle concurrent requests.
6. The application already has sufficient asynchronous execution.

Example:

```java
int result = 10 + 20;
```

Creating a new thread for this calculation is unnecessary.

---

## Q10. How do you decide which concurrency mechanism to use?

| Requirement | Suitable mechanism |
|---|---|
| Execute a background task | ExecutorService |
| Return a result from a task | Callable + Future |
| Compose asynchronous operations | CompletableFuture |
| Protect shared mutable state | synchronized / Lock |
| Atomic counter | AtomicInteger / AtomicLong |
| Concurrent map access | ConcurrentHashMap |
| Producer-consumer communication | BlockingQueue |
| Schedule delayed or periodic tasks | ScheduledExecutorService |
| Limit access to a resource | Semaphore |
| Coordinate multiple tasks | CountDownLatch / CyclicBarrier |
| Execute many blocking operations | Dedicated executor or Java 21+ virtual threads |

---

# 3. Creating Threads

## Q11. What are the different ways to create threads in Java?

Common approaches:

1. Extending Thread.
2. Implementing Runnable.
3. Implementing Callable with ExecutorService.
4. Using ExecutorService.
5. Using CompletableFuture.
6. Using virtual threads in Java 21+.

Modern applications generally prefer Runnable, Callable, and ExecutorService over directly extending Thread.

---

## Q12. What is the difference between Thread and Runnable?

| Thread | Runnable |
|---|---|
| Class | Functional interface |
| Represents a thread of execution | Represents a task |
| Cannot extend another class | Class can extend another class |
| Combines task and execution mechanism | Separates task from execution mechanism |

### Extending Thread

```java
class MyThread extends Thread {

    @Override
    public void run() {
        System.out.println("Thread running");
    }
}
```

```java
MyThread thread = new MyThread();

thread.start();
```

### Implementing Runnable

```java
class MyTask implements Runnable {

    @Override
    public void run() {
        System.out.println("Runnable running");
    }
}
```

```java
Thread thread = new Thread(new MyTask());

thread.start();
```

Runnable is generally preferred because it separates the task from thread management.

---

## Q13. What is Runnable?

Runnable is a functional interface representing a task that does not return a result.

```java
@FunctionalInterface
public interface Runnable {

    void run();
}
```

Example:

```java
Runnable task = () ->
        System.out.println("Task executed");

new Thread(task).start();
```

---

## Q14. What is Callable?

Callable represents a task that can return a result and throw checked exceptions.

```java
import java.util.concurrent.Callable;

Callable<Integer> task = () -> 10 + 20;
```

Example:

```java
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableExample {

    public static void main(String[] args) throws Exception {

        ExecutorService executor =
                Executors.newSingleThreadExecutor();

        try {
            Callable<Integer> task = () -> 10 + 20;

            Future<Integer> future = executor.submit(task);

            System.out.println(future.get());

        } finally {
            executor.shutdown();
        }
    }
}
```

Output:

```text
30
```

---

## Q15. What is the difference between Runnable and Callable?

| Runnable | Callable |
|---|---|
| Has run() | Has call() |
| Does not return a result | Returns a result |
| Cannot declare checked exceptions | Can throw checked exceptions |
| Commonly used with Thread and ExecutorService | Commonly used with ExecutorService |

---

## Q16. What is the difference between start() and run()?

| start() | run() |
|---|---|
| Starts a new thread | Executes like a normal method call |
| JVM schedules the new thread | No new thread is created by calling it directly |
| Invokes run() on the new thread | Contains task logic |
| Can be called only once per Thread instance | Can be called multiple times as a normal method |

```java
public class Main {

    public static void main(String[] args) {

        Thread thread = new Thread(() ->
                System.out.println(
                        Thread.currentThread().getName()));

        thread.run();

        thread.start();
    }
}
```

Possible output:

```text
main
Thread-0
```

---

## Q17. What happens if we call start() twice?

Java throws `IllegalThreadStateException`.

```java
Thread thread = new Thread(() ->
        System.out.println("Running"));

thread.start();

thread.start(); // IllegalThreadStateException
```

A Thread instance cannot be restarted after termination.

---

# 4. Thread Lifecycle and Thread Methods

## Q18. Explain the thread lifecycle in Java.

Java defines six thread states:

| State | Meaning |
|---|---|
| NEW | Thread created but not started |
| RUNNABLE | Eligible to run or currently executing |
| BLOCKED | Waiting to acquire an intrinsic monitor lock |
| WAITING | Waiting indefinitely for another thread's action |
| TIMED_WAITING | Waiting for a specified duration |
| TERMINATED | Execution completed |

```mermaid
stateDiagram-v2
    [*] --> NEW
    NEW --> RUNNABLE: start()
    RUNNABLE --> BLOCKED: Monitor unavailable
    BLOCKED --> RUNNABLE: Lock acquired
    RUNNABLE --> WAITING: wait() / join()
    WAITING --> RUNNABLE: Notification / completion
    RUNNABLE --> TIMED_WAITING: sleep() / timed wait
    TIMED_WAITING --> RUNNABLE: Timeout / signal
    RUNNABLE --> TERMINATED: run() completes
```

Java's RUNNABLE state includes both ready-to-run and running.

---

## Q19. What is sleep()?

sleep() pauses the currently executing thread for a specified duration.

```java
try {
    Thread.sleep(1000);
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
}
```

Important:
- It is a static method of Thread.
- It does not release intrinsic locks.
- It can throw InterruptedException.

---

## Q20. What is yield()?

yield() is a static method that hints to the scheduler that the current thread is willing to let other threads execute.

```java
Thread.yield();
```

Important:
- It is only a scheduling hint.
- The scheduler may ignore it.
- It does not guarantee another thread will run.

---

## Q21. What is join()?

join() makes the current thread wait until another thread terminates.

```java
public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        Thread thread = new Thread(() ->
                System.out.println("Task completed"));

        thread.start();

        thread.join();

        System.out.println("Main completed");
    }
}
```

Output:

```text
Task completed
Main completed
```

---

## Q22. What is the difference between sleep(), wait(), and join()?

| Method | Purpose | Releases monitor lock? |
|---|---|---|
| sleep() | Pause current thread | No |
| wait() | Wait for notification or condition | Yes, the monitor used |
| join() | Wait for another thread to terminate | Not a caller-owned monitor |

---

## Q23. What is interrupt()?

interrupt() requests interruption of a thread. It does not forcibly terminate the thread.

```java
Thread worker = new Thread(() -> {

    try {
        Thread.sleep(5000);

    } catch (InterruptedException e) {

        Thread.currentThread().interrupt();
    }
});

worker.start();

worker.interrupt();
```

Important:
- Blocking methods such as sleep(), wait(), and join() respond by throwing InterruptedException.
- If the thread is not blocked, its interrupt status is set.
- InterruptedException clears the interrupt status when thrown.

---

## Q24. What is the difference between isInterrupted() and interrupted()?

| isInterrupted() | interrupted() |
|---|---|
| Instance method | Static method |
| Checks a particular thread's interrupt status | Checks current thread's interrupt status |
| Does not clear the status | Clears the status when it returns true |

```java
Thread.currentThread().isInterrupted();

Thread.interrupted();
```

---

## Q25. What is a daemon thread?

A daemon thread is a background thread that does not prevent the JVM from exiting when all non-daemon threads have terminated.

```java
Thread thread = new Thread(() ->
        System.out.println("Background task"));

thread.setDaemon(true);

thread.start();
```

Important: `setDaemon()` must be called before `start()`.

Daemon threads should not be used for critical business operations that must complete before shutdown.

---

# 5. Synchronization and Thread Safety

## Q26. What is synchronization?

Synchronization controls access to shared resources by multiple threads.

It provides mutual exclusion and memory visibility guarantees.

```java
class Counter {

    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public synchronized int getCount() {
        return count;
    }
}
```

Only one thread at a time can execute synchronized instance methods on the same object's monitor.

---

## Q27. What is a race condition?

A race condition occurs when multiple threads access or modify shared data concurrently, and the result depends on execution timing.

```java
class Counter {

    int count = 0;

    void increment() {
        count++;
    }
}
```

`count++` is not atomic. It involves reading, incrementing, and writing.

### Lost update

```mermaid
sequenceDiagram
    participant T1 as Thread 1
    participant T2 as Thread 2
    participant C as Shared Counter

    T1->>C: Read count = 0
    T2->>C: Read count = 0
    T1->>C: Write count = 1
    T2->>C: Write count = 1
    Note over C: Expected 2, actual 1
```

Solutions:
- synchronized.
- Lock API.
- AtomicInteger.
- Other appropriate concurrency controls.

---

## Q28. What is the difference between synchronized method and synchronized block?

| Synchronized Method | Synchronized Block |
|---|---|
| Locks the entire method | Locks only the specified block |
| Less granular | More granular |
| Uses this for instance methods | Can use a specified lock object |
| Uses class monitor for static methods | Can use a Class object as the lock |

```java
class Counter {

    private int count = 0;

    private final Object lock = new Object();

    public void increment() {

        synchronized (lock) {
            count++;
        }
    }
}
```

---

## Q29. What is an object lock?

Every Java object can act as an intrinsic monitor lock.

A thread must acquire the object's monitor before entering a synchronized block protected by that object.

```java
synchronized (this) {
    // Critical section
}
```

---

## Q30. What is a class-level lock?

A class-level lock is the monitor associated with the Class object.

It is commonly used by static synchronized methods.

```java
class Counter {

    static synchronized void increment() {
        // Class-level lock
    }
}
```

Equivalent concept:

```java
synchronized (Counter.class) {
    // Critical section
}
```

---

## Q31. Can two threads execute two synchronized methods simultaneously?

It depends on the lock object.

- Two synchronized instance methods on the same object cannot execute simultaneously.
- Synchronized instance methods on different objects can execute simultaneously.
- Static synchronized methods of the same class use the same class monitor.
- An instance synchronized method and a static synchronized method use different monitors.

---

## Q32. What is reentrant synchronization?

Java intrinsic locks are reentrant.

A thread that already owns a monitor can acquire that same monitor again.

```java
class Test {

    synchronized void method1() {
        method2();
    }

    synchronized void method2() {
        System.out.println("Reentrant lock");
    }
}
```

---

## Q33. What is volatile?

volatile ensures visibility of writes to a variable across threads and provides ordering guarantees.

```java
class SharedData {

    private volatile boolean running = true;

    public void stop() {
        running = false;
    }

    public void execute() {

        while (running) {
            // Perform work
        }
    }
}
```

Important: volatile does not make compound operations like `count++` atomic.

---

## Q34. Difference between synchronized and volatile.

| synchronized | volatile |
|---|---|
| Provides mutual exclusion | Does not provide mutual exclusion |
| Provides visibility guarantees | Provides visibility guarantees |
| Supports atomic execution of protected critical sections | Does not make compound operations atomic |
| Uses intrinsic monitor locks | Uses memory visibility and ordering guarantees |
| Suitable for compound shared operations | Suitable for simple shared-state visibility |

---

## Q35. What is an atomic operation?

An atomic operation appears indivisible to other threads.

```java
import java.util.concurrent.atomic.AtomicInteger;

AtomicInteger count = new AtomicInteger(0);

count.incrementAndGet();
```

This avoids the race condition associated with an unsynchronized `count++`.

---

## Q36. What are AtomicInteger and AtomicLong?

Atomic classes support atomic operations using mechanisms such as compare-and-set.

```java
import java.util.concurrent.atomic.AtomicInteger;

class Counter {

    private final AtomicInteger count =
            new AtomicInteger();

    public void increment() {
        count.incrementAndGet();
    }

    public int getCount() {
        return count.get();
    }
}
```

Common methods:
- incrementAndGet()
- getAndIncrement()
- addAndGet()
- compareAndSet()
- updateAndGet()

---

# 6. Inter-Thread Communication

## Q37. What is inter-thread communication?

Inter-thread communication is a mechanism through which threads coordinate their execution.

Java provides:
- wait()
- notify()
- notifyAll()

These methods belong to Object.

---

## Q38. What is wait()?

wait() causes the current thread to release the monitor of the object and wait until notification, interruption, or timeout.

It must be called while owning the object's monitor.

```java
synchronized (lock) {
    lock.wait();
}
```

---

## Q39. What is notify()?

notify() wakes one thread waiting on the object's monitor.

The awakened thread cannot continue until it reacquires the monitor.

---

## Q40. What is notifyAll()?

notifyAll() wakes all threads waiting on the object's monitor.

They compete to reacquire the lock.

---

## Q41. Difference between notify() and notifyAll().

| notify() | notifyAll() |
|---|---|
| Wakes one waiting thread | Wakes all waiting threads |
| Which thread wakes is not guaranteed | All waiters become eligible to compete for the lock |
| Appropriate when any waiter can proceed | Safer when different waiters have different conditions |

---

## Q42. Why should wait() be called inside a while loop instead of an if block?

Because of spurious wakeups and because the condition may no longer be true when a thread reacquires the lock.

Correct approach:

```java
synchronized (lock) {

    while (!condition) {
        lock.wait();
    }

    // Process when condition is true
}
```

---

## Q43. What is the producer-consumer problem?

It is a classic concurrency problem involving:

- Producer: Produces data.
- Consumer: Consumes data.
- Shared buffer: Stores data.

Java can solve this using:
- wait() and notifyAll().
- BlockingQueue.
- Lock and Condition.

### Preferred modern approach

```java
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

BlockingQueue<Integer> queue =
        new ArrayBlockingQueue<>(10);

// Producer
queue.put(100);

// Consumer
Integer value = queue.take();
```

BlockingQueue handles synchronization internally.

```mermaid
flowchart LR
    A[Producer] --> B[BlockingQueue]
    B --> C[Consumer]

    B --> D[Wait if Full]
    C --> E[Wait if Empty]
```

---

# 7. Deadlock and Other Concurrency Problems

## Q44. What is deadlock?

Deadlock occurs when two or more threads wait indefinitely for locks held by one another.

```java
class Main {

    static final Object lock1 = new Object();
    static final Object lock2 = new Object();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            synchronized (lock1) {
                synchronized (lock2) {
                    System.out.println("Thread 1");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock2) {
                synchronized (lock1) {
                    System.out.println("Thread 2");
                }
            }
        });

        t1.start();
        t2.start();
    }
}
```

### Diagram

```mermaid
flowchart LR
    T1[Thread 1] -->|Waits for| L2[Lock 2]
    L2 -->|Held by| T2[Thread 2]
    T2 -->|Waits for| L1[Lock 1]
    L1 -->|Held by| T1
```

---

## Q45. How do you prevent deadlock?

1. Acquire locks in a consistent order.
2. Avoid unnecessary nested locks.
3. Use tryLock() with timeouts.
4. Keep synchronized blocks small.
5. Avoid calling external methods while holding locks.

---

## Q46. What are the four necessary conditions for deadlock?

1. Mutual Exclusion.
2. Hold and Wait.
3. No Preemption.
4. Circular Wait.

Breaking at least one condition can prevent deadlock.

---

## Q47. What is starvation?

Starvation occurs when a thread cannot obtain sufficient CPU time or required resources because other threads continually get preference.

Example: A low-priority thread may rarely execute if high-priority threads continuously consume CPU time.

---

## Q48. What is livelock?

Livelock occurs when threads remain active and continuously respond to each other's actions but make no meaningful progress.

| Deadlock | Livelock |
|---|---|
| Threads are blocked | Threads are active |
| Waiting prevents progress | Repeated actions prevent progress |

---

## Q49. What is thread safety?

Thread safety means a component behaves correctly when accessed concurrently by multiple threads.

Ways to achieve thread safety:
- Synchronization.
- Immutable objects.
- Atomic variables.
- Concurrent collections.
- Thread confinement.

---

# 8. Executor Framework and Thread Pools

## Q50. What is ExecutorService?

ExecutorService is a framework for managing and executing asynchronous tasks using thread pools.

Advantages:
- Thread reuse.
- Better resource management.
- Task scheduling and execution.
- Graceful shutdown.
- Future-based result handling.

```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorExample {

    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        try {
            executor.submit(() ->
                    System.out.println("Task executed"));
        } finally {
            executor.shutdown();
        }
    }
}
```

---

## Q51. What is a thread pool?

A thread pool is a collection of reusable worker threads that execute submitted tasks.

Advantages:
- Avoids creating a new thread for every task.
- Reduces thread creation overhead.
- Controls concurrency.
- Improves resource management.

---

## Q52. What are the different types of thread pools?

| Pool | Use case |
|---|---|
| newFixedThreadPool() | Fixed number of worker threads |
| newSingleThreadExecutor() | Sequential task execution |
| newCachedThreadPool() | Short-lived asynchronous tasks |
| newScheduledThreadPool() | Delayed or periodic tasks |
| newWorkStealingPool() | Parallel task processing |

For production systems, ThreadPoolExecutor with explicit configuration is often preferable to blindly using factory defaults.

---

## Q53. What is ThreadPoolExecutor?

ThreadPoolExecutor is a configurable implementation of ExecutorService.

Important parameters:

- corePoolSize
- maximumPoolSize
- keepAliveTime
- TimeUnit
- BlockingQueue
- ThreadFactory
- RejectedExecutionHandler

### Example

```java
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

ThreadPoolExecutor executor = new ThreadPoolExecutor(
        5,
        10,
        60,
        TimeUnit.SECONDS,
        new ArrayBlockingQueue<>(100),
        new ThreadPoolExecutor.CallerRunsPolicy()
);
```

---

## Q54. How does ThreadPoolExecutor work internally?

```mermaid
flowchart TD
    A[Task Submitted] --> B{Worker Count < Core?}
    B -->|Yes| C[Create Worker]
    B -->|No| D{Queue Has Capacity?}
    D -->|Yes| E[Add to Queue]
    D -->|No| F{Worker Count < Maximum?}
    F -->|Yes| G[Create Additional Worker]
    F -->|No| H[Apply Rejection Policy]
```

---

## Q55. What happens when the thread pool is full?

For ThreadPoolExecutor:

1. New tasks are assigned to workers until corePoolSize is reached.
2. Additional tasks are queued.
3. If the queue is full, new workers are created up to maximumPoolSize.
4. If both maximum threads and queue capacity are exhausted, the rejection policy is invoked.

Important: With an unbounded queue, the pool generally does not grow beyond its core size because tasks continue entering the queue.

---

## Q56. What are the rejection policies?

| Policy | Behavior |
|---|---|
| AbortPolicy | Throws RejectedExecutionException |
| CallerRunsPolicy | Executes the task in the submitting thread |
| DiscardPolicy | Silently discards the task |
| DiscardOldestPolicy | Removes the oldest queued task and retries |

---

## Q57. What is the difference between execute() and submit()?

| execute() | submit() |
|---|---|
| Defined in Executor | Defined in ExecutorService |
| Accepts Runnable | Accepts Runnable or Callable |
| Returns void | Returns Future |
| No Future for task result | Supports result and exception retrieval through Future |

---

## Q58. How do you size a thread pool?

The correct pool size depends on the workload.

### CPU-bound tasks

Start with a pool close to the number of available processors, then benchmark.

### I/O-bound tasks

More threads may help because tasks spend time waiting.

Consider:
- Average task execution time.
- I/O wait time.
- Database connection pool size.
- Downstream service capacity.
- CPU utilization.
- Queue size.
- Latency requirements.

Do not blindly increase thread count.

---

# 9. Future and CompletableFuture

## Q59. What is Future?

Future represents the result of an asynchronous computation.

Important methods:
- get()
- get(timeout, unit)
- isDone()
- isCancelled()
- cancel()

```java
import java.util.concurrent.Future;

Future<Integer> future =
        executor.submit(() -> 100);

Integer result = future.get();
```

`get()` blocks until the result becomes available.

---

## Q60. What is CompletableFuture?

CompletableFuture is an advanced asynchronous programming API introduced in Java 8.

It supports:
- Asynchronous execution.
- Chaining operations.
- Combining multiple tasks.
- Exception handling.
- Non-blocking composition.

```java
import java.util.concurrent.CompletableFuture;

CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> 10)
                .thenApply(value -> value * 2)
                .thenApply(value -> value + 5);

System.out.println(future.join());
```

Output:

```text
25
```

---

## Q61. Difference between Future and CompletableFuture.

| Future | CompletableFuture |
|---|---|
| Introduced in Java 5 | Introduced in Java 8 |
| Basic asynchronous result handling | Advanced asynchronous composition |
| get() commonly used for results | Supports thenApply(), thenCompose(), etc. |
| Limited exception handling | Supports exceptionally(), handle(), etc. |
| Limited composition | Supports combining multiple tasks |

---

## Q62. Difference between thenApply(), thenCompose(), and thenCombine().

### thenApply()

Transforms the result of a completed stage.

```java
future.thenApply(value -> value * 2);
```

### thenCompose()

Chains another asynchronous operation and flattens the resulting CompletableFuture.

```java
future.thenCompose(value ->
        fetchUserAsync(value));
```

### thenCombine()

Combines results from two independent CompletableFutures.

```java
future1.thenCombine(future2, (a, b) -> a + b);
```

---

## Q63. Difference between join() and get().

| join() | get() |
|---|---|
| Method of CompletableFuture | Method of Future |
| Throws unchecked CompletionException for exceptional completion | Throws checked ExecutionException |
| Does not declare InterruptedException | Can throw InterruptedException |
| Commonly used with CompletableFuture | Commonly used with Future |

---

## Q64. How do you execute multiple tasks concurrently using CompletableFuture?

```java
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ParallelTasks {

    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        try {
            CompletableFuture<Integer> task1 =
                    CompletableFuture.supplyAsync(() -> 10, executor);

            CompletableFuture<Integer> task2 =
                    CompletableFuture.supplyAsync(() -> 20, executor);

            CompletableFuture<Integer> result =
                    task1.thenCombine(task2, Integer::sum);

            System.out.println(result.join());

        } finally {
            executor.shutdown();
        }
    }
}
```

Output:

```text
30
```

---

## Q65. How do you handle exceptions in CompletableFuture?

```java
CompletableFuture<String> future =
        CompletableFuture.supplyAsync(() -> {
            throw new RuntimeException("Service failed");
        }).exceptionally(ex -> "Fallback");
```

Other methods:
- exceptionally()
- handle()
- whenComplete()

Use exceptionally() for recovery, handle() to transform success or failure, and whenComplete() for observing completion.

---

## Q66. Why should we avoid blocking operations in the common ForkJoinPool?

The common ForkJoinPool is shared and is generally designed for CPU-oriented fork/join tasks.

Blocking I/O can occupy its workers and affect unrelated tasks.

For blocking service calls, use a dedicated executor or another suitable concurrency model.

---

# 10. Advanced Concurrency Utilities

## Q67. What is ForkJoinPool?

ForkJoinPool is designed for parallel execution of tasks that can be split into smaller subtasks and combined.

It uses work-stealing.

Use cases:
- Parallel divide-and-conquer algorithms.
- Parallel array processing.
- Recursive computations.

---

## Q68. What is work stealing?

Work stealing is a scheduling technique where an idle worker thread takes tasks from another busy worker's queue.

It improves utilization in parallel task processing.

---

## Q69. What is CountDownLatch?

CountDownLatch allows one or more threads to wait until a specified number of operations complete.

```java
import java.util.concurrent.CountDownLatch;

CountDownLatch latch = new CountDownLatch(2);

Runnable task = () -> {
    System.out.println("Task completed");
    latch.countDown();
};

new Thread(task).start();
new Thread(task).start();

latch.await();

System.out.println("All tasks completed");
```

---

## Q70. What is CyclicBarrier?

CyclicBarrier allows a group of threads to wait until all participating threads reach a common barrier.

Unlike CountDownLatch, it can be reused after the barrier is released.

---

## Q71. Difference between CountDownLatch and CyclicBarrier.

| CountDownLatch | CyclicBarrier |
|---|---|
| Cannot be reset | Can be reused |
| Count decreases using countDown() | Threads call await() |
| One or more threads can wait for completion | Participating threads wait for one another |
| Useful for one-time coordination | Useful for repeated synchronization phases |

---

## Q72. What is Semaphore?

Semaphore controls access to a shared resource using permits.

```java
import java.util.concurrent.Semaphore;

Semaphore semaphore = new Semaphore(3);

semaphore.acquire();

try {
    // Access limited resource
} finally {
    semaphore.release();
}
```

Use case: Limit concurrent requests to an external service.

---

## Q73. What is ReadWriteLock?

ReadWriteLock allows:

- Multiple threads to read simultaneously.
- Only one thread to write at a time.
- No concurrent readers while a writer holds the write lock.

```java
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

ReadWriteLock lock = new ReentrantReadWriteLock();

lock.readLock().lock();

try {
    // Read data
} finally {
    lock.readLock().unlock();
}
```

Useful for read-heavy workloads with infrequent writes.

---

## Q74. What is ReentrantLock?

ReentrantLock is an explicit locking mechanism from java.util.concurrent.locks.

Features:
- tryLock()
- lockInterruptibly()
- Timed lock acquisition.
- Optional fairness.
- Multiple Condition objects.

```java
import java.util.concurrent.locks.ReentrantLock;

ReentrantLock lock = new ReentrantLock();

lock.lock();

try {
    System.out.println("Critical section");
} finally {
    lock.unlock();
}
```

---

## Q75. Difference between synchronized and ReentrantLock.

| synchronized | ReentrantLock |
|---|---|
| Built-in language feature | Explicit Lock API |
| Lock released automatically when monitor exits | Must explicitly unlock |
| No timed lock acquisition | Supports tryLock with timeout |
| No configurable fairness | Supports optional fairness |
| Uses wait/notify for monitor coordination | Supports multiple Condition objects |

---

# 11. Concurrent Collections

## Q76. What are concurrent collections?

Concurrent collections are thread-safe data structures designed for concurrent access.

Examples:
- ConcurrentHashMap
- CopyOnWriteArrayList
- BlockingQueue
- ConcurrentLinkedQueue
- ConcurrentSkipListMap

---

## Q77. Difference between HashMap and ConcurrentHashMap.

| HashMap | ConcurrentHashMap |
|---|---|
| Not thread-safe | Supports concurrent access safely |
| Allows one null key and multiple null values | Does not allow null keys or values |
| Requires external synchronization for shared concurrent modification | Provides built-in concurrency controls |
| Fail-fast iterators | Weakly consistent iterators |

---

## Q78. How does ConcurrentHashMap work?

ConcurrentHashMap supports concurrent reads and updates using internal synchronization and atomic operations.

Modern Java implementations use:
- CAS operations.
- Synchronization on individual bins when needed.
- Resizing mechanisms.

It does not lock the entire map for every operation.

---

## Q79. What is CopyOnWriteArrayList?

CopyOnWriteArrayList is a thread-safe list that creates a new copy of its underlying array for every mutation.

Advantages:
- Thread-safe iteration.
- Readers do not require explicit synchronization.

Disadvantages:
- Expensive write operations.
- More memory consumption.

Use case: Read-heavy applications with infrequent updates.

---

## Q80. Difference between ArrayList and CopyOnWriteArrayList.

| ArrayList | CopyOnWriteArrayList |
|---|---|
| Not thread-safe | Thread-safe |
| Concurrent modification can cause issues | Iterators use snapshots |
| Efficient for normal modifications | Expensive modifications |
| Suitable for single-threaded or externally synchronized access | Suitable for read-heavy concurrent workloads |

---

## Q81. What is BlockingQueue?

BlockingQueue is a thread-safe queue that supports blocking operations.

Important methods:
- put()
- take()
- offer()
- poll()

```java
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

BlockingQueue<Integer> queue =
        new ArrayBlockingQueue<>(10);

queue.put(100);

Integer value = queue.take();
```

---

# 12. Java Memory Model and Advanced Concepts

## Q82. What is the Java Memory Model (JMM)?

Java Memory Model defines how threads interact through memory and what visibility and ordering guarantees exist between threads.

It defines:
- Visibility.
- Atomicity.
- Ordering.
- Happens-before relationships.

---

## Q83. What is the happens-before relationship?

Happens-before defines an ordering guarantee between operations.

If action A happens-before action B, the effects of A are visible to B.

Examples:
- Unlocking a monitor happens-before a subsequent lock on that same monitor.
- A volatile write happens-before subsequent reads of that variable.
- Thread.start() happens-before actions in the started thread.
- Actions in a thread happen-before another thread successfully returns from join() on it.

---

## Q84. What is ThreadLocal?

ThreadLocal provides a separate variable instance for each thread.

```java
ThreadLocal<Integer> threadLocal =
        ThreadLocal.withInitial(() -> 0);

threadLocal.set(100);

System.out.println(threadLocal.get());
```

Use cases:
- Request context.
- Per-thread transaction context.
- User context.

Important: In thread pools, call remove() when the value is no longer needed to avoid stale values being retained by reused worker threads.

---

## Q85. What is the difference between Stack and Heap memory in multithreading?

### Stack

- Each thread has its own JVM stack.
- Stores method frames and local variables.
- Local primitive variables are thread-confined.

### Heap

- Shared across threads.
- Stores objects and arrays.
- Shared mutable objects require appropriate concurrency controls.

---

## Q86. What is CAS (Compare-And-Swap)?

CAS is an atomic operation that compares a memory location with an expected value and updates it only if the current value matches.

Used in:
- AtomicInteger.
- AtomicLong.
- Concurrent collections.
- Lock-free algorithms.

```java
import java.util.concurrent.atomic.AtomicInteger;

AtomicInteger count = new AtomicInteger(0);

count.compareAndSet(0, 10);
```

---

## Q87. What is lock-free programming?

Lock-free programming uses atomic operations to coordinate threads without traditional blocking locks.

Advantages:
- Avoids certain lock-related blocking problems.
- Can provide progress guarantees under contention.

Disadvantages:
- More complex implementation.
- Can suffer from retry overhead.
- Requires careful memory ordering.

---

## Q88. What is double-checked locking?

Double-checked locking is a singleton initialization technique that avoids synchronization after the singleton has been initialized.

Correct implementation:

```java
class Singleton {

    private static volatile Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {

        if (instance == null) {

            synchronized (Singleton.class) {

                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }

        return instance;
    }
}
```

volatile ensures the required visibility and ordering guarantees.

---

# 13. Virtual Threads — Java 21+

## Q89. What are virtual threads?

Virtual threads are lightweight threads introduced as a preview in Java 19 and finalized in Java 21.

They are managed by the Java runtime rather than directly mapping every virtual thread to a dedicated operating-system thread.

Advantages:
- Supports high numbers of concurrent tasks.
- Particularly useful for blocking I/O workloads.
- Reduces the overhead of platform-thread-per-task designs.

Example:

```java
Thread.startVirtualThread(() -> {
    System.out.println("Virtual thread");
});
```

---

## Q90. Difference between platform threads and virtual threads.

| Platform Threads | Virtual Threads |
|---|---|
| Typically mapped one-to-one to OS threads | Managed by JVM and scheduled on carrier threads |
| Higher resource cost per thread | Much lighter per thread |
| Suitable for CPU-bound and I/O-bound work | Particularly suitable for I/O-bound workloads |
| Limited by OS thread resources | Supports very large numbers of concurrent threads |

---

## Q91. How do you create virtual threads?

Using Thread:

```java
Thread.startVirtualThread(() -> {
    System.out.println("Task");
});
```

Using ExecutorService:

```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

try (ExecutorService executor =
             Executors.newVirtualThreadPerTaskExecutor()) {

    executor.submit(() ->
            System.out.println("Virtual thread task"));
}
```

---

## Q92. Are virtual threads faster than platform threads?

Not necessarily.

Virtual threads improve scalability for workloads involving many concurrent blocking operations.

They do not make CPU-bound calculations execute faster.

---

## Q93. Should we use virtual threads for CPU-intensive tasks?

No special performance advantage is expected.

CPU-intensive tasks should generally use a bounded number of platform threads aligned with available processor capacity.

---

## Q94. What is thread pinning?

Thread pinning occurs when a virtual thread cannot unmount from its carrier thread during certain operations.

In Java 21, blocking inside synchronized regions can pin virtual threads in relevant circumstances.

JDK 24 improved this behavior by removing most monitor-related pinning scenarios.

---

# 14. Spring Boot and Microservices Scenarios

## Q95. How does multithreading work in a Spring Boot web application?

A typical servlet-based Spring Boot application uses a server-managed thread pool.

```mermaid
flowchart TD
    A[HTTP Request] --> B[Tomcat Thread Pool]
    B --> C[Controller]
    C --> D[Service]
    D --> E[Repository]
    E --> F[Database]
    F --> E
    E --> D
    D --> C
    C --> G[HTTP Response]
```

Multiple requests can be handled concurrently by different request threads.

### Does Spring Boot create a new thread for every request?

Not necessarily. A servlet container such as Tomcat typically uses a pool of worker threads.

A normal synchronous controller generally occupies its request thread while waiting for blocking operations.

---

## Q96. How do you execute a method asynchronously in Spring Boot?

Spring provides @Async.

### Enable async execution

```java
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration
@EnableAsync
public class AsyncConfig {
}
```

### Service

```java
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class NotificationService {

    @Async
    public CompletableFuture<String> sendNotification() {

        // Simulate notification processing
        return CompletableFuture.completedFuture("Sent");
    }
}
```

Important:
- @EnableAsync enables Spring's async method execution.
- @Async methods are generally executed through a Spring proxy.
- Calling an async method from another method in the same object can bypass proxy interception.
- Configure a suitable executor.
- Handle exceptions.
- Async execution does not automatically make database transactions span multiple threads.

---

## Q97. How do you configure a custom executor in Spring Boot?

```java
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@Configuration
public class AsyncConfig {

    @Bean("notificationExecutor")
    public Executor notificationExecutor() {

        ThreadPoolTaskExecutor executor =
                new ThreadPoolTaskExecutor();

        executor.setCorePoolSize(5);
        executor.setMaxPoolSize(10);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("notification-");

        executor.initialize();

        return executor;
    }
}
```

Use it:

```java
@Async("notificationExecutor")
public CompletableFuture<String> sendNotification() {
    return CompletableFuture.completedFuture("Sent");
}
```

---

## Q98. How do you handle multiple microservice calls concurrently?

Suppose an order dashboard requires:
- Customer details.
- Order details.
- Payment history.

These calls can run concurrently if they are independent.

```java
CompletableFuture<Customer> customerFuture =
        CompletableFuture.supplyAsync(
                () -> customerClient.getCustomer(),
                executor);

CompletableFuture<List<Order>> orderFuture =
        CompletableFuture.supplyAsync(
                () -> orderClient.getOrders(),
                executor);

CompletableFuture<List<Payment>> paymentFuture =
        CompletableFuture.supplyAsync(
                () -> paymentClient.getPayments(),
                executor);

CompletableFuture.allOf(
        customerFuture,
        orderFuture,
        paymentFuture
).join();
```

Important considerations:
- Set connection and response timeouts.
- Handle partial failures.
- Use bounded concurrency.
- Consider circuit breakers.
- Avoid excessive downstream requests.
- Propagate tracing and security context appropriately.

---

## Q99. How do you prevent concurrent database updates from causing incorrect results?

If the balance is shared in memory, use synchronization, locking, or atomic operations where appropriate.

If the balance is stored in a database, use database-level concurrency control such as:
- Optimistic locking using a version column.
- Pessimistic locking.
- Atomic SQL updates.
- Database transactions.

For financial operations, in-memory synchronization alone is insufficient across multiple application instances.

### Example: Optimistic locking

```java
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Version;

@Entity
public class Account {

    @Id
    private Long id;

    @Version
    private Long version;
}
```

---

## Q100. How do you prevent duplicate processing of the same request?

Possible approaches:

- Idempotency keys.
- Database unique constraints.
- Atomic status transitions.
- Distributed locks when justified.
- Message deduplication.

---

# 15. Scenario-Based Interview Questions

## Q101. How would you process 10,000 records concurrently?

Answer:

1. Divide records into manageable batches.
2. Use a bounded ExecutorService.
3. Configure an appropriate thread pool.
4. Submit tasks.
5. Handle failures individually.
6. Collect results using Future or CompletableFuture.
7. Apply backpressure.
8. Monitor execution time and resource usage.

Avoid creating 10,000 platform threads directly.

---

## Q102. Your application processes 1,000 orders. Each order requires a REST API call. How would you improve performance?

Answer:

1. Determine whether the REST calls are independent.
2. Use a bounded executor or an appropriate asynchronous execution model.
3. Process orders concurrently.
4. Configure connection and response timeouts.
5. Limit concurrency based on downstream API capacity.
6. Handle failures and retries.
7. Monitor throughput and latency.

---

## Q103. How do you handle concurrent API requests in Spring Boot?

Answer:

- Spring MVC typically handles requests using a servlet thread pool.
- Keep singleton service beans stateless where possible.
- Avoid unsafe shared mutable instance variables.
- Use thread-safe collections where required.
- Use database transaction management.
- Configure connection pools and executor pools appropriately.

---

## Q104. A thread pool is saturated. How do you troubleshoot?

Check:
- Active thread count.
- Queue size.
- Task execution duration.
- Rejected task count.
- CPU utilization.
- Downstream response times.
- Database connection pool utilization.

Then determine whether the bottleneck is CPU, I/O, an external dependency, or insufficient capacity.

Increasing thread count blindly can make the problem worse.

---

## Q105. How do you improve thread pool performance?

1. Select an appropriate pool size.
2. Use bounded queues.
3. Avoid unnecessary synchronization.
4. Avoid blocking operations in CPU-heavy pools.
5. Monitor queue size and task execution time.
6. Configure rejection policies.
7. Avoid creating excessive threads.

---

## Q106. How do you debug a deadlock in production?

Answer:

1. Capture a thread dump.
2. Use jstack or JVM monitoring tools.
3. Identify BLOCKED threads.
4. Inspect lock ownership.
5. Identify circular lock dependencies.
6. Correct lock ordering or synchronization logic.
7. Monitor after deployment.

---

## Q107. How do you shut down an ExecutorService gracefully?

```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public static void shutdownExecutor(ExecutorService executor)
        throws InterruptedException {

    executor.shutdown();

    if (!executor.awaitTermination(30, TimeUnit.SECONDS)) {

        executor.shutdownNow();

        if (!executor.awaitTermination(30, TimeUnit.SECONDS)) {
            System.err.println("Executor did not terminate");
        }
    }
}
```

shutdownNow() attempts to interrupt running tasks. It does not guarantee that every task will stop immediately.

---

# 16. Output-Based Interview Questions

## Q108. What is the output?

```java
Thread t1 = new Thread(() ->
        System.out.println("A"));

t1.run();

System.out.println("B");
```

Answer:

```text
A
B
```

Reason: run() is called directly on the main thread.

---

## Q109. What happens?

```java
Thread t1 = new Thread(() ->
        System.out.println("A"));

t1.start();
t1.start();
```

Answer:

```text
IllegalThreadStateException
```

Reason: A Thread instance cannot be started twice.

---

## Q110. What is the output?

```java
class Counter {

    int count = 0;

    void increment() {
        count++;
    }
}

Counter counter = new Counter();

Thread t1 = new Thread(counter::increment);
Thread t2 = new Thread(counter::increment);

t1.start();
t2.start();

t1.join();
t2.join();

System.out.println(counter.count);
```

Answer: The result is not guaranteed to be 2.

Reason: Both threads increment the same shared counter without synchronization. A lost update is possible.

---

## Q111. What is the possible output?

```java
Thread t1 = new Thread(() ->
        System.out.println("Thread 1"));

Thread t2 = new Thread(() ->
        System.out.println("Thread 2"));

t1.start();
t2.start();
```

Either:

```text
Thread 1
Thread 2
```

Or:

```text
Thread 2
Thread 1
```

Reason: Execution order is not guaranteed.

---

## Q112. What happens if we use sleep() inside synchronized?

The thread sleeps while retaining the intrinsic monitor lock.

Other threads requiring the same lock remain blocked until the sleeping thread exits the synchronized region.

---

## Q113. What happens if we call wait() without synchronization?

`IllegalMonitorStateException` is thrown.

Reason: The current thread must own the object's monitor before calling wait().

---

## Q114. What happens if we call notify() without synchronization?

`IllegalMonitorStateException` is thrown.

Reason: The thread must own the object's monitor before calling notify().

---

# 17. Important Coding Interview Questions

## Q115. Implement a thread-safe Counter using synchronized.

```java
class Counter {

    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public synchronized int getCount() {
        return count;
    }
}
```

---

## Q116. Implement a Counter using AtomicInteger.

```java
import java.util.concurrent.atomic.AtomicInteger;

class Counter {

    private final AtomicInteger count =
            new AtomicInteger(0);

    public void increment() {
        count.incrementAndGet();
    }

    public int getCount() {
        return count.get();
    }
}
```

---

## Q117. Implement Producer-Consumer using BlockingQueue.

```java
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Main {

    public static void main(String[] args) {

        BlockingQueue<Integer> queue =
                new ArrayBlockingQueue<>(5);

        Runnable producer = () -> {

            try {
                for (int i = 1; i <= 5; i++) {
                    queue.put(i);
                    System.out.println("Produced: " + i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Runnable consumer = () -> {

            try {
                for (int i = 1; i <= 5; i++) {
                    int value = queue.take();
                    System.out.println("Consumed: " + value);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        new Thread(producer).start();
        new Thread(consumer).start();
    }
}
```

---

## Q118. Print Odd and Even Numbers using Two Threads.

```java
class OddEven {

    private int number = 1;
    private final int limit = 10;

    public synchronized void printOdd() {

        while (number <= limit) {

            while (number % 2 == 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            if (number <= limit) {
                System.out.println("Odd: " + number++);
                notifyAll();
            }
        }
    }

    public synchronized void printEven() {

        while (number <= limit) {

            while (number % 2 != 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            if (number <= limit) {
                System.out.println("Even: " + number++);
                notifyAll();
            }
        }
    }
}
```

Usage:

```java
OddEven oddEven = new OddEven();

Thread odd = new Thread(oddEven::printOdd);
Thread even = new Thread(oddEven::printEven);

odd.start();
even.start();
```

---

## Q119. Implement a Singleton using Bill Pugh approach.

```java
class Singleton {

    private Singleton() {}

    private static class Holder {

        private static final Singleton INSTANCE =
                new Singleton();
    }

    public static Singleton getInstance() {
        return Holder.INSTANCE;
    }
}
```

Advantages:
- Lazy initialization.
- Thread-safe initialization.
- No explicit synchronization required.

---

## Q120. Execute Multiple Tasks using CompletableFuture.

```java
import java.util.concurrent.CompletableFuture;

CompletableFuture<Integer> task1 =
        CompletableFuture.supplyAsync(() -> 10);

CompletableFuture<Integer> task2 =
        CompletableFuture.supplyAsync(() -> 20);

CompletableFuture<Integer> result =
        task1.thenCombine(task2, Integer::sum);

System.out.println(result.join());
```

Output:

```text
30
```

---

# 18. Important Questions for 5+ Years Experience

Prioritize these topics:

1. Process vs Thread.
2. Concurrency vs Parallelism.
3. CPU-bound vs I/O-bound tasks.
4. Thread vs Runnable.
5. Runnable vs Callable.
6. start() vs run().
7. Thread lifecycle.
8. sleep() vs wait().
9. wait() vs notify() vs notifyAll().
10. interrupt() and interrupt status.
11. synchronized method vs synchronized block.
12. Object lock vs Class lock.
13. volatile vs synchronized.
14. Race condition.
15. Deadlock and prevention.
16. Starvation vs Livelock.
17. Thread safety.
18. ExecutorService.
19. ThreadPoolExecutor.
20. Thread pool sizing.
21. execute() vs submit().
22. Future vs CompletableFuture.
23. thenApply() vs thenCompose().
24. CountDownLatch vs CyclicBarrier.
25. Semaphore.
26. ReentrantLock.
27. ConcurrentHashMap internals.
28. BlockingQueue.
29. ThreadLocal.
30. Java Memory Model.
31. Happens-before relationship.
32. CAS.
33. Virtual Threads.
34. Producer-Consumer implementation.
35. Odd-Even printing using two threads.
36. Handling concurrent database updates.
37. Handling concurrent REST API requests.
38. Processing thousands of records efficiently.
39. Debugging production deadlocks.
40. Spring @Async and executor configuration.

---

# 19. Multithreading Interview Preparation Checklist

## Fundamentals

- [ ] Process vs Thread
- [ ] Concurrency vs Parallelism
- [ ] CPU-bound vs I/O-bound
- [ ] Thread lifecycle
- [ ] Thread creation
- [ ] Thread vs Runnable
- [ ] Runnable vs Callable
- [ ] start() vs run()

## Thread Methods

- [ ] sleep()
- [ ] wait()
- [ ] notify()
- [ ] notifyAll()
- [ ] join()
- [ ] yield()
- [ ] interrupt()
- [ ] Daemon threads

## Synchronization

- [ ] synchronized
- [ ] Object lock
- [ ] Class lock
- [ ] Reentrant synchronization
- [ ] volatile
- [ ] AtomicInteger
- [ ] Race condition
- [ ] Thread safety

## Concurrency Problems

- [ ] Deadlock
- [ ] Starvation
- [ ] Livelock
- [ ] Producer-Consumer
- [ ] Thread coordination

## Executor Framework

- [ ] Executor
- [ ] ExecutorService
- [ ] ThreadPoolExecutor
- [ ] Thread pool
- [ ] Future
- [ ] Callable
- [ ] CompletableFuture
- [ ] ForkJoinPool

## Advanced Concurrency

- [ ] CountDownLatch
- [ ] CyclicBarrier
- [ ] Semaphore
- [ ] ReentrantLock
- [ ] ReadWriteLock
- [ ] ConcurrentHashMap
- [ ] BlockingQueue
- [ ] ThreadLocal
- [ ] CAS
- [ ] Java Memory Model
- [ ] Happens-before

## Modern Java

- [ ] Virtual Threads
- [ ] Platform vs Virtual Threads
- [ ] Virtual Thread use cases
- [ ] Thread pinning

## Coding Practice

- [ ] Thread-safe Counter
- [ ] Producer-Consumer
- [ ] Odd-Even printing
- [ ] Print numbers using multiple threads
- [ ] Singleton implementation
- [ ] CompletableFuture chaining
- [ ] Deadlock demonstration and prevention
- [ ] ExecutorService task execution

---

# Final Interview Strategy

For every multithreading question, practice answering in this order:

1. **Definition:** Explain the concept in simple terms.
2. **Working:** Explain how Java implements or manages it.
3. **Code:** Write a small Java example.
4. **Use case:** Explain where you would use it in a real application.
5. **Trade-offs:** Explain limitations, performance concerns, and failure scenarios.

For a 5-year Java Full Stack interview, focus especially on thread pools, CompletableFuture, synchronization, concurrent collections, database concurrency, and Spring Boot asynchronous processing.