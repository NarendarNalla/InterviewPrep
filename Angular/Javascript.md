# JavaScript – Complete Learning & Interview Notes

**Target:** 5+ Years Experience | Full Stack Developer  
**Focus:** JavaScript, ES6+, Browser APIs, Async JavaScript, Angular  
**Use:** Learning, revision, and interview preparation

---

# TABLE OF CONTENTS

1. JavaScript Fundamentals
2. Variables and Data Types
3. Type Conversion and Coercion
4. Operators
5. Conditions and Loops
6. Functions
7. Scope, Hoisting, and Temporal Dead Zone
8. Closures
9. `this` Keyword
10. Objects
11. Arrays and Array Methods
12. Strings and Template Literals
13. Destructuring, Spread, and Rest
14. Prototypes and Inheritance
15. Classes
16. Modules
17. Error Handling
18. Asynchronous JavaScript
19. Promises
20. `async` / `await`
21. Event Loop
22. DOM and Browser APIs
23. Events and Event Delegation
24. Storage APIs
25. Fetch API and HTTP
26. JSON
27. Memory Management
28. Performance and Best Practices
29. Common Interview Questions
30. Coding Practice Checklist

---

# 1. JavaScript Fundamentals

## 1.1 What is JavaScript?

JavaScript is a high-level, dynamically typed programming language commonly used to build interactive web applications.

It can run in:

- Browsers, using JavaScript engines such as V8.
- Servers, using environments such as Node.js.
- Other runtimes that embed a JavaScript engine.

JavaScript is commonly described as:

- Dynamically typed
- Prototype-based
- Multi-paradigm
- Single-threaded in its main execution model
- Synchronous by default, with asynchronous APIs and concurrency mechanisms

## 1.2 JavaScript vs Java

| JavaScript | Java |
|---|---|
| Dynamically typed | Statically typed |
| Prototype-based object model | Class-based object model |
| Commonly runs in browser and server runtimes | Commonly runs on JVM |
| Uses `let`, `const`, and `var` | Uses declared types |
| Functions are first-class values | Methods and functional interfaces are used |
| Supports closures | Supports lambdas and captured variables |
| Uses prototype delegation | Uses class inheritance |

---

# 2. Variables and Data Types

## 2.1 Variable Declaration

JavaScript provides `var`, `let`, and `const`.

```javascript
var oldStyle = "JavaScript";
let language = "JavaScript";
const version = "ES6+";
```

### `var`, `let`, and `const`

| Feature | `var` | `let` | `const` |
|---|---|---|---|
| Scope | Function | Block | Block |
| Redeclaration in same scope | Allowed | Not allowed | Not allowed |
| Reassignment | Allowed | Allowed | Not allowed |
| Hoisted | Yes | Yes | Yes |
| Initialized before declaration | `undefined` | No; TDZ | No; TDZ |
| Recommended for new code | No | When reassignment is needed | Default choice |

Prefer `const` by default. Use `let` when reassignment is required. Avoid `var` in modern code unless maintaining legacy code.

## 2.2 Primitive Data Types

JavaScript has these primitive types:

```javascript
const name = "Naren";       // string
const age = 25;             // number
const isDeveloper = true;   // boolean
const value = undefined;    // undefined
const empty = null;         // null
const bigNumber = 123n;     // bigint
const uniqueId = Symbol();  // symbol
```

### Primitive Characteristics

- Primitives are immutable values.
- Variables hold primitive values directly.
- Assigning a primitive to another variable copies its value.

```javascript
let a = 10;
let b = a;

b = 20;

console.log(a); // 10
console.log(b); // 20
```

## 2.3 Non-Primitive Types

Objects, arrays, and functions are objects in JavaScript.

```javascript
const employee = {
  id: 101,
  name: "Naren"
};

const numbers = [10, 20, 30];

function greet() {
  return "Hello";
}
```

When assigning an object to another variable, the reference is copied.

```javascript
const first = { name: "Naren" };
const second = first;

second.name = "Rahul";

console.log(first.name); // "Rahul"
```

Both variables refer to the same object.

## 2.4 `typeof`

```javascript
typeof "hello";       // "string"
typeof 10;            // "number"
typeof true;          // "boolean"
typeof undefined;     // "undefined"
typeof 10n;           // "bigint"
typeof Symbol();      // "symbol"
typeof {};            // "object"
typeof [];            // "object"
typeof function() {}; // "function"
typeof null;          // "object" (historical JavaScript behavior)
```

To check for an array:

```javascript
Array.isArray([]);
```

To check for `null`:

```javascript
value === null;
```

---

# 3. Type Conversion and Coercion

## 3.1 Explicit Conversion

```javascript
Number("123");       // 123
String(123);         // "123"
Boolean(1);          // true
parseInt("42px", 10); // 42
parseFloat("3.14");  // 3.14
```

## 3.2 Implicit Coercion

JavaScript may convert values automatically during operations.

```javascript
"5" + 2; // "52"
"5" - 2; // 3
"5" * 2; // 10
```

The `+` operator can perform string concatenation or numeric addition.

## 3.3 Truthy and Falsy Values

Falsy values include:

```javascript
false
0
-0
0n
""
null
undefined
NaN
```

All other values are truthy, including:

```javascript
[]
{}
"0"
"false"
```

Example:

```javascript
if ([]) {
  console.log("Truthy");
}
```

Output:

```text
Truthy
```

## 3.4 `==` vs `===`

```javascript
5 == "5";  // true
5 === "5"; // false
```

- `==` allows type coercion.
- `===` compares without converting types.

Prefer strict equality (`===`) unless there is a clear reason to use loose equality.

## 3.5 `Object.is()`

`Object.is()` is similar to strict equality but differs for certain values.

```javascript
Object.is(NaN, NaN); // true
NaN === NaN;         // false

Object.is(+0, -0);   // false
+0 === -0;           // true
```

---

# 4. Operators

## 4.1 Arithmetic Operators

```javascript
+  -  *  /  %  **
```

```javascript
10 % 3; // 1
2 ** 3;  // 8
```

## 4.2 Comparison Operators

```javascript
>  <  >=  <=  ==  ===  !=  !==
```

## 4.3 Logical Operators

```javascript
&&  ||  !
```

These operators return operand values, not necessarily booleans.

```javascript
"hello" && 10; // 10
"" || "default"; // "default"
```

## 4.4 Nullish Coalescing (`??`)

Returns the right side only when the left side is `null` or `undefined`.

```javascript
const count = 0;

console.log(count || 10); // 10
console.log(count ?? 10); // 0
```

## 4.5 Optional Chaining (`?.`)

Safely accesses nested properties.

```javascript
const employee = {
  address: {
    city: "Hyderabad"
  }
};

console.log(employee.address?.city); // "Hyderabad"
console.log(employee.contact?.phone); // undefined
```

Optional function call:

```javascript
employee.onSave?.();
```

---

# 5. Conditions and Loops

## 5.1 Conditions

```javascript
if (age >= 18) {
  console.log("Adult");
} else {
  console.log("Minor");
}
```

Ternary operator:

```javascript
const status = age >= 18 ? "Adult" : "Minor";
```

Switch:

```javascript
switch (role) {
  case "ADMIN":
    console.log("Administrator");
    break;

  case "USER":
    console.log("User");
    break;

  default:
    console.log("Unknown role");
}
```

## 5.2 Loops

```javascript
for (let i = 0; i < 5; i++) {
  console.log(i);
}
```

```javascript
while (condition) {
  // execute
}
```

### `for...of`

Iterates over iterable values.

```javascript
const numbers = [10, 20, 30];

for (const number of numbers) {
  console.log(number);
}
```

### `for...in`

Iterates over enumerable property keys.

```javascript
const employee = {
  id: 101,
  name: "Naren"
};

for (const key in employee) {
  console.log(key, employee[key]);
}
```

Use `for...of` for array values. Use `for...in` primarily for object keys, and be aware that it can include inherited enumerable properties.

---

# 6. Functions

## 6.1 Function Declaration

```javascript
function add(a, b) {
  return a + b;
}
```

Function declarations are hoisted and can generally be called before their declaration in the same scope.

## 6.2 Function Expression

```javascript
const add = function(a, b) {
  return a + b;
};
```

The variable declaration is hoisted, but the function expression is not initialized until execution reaches the assignment.

## 6.3 Arrow Function

```javascript
const add = (a, b) => a + b;
```

For multiple statements:

```javascript
const calculate = (a, b) => {
  const result = a + b;
  return result;
};
```

### Arrow Function Characteristics

- Does not have its own `this`.
- Does not have its own `arguments`.
- Cannot be used as a constructor with `new`.
- Uses lexical `this` from the surrounding scope.

## 6.4 Default Parameters

```javascript
function greet(name = "Guest") {
  return `Hello, ${name}`;
}
```

## 6.5 Rest Parameters

```javascript
function sum(...numbers) {
  return numbers.reduce((total, number) => total + number, 0);
}

sum(1, 2, 3); // 6
```

Rest parameters collect remaining arguments into an array.

## 6.6 Callback Functions

A callback is a function passed to another function.

```javascript
function processUser(name, callback) {
  callback(name);
}

processUser("Naren", function(name) {
  console.log(`Hello ${name}`);
});
```

Callbacks are used in:

- Event handlers
- Array methods
- Timers
- Asynchronous APIs

---

# 7. Scope, Hoisting, and Temporal Dead Zone

## 7.1 Scope

Scope determines where a variable can be accessed.

Types:

- Global scope
- Function scope
- Block scope
- Module scope

```javascript
let globalValue = 10;

function example() {
  let functionValue = 20;

  if (true) {
    let blockValue = 30;
  }
}
```

`blockValue` is only available inside the block.

## 7.2 Hoisting

JavaScript processes declarations before executing the code.

### `var`

```javascript
console.log(value); // undefined
var value = 10;
```

Conceptually:

```javascript
var value;
console.log(value);
value = 10;
```

### Function Declaration

```javascript
greet();

function greet() {
  console.log("Hello");
}
```

### `let` and `const`

```javascript
console.log(value); // ReferenceError
let value = 10;
```

The declaration is hoisted, but the variable cannot be accessed before initialization.

## 7.3 Temporal Dead Zone (TDZ)

The TDZ is the period between entering a scope and initializing a `let` or `const` variable.

```javascript
{
  // TDZ begins
  console.log(name); // ReferenceError
  let name = "Naren";
  // TDZ ends
}
```

---

# 8. Closures

## 8.1 What is a Closure?

A closure is created when a function retains access to variables from its lexical scope, even after the outer function has completed.

```javascript
function outer() {
  let count = 0;

  return function inner() {
    count++;
    return count;
  };
}

const counter = outer();

counter(); // 1
counter(); // 2
counter(); // 3
```

The inner function retains access to `count`.

## 8.2 Practical Use Cases

- Data privacy
- Function factories
- Maintaining state
- Event handlers
- Memoization
- Module patterns

### Private State Example

```javascript
function createBankAccount(initialBalance) {
  let balance = initialBalance;

  return {
    deposit(amount) {
      balance += amount;
    },

    getBalance() {
      return balance;
    }
  };
}

const account = createBankAccount(100);

account.deposit(50);
account.getBalance(); // 150
```

The `balance` variable cannot be accessed directly from outside.

## 8.3 Closure in Loops

Problem:

```javascript
for (var i = 0; i < 3; i++) {
  setTimeout(() => console.log(i), 0);
}
```

Output:

```text
3
3
3
```

All callbacks share the same function-scoped `i`.

Using `let`:

```javascript
for (let i = 0; i < 3; i++) {
  setTimeout(() => console.log(i), 0);
}
```

Output:

```text
0
1
2
```

`let` creates a new binding for each loop iteration.

---

# 9. `this` Keyword

The value of `this` depends on how a function is called, except for arrow functions, which capture `this` lexically.

## 9.1 Object Method

```javascript
const employee = {
  name: "Naren",

  greet() {
    console.log(this.name);
  }
};

employee.greet(); // "Naren"
```

## 9.2 Standalone Function

In strict mode, `this` is `undefined` in a standalone regular function call.

```javascript
"use strict";

function show() {
  console.log(this);
}

show(); // undefined
```

## 9.3 Arrow Function

```javascript
const employee = {
  name: "Naren",

  greet: () => {
    console.log(this.name);
  }
};
```

The arrow function does not receive `this` from the object call. It uses the surrounding lexical `this`.

Avoid arrow functions for object methods when the method needs the object as `this`.

## 9.4 `call()`, `apply()`, and `bind()`

```javascript
function greet(city) {
  console.log(`${this.name} from ${city}`);
}

const employee = { name: "Naren" };

greet.call(employee, "Hyderabad");
greet.apply(employee, ["Hyderabad"]);

const boundGreet = greet.bind(employee);
boundGreet("Hyderabad");
```

| Method | Behavior |
|---|---|
| `call()` | Invokes immediately with arguments separately |
| `apply()` | Invokes immediately with arguments as an array |
| `bind()` | Returns a new function with bound `this` |

---

# 10. Objects

## 10.1 Creating Objects

```javascript
const employee = {
  id: 101,
  name: "Naren",
  role: "Developer"
};
```

Access properties:

```javascript
employee.name;
employee["role"];
```

Add or update:

```javascript
employee.department = "Engineering";
employee.role = "Senior Developer";
```

Delete:

```javascript
delete employee.department;
```

## 10.2 Object Destructuring

```javascript
const { id, name } = employee;
```

Rename:

```javascript
const { name: employeeName } = employee;
```

Default value:

```javascript
const { city = "Hyderabad" } = employee;
```

## 10.3 Object Methods

```javascript
const employee = {
  name: "Naren",

  greet() {
    return `Hello, ${this.name}`;
  }
};
```

## 10.4 Object Utilities

```javascript
Object.keys(employee);
Object.values(employee);
Object.entries(employee);
Object.assign({}, employee);
Object.freeze(employee);
Object.seal(employee);
```

- `Object.freeze()` prevents adding, removing, or changing own properties.
- `Object.seal()` prevents adding or removing properties but allows changing writable properties.
- These operations are shallow by default.

## 10.5 Shallow Copy vs Deep Copy

Shallow copy:

```javascript
const original = {
  name: "Naren",
  address: {
    city: "Hyderabad"
  }
};

const copy = { ...original };

copy.name = "Rahul";
copy.address.city = "Chennai";

console.log(original.name); // "Naren"
console.log(original.address.city); // "Chennai"
```

The nested object is shared.

Deep copy for supported values:

```javascript
const deepCopy = structuredClone(original);
```

`structuredClone()` supports many built-in data types, but not every JavaScript value. It cannot clone functions and some special objects.

---

# 11. Arrays and Array Methods

## 11.1 Creating Arrays

```javascript
const numbers = [10, 20, 30];
const empty = [];
```

## 11.2 Common Methods

| Method | Purpose | Mutates original? |
|---|---|---|
| `push()` | Add to end | Yes |
| `pop()` | Remove from end | Yes |
| `shift()` | Remove from beginning | Yes |
| `unshift()` | Add to beginning | Yes |
| `slice()` | Copy a portion | No |
| `splice()` | Add/remove elements | Yes |
| `concat()` | Combine arrays | No |
| `includes()` | Check value | No |
| `indexOf()` | Find index | No |
| `join()` | Convert to string | No |
| `reverse()` | Reverse array | Yes |
| `sort()` | Sort array | Yes |

## 11.3 `map()`

Transforms each element and returns a new array.

```javascript
const numbers = [1, 2, 3];

const doubled = numbers.map(number => number * 2);
// [2, 4, 6]
```

## 11.4 `filter()`

Returns elements that satisfy a condition.

```javascript
const numbers = [1, 2, 3, 4];

const even = numbers.filter(number => number % 2 === 0);
// [2, 4]
```

## 11.5 `reduce()`

Reduces an array to one accumulated value.

```javascript
const numbers = [1, 2, 3, 4];

const sum = numbers.reduce(
  (total, number) => total + number,
  0
);
// 10
```

## 11.6 `find()` and `findIndex()`

```javascript
const employees = [
  { id: 1, name: "Naren" },
  { id: 2, name: "Rahul" }
];

employees.find(employee => employee.id === 2);
employees.findIndex(employee => employee.id === 2);
```

`find()` returns the matching element or `undefined`. `findIndex()` returns the index or `-1`.

## 11.7 `some()` and `every()`

```javascript
[1, 2, 3].some(value => value > 2);  // true
[1, 2, 3].every(value => value > 0); // true
```

- `some()` checks whether at least one element matches.
- `every()` checks whether all elements match.

## 11.8 Sorting Numbers

Default sort converts values to strings.

```javascript
[10, 2, 30].sort();
// [10, 2, 30] as string-based ordering
```

Numeric sort:

```javascript
[10, 2, 30].sort((a, b) => a - b);
// [2, 10, 30]
```

Descending:

```javascript
[10, 2, 30].sort((a, b) => b - a);
```

---

# 12. Strings and Template Literals

## 12.1 Template Literals

```javascript
const name = "Naren";
const message = `Hello, ${name}`;
```

They support multiline strings:

```javascript
const text = `
  Line one
  Line two
`;
```

## 12.2 Common String Methods

```javascript
"JavaScript".toUpperCase();
"JavaScript".toLowerCase();
" hello ".trim();
"JavaScript".includes("Script");
"JavaScript".startsWith("Java");
"JavaScript".endsWith("Script");
"JavaScript".slice(0, 4);
"one,two,three".split(",");
```

Strings are immutable. Methods return new strings.

---

# 13. Destructuring, Spread, and Rest

## 13.1 Array Destructuring

```javascript
const [first, second] = [10, 20];
```

Skip elements:

```javascript
const [first, , third] = [10, 20, 30];
```

Default:

```javascript
const [a = 0, b = 0] = [10];
```

## 13.2 Object Destructuring

```javascript
const employee = {
  id: 101,
  name: "Naren"
};

const { id, name } = employee;
```

## 13.3 Spread Operator

Spread expands iterable values or object properties.

```javascript
const first = [1, 2];
const second = [...first, 3, 4];
```

Object spread:

```javascript
const employee = { id: 101, name: "Naren" };

const updated = {
  ...employee,
  role: "Developer"
};
```

Spread creates a shallow copy.

## 13.4 Rest Parameters

```javascript
function multiply(multiplier, ...numbers) {
  return numbers.map(number => number * multiplier);
}

multiply(2, 1, 2, 3); // [2, 4, 6]
```

**Difference:** Spread expands values; rest collects values.

---

# 14. Prototypes and Inheritance

## 14.1 Prototype

Objects can inherit properties and methods from another object through their prototype chain.

```javascript
const person = {
  greet() {
    return "Hello";
  }
};

const employee = Object.create(person);

employee.name = "Naren";

employee.greet(); // "Hello"
```

## 14.2 Prototype Chain

When accessing a property:

1. JavaScript checks the object itself.
2. If not found, it checks the object's prototype.
3. It continues up the prototype chain.
4. If not found, it returns `undefined`.

## 14.3 Constructor Function

```javascript
function Employee(name) {
  this.name = name;
}

Employee.prototype.greet = function() {
  return `Hello ${this.name}`;
};

const employee = new Employee("Naren");
employee.greet();
```

## 14.4 `Object.create()`

```javascript
const prototypeObject = {
  greet() {
    return "Hello";
  }
};

const object = Object.create(prototypeObject);
```

---

# 15. Classes

JavaScript classes provide syntax over prototype-based inheritance.

## 15.1 Class Declaration

```javascript
class Employee {
  constructor(id, name) {
    this.id = id;
    this.name = name;
  }

  greet() {
    return `Hello ${this.name}`;
  }
}

const employee = new Employee(101, "Naren");
```

## 15.2 Inheritance

```javascript
class Manager extends Employee {
  constructor(id, name, department) {
    super(id, name);
    this.department = department;
  }

  manage() {
    return `${this.name} manages ${this.department}`;
  }
}
```

`super()` calls the parent constructor.

## 15.3 Static Members

```javascript
class MathUtility {
  static add(a, b) {
    return a + b;
  }
}

MathUtility.add(2, 3);
```

Static members belong to the class, not to instances.

## 15.4 Private Fields

```javascript
class BankAccount {
  #balance = 0;

  deposit(amount) {
    this.#balance += amount;
  }

  getBalance() {
    return this.#balance;
  }
}
```

Private fields use `#` and are enforced by the language.

---

# 16. Modules

Modules allow JavaScript code to be split into separate files.

## 16.1 Named Export

```javascript
// math.js
export function add(a, b) {
  return a + b;
}
```

Import:

```javascript
import { add } from "./math.js";
```

## 16.2 Default Export

```javascript
// employee.js
export default class Employee {}
```

Import:

```javascript
import Employee from "./employee.js";
```

## 16.3 Named vs Default Export

| Named export | Default export |
|---|---|
| Can export multiple values | One default export per module |
| Import name usually matches export name | Import can choose a local name |
| Uses braces | No braces for default import |

Modules have their own scope. Top-level declarations are not automatically global.

---

# 17. Error Handling

## 17.1 `try...catch`

```javascript
try {
  const result = JSON.parse("{invalid json}");
} catch (error) {
  console.error("Parsing failed:", error.message);
}
```

## 17.2 `finally`

```javascript
try {
  // operation
} catch (error) {
  // handle error
} finally {
  // runs whether an error occurred or not
}
```

## 17.3 Throwing Errors

```javascript
function withdraw(balance, amount) {
  if (amount > balance) {
    throw new Error("Insufficient balance");
  }

  return balance - amount;
}
```

## 17.4 Custom Error

```javascript
class ValidationError extends Error {
  constructor(message) {
    super(message);
    this.name = "ValidationError";
  }
}
```

---

# 18. Asynchronous JavaScript

JavaScript often performs operations that complete later:

- HTTP requests
- Timers
- File operations in server environments
- User events
- Database calls

Asynchronous programming allows the program to continue while waiting for such operations.

Common approaches:

1. Callbacks
2. Promises
3. `async` / `await`

---

# 19. Promises

## 19.1 What is a Promise?

A Promise represents the eventual result of an asynchronous operation.

States:

- `pending`
- `fulfilled`
- `rejected`

A settled promise is either fulfilled or rejected.

## 19.2 Creating a Promise

```javascript
const promise = new Promise((resolve, reject) => {
  const success = true;

  if (success) {
    resolve("Success");
  } else {
    reject(new Error("Failed"));
  }
});
```

## 19.3 Consuming a Promise

```javascript
promise
  .then(result => {
    console.log(result);
  })
  .catch(error => {
    console.error(error);
  })
  .finally(() => {
    console.log("Completed");
  });
```

## 19.4 Promise Chaining

```javascript
Promise.resolve(5)
  .then(value => value * 2)
  .then(value => value + 1)
  .then(console.log); // 11
```

Each `.then()` returns a new promise.

## 19.5 Promise Methods

### `Promise.all()`

Resolves when all promises fulfill. Rejects as soon as one rejects.

```javascript
const results = await Promise.all([
  fetch("/api/employees"),
  fetch("/api/departments")
]);
```

### `Promise.allSettled()`

Waits for every promise to settle.

```javascript
const results = await Promise.allSettled([
  Promise.resolve("Success"),
  Promise.reject("Failure")
]);
```

### `Promise.race()`

Settles with the first promise that settles.

```javascript
await Promise.race([
  fetch("/api/data"),
  timeoutPromise
]);
```

### `Promise.any()`

Fulfills with the first fulfilled promise. Rejects with an `AggregateError` if all input promises reject.

```javascript
const result = await Promise.any([
  fetch("/api/server-a"),
  fetch("/api/server-b")
]);
```

---

# 20. `async` / `await`

`async` / `await` provides syntax for working with promises.

## 20.1 Basic Example

```javascript
async function getEmployee() {
  const response = await fetch("/api/employees/1");
  const employee = await response.json();

  return employee;
}
```

An `async` function always returns a promise.

## 20.2 Error Handling

```javascript
async function loadEmployees() {
  try {
    const response = await fetch("/api/employees");

    if (!response.ok) {
      throw new Error(`HTTP error: ${response.status}`);
    }

    return await response.json();
  } catch (error) {
    console.error("Unable to load employees:", error);
    throw error;
  }
}
```

## 20.3 Sequential vs Parallel Requests

Sequential:

```javascript
const employees = await getEmployees();
const departments = await getDepartments();
```

The second request starts after the first completes.

Parallel:

```javascript
const [employees, departments] = await Promise.all([
  getEmployees(),
  getDepartments()
]);
```

Use parallel execution when operations are independent.

---

# 21. Event Loop

## 21.1 JavaScript Execution Model

The JavaScript engine executes code on a call stack.

The runtime also provides:

- Web APIs or equivalent runtime APIs
- Task queues
- Microtask queue
- Event loop

## 21.2 Call Stack

The call stack tracks currently executing functions.

```javascript
function first() {
  second();
}

function second() {
  console.log("Hello");
}

first();
```

## 21.3 Microtasks and Tasks

Examples of microtasks:

- Promise callbacks
- `queueMicrotask()`

Examples of tasks:

- `setTimeout()` callbacks
- Many browser event callbacks

After the current synchronous execution completes, the runtime processes microtasks before moving to the next task, subject to the host event-loop rules.

## 21.4 Output Question

```javascript
console.log("A");

setTimeout(() => {
  console.log("B");
}, 0);

Promise.resolve().then(() => {
  console.log("C");
});

console.log("D");
```

Output:

```text
A
D
C
B
```

Explanation:

1. Synchronous code runs first: `A`, `D`.
2. Promise callback runs as a microtask: `C`.
3. Timer callback runs as a later task: `B`.

**Important:** `setTimeout(fn, 0)` does not mean the callback runs immediately.

---

# 22. DOM and Browser APIs

The DOM represents the HTML document as a tree of objects.

## 22.1 Selecting Elements

```javascript
document.getElementById("title");
document.querySelector(".employee");
document.querySelectorAll(".employee");
```

## 22.2 Updating Content

```javascript
const heading = document.querySelector("h1");

heading.textContent = "Employee Portal";
heading.classList.add("active");
```

Prefer `textContent` for plain text. Be cautious with `innerHTML`, especially when using untrusted input.

## 22.3 Creating Elements

```javascript
const item = document.createElement("li");

item.textContent = "JavaScript";

document.querySelector("ul").appendChild(item);
```

## 22.4 DOM vs BOM

| DOM | BOM |
|---|---|
| Represents the document | Represents browser environment APIs |
| `document` | `window`, `location`, `history`, `navigator` |
| Manipulates HTML elements | Provides browser-level functionality |

---

# 23. Events and Event Delegation

## 23.1 Event Listener

```javascript
const button = document.querySelector("button");

button.addEventListener("click", () => {
  console.log("Clicked");
});
```

## 23.2 Event Object

```javascript
button.addEventListener("click", event => {
  console.log(event.target);
  console.log(event.currentTarget);
});
```

- `target`: element where the event originated.
- `currentTarget`: element whose listener is currently running.

## 23.3 Event Bubbling

Events commonly propagate from the target element upward through ancestors.

## 23.4 Event Delegation

Instead of attaching listeners to many child elements, attach one listener to a parent.

```javascript
document.querySelector("ul").addEventListener("click", event => {
  const item = event.target.closest("li");

  if (!item) {
    return;
  }

  console.log("Clicked:", item.textContent);
});
```

Benefits:

- Fewer event listeners.
- Works for dynamically added children.
- Can simplify event handling.

## 23.5 `preventDefault()` vs `stopPropagation()`

```javascript
event.preventDefault();
event.stopPropagation();
```

- `preventDefault()` prevents the browser's default action.
- `stopPropagation()` stops further propagation through the event path.

They solve different problems.

---

# 24. Storage APIs

## 24.1 `localStorage`

Persists data across browser sessions for the same origin.

```javascript
localStorage.setItem("theme", "dark");

const theme = localStorage.getItem("theme");

localStorage.removeItem("theme");
```

## 24.2 `sessionStorage`

Stores data for the current browser tab session.

```javascript
sessionStorage.setItem("token", "example");
```

## 24.3 Storing Objects

Storage values are strings.

```javascript
const employee = {
  id: 101,
  name: "Naren"
};

localStorage.setItem(
  "employee",
  JSON.stringify(employee)
);

const savedEmployee = JSON.parse(
  localStorage.getItem("employee")
);
```

Do not store sensitive authentication secrets in browser storage without carefully considering the security model. JavaScript-accessible storage can be exposed by cross-site scripting.

---

# 25. Fetch API and HTTP

## 25.1 GET Request

```javascript
async function getEmployees() {
  const response = await fetch("/api/employees");

  if (!response.ok) {
    throw new Error(`Request failed: ${response.status}`);
  }

  return response.json();
}
```

## 25.2 POST Request

```javascript
async function createEmployee(employee) {
  const response = await fetch("/api/employees", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(employee)
  });

  if (!response.ok) {
    throw new Error(`Request failed: ${response.status}`);
  }

  return response.json();
}
```

## 25.3 Important Fetch Behavior

`fetch()` generally rejects for network-level failures, but not simply because the server returns an HTTP error status such as `404` or `500`.

Check:

```javascript
response.ok
response.status
```

---

# 26. JSON

JSON stands for JavaScript Object Notation.

It is a text format used to exchange structured data.

## 26.1 Convert Object to JSON

```javascript
const employee = {
  id: 101,
  name: "Naren"
};

const json = JSON.stringify(employee);
```

## 26.2 Convert JSON to Object

```javascript
const employeeObject = JSON.parse(json);
```

## 26.3 JSON Limitations

JSON does not directly represent:

- Functions
- `undefined`
- Symbols
- Circular references
- Class behavior or prototypes

`JSON.stringify()` may omit or transform certain values depending on their location and type.

---

# 27. Memory Management

JavaScript engines automatically manage memory through garbage collection.

## 27.1 Reachability

An object can be collected when it is no longer reachable from active roots such as global variables, active stack references, or other reachable objects.

## 27.2 Common Memory Leak Causes

- Forgotten event listeners.
- Unintended global variables.
- Timers that are never cleared.
- Closures retaining large objects unnecessarily.
- Detached DOM nodes still referenced by JavaScript.
- Long-lived collections that keep obsolete data.

## 27.3 Cleanup Example

```javascript
const timerId = setInterval(() => {
  console.log("Running");
}, 1000);

// Later:
clearInterval(timerId);
```

Remove event listeners when they are no longer needed:

```javascript
function handleClick() {
  console.log("Clicked");
}

button.addEventListener("click", handleClick);

// Later:
button.removeEventListener("click", handleClick);
```

---

# 28. Performance and Best Practices

## 28.1 General Best Practices

- Prefer `const`; use `let` when reassignment is required.
- Use strict equality (`===`) in most cases.
- Keep functions small and focused.
- Avoid unnecessary global variables.
- Avoid mutating shared state unexpectedly.
- Use `map`, `filter`, and `reduce` when they improve clarity.
- Avoid excessive nested callbacks.
- Handle promise rejections.
- Use `Promise.all()` for independent asynchronous work.
- Avoid unnecessary DOM updates.
- Clean up timers and event listeners.
- Avoid unsafe HTML injection.
- Use modules to organize code.

## 28.2 Debouncing

Debouncing delays execution until calls stop for a specified period.

```javascript
function debounce(callback, delay) {
  let timerId;

  return function(...args) {
    clearTimeout(timerId);

    timerId = setTimeout(() => {
      callback.apply(this, args);
    }, delay);
  };
}
```

Use cases:

- Search input
- Resize events
- Auto-save

## 28.3 Throttling

Throttling limits how often a function executes.

```javascript
function throttle(callback, delay) {
  let lastExecution = 0;

  return function(...args) {
    const now = Date.now();

    if (now - lastExecution >= delay) {
      lastExecution = now;
      callback.apply(this, args);
    }
  };
}
```

Use cases:

- Scroll events
- Mouse movement
- Resize processing

---

# 29. Common JavaScript Interview Questions

## Fundamentals

### Q1. Is JavaScript statically or dynamically typed?

JavaScript is dynamically typed. A variable can hold values of different types during execution.

### Q2. What is the difference between `var`, `let`, and `const`?

`var` is function-scoped. `let` and `const` are block-scoped. `let` allows reassignment; `const` does not allow reassignment.

### Q3. What are primitive types?

String, number, boolean, undefined, null, bigint, and symbol.

### Q4. What is the difference between `null` and `undefined`?

`undefined` commonly indicates an unassigned or missing value. `null` is an explicitly assigned absence of value.

### Q5. What is type coercion?

Automatic conversion of values from one type to another during an operation.

## Functions and Scope

### Q6. What is a closure?

A function retaining access to variables from its lexical scope after the outer function has completed.

### Q7. What is hoisting?

JavaScript processes declarations before executing code. The exact behavior differs for `var`, `let`, `const`, and function declarations.

### Q8. What is the Temporal Dead Zone?

The period before a `let` or `const` variable is initialized, during which accessing it throws a `ReferenceError`.

### Q9. What is the difference between a regular function and an arrow function?

Arrow functions do not have their own `this` or `arguments`, and they cannot be used as constructors.

### Q10. What determines the value of `this`?

For regular functions, the call site generally determines `this`. Arrow functions capture `this` lexically.

## Objects and Arrays

### Q11. What is the difference between shallow and deep copy?

A shallow copy duplicates the outer object but retains references to nested objects. A deep copy duplicates nested structures as well, subject to the cloning method's supported values.

### Q12. What is the difference between `map()` and `forEach()`?

`map()` returns a new array containing transformed values. `forEach()` executes a callback for each element and returns `undefined`.

### Q13. What is the difference between `filter()` and `find()`?

`filter()` returns all matching elements. `find()` returns the first matching element or `undefined`.

### Q14. What is the difference between `slice()` and `splice()`?

`slice()` returns a copied portion without mutating the original array. `splice()` changes the original array by adding, removing, or replacing elements.

### Q15. Why does default numeric sorting sometimes produce unexpected results?

Default `sort()` converts values to strings. Provide a numeric comparator such as `(a, b) => a - b`.

## Asynchronous JavaScript

### Q16. What is a Promise?

An object representing the eventual fulfillment or rejection of an asynchronous operation.

### Q17. What is the difference between `Promise.all()` and `Promise.allSettled()`?

`Promise.all()` rejects when one input rejects. `Promise.allSettled()` waits for every input to settle and reports each result.

### Q18. What does `async` do?

It makes a function return a promise.

### Q19. What does `await` do?

It pauses the execution of the surrounding async function until the awaited promise settles, then returns its fulfillment value or throws its rejection reason.

### Q20. What is the event loop?

The runtime mechanism that coordinates synchronous execution, queued tasks, and microtasks.

### Q21. What is the difference between a microtask and a task?

Promise callbacks are microtasks. Timer callbacks are tasks. Microtasks are processed after the current synchronous work and before the runtime proceeds to the next task.

## Browser Concepts

### Q22. What is the DOM?

The Document Object Model represents the HTML document as a tree of objects.

### Q23. What is event delegation?

Attaching an event listener to a parent to handle events originating from its descendants.

### Q24. What is the difference between `target` and `currentTarget`?

`target` is the event's originating element. `currentTarget` is the element whose listener is currently executing.

### Q25. What is the difference between `localStorage` and `sessionStorage`?

`localStorage` persists across browser sessions. `sessionStorage` is scoped to a browser tab session.

---

# 30. Coding Practice Checklist

## Beginner

- [ ] Reverse a string
- [ ] Check whether a string is a palindrome
- [ ] Find the largest number in an array
- [ ] Remove duplicates from an array
- [ ] Count character frequencies
- [ ] Check whether two strings are anagrams
- [ ] Find the second-largest number
- [ ] Flatten a nested array

## Intermediate

- [ ] Implement `map()` manually
- [ ] Implement `filter()` manually
- [ ] Implement `reduce()` manually
- [ ] Deep-clone a supported object structure
- [ ] Group objects by a property
- [ ] Sort an array of objects
- [ ] Implement debounce
- [ ] Implement throttle
- [ ] Implement a promise-based delay
- [ ] Retry a failed asynchronous request

## Advanced

- [ ] Implement a simplified Promise
- [ ] Implement a memoization function
- [ ] Implement an event emitter
- [ ] Implement a custom `bind()`
- [ ] Build a task queue with concurrency limits
- [ ] Implement a cache with expiration
- [ ] Explain event-loop output questions
- [ ] Build a small plugin registry using functions and objects

---

# Final Revision Checklist

- [ ] Variables and data types
- [ ] Primitive vs reference values
- [ ] Type coercion
- [ ] Truthy and falsy values
- [ ] Equality operators
- [ ] Functions and callbacks
- [ ] Scope and hoisting
- [ ] Temporal Dead Zone
- [ ] Closures
- [ ] `this`, `call`, `apply`, and `bind`
- [ ] Objects and arrays
- [ ] Array methods
- [ ] Destructuring, spread, and rest
- [ ] Prototypes and classes
- [ ] Modules
- [ ] Error handling
- [ ] Promises
- [ ] `async` / `await`
- [ ] Event loop and microtasks
- [ ] DOM and browser events
- [ ] Storage APIs
- [ ] Fetch and HTTP
- [ ] JSON
- [ ] Memory management
- [ ] Debouncing and throttling
- [ ] Common coding problems

**Suggested study order:** Fundamentals → Functions and scope → Closures and `this` → Objects and arrays → ES6+ → Promises and event loop → DOM and browser APIs → coding practice.