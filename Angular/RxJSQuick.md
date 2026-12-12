# RxJS Concepts in Angular 18 – Developer Reference

## 1. Observable

**Purpose:** Represents a stream of asynchronous data that can emit multiple values over time.

**Syntax:**
```typescript
import { Observable } from 'rxjs';

const data$ = new Observable(observer => {
  observer.next('Hello');
  observer.next('Angular');
  observer.complete();
});
```

**Angular usage:** HTTP requests, route parameters, form changes, and event streams.

```typescript
users$ = this.http.get<User[]>('/api/users');
```

---

## 2. Subscribe

**Purpose:** Subscribes to an Observable to receive its emitted values.

**Syntax:**
```typescript
observable.subscribe({
  next: value => console.log(value),
  error: err => console.error(err),
  complete: () => console.log('Completed')
});
```

**Angular usage:** Used when you need to manually handle emitted values or trigger side effects.

```typescript
this.userService.getUsers().subscribe(users => {
  this.users = users;
});
```

**Important:** Avoid unnecessary manual subscriptions. Prefer the `async` pipe or `takeUntilDestroyed()` where appropriate.

---

## 3. Subject

**Purpose:** An Observable and Observer combined. It allows you to emit values manually and share them with subscribers.

**Syntax:**
```typescript
import { Subject } from 'rxjs';

private messageSubject = new Subject<string>();

message$ = this.messageSubject.asObservable();

sendMessage(message: string) {
  this.messageSubject.next(message);
}
```

**Angular usage:** Component communication, event broadcasting, and shared service events.

---

## 4. BehaviorSubject

**Purpose:** Similar to Subject, but it stores the latest value and immediately emits it to new subscribers.

**Syntax:**
```typescript
import { BehaviorSubject } from 'rxjs';

private userSubject = new BehaviorSubject<string>('Guest');

user$ = this.userSubject.asObservable();

updateUser(user: string) {
  this.userSubject.next(user);
}
```

**Angular usage:** Authentication state, logged-in user information, selected theme, and shared application state.

**Key difference:** Requires an initial value and provides the latest value to new subscribers.

---

## 5. ReplaySubject

**Purpose:** Replays a configured number of previous emitted values to new subscribers.

**Syntax:**
```typescript
import { ReplaySubject } from 'rxjs';

const subject = new ReplaySubject<number>(2);

subject.next(10);
subject.next(20);
subject.next(30);

subject.subscribe(value => console.log(value));
// Output: 20, 30
```

**Angular usage:** When newly created components need access to recent events or values.

---

## 6. map()

**Purpose:** Transforms each emitted value into another value.

**Syntax:**
```typescript
import { map } from 'rxjs/operators';

observable.pipe(
  map(value => value * 2)
);
```

**Angular usage:** Transform API responses before using them in components.

```typescript
users$ = this.http.get<User[]>('/api/users').pipe(
  map(users => users.filter(user => user.active))
);
```

---

## 7. tap()

**Purpose:** Performs side effects without modifying the emitted value.

**Syntax:**
```typescript
import { tap } from 'rxjs';

observable.pipe(
  tap(value => console.log(value))
);
```

**Angular usage:** Logging, debugging, updating loading indicators, and triggering non-transformational side effects.

```typescript
this.userService.getUsers().pipe(
  tap(users => console.log('API response:', users))
);
```

---

## 8. filter()

**Purpose:** Allows only values that satisfy a condition.

**Syntax:**
```typescript
import { filter } from 'rxjs';

observable.pipe(
  filter(value => value > 10)
);
```

**Angular usage:** Ignore invalid form values or filter unwanted events.

```typescript
this.searchControl.valueChanges.pipe(
  filter(value => value.length >= 3)
);
```

---

## 9. debounceTime()

**Purpose:** Waits for a specified duration after the latest emission before forwarding the value.

**Syntax:**
```typescript
import { debounceTime } from 'rxjs';

observable.pipe(
  debounceTime(300)
);
```

**Angular usage:** Search boxes, autocomplete, and form input handling.

```typescript
this.searchControl.valueChanges.pipe(
  debounceTime(300)
).subscribe(value => {
  this.searchUsers(value);
});
```

**Example:** If a user types continuously, the API call happens after they stop typing for 300 milliseconds.

---

## 10. distinctUntilChanged()

**Purpose:** Prevents consecutive duplicate values from being emitted.

**Syntax:**
```typescript
import { distinctUntilChanged } from 'rxjs';

observable.pipe(
  distinctUntilChanged()
);
```

**Angular usage:** Prevent unnecessary API calls when a form control emits the same value consecutively.

```typescript
this.searchControl.valueChanges.pipe(
  debounceTime(300),
  distinctUntilChanged()
);
```

---

## 11. switchMap()

**Purpose:** Switches to a new inner Observable and unsubscribes from the previous inner Observable.

**Syntax:**
```typescript
import { switchMap } from 'rxjs';

observable.pipe(
  switchMap(value => this.service.getData(value))
);
```

**Angular usage:** Search APIs, dependent dropdowns, route parameter-based API calls.

```typescript
this.searchControl.valueChanges.pipe(
  debounceTime(300),
  distinctUntilChanged(),
  switchMap(value => this.userService.searchUsers(value))
);
```

**Important:** Ideal when only the latest request matters, such as search functionality.

---

## 12. mergeMap()

**Purpose:** Maps each source value to an inner Observable and subscribes to all inner Observables concurrently.

**Syntax:**
```typescript
import { mergeMap } from 'rxjs';

observable.pipe(
  mergeMap(value => this.service.saveData(value))
);
```

**Angular usage:** Independent API requests that can execute concurrently.

**Important:** Unlike `switchMap`, it does not cancel previous inner subscriptions.

---

## 13. concatMap()

**Purpose:** Processes inner Observables sequentially, waiting for one to complete before starting the next.

**Syntax:**
```typescript
import { concatMap } from 'rxjs';

observable.pipe(
  concatMap(value => this.service.saveData(value))
);
```

**Angular usage:** Ordered API operations, sequential form submissions, and dependent updates where order matters.

---

## 14. exhaustMap()

**Purpose:** Ignores new source emissions while the current inner Observable is still running.

**Syntax:**
```typescript
import { exhaustMap } from 'rxjs';

observable.pipe(
  exhaustMap(() => this.authService.login())
);
```

**Angular usage:** Prevent duplicate login or submit requests caused by repeated button clicks.

---

## 15. forkJoin()

**Purpose:** Executes multiple Observables and emits their final values after all complete.

**Syntax:**
```typescript
import { forkJoin } from 'rxjs';

forkJoin({
  users: this.userService.getUsers(),
  roles: this.roleService.getRoles(),
  departments: this.departmentService.getDepartments()
}).subscribe(result => {
  console.log(result.users);
  console.log(result.roles);
});
```

**Angular usage:** Loading multiple independent API responses when initializing a page.

**Important:** Usually suitable for HTTP requests because they complete. It waits for every source to complete.

---

## 16. combineLatest()

**Purpose:** Combines the latest values from multiple Observables and emits whenever any source emits, after all sources have emitted at least once.

**Syntax:**
```typescript
import { combineLatest } from 'rxjs';

combineLatest([
  this.searchControl.valueChanges,
  this.statusControl.valueChanges
]).subscribe(([search, status]) => {
  console.log(search, status);
});
```

**Angular usage:** Combining multiple filters, form controls, or reactive state streams.

---

## 17. merge()

**Purpose:** Combines multiple Observables into one stream, emitting values whenever any source emits.

**Syntax:**
```typescript
import { merge } from 'rxjs';

merge(
  this.firstControl.valueChanges,
  this.secondControl.valueChanges
).subscribe(value => console.log(value));
```

**Angular usage:** Listen to multiple independent event streams through one subscription.

---

## 18. catchError()

**Purpose:** Handles errors in an Observable stream and optionally returns a fallback Observable.

**Syntax:**
```typescript
import { catchError, of } from 'rxjs';

observable.pipe(
  catchError(error => {
    console.error(error);
    return of([]);
  })
);
```

**Angular usage:** Handle HTTP errors gracefully in services.

```typescript
getUsers() {
  return this.http.get<User[]>('/api/users').pipe(
    catchError(error => {
      console.error('Failed to fetch users', error);
      return of([]);
    })
  );
}
```

---

## 19. retry()

**Purpose:** Resubscribes to the source Observable when an error occurs.

**Syntax:**
```typescript
import { retry } from 'rxjs';

observable.pipe(
  retry(2)
);
```

**Angular usage:** Retry transient HTTP failures.

**Important:** Use carefully. Avoid blindly retrying non-idempotent operations such as payment or order creation.

---

## 20. finalize()

**Purpose:** Executes a callback when an Observable terminates, whether by completion, error, or unsubscription.

**Syntax:**
```typescript
import { finalize } from 'rxjs';

observable.pipe(
  finalize(() => console.log('Request finished'))
);
```

**Angular usage:** Reset loading indicators.

```typescript
this.loading = true;

this.userService.getUsers().pipe(
  finalize(() => this.loading = false)
).subscribe(users => {
  this.users = users;
});
```

---

## 21. take()

**Purpose:** Takes a specified number of emissions and then completes.

**Syntax:**
```typescript
import { take } from 'rxjs';

observable.pipe(
  take(1)
);
```

**Angular usage:** Read a value once, such as a one-time state snapshot.

---

## 22. takeUntil()

**Purpose:** Completes the source Observable when another Observable emits.

**Syntax:**
```typescript
import { Subject, takeUntil } from 'rxjs';

private destroy$ = new Subject<void>();

ngOnInit() {
  this.service.getData().pipe(
    takeUntil(this.destroy$)
  ).subscribe(data => {
    this.data = data;
  });
}

ngOnDestroy() {
  this.destroy$.next();
  this.destroy$.complete();
}
```

**Angular usage:** Prevent memory leaks by cleaning up subscriptions when a component is destroyed.

---

## 23. takeUntilDestroyed()

**Purpose:** Angular-provided RxJS interop operator that automatically completes a subscription when its Angular lifecycle context is destroyed.

**Syntax:**
```typescript
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';

constructor() {
  this.service.getData().pipe(
    takeUntilDestroyed()
  ).subscribe(data => {
    this.data = data;
  });
}
```

**Angular usage:** Preferred cleanup approach for many component and directive subscriptions in modern Angular.

**Note:** When using it outside an injection context, pass a `DestroyRef` explicitly.

---

## 24. Async Pipe

**Purpose:** Automatically subscribes to an Observable in the template and unsubscribes when the view is destroyed.

**Syntax:**
```typescript
users$ = this.userService.getUsers();
```

```html
<div *ngIf="users$ | async as users">
  <div *ngFor="let user of users">
    {{ user.name }}
  </div>
</div>
```

**Angular usage:** Display Observable data without manually subscribing in the component.

**Important:** Prefer the async pipe when the template can consume the Observable directly.

---

## 25. shareReplay()

**Purpose:** Shares a single subscription to a source and replays previously emitted values to later subscribers.

**Syntax:**
```typescript
import { shareReplay } from 'rxjs';

users$ = this.http.get<User[]>('/api/users').pipe(
  shareReplay({ bufferSize: 1, refCount: true })
);
```

**Angular usage:** Avoid duplicate HTTP requests when multiple consumers subscribe to the same data stream.

**Important:** Understand the source lifecycle and cache invalidation requirements before using it for long-lived data.

---

## 26. startWith()

**Purpose:** Emits an initial value before the source Observable starts emitting.

**Syntax:**
```typescript
import { startWith } from 'rxjs';

this.searchControl.valueChanges.pipe(
  startWith('')
);
```

**Angular usage:** Initialize reactive form streams with a default value.

---

## 27. combineLatestWith()

**Purpose:** Combines the source Observable with another Observable and emits using their latest values.

**Syntax:**
```typescript
import { combineLatestWith } from 'rxjs';

this.searchControl.valueChanges.pipe(
  combineLatestWith(this.statusControl.valueChanges)
);
```

**Angular usage:** Combine a primary stream with additional filters or state streams.

---

## 28. withLatestFrom()

**Purpose:** Emits the latest value from another Observable only when the source Observable emits.

**Syntax:**
```typescript
import { withLatestFrom } from 'rxjs';

this.refreshClick$.pipe(
  withLatestFrom(this.filter$)
).subscribe(([_, filter]) => {
  this.loadData(filter);
});
```

**Angular usage:** On a button click, combine the click event with the latest filter or selected state.

---

## 29. pairwise()

**Purpose:** Emits the previous and current values together.

**Syntax:**
```typescript
import { pairwise } from 'rxjs';

this.searchControl.valueChanges.pipe(
  pairwise()
);
```

**Angular usage:** Detect changes between consecutive route parameters, form values, or selections.

---

## 30. of() and from()

**Purpose:** Create Observables from values or existing iterable/promiselike sources.

**Syntax:**
```typescript
import { of, from } from 'rxjs';

const user$ = of({ id: 1, name: 'Naren' });

const numbers$ = from([10, 20, 30]);
```

**Angular usage:** Mock API responses, create simple streams, and convert Promises or iterable data into Observables.

---

# Important Higher-Order Mapping Operators – Quick Comparison

| Operator | Behavior | Common Angular use |
|---|---|---|
| `switchMap` | Cancels previous inner subscription | Search/autocomplete |
| `mergeMap` | Runs inner streams concurrently | Independent API calls |
| `concatMap` | Runs inner streams sequentially | Ordered saves |
| `exhaustMap` | Ignores new emissions while busy | Prevent duplicate submissions |

# Most Important RxJS Concepts to Prioritize

For day-to-day Angular development, focus on these first:

| Priority | Concepts |
|---|---|
| Essential | Observable, subscribe, pipe, async pipe |
| Essential | map, tap, filter, catchError |
| Essential | switchMap, mergeMap, concatMap, exhaustMap |
| Essential | debounceTime, distinctUntilChanged |
| Essential | Subject, BehaviorSubject |
| Essential | takeUntilDestroyed, finalize |
| Very useful | forkJoin, combineLatest, merge |
| Very useful | shareReplay, startWith, withLatestFrom |
| Useful | retry, take, takeUntil, ReplaySubject, pairwise, of, from |

# Common Angular Search API Pattern

This is one of the most reusable RxJS patterns in Angular applications.

```typescript
import { Component, inject } from '@angular/core';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { debounceTime, distinctUntilChanged, switchMap, catchError } from 'rxjs';
import { of } from 'rxjs';
import { AsyncPipe } from '@angular/common';

@Component({
  selector: 'app-user-search',
  standalone: true,
  imports: [ReactiveFormsModule, AsyncPipe],
  template: `
    <input [formControl]="searchControl" placeholder="Search users">

    <div *ngFor="let user of (users$ | async)">
      {{ user.name }}
    </div>
  `
})
export class UserSearchComponent {
  private http = inject(HttpClient);

  searchControl = new FormControl('', { nonNullable: true });

  users$ = this.searchControl.valueChanges.pipe(
    debounceTime(300),
    distinctUntilChanged(),
    switchMap(search =>
      this.http.get<any[]>('/api/users', {
        params: { search }
      }).pipe(
        catchError(() => of([]))
      )
    )
  );
}
```

# Recommended Learning Order

1. Observable, Observer, Subscription
2. `subscribe()`, `pipe()`, and `async` pipe
3. Subject, BehaviorSubject, ReplaySubject
4. map, filter, tap
5. debounceTime, distinctUntilChanged
6. switchMap, mergeMap, concatMap, exhaustMap
7. forkJoin, combineLatest, merge
8. catchError, retry, finalize
9. takeUntilDestroyed, take, takeUntil
10. shareReplay, startWith, withLatestFrom, pairwise

**Interview tip:** Be able to explain the difference between `switchMap`, `mergeMap`, `concatMap`, and `exhaustMap`, and demonstrate a real Angular search API using `debounceTime`, `distinctUntilChanged`, `switchMap`, and `catchError`.