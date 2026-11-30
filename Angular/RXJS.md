
# Angular 18 + RxJS — Interview Preparation Guide

**Target:** 5+ Years Experience | Senior Full Stack Developer  
**Framework:** Angular 18 | **RxJS:** 7+  
**Example Domain:** Employee Management Portal

> Scope: Core RxJS concepts, important operators, Angular integration, and interview Q&A. Lower-priority operator details and repetitive examples have been omitted.

## Table of Contents

1. [Reactive Programming and RxJS](#1-reactive-programming-and-rxjs)
2. [Observable Fundamentals](#2-observable-fundamentals)
3. [Observable vs Promise](#3-observable-vs-promise)
4. [Cold vs Hot Observables](#4-cold-vs-hot-observables)
5. [Operators and `pipe`](#5-operators-and-pipe)
6. [Essential Operators](#6-essential-operators)
7. [Higher-Order Mapping Operators](#7-higher-order-mapping-operators)
8. [Combining Streams](#8-combining-streams)
9. [Subjects and Multicasting](#9-subjects-and-multicasting)
10. [Error Handling and Cleanup](#10-error-handling-and-cleanup)
11. [RxJS in Angular](#11-rxjs-in-angular)
12. [Search Autocomplete Example](#12-search-autocomplete-example)
13. [Signals vs RxJS](#13-signals-vs-rxjs)
14. [Senior-Level Interview Questions and Answers](#14-senior-level-interview-questions-and-answers)
15. [Scenario-Based Questions and Answers](#15-scenario-based-questions-and-answers)
16. [Practical Coding Questions](#16-practical-coding-questions)
17. [Revision Checklist](#17-revision-checklist)

---

## 1. Reactive Programming and RxJS

### What is reactive programming?

Reactive programming is a programming approach in which code responds to values or events as they occur over time. Instead of repeatedly checking whether something changed, a consumer subscribes to a source and reacts to its notifications.

Typical examples include:

- HTTP responses
- Search input changes
- Reactive form value changes
- Button clicks
- WebSocket messages
- Router events

For example, an employee search field can react to every input change, wait until typing pauses, and request the latest matching employees.

### What is RxJS?

RxJS (Reactive Extensions for JavaScript) is a library for composing asynchronous and event-based operations using Observables and operators.

Its key concepts are:

- **Observable:** Produces notifications over time.
- **Observer:** Receives those notifications.
- **Subscription:** Represents an active execution and allows unsubscription.
- **Operator:** Transforms, filters, combines, or controls a stream.
- **Subject:** Acts as both an Observable and an Observer.
- **Scheduler:** Controls when scheduled work executes.

### Why is RxJS important in Angular?

Angular uses RxJS in several areas:

| Angular feature | Typical RxJS use |
|---|---|
| `HttpClient` | HTTP request and response streams |
| Reactive Forms | `valueChanges` and `statusChanges` |
| Router | Navigation and router event streams |
| Search | Debouncing and switching requests |
| Async Pipe | Subscribing to and displaying Observable values |
| WebSockets | Receiving ongoing event streams |

RxJS is especially useful when multiple asynchronous events must be combined or coordinated.

---

## 2. Observable Fundamentals

### What is an Observable?

An Observable represents a potentially asynchronous stream that can emit zero or more values over time, followed by either completion or an error.

```typescript
import { Observable } from 'rxjs';

const employeeIds$ = new Observable<number>(subscriber => {
  subscriber.next(101);
  subscriber.next(102);
  subscriber.next(103);
  subscriber.complete();
});

employeeIds$.subscribe({
  next: id => console.log(id),
  error: error => console.error(error),
  complete: () => console.log('Completed')
});
```

An Observable can emit:

1. **`next(value)`** — delivers a value.
2. **`error(error)`** — terminates the stream with an error.
3. **`complete()`** — terminates the stream successfully.

After an Observable errors or completes, it cannot emit further notifications.

### What is an Observer?

An Observer is the object that receives an Observable’s notifications. It can define `next`, `error`, and `complete` callbacks.

```typescript
const observer = {
  next: (value: number) => console.log(value),
  error: (error: unknown) => console.error(error),
  complete: () => console.log('Completed')
};

employeeIds$.subscribe(observer);
```

### What is a Subscription?

A Subscription represents an active Observable execution. Calling `unsubscribe()` stops that subscriber from receiving further notifications and runs applicable teardown logic.

```typescript
import { interval } from 'rxjs';

const subscription = interval(1000).subscribe(value => {
  console.log(value);
});

setTimeout(() => subscription.unsubscribe(), 5000);
```

Unsubscription does not guarantee that every underlying operation is cancelled. Cancellation depends on the Observable’s implementation and its teardown behavior.

### Why are Observables described as lazy?

A normal Observable does not begin its execution until it is subscribed to. Each subscription to a cold Observable generally starts a separate execution.

```typescript
import { Observable } from 'rxjs';

const source$ = new Observable<number>(subscriber => {
  console.log('Execution started');
  subscriber.next(Math.random());
});

console.log('Before subscribe');

source$.subscribe(console.log);
source$.subscribe(console.log);
```

The producer runs once for each subscription, so the two subscriptions can receive different random values.

### What does “push-based” mean?

In a push model, the producer notifies the consumer when a value is available. The consumer does not need to request each value individually.

An Observable is commonly described as a lazy, push-based stream. A function call, by comparison, usually returns a value when the consumer calls it.

---

## 3. Observable vs Promise

| Observable | Promise |
|---|---|
| Can emit multiple values over time | Settles once with a value or rejection |
| Usually lazy until subscribed | Starts when the Promise is created |
| Supports operators for stream composition | Uses methods such as `then` and `catch` |
| Supports unsubscription | Native Promise has no built-in cancellation |
| Can represent events and ongoing streams | Best suited to one eventual result |

**Use a Promise** when one eventual result is needed.

**Use an Observable** when handling multiple values, event streams, cancellation, or stream composition.

An Observable can emit synchronously or asynchronously. Do not assume every Observable is asynchronous.

---

## 4. Cold vs Hot Observables

### Cold Observable

A cold Observable generally starts its producer separately for each subscriber.

Examples include `of()` and typical `HttpClient` request Observables.

```typescript
import { defer, of } from 'rxjs';

const employee$ = defer(() => {
  console.log('Request-like execution');
  return of(Math.random());
});

employee$.subscribe(console.log);
employee$.subscribe(console.log);
```

Each subscription invokes the producer independently.

### Hot Observable

A hot Observable can emit independently of an individual subscriber. Subscribers observe emissions that occur while they are subscribed.

Examples include Subjects and DOM event streams.

### Main difference

| Cold | Hot |
|---|---|
| Execution is typically started per subscriber | Producer may already be active |
| Subscribers can have independent executions | Subscribers may share one producer |
| Example: typical HTTP Observable | Example: Subject |

---

## 5. Operators and `pipe`

### What is an RxJS operator?

An operator is a function that works with an Observable to transform values, filter emissions, combine streams, or control subscription behavior.

```typescript
import { of, filter, map } from 'rxjs';

of(1, 2, 3, 4, 5).pipe(
  filter(value => value % 2 === 0),
  map(value => value * 10)
).subscribe(console.log);

// 20
// 40
```

### What does `pipe()` do?

`pipe()` applies operators in order and returns a new Observable representing the resulting pipeline.

```typescript
source$.pipe(
  operatorOne(),
  operatorTwo(),
  operatorThree()
);
```

The order matters: each operator receives the output of the operator before it.

---

## 6. Essential Operators

### `map()`

Transforms each emitted value.

```typescript
employees$.pipe(
  map(employees => employees.map(employee => employee.name))
);
```

Use it to extract fields, reshape API responses, or calculate derived values.

### `filter()`

Emits only values that satisfy a condition.

```typescript
employeeIds$.pipe(
  filter(id => id > 100)
);
```

### `tap()`

Performs a side effect without changing the emitted value. It is useful for logging, diagnostics, or observing a pipeline.

```typescript
employees$.pipe(
  tap(employees => console.log('Received:', employees)),
  map(employees => employees.length)
);
```

Avoid putting essential business transformations inside `tap()`.

### `debounceTime()`

Waits for a period of silence before emitting the latest value. If another value arrives during the wait, the timer restarts.

Common use: search input, where an API call should happen after the user pauses typing.

```typescript
searchControl.valueChanges.pipe(
  debounceTime(300)
);
```

### `distinctUntilChanged()`

Suppresses a value when it is equal to the immediately previous emitted value.

```typescript
searchControl.valueChanges.pipe(
  distinctUntilChanged()
);
```

For objects, the default comparison is reference-based. Supply a comparator when equality should be based on a property:

```typescript
employees$.pipe(
  distinctUntilChanged(
    (previous, current) => previous.id === current.id
  )
);
```

### `take()`

Emits a specified number of values and then completes.

```typescript
source$.pipe(take(3));
```

### `takeUntil()`

Completes the source when another Observable emits. It has historically been used for component teardown.

```typescript
private destroy$ = new Subject<void>();

source$.pipe(
  takeUntil(this.destroy$)
).subscribe();

ngOnDestroy(): void {
  this.destroy$.next();
  this.destroy$.complete();
}
```

In modern Angular, prefer `takeUntilDestroyed()` for component-owned subscriptions where appropriate.

### `scan()` vs `reduce()`

Both accumulate values.

- **`scan()`** emits every intermediate accumulated result.
- **`reduce()`** emits only the final accumulated result when the source completes.

```typescript
import { of, scan, reduce } from 'rxjs';

of(1, 2, 3, 4).pipe(
  scan((total, value) => total + value, 0)
).subscribe(console.log);

// 1, 3, 6, 10
```

```typescript
of(1, 2, 3, 4).pipe(
  reduce((total, value) => total + value, 0)
).subscribe(console.log);

// 10
```

---

## 7. Higher-Order Mapping Operators

### What is a higher-order Observable?

A higher-order Observable is an Observable that emits other Observables. Higher-order mapping operators map each source value to an inner Observable and determine how those inner Observables are subscribed to.

The four operators most often compared are `switchMap`, `mergeMap`, `concatMap`, and `exhaustMap`.

### `switchMap()`

Switches to the inner Observable created from the latest source value. It unsubscribes from the previous inner Observable.

Use it when only the latest result matters, such as search autocomplete or a request based on the latest route parameter.

```typescript
searchTerms$.pipe(
  switchMap(term => this.employeeService.searchEmployees(term))
);
```

### `mergeMap()`

Subscribes to inner Observables concurrently. Results can arrive in a different order from the source values.

Use it for independent operations that can run at the same time.

```typescript
employeeIds$.pipe(
  mergeMap(id => this.employeeService.getEmployee(id))
);
```

A concurrency limit can be supplied:

```typescript
employeeIds$.pipe(
  mergeMap(id => this.employeeService.getEmployee(id), 3)
);
```

This allows at most three active inner subscriptions at once.

### `concatMap()`

Processes inner Observables sequentially. It waits for one inner Observable to complete before subscribing to the next.

Use it when order matters, such as sequential updates.

```typescript
employeeUpdates$.pipe(
  concatMap(update => this.employeeService.updateEmployee(update))
);
```

### `exhaustMap()`

Ignores new source emissions while the current inner Observable is active.

Use it to prevent repeated submissions while a request is in progress.

```typescript
submitClicks$.pipe(
  exhaustMap(() => this.employeeService.saveEmployee(employee))
);
```

### Comparison

| Operator | Behavior | What happens to new source values? |
|---|---|---|
| `switchMap` | Latest inner Observable only | Switches to the latest |
| `mergeMap` | Concurrent inner Observables | Runs concurrently |
| `concatMap` | Sequential inner Observables | Queues them |
| `exhaustMap` | One active inner Observable | Ignores them while active |

### How does `switchMap` cancel a previous HTTP request?

When a new source value arrives, `switchMap` unsubscribes from the previous inner Observable. Angular `HttpClient` generally aborts the in-progress client-side request when its subscription is cancelled, where supported.

This does **not** guarantee that the server has rolled back or stopped work it already began.

---

## 8. Combining Streams

### `forkJoin()`

Waits for all input Observables to complete, then emits their last values together.

```typescript
forkJoin({
  employees: this.employeeService.getEmployees(),
  departments: this.departmentService.getDepartments(),
  roles: this.roleService.getRoles()
});
```

Use it for independent finite requests needed together, such as loading a dashboard.

If an input never completes, `forkJoin` does not emit. If an input errors, the combined Observable errors unless the error is handled.

### `combineLatest()`

Waits until every source has emitted at least once. After that, it emits whenever any source emits, using the latest value from each source.

Use it for reactive filters or derived state.

```typescript
combineLatest([
  searchTerm$,
  departmentFilter$,
  statusFilter$
]);
```

### `zip()`

Pairs values by emission position: first with first, second with second, and so on.

Use it when positional pairing is the intended behavior.

### `merge()`

Combines emissions from multiple sources into one stream as they arrive. It does not wait for one source to finish before listening to the others.

### `concat()`

Subscribes to sources sequentially. It moves to the next source after the previous one completes.

### `withLatestFrom()`

Emits when the primary source emits, combined with the latest values from the other sources.

```typescript
saveClicks$.pipe(
  withLatestFrom(employeeForm.valueChanges)
);
```

Unlike `combineLatest`, a change in the secondary stream alone does not cause an emission.

### Important comparison

| Operator | Emission rule |
|---|---|
| `forkJoin` | Once all sources complete, emits their final values |
| `combineLatest` | After all sources emit once, emits on any source change |
| `zip` | Pairs values by position |
| `merge` | Emits values as any source emits |
| `concat` | Subscribes to sources one after another |
| `withLatestFrom` | Emits only when the primary source emits |

---

## 9. Subjects and Multicasting

### What is a Subject?

A Subject is both an Observable and an Observer. It can receive values through `next()` and multicast them to multiple subscribers.

```typescript
import { Subject } from 'rxjs';

const events$ = new Subject<string>();

events$.subscribe(value => console.log('Subscriber 1:', value));
events$.subscribe(value => console.log('Subscriber 2:', value));

events$.next('Employee created');
```

A regular Subject does not replay earlier values to a new subscriber.

### Subject types

| Type | Behavior |
|---|---|
| `Subject` | Emits new values to current subscribers; no replay |
| `BehaviorSubject` | Requires an initial value and emits its latest value to new subscribers |
| `ReplaySubject` | Replays a configured number of previous values |
| `AsyncSubject` | Emits the final value when the source completes |

### When would you use a `BehaviorSubject`?

Use it when subscribers need the current state immediately, such as a shared employee list or current user state.

```typescript
private employeesSubject = new BehaviorSubject<Employee[]>([]);

employees$ = this.employeesSubject.asObservable();

setEmployees(employees: Employee[]): void {
  this.employeesSubject.next(employees);
}
```

Keep the Subject private and expose its Observable so consumers cannot call `next()` directly.

### What is multicasting?

Multicasting means sharing one producer or execution among multiple subscribers, rather than starting an independent execution for each subscriber.

Subjects provide multicasting. Operators such as `share()` and `shareReplay()` can also share a source subscription.

### `share()` vs `shareReplay()`

- **`share()`** shares a source subscription among active subscribers.
- **`shareReplay()`** shares a source and replays a configured number of previous values to later subscribers.

```typescript
const employees$ = this.http.get<Employee[]>('/api/employees').pipe(
  shareReplay({
    bufferSize: 1,
    refCount: true
  })
);
```

`shareReplay()` should not be treated as an automatic permanent cache. Consider its buffer size, `refCount`, source completion, error behavior, and when the shared Observable is created.

---

## 10. Error Handling and Cleanup

### `catchError()`

Catches an error and replaces the failed Observable with another Observable.

```typescript
this.employeeService.getEmployees().pipe(
  catchError(error => {
    console.error(error);
    return of([]);
  })
);
```

The replacement determines what downstream subscribers receive.

### Why does `catchError` placement matter with `switchMap`?

Handling an error inside the inner request allows the outer search stream to remain available for later searches:

```typescript
searchTerms$.pipe(
  switchMap(term =>
    this.employeeService.searchEmployees(term).pipe(
      catchError(() => of([]))
    )
  )
);
```

If `catchError` is placed after `switchMap`, the error can replace the entire outer pipeline. If that replacement completes, later search terms will no longer be processed.

### `retry()`

Resubscribes to a source after an error, up to the configured retry count.

```typescript
this.http.get<Employee[]>('/api/employees').pipe(
  retry(3)
);
```

This means three retries after the initial attempt. Retry only when repeating the operation is appropriate; retrying a non-idempotent operation can have unintended effects.

### `finalize()`

Runs cleanup logic when the Observable completes, errors, or is unsubscribed.

```typescript
this.loading = true;

this.employeeService.getEmployees().pipe(
  finalize(() => this.loading = false)
).subscribe();
```

It is useful for loading indicators and cleanup that must happen regardless of how the stream ends.

---

## 11. RxJS in Angular

### How does `HttpClient` use RxJS?

Angular `HttpClient` methods return Observables. These Observables are typically cold: each independent subscription generally triggers a new HTTP request.

```typescript
getEmployees(): Observable<Employee[]> {
  return this.http.get<Employee[]>('/api/employees');
}
```

### Why might two subscriptions create two HTTP requests?

Because the returned Observable is normally cold. Each subscription starts its own request.

To share a request or result, use a suitable sharing strategy such as `shareReplay()`, while considering cache lifetime and invalidation.

### What is the Async Pipe?

The Async Pipe subscribes to an Observable or Promise in the template, exposes its latest value, and automatically unsubscribes when the view is destroyed or the bound source changes.

```typescript
employees$ = this.employeeService.getEmployees();
```

```html
@if (employees$ | async; as employees) {
  @for (employee of employees; track employee.id) {
    <p>{{ employee.name }}</p>
  }
}
```

It reduces manual subscription code and helps manage the view’s subscription lifecycle.

### How do Reactive Forms integrate with RxJS?

Reactive Forms expose `valueChanges` and `statusChanges` as Observables.

```typescript
this.employeeForm.valueChanges.subscribe(value => {
  console.log(value);
});
```

These streams can be debounced, filtered, combined, or used to trigger API calls.

### How do you prevent subscription-related memory leaks in Angular?

Prefer:

1. **Async Pipe** for template consumption.
2. **`takeUntilDestroyed()`** for component-owned subscriptions.
3. Explicit unsubscription when necessary for manually managed subscriptions.

Not every Observable requires manual unsubscription. For example, finite HTTP Observables normally complete after their response. Long-lived streams such as intervals, event streams, and Subjects need lifecycle consideration.

### `takeUntil()` vs `takeUntilDestroyed()`

`takeUntil()` is a general RxJS operator that completes a source when another Observable emits.

`takeUntilDestroyed()` is Angular’s lifecycle-aware utility. It uses a `DestroyRef` to complete the stream when the associated Angular context is destroyed.

```typescript
import { DestroyRef, inject } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';

private destroyRef = inject(DestroyRef);

source$.pipe(
  takeUntilDestroyed(this.destroyRef)
).subscribe();
```

When called inside a valid injection context, the `DestroyRef` can be omitted.

---

## 12. Search Autocomplete Example

This combines several important RxJS concepts.

```typescript
import { Component, DestroyRef, inject } from '@angular/core';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { catchError, debounceTime, distinctUntilChanged, of, switchMap } from 'rxjs';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';

@Component({
  selector: 'app-employee-search',
  standalone: true,
  imports: [ReactiveFormsModule],
  template: `
    <input [formControl]="searchControl" placeholder="Search employees" />

    @for (employee of employees; track employee.id) {
      <p>{{ employee.name }}</p>
    }
  `
})
export class EmployeeSearchComponent {
  private destroyRef = inject(DestroyRef);

  searchControl = new FormControl('', { nonNullable: true });
  employees: Employee[] = [];

  constructor(private employeeService: EmployeeService) {
    this.searchControl.valueChanges.pipe(
      debounceTime(300),
      distinctUntilChanged(),
      switchMap(term =>
        this.employeeService.searchEmployees(term).pipe(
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

### Why these operators?

| Operator | Purpose |
|---|---|
| `debounceTime(300)` | Waits until typing pauses |
| `distinctUntilChanged()` | Avoids consecutive duplicate terms |
| `switchMap()` | Uses the latest search request |
| Inner `catchError()` | Handles a failed request without ending future searches |
| `takeUntilDestroyed()` | Ends the component-owned subscription when the component is destroyed |

---

## 13. Signals vs RxJS

Signals and RxJS are complementary, not direct replacements for each other.

| Signals | RxJS |
|---|---|
| Reactive state primitives | Library for streams and asynchronous workflows |
| Convenient synchronous value access | Represents values emitted over time |
| `computed()` derives state | Operators transform and combine streams |
| Useful for UI state | Useful for HTTP, events, cancellation, and stream composition |

### Use Signals for

- Component state
- Derived synchronous state
- Template-facing values
- Simple shared reactive state

### Use RxJS for

- HTTP workflows
- Search autocomplete
- WebSocket streams
- Combining events
- Cancellation and timing behavior
- Complex asynchronous workflows

Angular provides interop utilities such as `toSignal()` and `toObservable()`.

```typescript
import { toSignal } from '@angular/core/rxjs-interop';

employees = toSignal(
  this.employeeService.getEmployees(),
  { initialValue: [] }
);
```

---

## 14. Senior-Level Interview Questions and Answers

### Q1. What is the difference between an Observable and an Observer?

An **Observable** is the producer of notifications. An **Observer** is the consumer that defines how to handle those notifications through `next`, `error`, and `complete` callbacks.

Calling `subscribe()` connects an Observer to an Observable and starts the execution for a typical cold Observable.

### Q2. Can an Observable emit multiple values?

Yes. An Observable can emit zero or more `next` notifications, followed by either completion or an error. This makes it suitable for event streams, form changes, and WebSocket messages, unlike a Promise, which settles once.

### Q3. What happens when an Observable completes?

The Observable sends a completion notification to its subscribers and cannot send further notifications. Completion is a terminal event. Unsubscription is different: it stops a subscriber from observing the execution, but does not itself mean the source completed successfully.

### Q4. Can an Observable emit values after an error?

No. An error is terminal. Once an Observable sends an error notification, it cannot send further `next` or `complete` notifications.

### Q5. What happens when multiple subscribers subscribe to a cold Observable?

Each subscription generally starts an independent execution. For example, subscribing twice to a typical `HttpClient` Observable generally causes two HTTP requests. Sharing operators can be used when one execution should serve multiple subscribers.

### Q6. What is the difference between `map()` and `filter()`?

`map()` transforms every emitted value into another value. `filter()` decides whether a value should be emitted at all.

For example, `map(employee => employee.name)` changes an employee into a name, while `filter(employee => employee.active)` removes inactive employees from the stream.

### Q7. What is the difference between `scan()` and `reduce()`?

Both maintain an accumulated result. `scan()` emits every intermediate result, making it useful for ongoing state updates. `reduce()` waits for the source to complete and emits only the final accumulated result, making it suitable for finite streams.

### Q8. What is the difference between `debounceTime()` and `throttleTime()`?

`debounceTime()` emits after a period of silence, restarting its timer whenever another value arrives. It is useful for search input.

`throttleTime()` emits the first value and suppresses subsequent values during a time window by default. It is useful when limiting how frequently an event is processed, such as repeated clicks or scroll events.

### Q9. What is the difference between `switchMap()` and `mergeMap()`?

`switchMap()` keeps the latest inner Observable and unsubscribes from the previous one. It is appropriate when older results are no longer relevant.

`mergeMap()` subscribes to inner Observables concurrently. It is appropriate when all operations matter, even if they complete out of order.

### Q10. What is the difference between `concatMap()` and `exhaustMap()`?

`concatMap()` queues source values and processes their inner Observables sequentially.

`exhaustMap()` ignores new source values while an inner Observable is active.

Use `concatMap()` when every operation must run in order. Use `exhaustMap()` when repeated actions during an active operation should be ignored.

### Q11. How does `switchMap()` help with autocomplete?

Every search term creates a new request Observable. When a newer term arrives, `switchMap()` unsubscribes from the previous request and switches to the new one. This prevents older responses from being delivered to the current subscriber after the newer search has taken over.

### Q12. Does `switchMap()` guarantee that the server cancels the previous operation?

No. It cancels the previous inner subscription. Angular `HttpClient` generally aborts the client-side request when unsubscribed, where supported, but the server may already have received and started processing it.

### Q13. What is the difference between `forkJoin()` and `combineLatest()`?

`forkJoin()` waits for every input to complete and then emits each input’s final value once. It is useful for finite requests that must all finish before rendering.

`combineLatest()` emits whenever any source changes after every source has emitted at least once. It is useful for ongoing filters and derived state.

### Q14. What is the difference between `zip()` and `combineLatest()`?

`zip()` pairs values by their emission positions. `combineLatest()` combines the latest value from each source whenever any source emits, after all sources have emitted at least once.

Use `zip()` for positional pairing and `combineLatest()` for reactive state derived from several changing sources.

### Q15. What is a Subject, and when would you use one?

A Subject is both an Observable and an Observer. It can receive values and multicast them to multiple subscribers.

It is useful for event broadcasting or a simple shared state service. For state, a `BehaviorSubject` is often more appropriate because new subscribers immediately receive the latest value.

### Q16. Why should a service keep its Subject private?

Keeping the Subject private prevents consumers from calling `next()`, `error()`, or `complete()` and changing the service’s state arbitrarily. Exposing `subject.asObservable()` gives consumers read-only access to the stream while the service controls state updates.

### Q17. What is the difference between `Subject`, `BehaviorSubject`, and `ReplaySubject`?

A regular Subject emits only new values to current subscribers.

A BehaviorSubject requires an initial value and sends its latest value to each new subscriber.

A ReplaySubject stores a configured history and replays that history to new subscribers.

Choose based on whether subscribers need no history, the current value, or multiple previous values.

### Q18. What is `shareReplay()` used for?

`shareReplay()` shares a source subscription and replays a configured number of values to later subscribers. It can prevent duplicate requests or repeated work when several consumers need the same result.

It is not automatically a permanent cache. The developer must consider where the Observable is created, the buffer size, `refCount`, source completion, error behavior, and cache invalidation.

### Q19. Why does `HttpClient` return an Observable?

An Observable allows Angular to compose request behavior with RxJS operators, manage cancellation through unsubscription, and integrate naturally with reactive forms and templates.

The returned request Observable is typically cold, so each independent subscription generally triggers a request.

### Q20. How does the Async Pipe help prevent memory leaks?

The Async Pipe manages the subscription associated with a template binding. It unsubscribes when the view is destroyed and handles source changes. This reduces the need for manual subscription management in components.

### Q21. What is the difference between `takeUntil()` and `takeUntilDestroyed()`?

`takeUntil()` is a general RxJS operator that completes a source when a notifier emits.

`takeUntilDestroyed()` is Angular-specific and ties completion to an Angular destruction lifecycle through `DestroyRef`. It avoids manually creating and emitting through a destroy Subject for common component subscription cases.

### Q22. Where should `catchError()` be placed in a search pipeline?

Often inside the inner Observable created by `switchMap()`. This handles an individual request failure while keeping the outer search stream available for future terms.

If error handling is placed outside `switchMap()`, the outer stream may be replaced by a fallback Observable and complete, preventing later search terms from being processed.

### Q23. What does `finalize()` do?

`finalize()` runs when the Observable completes, errors, or is unsubscribed. It is useful for cleanup that must occur regardless of how the stream ends, such as resetting a loading flag.

### Q24. How would you avoid nested subscriptions?

Use higher-order mapping operators for dependent operations and combination operators for independent ones.

For example, use `switchMap()` when the second request depends on the first response, and `forkJoin()` when several independent finite requests must complete together. This keeps the workflow in one composable pipeline and makes cancellation and error behavior easier to reason about.

### Q25. How do Signals and RxJS differ in Angular?

Signals are convenient for synchronous reactive state and derived values. RxJS is designed for streams over time and asynchronous composition.

Use Signals for UI state and computed values. Use RxJS for HTTP workflows, events, cancellation, timing, and combining asynchronous streams. Angular’s interop utilities allow them to work together.

---

## 15. Scenario-Based Questions and Answers

### Q1. A user types continuously in a search box. How do you avoid an API request for every keystroke?

Use `debounceTime()` to wait until typing pauses, `distinctUntilChanged()` to ignore consecutive duplicate terms, and `switchMap()` to use the latest request.

```typescript
searchControl.valueChanges.pipe(
  debounceTime(300),
  distinctUntilChanged(),
  switchMap(term => this.employeeService.searchEmployees(term))
);
```

### Q2. A user clicks Submit repeatedly. How do you prevent duplicate requests?

Use `exhaustMap()` when repeated clicks should be ignored while the current request is active.

```typescript
submitClicks$.pipe(
  exhaustMap(() => this.employeeService.saveEmployee(employee))
);
```

If the requirement is to queue every submission, use `concatMap()` instead.

### Q3. Three independent APIs must complete before displaying a dashboard. Which operator do you use?

Use `forkJoin()` when all three are finite request Observables and the dashboard needs their final results together.

```typescript
forkJoin({
  employees: this.employeeService.getEmployees(),
  departments: this.departmentService.getDepartments(),
  roles: this.roleService.getRoles()
});
```

### Q4. Requests must execute one after another. Which operator do you use?

Use `concatMap()`. It waits for each inner Observable to complete before starting the next, preserving processing order.

### Q5. You need to run requests concurrently, with a maximum of two active requests. How?

Use `mergeMap()` with a concurrency limit.

```typescript
from(employeeIds).pipe(
  mergeMap(id => this.employeeService.getEmployee(id), 2)
);
```

### Q6. A user changes a filter while a request is still running. How do you display only the latest result?

Use `switchMap()` so a new filter value switches to the latest request and unsubscribes from the previous inner Observable.

### Q7. How would you design a lightweight shared employee state service?

Keep a private `BehaviorSubject<Employee[]>`, expose `asObservable()`, and provide controlled methods such as `setEmployees()`, `addEmployee()`, and `removeEmployee()`. Prefer immutable updates and keep business logic in the service.

### Q8. Multiple components subscribe to the same HTTP Observable. How can you avoid duplicate requests?

Share the source when the consumers should use the same execution or result. `shareReplay({ bufferSize: 1, refCount: true })` is one option, but define the cache lifetime and invalidation behavior deliberately.

### Q9. An API failure should not stop the user from searching again. Where should `catchError()` go?

Place it inside the request Observable created by `switchMap()`. This handles that request’s failure while leaving the outer search stream available for future search terms.

### Q10. How do you automatically end a component-owned subscription when the component is destroyed?

Use `takeUntilDestroyed()` in the pipeline, passing an injected `DestroyRef` when not in an injection context.

```typescript
source$.pipe(
  takeUntilDestroyed(this.destroyRef)
).subscribe();
```

### Q11. You need to combine search, department, and status filters. Which operator is suitable?

Use `combineLatest()` when each filter can change independently and the combined latest values should drive the result.

### Q12. You need the latest form values only when Save is clicked. Which operator is suitable?

Use `withLatestFrom()` with the Save click stream as the primary source. It emits only when Save is clicked, paired with the latest form values.

### Q13. How do you retry a failed request three times?

Use `retry(3)` for three retries after the initial attempt. Add a delay strategy if required, and confirm that retrying the operation is safe.

### Q14. A new subscriber needs the current application state immediately. Which Subject do you use?

Use `BehaviorSubject`, because it stores and immediately emits its latest value to new subscribers.

### Q15. A new subscriber needs the last five events. Which Subject do you use?

Use `ReplaySubject(5)`, which replays up to five previous values to a new subscriber.

### Q16. How would you implement auto-save for a form?

Observe `valueChanges`, debounce rapid changes, suppress duplicate values where appropriate, and use a mapping operator selected according to the save semantics. For example, `concatMap()` can preserve save order; `switchMap()` can be suitable when only the latest state matters and cancelling the previous client request is acceptable.

### Q17. How would you implement polling?

Use `timer()` or `interval()` to create ticks and a mapping operator to call the API. Choose the mapping behavior carefully: `switchMap()` is often used when a new tick should replace an outstanding request. Ensure polling stops when the owning component or service no longer needs it.

### Q18. How would you handle multiple concurrent requests with a loading indicator?

For a single request, set loading before the request and reset it in `finalize()`. For several concurrent requests, a single Boolean can become inaccurate if one finishes while others remain active. Use a request counter or a coordinated state stream so loading remains true until all relevant requests finish.

### Q19. How would you handle cancellation when a user changes routes?

Use route parameter or route event streams with `switchMap()` when the latest route should determine the active request. Use `takeUntilDestroyed()` for component-owned subscriptions so they end when the component is destroyed.

### Q20. How would you migrate a `BehaviorSubject`-based UI state to Signals?

Identify the state and its synchronous derived values. Represent the state with `signal()` and derived values with `computed()`. Keep RxJS for asynchronous workflows and use `toSignal()` or `toObservable()` where the two models need to interoperate.

---

## 16. Practical Coding Questions

### Core

1. Create an Observable that emits several values and completes.
2. Convert an array or Promise into an Observable.
3. Transform values with `map()` and filter them with `filter()`.
4. Use `scan()` to maintain a running total.
5. Use `debounceTime()` and `distinctUntilChanged()` on a search control.
6. Demonstrate the difference between a cold Observable and a Subject.

### Intermediate

7. Implement autocomplete using `switchMap()`.
8. Combine three HTTP requests using `forkJoin()`.
9. Implement sequential requests using `concatMap()`.
10. Implement concurrent requests using `mergeMap()` with a limit.
11. Prevent duplicate submissions using `exhaustMap()`.
12. Handle an individual request error without terminating a search stream.
13. Build a `BehaviorSubject`-based state service.
14. Share an HTTP result using `shareReplay()` and explain its lifetime.
15. Use `takeUntilDestroyed()` in a component.

### Senior-Level

16. Implement an auto-save form with ordering and error behavior clearly defined.
17. Implement polling with cancellation and cleanup.
18. Design a request-deduplication strategy.
19. Build a shared loading state for concurrent requests.
20. Explain how you would test an RxJS pipeline with marble testing.

---

## 17. Revision Checklist

### Fundamentals

- [ ] Reactive programming and RxJS purpose
- [ ] Observable, Observer, Subscription
- [ ] `next`, `error`, and `complete`
- [ ] Lazy execution and multiple subscriptions
- [ ] Observable vs Promise
- [ ] Cold vs Hot Observables
- [ ] Push vs Pull

### Essential Operators

- [ ] `map`, `filter`, `tap`
- [ ] `debounceTime`, `distinctUntilChanged`
- [ ] `take`, `takeUntil`
- [ ] `scan` vs `reduce`
- [ ] `switchMap`, `mergeMap`, `concatMap`, `exhaustMap`
- [ ] `forkJoin`, `combineLatest`, `zip`
- [ ] `merge`, `concat`, `withLatestFrom`
- [ ] `catchError`, `retry`, `finalize`

### Subjects and Sharing

- [ ] Subject
- [ ] BehaviorSubject
- [ ] ReplaySubject
- [ ] AsyncSubject
- [ ] `share` vs `shareReplay`
- [ ] Multicasting and cache lifetime

### Angular Integration

- [ ] HttpClient cold Observable behavior
- [ ] Reactive Forms `valueChanges`
- [ ] Async Pipe
- [ ] `takeUntilDestroyed`
- [ ] Search autocomplete
- [ ] Error handling within higher-order streams
- [ ] Signals and RxJS interop
- [ ] Subscription lifecycle and memory leaks

**End of guide**
