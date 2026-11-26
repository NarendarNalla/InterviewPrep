
# Angular 18 + RxJS — Complete Learning & Interview Preparation Guide

**Target:** 5+ Years Experience | Senior Full Stack Developer
**Framework:** Angular 18
**Reactive Library:** RxJS 7+
**Example Application:** Employee Management Portal

---

# TABLE OF CONTENTS

1. Introduction to Reactive Programming
2. What is RxJS?
3. Why RxJS in Angular?
4. Synchronous vs Asynchronous Programming
5. Push vs Pull Model
6. Observable Fundamentals
7. Observable Creation
8. Observable Execution and Subscription
9. Observer
10. Subscription
11. Observable vs Promise
12. Cold vs Hot Observables
13. Observable Lifecycle
14. Operators Fundamentals
15. Creation Operators
16. Transformation Operators
17. Filtering Operators
18. Combination Operators
19. Higher-Order Observables
20. Higher-Order Mapping Operators
21. switchMap
22. mergeMap
23. concatMap
24. exhaustMap
25. switchMap vs mergeMap vs concatMap vs exhaustMap
26. Error Handling Operators
27. Utility Operators
28. Multicasting
29. Subjects
30. BehaviorSubject
31. ReplaySubject
32. AsyncSubject
33. Subject vs BehaviorSubject vs ReplaySubject
34. Sharing and shareReplay
35. forkJoin
36. combineLatest
37. zip
38. merge
39. concat
40. race
41. startWith and withLatestFrom
42. debounceTime and distinctUntilChanged
43. retry and retryWhen
44. catchError and finalize
45. take, takeUntil and takeUntilDestroyed
46. RxJS Schedulers
47. Marble Diagrams
48. RxJS with Angular Components
49. RxJS with HttpClient
50. Reactive Forms with RxJS
51. Search Autocomplete Implementation
52. State Management Using RxJS
53. Memory Leaks and Subscription Management
54. Async Pipe
55. Signals vs RxJS
56. RxJS Performance Optimization
57. Real-World Employee Management Implementation
58. Common RxJS Mistakes
59. Senior-Level Interview Questions
60. Scenario-Based Interview Questions
61. Practical Coding Problems
62. Final Revision Checklist

---

# 1. INTRODUCTION TO REACTIVE PROGRAMMING

## 1.1 What is Reactive Programming?

Reactive programming is a programming paradigm focused on handling asynchronous data streams and reacting to changes over time.

Instead of manually checking whether data has changed, we subscribe to a stream and react whenever new data is emitted.

Examples:

- HTTP API responses
- Button clicks
- Search input changes
- WebSocket messages
- Form value changes
- Real-time notifications
- File upload progress

### Traditional Approach

```typescript
const employees = getEmployees();

console.log(employees);
```

### Reactive Approach

```typescript
employeeService.getEmployees().subscribe({
  next: employees => console.log(employees),
  error: error => console.error(error)
});
```

## 1.2 Real-World Example

Consider an employee search box.

Whenever the user types:

1. Capture the input.
2. Wait for the user to stop typing.
3. Ignore duplicate search terms.
4. Cancel the previous search request if necessary.
5. Send the latest HTTP request.
6. Display the result.

RxJS makes this workflow easier to implement.

---

# 2. WHAT IS RxJS?

RxJS stands for Reactive Extensions for JavaScript.

It is a library used to work with asynchronous and event-based data streams.

Core concepts:

1. Observable
2. Observer
3. Subscription
4. Operators
5. Subject
6. Scheduler

Install:

```bash
npm install rxjs
```

Import:

```typescript
import { Observable, Subject, BehaviorSubject } from 'rxjs';

import {
  map,
  filter,
  switchMap,
  debounceTime,
  catchError
} from 'rxjs/operators';
```

Note: RxJS operators can also be imported directly from `rxjs` in modern RxJS versions.

---

# 3. WHY RxJS IN ANGULAR?

Angular uses RxJS extensively.

| Angular Feature | RxJS Usage |
|---|---|
| HttpClient | HTTP responses |
| Reactive Forms | valueChanges |
| Router | Router events |
| Search | debounceTime and switchMap |
| Event Handling | fromEvent |
| Component Communication | Subject |
| State Management | BehaviorSubject |
| WebSockets | WebSocketSubject |
| Async Pipe | Observable subscription |

Example:

```typescript
this.http.get<Employee[]>('/api/employees')
  .subscribe(employees => {
    console.log(employees);
  });
```

---

# 4. SYNCHRONOUS VS ASYNCHRONOUS PROGRAMMING

## 4.1 Synchronous

Operations execute one after another.

```typescript
console.log('Start');

console.log('Middle');

console.log('End');
```

Output:

```text
Start
Middle
End
```

## 4.2 Asynchronous

Operations can complete later without blocking the current execution.

```typescript
console.log('Start');

setTimeout(() => {
  console.log('Middle');
}, 1000);

console.log('End');
```

Output:

```text
Start
End
Middle
```

RxJS helps manage asynchronous operations and event streams.

---

# 5. PUSH VS PULL MODEL

## Pull Model

The consumer requests data when required.

Examples:

- Function calls
- Iterator.next()

## Push Model

The producer notifies the consumer when data becomes available.

Examples:

- Observable
- Event listeners
- Promise resolution

Important:

An Observable is a lazy push-based collection of multiple values over time.

A Promise is an eager computation that settles once with a value or error.

---

# 6. OBSERVABLE FUNDAMENTALS

## 6.1 What is an Observable?

An Observable represents a stream of data that can emit:

1. Zero or more values.
2. An error.
3. A completion notification.

Example:

```typescript
import { Observable } from 'rxjs';

const employeeObservable = new Observable<number>(
  subscriber => {

    subscriber.next(101);

    subscriber.next(102);

    subscriber.next(103);

    subscriber.complete();

  }
);
```

Subscribe:

```typescript
employeeObservable.subscribe({
  next: value => console.log(value),
  error: error => console.error(error),
  complete: () => console.log('Completed')
});
```

Output:

```text
101
102
103
Completed
```

## 6.2 Observable Notification Types

| Notification | Purpose |
|---|---|
| next() | Emit a value |
| error() | Emit an error and terminate |
| complete() | Complete the stream |

Important:

After error or complete, an Observable cannot emit further notifications.

## 6.3 Creating an Observable

```typescript
const observable = new Observable<number>(subscriber => {

  subscriber.next(10);

  subscriber.next(20);

  subscriber.next(30);

  subscriber.complete();

});
```

## 6.4 Lazy Execution

Observable execution starts when someone subscribes.

```typescript
const observable = new Observable<number>(subscriber => {

  console.log('Observable executed');

  subscriber.next(100);

});

console.log('Before subscription');

observable.subscribe(value => console.log(value));
```

Output:

```text
Before subscription
Observable executed
100
```

Each subscription to a normal cold Observable generally starts an independent execution.

---

# 7. OBSERVABLE CREATION OPERATORS

Creation operators create Observables from different data sources.

## 7.1 of()

Creates an Observable from supplied values.

```typescript
import { of } from 'rxjs';

of(10, 20, 30).subscribe(value => {
  console.log(value);
});
```

Output:

```text
10
20
30
```

## 7.2 from()

Converts an iterable, Promise, or other supported input into an Observable.

```typescript
import { from } from 'rxjs';

const numbers = [10, 20, 30];

from(numbers).subscribe(value => {
  console.log(value);
});
```

Promise:

```typescript
const promise = Promise.resolve('Success');

from(promise).subscribe(value => {
  console.log(value);
});
```

## 7.3 interval()

Emits sequential numbers at a specified interval.

```typescript
import { interval } from 'rxjs';

interval(1000).subscribe(value => {
  console.log(value);
});
```

Output:

```text
0
1
2
3
...
```

## 7.4 timer()

Emits after a specified delay.

```typescript
import { timer } from 'rxjs';

timer(3000).subscribe(() => {
  console.log('Executed after 3 seconds');
});
```

## 7.5 fromEvent()

Creates an Observable from DOM events.

```typescript
import { fromEvent } from 'rxjs';

const button = document.querySelector('button')!;

fromEvent(button, 'click').subscribe(() => {
  console.log('Button clicked');
});
```

## 7.6 range()

```typescript
import { range } from 'rxjs';

range(1, 5).subscribe(value => {
  console.log(value);
});
```

Output:

```text
1
2
3
4
5
```

## 7.7 defer()

Creates an Observable lazily for each subscription.

```typescript
import { defer, of } from 'rxjs';

const observable = defer(() => {

  console.log('Observable created');

  return of(Math.random());

});
```

Useful when a value or request must be generated separately for each subscription.

## 7.8 throwError()

Creates an Observable that immediately errors when subscribed.

```typescript
import { throwError } from 'rxjs';

throwError(() => new Error('Something went wrong'))
  .subscribe({
    error: error => console.error(error.message)
  });
```

## 7.9 EMPTY

Returns an Observable that completes immediately without emitting values.

```typescript
import { EMPTY } from 'rxjs';

EMPTY.subscribe({
  next: value => console.log(value),
  complete: () => console.log('Completed')
});
```

## 7.10 NEVER

Creates an Observable that never emits and never completes.

```typescript
import { NEVER } from 'rxjs';
```

---

# 8. OBSERVABLE EXECUTION AND SUBSCRIPTION

## 8.1 Subscribe()

Subscribe activates the Observable execution.

```typescript
observable.subscribe({
  next: value => console.log(value),
  error: error => console.error(error),
  complete: () => console.log('Done')
});
```

Short form:

```typescript
observable.subscribe(value => {
  console.log(value);
});
```

Use the object form when you need to handle error and completion notifications.

## 8.2 Multiple Subscriptions

```typescript
const observable = new Observable<number>(subscriber => {

  console.log('Execution started');

  subscriber.next(Math.random());

});

observable.subscribe(value => console.log(value));

observable.subscribe(value => console.log(value));
```

A normal cold Observable executes separately for each subscription.

---

# 9. OBSERVER

An Observer defines callbacks for handling Observable notifications.

Structure:

```typescript
const observer = {

  next: (value: number) => {
    console.log(value);
  },

  error: (error: unknown) => {
    console.error(error);
  },

  complete: () => {
    console.log('Completed');
  }

};
```

Subscribe:

```typescript
observable.subscribe(observer);
```

Observer methods:

- next
- error
- complete

---

# 10. SUBSCRIPTION

A Subscription represents an active Observable execution and provides a way to dispose of it.

Example:

```typescript
const subscription = interval(1000).subscribe(value => {

  console.log(value);

});

setTimeout(() => {

  subscription.unsubscribe();

}, 5000);
```

Important:

Unsubscribing stops delivery to that subscriber and executes registered teardown logic where applicable.

It does not necessarily cancel every underlying operation. Cancellation depends on the Observable implementation.

---

# 11. OBSERVABLE VS PROMISE

| Observable | Promise |
|---|---|
| Can emit multiple values | Settles once |
| Lazy by default | Eager once created |
| Can unsubscribe | No native unsubscribe |
| Supports operators | Supports then/catch/finally |
| Supports cancellation through teardown when implemented | Native Promise cannot be cancelled |
| Can be synchronous or asynchronous | Resolution is asynchronous in its notification behavior |
| Supports multiple subscriptions | Shares one settled result |

Example Observable:

```typescript
of(10, 20, 30).subscribe(console.log);
```

Example Promise:

```typescript
Promise.resolve(10).then(console.log);
```

When to use:

- Promise: One eventual result.
- Observable: Multiple values, event streams, cancellation, or stream composition.

---

# 12. COLD VS HOT OBSERVABLES

## 12.1 Cold Observable

Each subscriber receives an independent execution.

Example:

```typescript
const observable = new Observable<number>(subscriber => {

  console.log('Producer started');

  subscriber.next(Math.random());

});

observable.subscribe(console.log);

observable.subscribe(console.log);
```

The producer executes twice.

Examples:

- of()
- from()
- Typical HttpClient requests

## 12.2 Hot Observable

The producer can emit independently of individual subscriptions.

Subscribers observe emissions occurring while they are subscribed.

Examples:

- Subject
- DOM events
- Shared event streams

## 12.3 Comparison

| Cold | Hot |
|---|---|
| Producer starts per subscription | Producer can exist independently |
| Independent execution | Shared producer |
| Subscriber may trigger production | Subscriber observes ongoing production |
| Example: HTTP Observable | Example: Subject |

---

# 13. OBSERVABLE LIFECYCLE

```text
Create Observable
       |
       v
   Subscribe
       |
       v
   Execution
       |
       v
  Emit next()
       |
       v
 More Values?
    /       \
  Yes        No
   |          |
   v          v
 Emit      Complete
   |
   v
 Error?
   |
   v
 Terminate
```

An Observable terminates through either completion or error.

Unsubscription is another way to stop observing an execution.

---

# 14. RXJS OPERATORS FUNDAMENTALS

## 14.1 What is an Operator?

An operator is a function used to transform, filter, combine, or control Observable streams.

Example:

```typescript
import { of, map, filter } from 'rxjs';

of(1, 2, 3, 4, 5)
  .pipe(
    filter(value => value % 2 === 0),
    map(value => value * 10)
  )
  .subscribe(console.log);
```

Output:

```text
20
40
```

## 14.2 pipe()

pipe() combines operators into an Observable processing pipeline.

```typescript
observable.pipe(
  operator1(),
  operator2(),
  operator3()
);
```

Operators are applied in order.

---

# 15. TRANSFORMATION OPERATORS

## 15.1 map()

Transforms each emitted value.

```typescript
import { of, map } from 'rxjs';

of(1, 2, 3)
  .pipe(
    map(value => value * 10)
  )
  .subscribe(console.log);
```

Output:

```text
10
20
30
```

Employee example:

```typescript
employees$.pipe(
  map(employees =>
    employees.map(employee => employee.name)
  )
);
```

Use cases:

- Extract properties.
- Transform API responses.
- Convert data structures.
- Calculate derived values.

## 15.2 pluck()

Historically used to extract nested properties.

Prefer map() in modern RxJS code.

```typescript
employees$.pipe(
  map(response => response.employee.name)
);
```

## 15.3 scan()

Maintains an accumulated value over time.

```typescript
import { of, scan } from 'rxjs';

of(1, 2, 3, 4)
  .pipe(
    scan((total, value) => total + value, 0)
  )
  .subscribe(console.log);
```

Output:

```text
1
3
6
10
```

Use cases:

- Running totals.
- Counters.
- Stateful stream transformations.
- Event-driven state management.

## 15.4 reduce()

Accumulates values and emits only the final accumulated result when the source completes.

```typescript
of(1, 2, 3, 4)
  .pipe(
    reduce((total, value) => total + value, 0)
  )
  .subscribe(console.log);
```

Output:

```text
10
```

Difference:

| scan | reduce |
|---|---|
| Emits every accumulated result | Emits final result only |
| Useful for ongoing streams | Useful for finite streams |

## 15.5 switchAll()

Subscribes to the latest inner Observable and unsubscribes from the previous one.

```typescript
import { of, interval, switchAll, map, take } from 'rxjs';

of(1, 2)
  .pipe(
    map(() => interval(500).pipe(take(3))),
    switchAll()
  )
  .subscribe(console.log);
```

---

# 16. FILTERING OPERATORS

## 16.1 filter()

Emits values satisfying a condition.

```typescript
of(1, 2, 3, 4, 5)
  .pipe(
    filter(value => value > 2)
  )
  .subscribe(console.log);
```

Output:

```text
3
4
5
```

## 16.2 take()

Takes the first N emissions and completes.

```typescript
interval(1000)
  .pipe(
    take(3)
  )
  .subscribe(console.log);
```

Output:

```text
0
1
2
```

## 16.3 takeLast()

Emits the last N values when the source completes.

```typescript
of(1, 2, 3, 4, 5)
  .pipe(
    takeLast(2)
  )
  .subscribe(console.log);
```

Output:

```text
4
5
```

## 16.4 first()

Emits the first matching value and completes.

```typescript
of(10, 20, 30)
  .pipe(
    first(value => value > 15)
  )
  .subscribe(console.log);
```

Output:

```text
20
```

## 16.5 last()

Emits the last value when the source completes.

```typescript
of(10, 20, 30)
  .pipe(
    last()
  )
  .subscribe(console.log);
```

Output:

```text
30
```

## 16.6 distinct()

Prevents previously emitted values from being emitted again.

```typescript
of(1, 2, 1, 3, 2)
  .pipe(
    distinct()
  )
  .subscribe(console.log);
```

Output:

```text
1
2
3
```

## 16.7 distinctUntilChanged()

Emits a value only when it differs from the immediately previous value.

```typescript
of(1, 1, 2, 2, 3, 1)
  .pipe(
    distinctUntilChanged()
  )
  .subscribe(console.log);
```

Output:

```text
1
2
3
1
```

For objects:

```typescript
employees$.pipe(
  distinctUntilChanged(
    (previous, current) => previous.id === current.id
  )
);
```

## 16.8 skip()

Skips the first N values.

```typescript
of(1, 2, 3, 4)
  .pipe(
    skip(2)
  )
  .subscribe(console.log);
```

Output:

```text
3
4
```

## 16.9 skipWhile()

Skips values while a condition is true.

```typescript
of(1, 2, 3, 4, 5)
  .pipe(
    skipWhile(value => value < 3)
  )
  .subscribe(console.log);
```

## 16.10 takeWhile()

Emits values while a condition is true.

```typescript
of(1, 2, 3, 4, 5)
  .pipe(
    takeWhile(value => value < 4)
  )
  .subscribe(console.log);
```

## 16.11 ignoreElements()

Ignores next notifications but passes error and completion notifications.

```typescript
of(1, 2, 3)
  .pipe(
    ignoreElements()
  )
  .subscribe({
    complete: () => console.log('Completed')
  });
```

---

# 17. HIGHER-ORDER OBSERVABLES

## 17.1 What is a Higher-Order Observable?

An Observable that emits other Observables.

Example:

```typescript
const higherOrderObservable = of(
  of(1, 2),
  of(3, 4)
);
```

To work with inner Observables, use flattening operators.

Important operators:

1. switchMap
2. mergeMap
3. concatMap
4. exhaustMap
5. switchAll
6. mergeAll
7. concatAll

---

# 18. SWITCHMAP

switchMap maps each source emission to an inner Observable and switches to the latest inner Observable.

It unsubscribes from the previous inner Observable.

Example:

```typescript
import { of, switchMap } from 'rxjs';

of(1, 2, 3)
  .pipe(
    switchMap(id =>
      of(`Employee ${id}`)
    )
  )
  .subscribe(console.log);
```

Real-world HTTP example:

```typescript
searchControl.valueChanges.pipe(

  debounceTime(300),

  distinctUntilChanged(),

  switchMap(searchTerm =>
    this.employeeService.searchEmployees(searchTerm)
  )

).subscribe(employees => {

  this.employees = employees;

});
```

Use cases:

- Search autocomplete.
- Latest filter request.
- Route parameter-based API calls.
- Latest user selection.

Important:

Unsubscribing from an Angular HttpClient request generally aborts the in-progress client-side request where supported.

However, it does not guarantee that a server-side operation already started has been rolled back.

---

# 19. MERGEMAP

mergeMap subscribes to inner Observables concurrently.

```typescript
import { of, mergeMap, delay } from 'rxjs';

of(1, 2, 3)
  .pipe(
    mergeMap(value =>
      of(value * 10).pipe(delay(1000))
    )
  )
  .subscribe(console.log);
```

Use cases:

- Independent API calls.
- Parallel file processing.
- Concurrent background operations.

Limit concurrency:

```typescript
from(employeeIds).pipe(

  mergeMap(
    id => this.employeeService.getEmployee(id),
    3
  )

);
```

The second argument limits concurrent inner subscriptions to 3.

---

# 20. CONCATMAP

concatMap processes inner Observables sequentially.

It waits for the previous inner Observable to complete before subscribing to the next one.

```typescript
of(1, 2, 3)
  .pipe(
    concatMap(value =>
      of(value * 10).pipe(delay(1000))
    )
  )
  .subscribe(console.log);
```

Use cases:

- Sequential API requests.
- Ordered data processing.
- Saving multiple records.
- Operations where order matters.

---

# 21. EXHAUSTMAP

exhaustMap ignores new source emissions while the current inner Observable is active.

```typescript
submitButtonClicks$.pipe(

  exhaustMap(() =>
    this.employeeService.saveEmployee(this.employee)
  )

).subscribe();
```

Use cases:

- Prevent duplicate form submissions.
- Avoid repeated payment requests from rapid clicks.
- Ignore repeated actions while processing.

Important: It ignores new emissions, not queues them.

---

# 22. SWITCHMAP VS MERGEMAP VS CONCATMAP VS EXHAUSTMAP

| Operator | Behavior | Previous Request | New Emission |
|---|---|---|---|
| switchMap | Latest only | Unsubscribed | Switches |
| mergeMap | Concurrent | Continues | Runs concurrently |
| concatMap | Sequential | Continues until complete | Queued |
| exhaustMap | First active only | Continues | Ignored |

### Visual Understanding

```text
switchMap:

Request 1 --------X
Request 2             --------X
Request 3                    -------- Result 3

mergeMap:

Request 1 -------- Result 1
Request 2    -------- Result 2
Request 3       -------- Result 3

concatMap:

Request 1 -------- Result 1
                         Request 2 -------- Result 2
                                                  Request 3

exhaustMap:

Request 1 -------- Result 1
Request 2 (ignored)
Request 3 (ignored)
```

### Interview Scenarios

| Scenario | Operator |
|---|---|
| Search autocomplete | switchMap |
| Parallel API calls | mergeMap |
| Sequential updates | concatMap |
| Prevent duplicate submissions | exhaustMap |

---

# 23. ERROR HANDLING OPERATORS

## 23.1 catchError()

Handles errors and returns another Observable.

```typescript
import { of, throwError, catchError } from 'rxjs';

throwError(() => new Error('API failed'))
  .pipe(
    catchError(error => {

      console.error(error);

      return of('Fallback Data');

    })
  )
  .subscribe(console.log);
```

Output:

```text
Fallback Data
```

HTTP example:

```typescript
getEmployees() {

  return this.http.get<Employee[]>('/api/employees')
    .pipe(
      catchError(error => {

        console.error(error);

        return throwError(() => error);

      })
    );

}
```

## 23.2 retry()

Retries the source Observable when it errors.

```typescript
this.http.get('/api/employees').pipe(
  retry(3)
);
```

This means up to three retries after the initial attempt.

## 23.3 retry with Delay

```typescript
this.http.get('/api/employees').pipe(

  retry({
    count: 3,
    delay: 1000
  })

);
```

## 23.4 retryWhen()

Older retry strategy that allows custom retry logic through an error Observable.

In modern RxJS, prefer the configurable retry() operator for most retry scenarios.

## 23.5 finalize()

Executes cleanup logic when the Observable terminates or is unsubscribed.

```typescript
this.loading = true;

this.employeeService.getEmployees().pipe(

  finalize(() => {

    this.loading = false;

  })

).subscribe();
```

Use cases:

- Stop loading indicators.
- Cleanup.
- Release resources.
- Track request completion.

---

# 24. COMBINATION OPERATORS

## 24.1 forkJoin()

Waits for all input Observables to complete and emits their last values together.

Example:

```typescript
forkJoin({

  employees: this.employeeService.getEmployees(),

  departments: this.departmentService.getDepartments(),

  roles: this.roleService.getRoles()

}).subscribe(result => {

  console.log(result.employees);

  console.log(result.departments);

  console.log(result.roles);

});
```

Use cases:

- Initial dashboard loading.
- Multiple independent HTTP requests.
- Fetching related reference data.

Important:

If an input Observable never completes, forkJoin never emits.

If an input errors, forkJoin errors unless that error is handled.

## 24.2 combineLatest()

Waits until every source has emitted at least once, then emits whenever any source emits.

```typescript
combineLatest([

  employeeSearch$,

  departmentFilter$,

  statusFilter$

]).subscribe(([search, department, status]) => {

  console.log(search, department, status);

});
```

Use cases:

- Multiple filters.
- Reactive dashboards.
- Derived form state.

## 24.3 zip()

Combines emissions by their position.

```typescript
zip(

  of(1, 2, 3),

  of('A', 'B', 'C')

).subscribe(console.log);
```

Output:

```text
[1, 'A']
[2, 'B']
[3, 'C']
```

## 24.4 merge()

Combines multiple Observables into one stream.

```typescript
merge(

  of('Employee Created'),

  of('Employee Updated')

).subscribe(console.log);
```

Values are emitted as their source streams emit.

## 24.5 concat()

Subscribes to source Observables sequentially.

```typescript
concat(

  of(1, 2),

  of(3, 4)

).subscribe(console.log);
```

Output:

```text
1
2
3
4
```

## 24.6 race()

Mirrors the first source Observable to emit.

```typescript
race(

  timer(1000),

  timer(2000)

).subscribe(() => {

  console.log('First source won');

});
```

---

# 25. STARTWITH AND WITHLATESTFROM

## 25.1 startWith()

Emits specified initial values before source values.

```typescript
of(1, 2, 3).pipe(
  startWith(0)
).subscribe(console.log);
```

Output:

```text
0
1
2
3
```

## 25.2 withLatestFrom()

Combines source emissions with the latest values from other Observables.

```typescript
saveButtonClicks$.pipe(

  withLatestFrom(employeeForm.valueChanges)

).subscribe(([click, formValue]) => {

  console.log(formValue);

});
```

Important:

Unlike combineLatest, withLatestFrom emits only when the primary source emits.

---

# 26. SUBJECTS

## 26.1 What is a Subject?

A Subject is both:

- An Observable.
- An Observer.

It allows multiple subscribers to receive values emitted through next().

Example:

```typescript
import { Subject } from 'rxjs';

const subject = new Subject<number>();

subject.subscribe(value => {
  console.log('Subscriber 1:', value);
});

subject.subscribe(value => {
  console.log('Subscriber 2:', value);
});

subject.next(100);
```

Output:

```text
Subscriber 1: 100
Subscriber 2: 100
```

## 26.2 Subject Characteristics

- Multicasts values.
- Can have multiple subscribers.
- Supports next(), error(), complete().
- Does not replay old values to new subscribers.

---

# 27. BEHAVIORSUBJECT

BehaviorSubject stores the latest value and immediately emits it to new subscribers.

Example:

```typescript
import { BehaviorSubject } from 'rxjs';

const employeeSubject =
  new BehaviorSubject<number>(101);

employeeSubject.subscribe(console.log);

employeeSubject.next(102);

employeeSubject.subscribe(console.log);
```

Output:

```text
101
102
102
```

Important:

BehaviorSubject requires an initial value.

## 27.1 State Management Example

Service:

```typescript
@Injectable({
  providedIn: 'root'
})
export class EmployeeStateService {

  private employeesSubject =
    new BehaviorSubject<Employee[]>([]);

  employees$ =
    this.employeesSubject.asObservable();

  updateEmployees(employees: Employee[]): void {

    this.employeesSubject.next(employees);

  }

}
```

Component:

```typescript
this.employeeStateService.employees$
  .subscribe(employees => {

    this.employees = employees;

  });
```

---

# 28. REPLAYSUBJECT

ReplaySubject stores a configurable number of previous emissions and replays them to new subscribers.

Example:

```typescript
import { ReplaySubject } from 'rxjs';

const subject = new ReplaySubject<number>(2);

subject.next(10);

subject.next(20);

subject.next(30);

subject.subscribe(console.log);
```

Output:

```text
20
30
```

It can also be configured with a time window.

```typescript
const subject = new ReplaySubject<number>(2, 5000);
```

---

# 29. ASYNCSUBJECT

AsyncSubject emits only the final value when the source completes.

Example:

```typescript
import { AsyncSubject } from 'rxjs';

const subject = new AsyncSubject<number>();

subject.subscribe(console.log);

subject.next(10);

subject.next(20);

subject.next(30);

subject.complete();
```

Output:

```text
30
```

---

# 30. SUBJECT VS BEHAVIORSUBJECT VS REPLAYSUBJECT

| Feature | Subject | BehaviorSubject | ReplaySubject |
|---|---|---|---|
| Initial value | No | Required | No |
| Latest value | No | Yes | Yes |
| Replays previous values | No | Latest value | Configured history |
| Multiple subscribers | Yes | Yes | Yes |
| Typical use | Events | Application state | Event history |

---

# 31. SHARE AND SHARE REPLAY

## 31.1 share()

Shares one source subscription among multiple subscribers while there are active subscribers.

```typescript
const sharedEmployees$ =
  this.http.get<Employee[]>('/api/employees').pipe(
    share()
  );
```

## 31.2 shareReplay()

Shares the source and replays buffered values to later subscribers.

```typescript
const employees$ =
  this.http.get<Employee[]>('/api/employees').pipe(
    shareReplay({
      bufferSize: 1,
      refCount: true
    })
  );
```

Use cases:

- Cache API responses.
- Share expensive computations.
- Avoid duplicate subscriptions to a source.
- Reuse the latest result.

Important:

shareReplay is not automatically a permanent cache policy.

Understand its buffer, refCount, source completion, error, and subscription lifecycle behavior before using it.

---

# 32. DEBOUNCETIME AND DISTINCTUNTILCHANGED

## 32.1 debounceTime()

Waits until a specified time passes without another emission.

```typescript
searchControl.valueChanges.pipe(
  debounceTime(300)
);
```

Use cases:

- Search input.
- Auto-save.
- Resize events.

## 32.2 distinctUntilChanged()

Ignores consecutive duplicate values.

```typescript
searchControl.valueChanges.pipe(
  distinctUntilChanged()
);
```

Combined:

```typescript
searchControl.valueChanges.pipe(

  debounceTime(300),

  distinctUntilChanged(),

  switchMap(value =>
    this.employeeService.searchEmployees(value)
  )

);
```

---

# 33. TAKE, TAKENUNTIL AND TAKENUNTILDESTROYED

## 33.1 take()

```typescript
interval(1000).pipe(
  take(5)
);
```

Automatically completes after five values.

## 33.2 takeUntil()

Completes when another Observable emits.

```typescript
private destroy$ = new Subject<void>();

ngOnInit(): void {

  interval(1000).pipe(

    takeUntil(this.destroy$)

  ).subscribe(console.log);

}

ngOnDestroy(): void {

  this.destroy$.next();

  this.destroy$.complete();

}
```

## 33.3 takeUntilDestroyed()

Angular provides takeUntilDestroyed through @angular/core/rxjs-interop.

```typescript
import {
  Component,
  DestroyRef,
  inject
} from '@angular/core';

import {
  takeUntilDestroyed
} from '@angular/core/rxjs-interop';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `Employee`
})
export class EmployeeComponent {

  private destroyRef = inject(DestroyRef);

  constructor(
    private employeeService: EmployeeService
  ) {

    this.employeeService.getEmployees()
      .pipe(
        takeUntilDestroyed(this.destroyRef)
      )
      .subscribe(employees => {

        console.log(employees);

      });

  }

}
```

When used inside a valid injection context, the DestroyRef argument can be omitted.

```typescript
source$.pipe(
  takeUntilDestroyed()
);
```

---

# 34. RXJS UTILITY OPERATORS

## delay()

Delays emissions.

```typescript
of('Success').pipe(
  delay(1000)
);
```

## timeout()

Errors if the source does not emit within the specified time.

```typescript
this.http.get('/api/employees').pipe(
  timeout(5000)
);
```

## tap()

Performs side effects without modifying emitted values.

```typescript
employees$.pipe(

  tap(employees => {
    console.log('API Response:', employees);
  }),

  map(employees => employees.length)

);
```

Use cases:

- Logging.
- Debugging.
- Analytics.
- Side effects.

## pairwise()

Emits the previous and current values together.

```typescript
of(10, 20, 30).pipe(
  pairwise()
);
```

Output:

```text
[10, 20]
[20, 30]
```

## bufferCount()

Groups emissions into arrays of a specified size.

```typescript
of(1, 2, 3, 4, 5, 6).pipe(
  bufferCount(2)
);
```

Output:

```text
[1, 2]
[3, 4]
[5, 6]
```

## bufferTime()

Groups values emitted during a time window.

```typescript
interval(100).pipe(
  bufferTime(500)
);
```

## auditTime()

Emits the most recent value after a time window.

## throttleTime()

Emits the first value and suppresses subsequent values during the time window by default.

## sampleTime()

Periodically emits the most recent source value.

---

# 35. RXJS SCHEDULERS

Schedulers control when and how Observable notifications are scheduled.

Important schedulers:

- queueScheduler
- asapScheduler
- asyncScheduler
- animationFrameScheduler

Examples:

```typescript
import {
  asyncScheduler,
  asapScheduler,
  animationFrameScheduler,
  queueScheduler
} from 'rxjs';
```

Use cases:

- Controlling execution timing.
- Managing synchronous task scheduling.
- Animation-related updates.
- Testing asynchronous streams.

Important:

Modern JavaScript event loop behavior and RxJS scheduling are separate concepts. Do not assume every Observable uses a scheduler explicitly.

---

# 36. MARBLE DIAGRAMS

Marble diagrams visually represent Observable streams.

Example:

```text
Source:

---1---2---3---|

map(x => x * 10):

---10--20--30--|

filter(x => x > 10):

-------20--30--|
```

Symbols:

| Symbol | Meaning |
|---|---|
| - | Time |
| A | Emitted value |
| # | Error |
| \| | Completion |
| () | Synchronous emissions |
| ^ | Subscription point |
| ! | Unsubscription point |

Example:

switchMap:

```text
Outer:  ---A-----B------|
A:         -----1---2---|
B:                --3---4--|

Result: --- ... --3---4--|
```

---

# 37. RXJS WITH ANGULAR COMPONENTS

## 37.1 Component Subscription

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  template: `
    <div *ngFor="let employee of employees">
      {{ employee.name }}
    </div>
  `
})
export class EmployeeComponent implements OnInit {

  employees: Employee[] = [];

  constructor(
    private employeeService: EmployeeService
  ) {}

  ngOnInit(): void {

    this.employeeService.getEmployees()
      .subscribe(employees => {

        this.employees = employees;

      });

  }

}
```

## 37.2 Using Async Pipe

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  imports: [AsyncPipe, NgFor],
  template: `
    @if (employees$ | async; as employees) {

      @for (employee of employees; track employee.id) {

        <p>{{ employee.name }}</p>

      }

    }
  `
})
export class EmployeeComponent {

  employees$ = this.employeeService.getEmployees();

  constructor(
    private employeeService: EmployeeService
  ) {}

}
```

Benefits:

- Automatic subscription.
- Automatic unsubscription when the view is destroyed.
- Less manual subscription code.

---

# 38. RXJS WITH HTTPCLIENT

## 38.1 GET Request

```typescript
getEmployees(): Observable<Employee[]> {

  return this.http.get<Employee[]>('/api/employees');

}
```

## 38.2 POST Request

```typescript
createEmployee(employee: Employee): Observable<Employee> {

  return this.http.post<Employee>(
    '/api/employees',
    employee
  );

}
```

## 38.3 PUT Request

```typescript
updateEmployee(
  id: number,
  employee: Employee
): Observable<Employee> {

  return this.http.put<Employee>(
    `/api/employees/${id}`,
    employee
  );

}
```

## 38.4 DELETE Request

```typescript
deleteEmployee(id: number): Observable<void> {

  return this.http.delete<void>(
    `/api/employees/${id}`
  );

}
```

## 38.5 HTTP Request Pipeline

```typescript
this.http.get<Employee[]>('/api/employees').pipe(

  retry(2),

  map(employees =>
    employees.filter(employee => employee.active)
  ),

  catchError(error => {

    console.error(error);

    return of([]);

  }),

  finalize(() => {

    console.log('Request completed');

  })

);
```

Important:

HttpClient Observables are cold. Each independent subscription generally triggers a new HTTP request.

---

# 39. REACTIVE FORMS WITH RXJS

Reactive Forms expose Observable streams.

Important properties:

- valueChanges
- statusChanges

Example:

```typescript
import {
  FormControl,
  FormGroup,
  ReactiveFormsModule
} from '@angular/forms';

@Component({
  selector: 'app-employee-form',
  standalone: true,
  imports: [ReactiveFormsModule],
  template: `
    <form [formGroup]="employeeForm">

      <input formControlName="name" />

      <input formControlName="email" />

    </form>
  `
})
export class EmployeeFormComponent {

  employeeForm = new FormGroup({

    name: new FormControl(''),

    email: new FormControl('')

  });

  ngOnInit(): void {

    this.employeeForm.valueChanges.subscribe(value => {

      console.log(value);

    });

    this.employeeForm.statusChanges.subscribe(status => {

      console.log(status);

    });

  }

}
```

Search example:

```typescript
this.employeeForm.controls.name.valueChanges.pipe(

  debounceTime(300),

  distinctUntilChanged(),

  filter(value => !!value),

  switchMap(name =>
    this.employeeService.searchEmployees(name)
  )

);
```

---

# 40. SEARCH AUTOCOMPLETE IMPLEMENTATION

This is one of the most important practical RxJS interview scenarios.

## Component

```typescript
import {
  Component,
  DestroyRef,
  inject
} from '@angular/core';

import {
  FormControl,
  ReactiveFormsModule
} from '@angular/forms';

import {
  debounceTime,
  distinctUntilChanged,
  switchMap,
  catchError,
  of
} from 'rxjs';

import {
  takeUntilDestroyed
} from '@angular/core/rxjs-interop';

@Component({
  selector: 'app-employee-search',
  standalone: true,
  imports: [ReactiveFormsModule],
  template: `
    <input
      [formControl]="searchControl"
      placeholder="Search employees"
    />

    @for (employee of employees; track employee.id) {

      <p>{{ employee.name }}</p>

    }
  `
})
export class EmployeeSearchComponent {

  private destroyRef = inject(DestroyRef);

  searchControl = new FormControl('', {
    nonNullable: true
  });

  employees: Employee[] = [];

  constructor(
    private employeeService: EmployeeService
  ) {

    this.searchControl.valueChanges.pipe(

      debounceTime(300),

      distinctUntilChanged(),

      switchMap(searchTerm =>

        this.employeeService
          .searchEmployees(searchTerm)
          .pipe(
            catchError(() => of([]))
          )

      ),

      takeUntilDestroyed(this.destroyRef)

    ).subscribe(employees => {

      this.employees = employees;

    });

  }

}
```

## Why these operators?

| Operator | Purpose |
|---|---|
| debounceTime | Avoid requests for every keystroke |
| distinctUntilChanged | Ignore duplicate search values |
| switchMap | Switch to latest search request |
| catchError | Handle API failures |
| takeUntilDestroyed | Automatically stop subscription |

---

# 41. STATE MANAGEMENT USING RXJS

RxJS can be used to create lightweight application state management.

## Service

```typescript
import { Injectable } from '@angular/core';

import {
  BehaviorSubject
} from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class EmployeeStore {

  private employeesSubject =
    new BehaviorSubject<Employee[]>([]);

  employees$ =
    this.employeesSubject.asObservable();

  getEmployees(): void {

    // Load initial data from API.

  }

  setEmployees(employees: Employee[]): void {

    this.employeesSubject.next(employees);

  }

  addEmployee(employee: Employee): void {

    const currentEmployees =
      this.employeesSubject.value;

    this.employeesSubject.next([
      ...currentEmployees,
      employee
    ]);

  }

  removeEmployee(id: number): void {

    const updatedEmployees =
      this.employeesSubject.value.filter(
        employee => employee.id !== id
      );

    this.employeesSubject.next(updatedEmployees);

  }

}
```

## Component

```typescript
employees$ = this.employeeStore.employees$;

constructor(
  private employeeStore: EmployeeStore
) {}
```

Template:

```html
@if (employees$ | async; as employees) {

  @for (employee of employees; track employee.id) {

    <p>{{ employee.name }}</p>

  }

}
```

Best practices:

- Keep Subjects private.
- Expose Observable streams.
- Use immutable updates.
- Keep business logic in services.
- Avoid direct state mutation.

---

# 42. MEMORY LEAKS AND SUBSCRIPTION MANAGEMENT

## 42.1 What is a Memory Leak?

A memory leak occurs when resources that are no longer needed remain retained.

Common causes:

- Long-lived subscriptions.
- Manual DOM event listeners.
- Timers that are not cleared.
- References to destroyed components.
- Unmanaged WebSocket connections.

## 42.2 Manual Unsubscription

```typescript
private subscription!: Subscription;

ngOnInit(): void {

  this.subscription = interval(1000)
    .subscribe(console.log);

}

ngOnDestroy(): void {

  this.subscription.unsubscribe();

}
```

## 42.3 Multiple Subscriptions

```typescript
private subscriptions = new Subscription();

ngOnInit(): void {

  this.subscriptions.add(
    interval(1000).subscribe(console.log)
  );

  this.subscriptions.add(
    interval(2000).subscribe(console.log)
  );

}

ngOnDestroy(): void {

  this.subscriptions.unsubscribe();

}
```

## 42.4 takeUntil

```typescript
private destroy$ = new Subject<void>();

ngOnInit(): void {

  source$.pipe(
    takeUntil(this.destroy$)
  ).subscribe();

}

ngOnDestroy(): void {

  this.destroy$.next();

  this.destroy$.complete();

}
```

## 42.5 takeUntilDestroyed

Preferred modern Angular integration:

```typescript
source$.pipe(
  takeUntilDestroyed()
).subscribe();
```

Use inside a valid injection context, or pass an explicitly injected DestroyRef.

## 42.6 Async Pipe

```html
<div>{{ employees$ | async | json }}</div>
```

Async pipe automatically manages its subscription lifecycle.

---

# 43. SIGNALS VS RXJS

Angular signals and RxJS solve related but different problems.

| Signals | RxJS |
|---|---|
| Reactive state primitives | Asynchronous stream library |
| Synchronous value access | Stream-based value access |
| Latest value-oriented | Multiple emissions over time |
| Computed dependencies | Operators for stream transformations |
| Excellent for UI state | Excellent for async workflows |
| No subscription required for template usage | Subscription or async pipe required |

## Signal Example

```typescript
import {
  signal,
  computed
} from '@angular/core';

export class EmployeeComponent {

  employeeCount = signal(0);

  doubleCount = computed(
    () => this.employeeCount() * 2
  );

  increment(): void {

    this.employeeCount.update(
      count => count + 1
    );

  }

}
```

## RxJS Example

```typescript
import {
  BehaviorSubject,
  map
} from 'rxjs';

export class EmployeeStore {

  private countSubject =
    new BehaviorSubject(0);

  count$ = this.countSubject.asObservable();

  doubleCount$ = this.count$.pipe(
    map(count => count * 2)
  );

}
```

## When to Use Which?

| Requirement | Recommendation |
|---|---|
| Component UI state | Signals |
| Derived synchronous state | computed() |
| HTTP workflows | RxJS |
| Search autocomplete | RxJS |
| WebSocket streams | RxJS |
| Event composition | RxJS |
| Shared reactive UI state | Signals or RxJS |
| Complex asynchronous workflows | RxJS |

Angular also provides interop utilities:

- toSignal()
- toObservable()

Example:

```typescript
import { toSignal } from '@angular/core/rxjs-interop';

employees = toSignal(
  this.employeeService.getEmployees(),
  { initialValue: [] }
);
```

Convert a signal to an Observable:

```typescript
import {
  signal
} from '@angular/core';

import {
  toObservable
} from '@angular/core/rxjs-interop';

searchTerm = signal('');

searchTerm$ = toObservable(this.searchTerm);
```

---

# 44. RXJS PERFORMANCE OPTIMIZATION

Important techniques:

1. Use switchMap for latest-only workflows.
2. Use debounceTime for frequent user input.
3. Use distinctUntilChanged to avoid duplicate processing.
4. Avoid unnecessary nested subscriptions.
5. Prefer flattening operators.
6. Use shareReplay when sharing and caching are appropriate.
7. Use takeUntilDestroyed for component subscription cleanup.
8. Use AsyncPipe when appropriate.
9. Handle errors at the correct stream level.
10. Limit mergeMap concurrency when necessary.
11. Avoid unnecessary transformations.
12. Keep streams composable and readable.

## Avoid Nested Subscriptions

Bad:

```typescript
this.employeeService.getEmployees()
  .subscribe(employees => {

    this.departmentService.getDepartments()
      .subscribe(departments => {

        console.log(employees, departments);

      });

  });
```

Better:

```typescript
forkJoin({

  employees: this.employeeService.getEmployees(),

  departments: this.departmentService.getDepartments()

}).subscribe(result => {

  console.log(result);

});
```

For dependent requests:

```typescript
this.employeeService.getEmployee(101).pipe(

  switchMap(employee =>
    this.departmentService.getDepartment(
      employee.departmentId
    )
  )

).subscribe(department => {

  console.log(department);

});
```

---

# 45. COMMON RXJS MISTAKES

## Mistake 1: Forgetting to Subscribe

```typescript
this.employeeService.getEmployees();
```

This does not execute a normal cold HttpClient request.

Solution:

```typescript
this.employeeService.getEmployees().subscribe();
```

Or consume it using AsyncPipe.

## Mistake 2: Nested Subscriptions

Avoid nested subscribe calls.

Use switchMap, mergeMap, concatMap, forkJoin, or combineLatest based on the requirement.

## Mistake 3: Using mergeMap for Search

Old requests can finish after newer ones.

Prefer switchMap for latest-search workflows.

## Mistake 4: Not Handling Errors

Use catchError at an appropriate level.

## Mistake 5: Memory Leaks

Use AsyncPipe or takeUntilDestroyed for component-owned subscriptions.

## Mistake 6: Misusing shareReplay

Understand its caching and lifecycle behavior instead of assuming it is always a permanent cache.

## Mistake 7: Incorrect Error Placement

Compare:

```typescript
search$.pipe(

  switchMap(term =>
    api.search(term).pipe(
      catchError(() => of([]))
    )
  )

);
```

With:

```typescript
search$.pipe(

  switchMap(term => api.search(term)),

  catchError(() => of([]))

);
```

The first approach handles an individual request failure while keeping the outer search stream available.

In the second approach, the outer stream is replaced by the fallback Observable and then completes.

---

# 46. REAL-WORLD EMPLOYEE MANAGEMENT IMPLEMENTATION

Suggested RxJS architecture:

```text
EmployeeComponent
       |
       v
EmployeeService
       |
       v
HttpClient
       |
       v
Backend REST API
```

Search workflow:

```text
Search Input
     |
     v
valueChanges
     |
     v
debounceTime
     |
     v
distinctUntilChanged
     |
     v
switchMap
     |
     v
Employee API
     |
     v
catchError
     |
     v
Employee List
```

Dashboard initialization:

```text
Employee API --------\
                      \
Department API -------- forkJoin
                      /
Role API ------------/
                      |
                      v
               Dashboard Data
```

Shared state:

```text
Employee Component ----\
                        \
Department Component ---- EmployeeStore
                        /
Dashboard Component ----/
```

---

# 47. SENIOR-LEVEL INTERVIEW QUESTIONS

## RxJS Fundamentals

1. What is RxJS?
2. What is reactive programming?
3. What is an Observable?
4. What is an Observer?
5. What is a Subscription?
6. What are Observable notifications?
7. Explain Observable execution.
8. Why are Observables lazy?
9. What is the difference between Observable and Promise?
10. What is the difference between synchronous and asynchronous Observables?
11. What is the difference between cold and hot Observables?
12. Can an Observable emit multiple values?
13. What happens when an Observable completes?
14. Can an Observable emit values after an error?
15. What happens when multiple subscribers subscribe to a cold Observable?

## Operators

16. What are RxJS operators?
17. What is pipe()?
18. Difference between map and filter?
19. Difference between scan and reduce?
20. Difference between take and takeLast?
21. Difference between first and last?
22. Difference between distinct and distinctUntilChanged?
23. What is debounceTime?
24. What is throttleTime?
25. Difference between debounceTime and throttleTime?
26. What is pairwise?
27. What is tap?
28. What is bufferTime?
29. What is startWith?
30. What is withLatestFrom?

## Higher-Order Mapping

31. What is a higher-order Observable?
32. What is switchMap?
33. What is mergeMap?
34. What is concatMap?
35. What is exhaustMap?
36. Difference between switchMap and mergeMap?
37. Difference between concatMap and exhaustMap?
38. How does switchMap cancel the previous subscription?
39. How do you prevent duplicate API requests?
40. Which operator would you use for sequential API requests?
41. Which operator would you use for parallel API calls?
42. Which operator would you use for autocomplete?

## Subjects

43. What is a Subject?
44. Difference between Observable and Subject?
45. What is BehaviorSubject?
46. What is ReplaySubject?
47. What is AsyncSubject?
48. Difference between Subject and BehaviorSubject?
49. Why does BehaviorSubject require an initial value?
50. How do you use BehaviorSubject for state management?
51. Why should Subjects generally be kept private in services?

## Combination and Error Handling

52. What is forkJoin?
53. Difference between forkJoin and combineLatest?
54. Difference between zip and combineLatest?
55. Difference between merge and concat?
56. What is race?
57. What is catchError?
58. What is retry?
59. Difference between retry and retryWhen?
60. What is finalize?
61. How does timeout work?
62. Where should catchError be placed with switchMap?

## Angular Integration

63. How does Angular HttpClient use RxJS?
64. Why does each HttpClient subscription trigger a new request?
65. How do you avoid duplicate API calls?
66. What is AsyncPipe?
67. How does AsyncPipe manage subscriptions?
68. How do you avoid memory leaks?
69. Difference between takeUntil and takeUntilDestroyed?
70. What is shareReplay?
71. How do you implement search autocomplete?
72. How do you combine multiple HTTP requests?
73. How do you handle API errors globally?
74. How do Reactive Forms integrate with RxJS?
75. How do you integrate Angular signals with RxJS?

---

# 48. SCENARIO-BASED INTERVIEW QUESTIONS

1. A user types continuously into a search box. How do you prevent unnecessary API calls?

2. A user clicks the submit button multiple times. How do you prevent duplicate requests?

3. You have three independent API calls that must complete before rendering the dashboard. Which operator will you use?

4. You need to execute API requests one after another. Which operator will you use?

5. You need to execute five API requests concurrently but allow a maximum of two at a time. How will you implement it?

6. A user changes a filter while an API request is still running. How do you ensure only the latest result is displayed?

7. You need to maintain application-wide employee state. How would you design an RxJS service?

8. Multiple components subscribe to the same HTTP Observable. How do you avoid duplicate HTTP calls?

9. An API request fails, but the user should still be able to perform another search. Where would you put catchError?

10. How would you automatically unsubscribe when an Angular component is destroyed?

11. You need to combine employee search, department selection, and status filters. Which combination operator would you choose?

12. You need to emit the latest form values only when the user clicks Save. Which operator would you use?

13. You need to retry a failed API call three times with a delay. How would you implement it?

14. A component needs the latest application state immediately when subscribing. Which Subject would you use?

15. You need to remember the last five events for new subscribers. Which Subject would you use?

16. How would you implement a WebSocket-based notification service?

17. How would you implement an auto-save form using RxJS?

18. How would you implement a loading indicator for multiple concurrent API requests?

19. How would you handle cancellation when a component changes routes?

20. How would you migrate a BehaviorSubject-based UI state to Angular signals?

---

# 49. PRACTICAL CODING PROBLEMS

## Beginner Level

1. Create an Observable that emits five values.
2. Convert an array into an Observable using from().
3. Create an Observable using of().
4. Create an interval Observable.
5. Create an Observable from a button click.
6. Transform numbers using map().
7. Filter even numbers using filter().
8. Get the first three emissions using take().
9. Remove duplicate values using distinct().
10. Use tap() to log emitted values.

## Intermediate Level

11. Implement debounceTime().
12. Implement distinctUntilChanged().
13. Implement a search autocomplete.
14. Combine two streams using combineLatest().
15. Execute three HTTP requests using forkJoin().
16. Implement sequential API calls using concatMap().
17. Implement parallel API calls using mergeMap().
18. Implement latest-only API requests using switchMap().
19. Prevent duplicate submissions using exhaustMap().
20. Handle API errors using catchError().
21. Implement retry logic.
22. Implement a BehaviorSubject-based state service.
23. Implement subscription cleanup using takeUntil().
24. Implement cleanup using takeUntilDestroyed().
25. Implement caching using shareReplay().

## Advanced Level

26. Build a reusable RxJS-based state management service.
27. Implement a configurable API retry strategy.
28. Implement an auto-save form.
29. Implement a real-time notification stream.
30. Implement a loading state for concurrent HTTP requests.
31. Implement a search page with multiple filters.
32. Implement a dynamic dashboard using forkJoin().
33. Implement a polling mechanism using timer() and switchMap().
34. Implement a sequential file upload workflow.
35. Implement a cancellable HTTP request pipeline.
36. Implement a WebSocket notification service.
37. Implement an observable-based modal event service.
38. Implement an RxJS cache with invalidation.
39. Implement a request deduplication strategy.
40. Convert an Observable into a Signal and vice versa.

---

# 50. FINAL REVISION CHECKLIST

## Fundamentals

- [ ] Reactive programming
- [ ] RxJS architecture
- [ ] Observable
- [ ] Observer
- [ ] Subscription
- [ ] Observable vs Promise
- [ ] Cold vs Hot Observable
- [ ] Observable lifecycle
- [ ] Push vs Pull

## Creation Operators

- [ ] of
- [ ] from
- [ ] interval
- [ ] timer
- [ ] fromEvent
- [ ] range
- [ ] defer
- [ ] throwError
- [ ] EMPTY
- [ ] NEVER

## Transformation and Filtering

- [ ] map
- [ ] scan
- [ ] reduce
- [ ] filter
- [ ] take
- [ ] takeLast
- [ ] first
- [ ] last
- [ ] distinct
- [ ] distinctUntilChanged
- [ ] skip
- [ ] takeWhile
- [ ] pairwise
- [ ] tap

## Higher-Order Operators

- [ ] switchMap
- [ ] mergeMap
- [ ] concatMap
- [ ] exhaustMap
- [ ] switchAll
- [ ] mergeAll
- [ ] concatAll

## Combination

- [ ] forkJoin
- [ ] combineLatest
- [ ] zip
- [ ] merge
- [ ] concat
- [ ] race
- [ ] withLatestFrom
- [ ] startWith

## Subjects

- [ ] Subject
- [ ] BehaviorSubject
- [ ] ReplaySubject
- [ ] AsyncSubject
- [ ] share
- [ ] shareReplay

## Error Handling

- [ ] catchError
- [ ] retry
- [ ] retryWhen
- [ ] finalize
- [ ] timeout

## Angular Integration

- [ ] HttpClient
- [ ] Reactive Forms
- [ ] valueChanges
- [ ] statusChanges
- [ ] AsyncPipe
- [ ] takeUntil
- [ ] takeUntilDestroyed
- [ ] State Management
- [ ] Signals and RxJS Interop
- [ ] Memory Leak Prevention

## Advanced Concepts

- [ ] Schedulers
- [ ] Marble Diagrams
- [ ] Higher-Order Observables
- [ ] Error Propagation
- [ ] Cancellation
- [ ] Multicasting
- [ ] Caching
- [ ] Concurrency Control
- [ ] Performance Optimization

---

END OF GUIDE
