# Angular 18 – Complete Dependency Injection (DI) Guide

**Target:** 5+ Years Experience | Angular Developer | Full Stack Developer  
**Version:** Angular 18  
**Example Application:** Employee Management Portal  
**Topics:** Dependency Injection, Services, Providers, Injection Tokens, Hierarchical Injectors, Dynamic Configuration, Plugin Architecture

---

# TABLE OF CONTENTS

1. Dependency Injection Fundamentals
2. Why Do We Need Dependency Injection?
3. Angular DI Architecture
4. Angular Services
5. Injectable Decorator and `providedIn`
6. Provider Configuration
7. Provider Types – `useClass`, `useValue`, `useFactory`, `useExisting`
8. InjectionToken
9. `inject()` Function
10. Injection Modifiers – `optional`, `self`, `skipSelf`, `host`
11. Hierarchical Dependency Injection
12. Injector Types and Service Scope
13. Component Providers vs View Providers
14. Service Instance Sharing and Lifecycle
15. Provider Dependencies Using `deps`
16. Multi Providers
17. Factory Providers and Dynamic Configuration
18. Existing Provider and Alias Providers
19. Forward References and Circular Dependencies
20. Environment Providers
21. Dependency Injection with HTTP Interceptors
22. Dependency Injection in Functional Guards and Resolvers
23. Configurable Plugin Architecture
24. JSON-Driven Dynamic Plugin Configuration
25. Real-World Use Cases
26. Common DI Mistakes and Best Practices
27. Angular DI vs Other Dependency Injection Approaches
28. Interview Questions and Answers
29. Practical Coding Exercises
30. Final Revision Checklist

---

# 1. Dependency Injection Fundamentals

## 1.1 What is Dependency Injection?

Dependency Injection is a design pattern in which a class receives the objects or services it depends on from an external source instead of creating those dependencies itself.

Angular has a built-in Dependency Injection framework that manages:

- Creating service instances.
- Providing dependencies to components, directives, pipes, and services.
- Managing the lifetime and scope of instances.
- Resolving dependencies through an injector hierarchy.
- Supporting different provider configurations.

### Without Dependency Injection

```typescript
export class EmployeeComponent {

  employeeService = new EmployeeService();

  constructor() {
    // Component creates its own dependency
  }
}
```

Problems:

1. Component is tightly coupled to `EmployeeService`.
2. Difficult to replace the service with a mock implementation.
3. Component controls service creation.
4. Difficult to manage shared instances.
5. Testing becomes harder.

### With Dependency Injection

```typescript
import { Component, inject } from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `<h2>Employee Management</h2>`
})
export class EmployeeComponent {

  private employeeService = inject(EmployeeService);
}
```

Angular resolves and provides the dependency.

Alternatively, constructor injection:

```typescript
export class EmployeeComponent {

  constructor(
    private employeeService: EmployeeService
  ) {}
}
```

Both approaches are supported.

## 1.2 Real-World Example

Consider an Employee Management application.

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
Backend API
```

The component does not need to know:

- How the service is created.
- How HTTP communication is implemented.
- How the service instance is managed.
- Which implementation is provided.

It only depends on the required service abstraction.

---

# 2. Why Do We Need Dependency Injection?

Consider a notification feature.

Initially, the application uses an email notification service.

```typescript
export class EmployeeComponent {

  private notificationService = new EmailNotificationService();

  notify(): void {
    this.notificationService.send('Employee created');
  }
}
```

Later, the business requires SMS notifications.

Without DI, we may need to modify the component.

```typescript
export class EmployeeComponent {

  private notificationService = new SmsNotificationService();
}
```

This violates the Open/Closed Principle because the component needs modification when the implementation changes.

## 2.1 Better Approach Using an Abstraction

Define a contract:

```typescript
export interface NotificationService {
  send(message: string): void;
}
```

Implementations:

```typescript
export class EmailNotificationService
  implements NotificationService {

  send(message: string): void {
    console.log('Email:', message);
  }
}
```

```typescript
export class SmsNotificationService
  implements NotificationService {

  send(message: string): void {
    console.log('SMS:', message);
  }
}
```

Register a provider:

```typescript
providers: [
  {
    provide: NotificationServiceToken,
    useClass: EmailNotificationService
  }
]
```

Inject the abstraction:

```typescript
export class EmployeeComponent {

  private notificationService =
    inject(NotificationServiceToken);

  notify(): void {
    this.notificationService.send('Employee created');
  }
}
```

Now we can replace the implementation without modifying the component.

**Important:** TypeScript interfaces do not exist at runtime. Angular cannot use an interface directly as a DI token. We need an `InjectionToken`, an abstract class, or another runtime token.

---

# 3. Angular DI Architecture

Angular DI mainly involves three concepts:

| Concept | Responsibility |
|---|---|
| Provider | Defines how a dependency should be created or obtained |
| Injector | Stores and resolves providers |
| Dependency | The service, value, configuration, or object required by a class |

Example:

```typescript
@Injectable({
  providedIn: 'root'
})
export class EmployeeService {}
```

Here:

- `EmployeeService` is the dependency.
- `@Injectable()` makes it available for Angular DI metadata.
- `providedIn: 'root'` registers it with the root application injector.
- Angular creates and supplies an instance when requested.

### Simplified DI resolution

```text
Component requests EmployeeService
              |
              v
Angular Injector searches for provider
              |
              v
Provider found?
       /             \
     Yes              No
      |                |
      v                v
Create or return    Continue searching
existing instance   parent injector
      |
      v
Inject dependency
```

If no provider is found in the applicable injector hierarchy, Angular throws a `NullInjectorError` or a related provider-resolution error.

---

# 4. Angular Services

A service is a class generally used to encapsulate reusable business logic, shared state, API communication, or application functionality.

### Example

```typescript
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class EmployeeService {

  getEmployees() {
    return [
      { id: 1, name: 'Naren' },
      { id: 2, name: 'Rahul' }
    ];
  }
}
```

Component:

```typescript
import { Component, inject } from '@angular/core';

@Component({
  selector: 'app-employee-list',
  standalone: true,
  template: `
    @for (employee of employees; track employee.id) {
      <p>{{ employee.name }}</p>
    }
  `
})
export class EmployeeListComponent {

  private employeeService = inject(EmployeeService);

  employees = this.employeeService.getEmployees();
}
```

### What should be placed inside a service?

| Responsibility | Example |
|---|---|
| API communication | Employee API calls |
| Business logic | Salary calculation |
| Shared state | Logged-in user details |
| Authentication | Token management |
| Logging | Application logging |
| Utility functionality | Date and currency formatting |
| Configuration | Application configuration |
| Integration | Payment gateway integration |

Avoid putting unrelated responsibilities into a single large service.

---

# 5. Injectable Decorator and `providedIn`

The `@Injectable()` decorator marks a class as available for Angular dependency injection.

## 5.1 `providedIn: 'root'`

```typescript
@Injectable({
  providedIn: 'root'
})
export class EmployeeService {}
```

- Registers the service with the root application injector.
- Normally provides one instance per root application injector.
- Makes the service available throughout that injector hierarchy.
- Supports tree-shakable service registration.

**Recommended for most application-wide services.**

## 5.2 `providedIn: 'platform'`

```typescript
@Injectable({
  providedIn: 'platform'
})
export class PlatformLoggerService {}
```

This registers the service with Angular's platform injector.

It can be shared by Angular applications bootstrapped on the same platform, subject to their injector configuration.

Use this scope only when sharing across applications on the same Angular platform is intentional.

## 5.3 `providedIn: 'any'`

Historically, this created separate instances in different module injectors, while sharing an instance within a given injector.

**Important:** `providedIn: 'any'` is deprecated in modern Angular. Avoid it in new applications.

Prefer explicit provider registration at the appropriate environment or component scope.

## 5.4 `providedIn: SomeModule`

Older NgModule-based applications could register a service using a module reference:

```typescript
@Injectable({
  providedIn: SomeFeatureModule
})
export class EmployeeService {}
```

This is generally not the preferred approach for new standalone Angular applications.

Use explicit environment or module provider configuration where appropriate.

## 5.5 No `providedIn`

```typescript
@Injectable()
export class EmployeeService {}
```

In this case, the service must be registered in a provider configuration.

For example:

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  providers: [EmployeeService],
  template: `<h2>Employees</h2>`
})
export class EmployeeComponent {}
```

### Comparison

| Registration | Scope | Typical use |
|---|---|---|
| `providedIn: 'root'` | Root application injector | Shared application service |
| `providedIn: 'platform'` | Platform injector | Cross-application platform service |
| `providedIn: 'any'` | Deprecated | Avoid in new code |
| `providedIn: SomeModule` | Module-related injector scope | Legacy module applications |
| `providers: []` on component | Component element injector | Component-specific service instance |
| `providers: []` on route | Route environment injector | Route-scoped dependency |
| `providers: []` in application configuration | Application environment injector | Application-wide registration |

---

# 6. Provider Configuration

A provider tells Angular how to supply a dependency.

The general provider structure is:

```typescript
{
  provide: TOKEN,
  useClass: SomeService
}
```

Here:

- `provide` identifies the token.
- `useClass` defines the implementation.

Angular supports several provider strategies.

| Provider type | Purpose |
|---|---|
| `useClass` | Create an instance using a class |
| `useValue` | Supply an existing value or object |
| `useFactory` | Create a value using a factory function |
| `useExisting` | Alias another provider |
| `multi: true` | Register multiple values for one token |

We will examine each with practical examples.

---

# 7. Provider Types

## 7.1 `useClass` – Class Provider

Use `useClass` when you want Angular to instantiate a particular class for a token.

### Example 1: Basic class provider

```typescript
export abstract class NotificationService {
  abstract send(message: string): void;
}
```

```typescript
@Injectable()
export class EmailNotificationService
  extends NotificationService {

  send(message: string): void {
    console.log('Email:', message);
  }
}
```

Provider:

```typescript
providers: [
  {
    provide: NotificationService,
    useClass: EmailNotificationService
  }
]
```

Injection:

```typescript
export class EmployeeComponent {

  private notificationService =
    inject(NotificationService);

  notify(): void {
    this.notificationService.send('Employee created');
  }
}
```

Angular creates an `EmailNotificationService` instance when the token is requested.

### Example 2: Conditional implementation

```typescript
@Injectable()
export class ProductionLoggerService {
  log(message: string): void {
    console.log('Production:', message);
  }
}
```

```typescript
@Injectable()
export class DevelopmentLoggerService {
  log(message: string): void {
    console.log('Development:', message);
  }
}
```

```typescript
providers: [
  {
    provide: LoggerService,
    useClass: environment.production
      ? ProductionLoggerService
      : DevelopmentLoggerService
  }
]
```

### Example 3: Class provider shorthand

```typescript
providers: [
  EmployeeService
]
```

This is shorthand for:

```typescript
providers: [
  {
    provide: EmployeeService,
    useClass: EmployeeService
  }
]
```

**Interview point:** `useClass` is useful when multiple implementations share the same abstraction and the implementation should be selected through DI configuration.

---

## 7.2 `useValue` – Value Provider

Use `useValue` when you want to provide an existing object, constant, configuration, or primitive value.

### Example 1: Application configuration

```typescript
export const APP_CONFIG = {
  apiUrl: 'https://api.example.com',
  appName: 'Employee Portal',
  production: false
};
```

Provider:

```typescript
providers: [
  {
    provide: 'APP_CONFIG',
    useValue: APP_CONFIG
  }
]
```

Injection:

```typescript
export class EmployeeService {

  private config = inject('APP_CONFIG' as any);
}
```

The above string-token example is not type-safe. Prefer `InjectionToken`, as shown in the next section.

### Example 2: Configuration using InjectionToken

```typescript
import { InjectionToken } from '@angular/core';

export interface AppConfig {
  apiUrl: string;
  appName: string;
  production: boolean;
}

export const APP_CONFIG =
  new InjectionToken<AppConfig>('APP_CONFIG');
```

Provider:

```typescript
providers: [
  {
    provide: APP_CONFIG,
    useValue: {
      apiUrl: 'https://api.example.com',
      appName: 'Employee Portal',
      production: false
    }
  }
]
```

Injection:

```typescript
export class EmployeeService {

  private config = inject(APP_CONFIG);

  getApiUrl(): string {
    return this.config.apiUrl;
  }
}
```

### Example 3: Feature flags

```typescript
export interface FeatureFlags {
  enableNewDashboard: boolean;
  enableReports: boolean;
  enableExport: boolean;
}

export const FEATURE_FLAGS =
  new InjectionToken<FeatureFlags>('FEATURE_FLAGS');
```

Provider:

```typescript
{
  provide: FEATURE_FLAGS,
  useValue: {
    enableNewDashboard: true,
    enableReports: true,
    enableExport: false
  }
}
```

Injection:

```typescript
export class DashboardComponent {

  private flags = inject(FEATURE_FLAGS);

  showReports = this.flags.enableReports;
}
```

### Example 4: Providing a mock service

```typescript
providers: [
  {
    provide: EmployeeService,
    useValue: {
      getEmployees: () => [
        { id: 1, name: 'Mock Employee' }
      ]
    }
  }
]
```

Useful in unit tests and development environments.

**Interview point:** `useValue` does not ask Angular to instantiate a class. It supplies the configured value.

---

## 7.3 `useFactory` – Factory Provider

Use `useFactory` when the dependency must be created using custom logic.

The factory function returns the dependency value.

### Example 1: Simple factory

```typescript
export function createAppTitle(): string {
  return 'Employee Management Portal';
}
```

Provider:

```typescript
providers: [
  {
    provide: APP_TITLE,
    useFactory: createAppTitle
  }
]
```

Injection:

```typescript
export class HeaderComponent {

  title = inject(APP_TITLE);
}
```

### Example 2: Factory with dependencies

```typescript
export const API_URL =
  new InjectionToken<string>('API_URL');
```

```typescript
export function createEmployeeApiUrl(
  apiUrl: string
): string {
  return `${apiUrl}/employees`;
}
```

Provider:

```typescript
providers: [
  {
    provide: API_URL,
    useValue: 'https://api.example.com'
  },
  {
    provide: EMPLOYEE_API_URL,
    useFactory: createEmployeeApiUrl,
    deps: [API_URL]
  }
]
```

Injection:

```typescript
export class EmployeeService {

  private employeeApiUrl = inject(EMPLOYEE_API_URL);
}
```

Angular resolves `API_URL` and passes it into the factory.

### Example 3: Environment-based service creation

```typescript
export function loggerFactory(
  config: AppConfig
): LoggerService {

  return config.production
    ? new ProductionLoggerService()
    : new DevelopmentLoggerService();
}
```

Provider:

```typescript
providers: [
  {
    provide: APP_CONFIG,
    useValue: {
      apiUrl: 'https://api.example.com',
      appName: 'Employee Portal',
      production: true
    }
  },
  {
    provide: LoggerService,
    useFactory: loggerFactory,
    deps: [APP_CONFIG]
  }
]
```

### Example 4: Feature-based factory

```typescript
export function paymentGatewayFactory(
  config: PaymentConfig
): PaymentGateway {

  switch (config.provider) {
    case 'stripe':
      return new StripePaymentGateway();

    case 'razorpay':
      return new RazorpayPaymentGateway();

    default:
      throw new Error('Unsupported payment provider');
  }
}
```

Provider:

```typescript
{
  provide: PAYMENT_GATEWAY,
  useFactory: paymentGatewayFactory,
  deps: [PAYMENT_CONFIG]
}
```

**Important:** When using `new` inside a factory, Angular does not automatically inject the constructor dependencies of the manually created object. If those implementations have their own dependencies, inject them into the factory and pass them to the constructor, or use a suitable `useClass` provider.

### When should we use `useFactory`?

- Environment-specific service selection.
- Runtime configuration.
- Creating objects from other dependencies.
- Feature-based implementation selection.
- Configuring third-party libraries.
- Initializing service instances using application configuration.

---

## 7.4 `useExisting` – Alias Provider

`useExisting` maps one injection token to another existing provider.

It does not create a separate instance.

### Example 1: Basic alias

```typescript
@Injectable({
  providedIn: 'root'
})
export class EmployeeService {

  getEmployees(): string[] {
    return ['Naren', 'Rahul'];
  }
}
```

Provider:

```typescript
providers: [
  {
    provide: EMPLOYEE_DATA_SERVICE,
    useExisting: EmployeeService
  }
]
```

Now both tokens resolve to the same instance, assuming they resolve through the same injector.

```typescript
export class EmployeeComponent {

  employeeService = inject(EmployeeService);

  dataService = inject(EMPLOYEE_DATA_SERVICE);
}
```

Conceptually:

```text
EmployeeService Token --------\
                               \
                                Same Instance
                               /
EMPLOYEE_DATA_SERVICE --------/
```

### Example 2: `useClass` vs `useExisting`

Consider:

```typescript
providers: [
  EmployeeService,
  {
    provide: EMPLOYEE_DATA_SERVICE,
    useClass: EmployeeService
  }
]
```

This can create two separate service instances because there are two independent class providers.

Instead:

```typescript
providers: [
  EmployeeService,
  {
    provide: EMPLOYEE_DATA_SERVICE,
    useExisting: EmployeeService
  }
]
```

Both tokens refer to the same instance.

### Comparison

| Feature | `useClass` | `useExisting` |
|---|---|---|
| Creates instance | Yes, when requested | No separate instance |
| Purpose | Select implementation | Create alias |
| Can share an instance | Only when configured through the same token | Yes, aliases an existing token |
| Common use case | Interface implementation | Backward compatibility, aliases |

**Interview point:** `useExisting` is particularly useful when migrating an old service token to a new service token without creating duplicate instances.

---

# 8. InjectionToken

## 8.1 What is InjectionToken?

Angular uses runtime tokens to identify dependencies.

A class can itself be used as a token:

```typescript
inject(EmployeeService);
```

However, TypeScript interfaces disappear during compilation.

For example:

```typescript
interface AppConfig {
  apiUrl: string;
}
```

This cannot be used directly:

```typescript
// Invalid: interfaces do not exist at runtime
inject(AppConfig);
```

Use `InjectionToken` instead.

```typescript
import { InjectionToken } from '@angular/core';

export const APP_CONFIG =
  new InjectionToken<AppConfig>('APP_CONFIG');
```

## 8.2 Basic InjectionToken Example

```typescript
export interface AppConfig {
  apiUrl: string;
  timeout: number;
}

export const APP_CONFIG =
  new InjectionToken<AppConfig>('APP_CONFIG');
```

Provider:

```typescript
providers: [
  {
    provide: APP_CONFIG,
    useValue: {
      apiUrl: 'https://api.example.com',
      timeout: 5000
    }
  }
]
```

Injection:

```typescript
export class EmployeeService {

  private config = inject(APP_CONFIG);

  getApiUrl(): string {
    return this.config.apiUrl;
  }
}
```

## 8.3 InjectionToken with a Factory

An `InjectionToken` can define a factory and a provided-in scope.

```typescript
export const APP_VERSION =
  new InjectionToken<string>('APP_VERSION', {
    providedIn: 'root',
    factory: () => '1.0.0'
  });
```

Injection:

```typescript
export class HeaderComponent {

  version = inject(APP_VERSION);
}
```

No separate provider registration is necessary.

## 8.4 InjectionToken for Arrays

```typescript
export const SUPPORTED_LANGUAGES =
  new InjectionToken<string[]>('SUPPORTED_LANGUAGES');
```

Provider:

```typescript
{
  provide: SUPPORTED_LANGUAGES,
  useValue: ['en', 'te', 'hi']
}
```

Injection:

```typescript
languages = inject(SUPPORTED_LANGUAGES);
```

## 8.5 InjectionToken for Functions

```typescript
export type LoggerFunction =
  (message: string) => void;

export const LOGGER_FUNCTION =
  new InjectionToken<LoggerFunction>('LOGGER_FUNCTION');
```

Provider:

```typescript
{
  provide: LOGGER_FUNCTION,
  useValue: (message: string) => {
    console.log('[APP LOG]', message);
  }
}
```

Injection:

```typescript
export class EmployeeService {

  private logger = inject(LOGGER_FUNCTION);

  saveEmployee(): void {
    this.logger('Employee saved');
  }
}
```

## 8.6 InjectionToken for Third-Party Configuration

```typescript
export interface PaymentConfig {
  provider: 'stripe' | 'razorpay';
  currency: string;
  enableLogging: boolean;
}

export const PAYMENT_CONFIG =
  new InjectionToken<PaymentConfig>('PAYMENT_CONFIG');
```

Provider:

```typescript
{
  provide: PAYMENT_CONFIG,
  useValue: {
    provider: 'razorpay',
    currency: 'INR',
    enableLogging: true
  }
}
```

**Important:** Two `InjectionToken` objects with the same description are not the same token. Angular identifies tokens by object identity, not by their description string.

---

# 9. `inject()` Function

Angular provides the `inject()` function to retrieve dependencies without constructor parameters.

## 9.1 Constructor Injection

```typescript
@Injectable({
  providedIn: 'root'
})
export class EmployeeService {}

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `Employee`
})
export class EmployeeComponent {

  constructor(
    private employeeService: EmployeeService
  ) {}
}
```

## 9.2 Property Injection Using `inject()`

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  template: `Employee`
})
export class EmployeeComponent {

  private employeeService = inject(EmployeeService);
}
```

## 9.3 Inject Multiple Dependencies

```typescript
export class EmployeeComponent {

  private employeeService = inject(EmployeeService);
  private router = inject(Router);
  private logger = inject(LoggerService);
}
```

## 9.4 Using `inject()` Inside a Service

```typescript
@Injectable({
  providedIn: 'root'
})
export class EmployeeService {

  private http = inject(HttpClient);

  getEmployees() {
    return this.http.get('/api/employees');
  }
}
```

## 9.5 Using `inject()` in a Factory

```typescript
export const EMPLOYEE_API_URL =
  new InjectionToken<string>('EMPLOYEE_API_URL', {
    providedIn: 'root',
    factory: () => {
      const config = inject(APP_CONFIG);
      return `${config.apiUrl}/employees`;
    }
  });
```

## 9.6 Where Can `inject()` Be Used?

Generally, `inject()` is available within an Angular injection context, such as:

- Constructor parameter default expressions.
- Class field initializers.
- Provider factory functions.
- `InjectionToken` factory functions.
- Functions executed through `runInInjectionContext()`.
- Functional route guards and resolvers.

It cannot be called arbitrarily from an ordinary method after construction.

Incorrect:

```typescript
export class EmployeeComponent {

  loadEmployees(): void {
    // Invalid injection context
    const service = inject(EmployeeService);
  }
}
```

Correct:

```typescript
export class EmployeeComponent {

  private employeeService = inject(EmployeeService);

  loadEmployees(): void {
    this.employeeService.getEmployees();
  }
}
```

### Constructor Injection vs `inject()`

| Feature | Constructor injection | `inject()` |
|---|---|---|
| Injection location | Constructor parameters | Injection context |
| Readability | Explicit dependencies in constructor | Convenient property initialization |
| Functional guards | Not applicable in the same way | Supported |
| Factory providers | Dependencies via `deps` | Can be used in factory context |
| Testing | Constructor dependencies can be passed manually | Angular injection context generally needed |
| Common usage | Traditional Angular services and components | Modern Angular code |

Both are valid. Follow consistent conventions within a project.

---

# 10. Injection Modifiers

Angular provides modifiers that control how dependencies are resolved.

The main modifiers are:

- `optional`
- `self`
- `skipSelf`
- `host`

## 10.1 `@Optional()`

A dependency is optional. If Angular cannot find a provider in the applicable hierarchy, it returns `null` instead of throwing a missing-provider error.

Constructor injection:

```typescript
constructor(
  @Optional() private logger: LoggerService | null
) {}
```

With `inject()`:

```typescript
private logger = inject(LoggerService, {
  optional: true
});
```

Example:

```typescript
export class EmployeeComponent {

  private logger = inject(LoggerService, {
    optional: true
  });

  save(): void {
    this.logger?.log('Employee saved');
  }
}
```

Use case: A logging or analytics service that is not mandatory for every feature.

## 10.2 `@Self()`

Search only in the current injector.

```typescript
constructor(
  @Self() private employeeService: EmployeeService
) {}
```

With `inject()`:

```typescript
private employeeService = inject(EmployeeService, {
  self: true
});
```

If the provider is not registered in the current injector, Angular cannot resolve it from a parent injector.

Use case: Require a service to be locally provided by a component or directive.

## 10.3 `@SkipSelf()`

Skip the current injector and begin searching in the parent injector.

```typescript
constructor(
  @SkipSelf() private employeeService: EmployeeService
) {}
```

With `inject()`:

```typescript
private employeeService = inject(EmployeeService, {
  skipSelf: true
});
```

Use case: Access a parent-level service rather than a component-level override.

## 10.4 `@Host()`

Restricts the injector search to the host boundary, in combination with the other resolution rules.

```typescript
constructor(
  @Host() private employeeService: EmployeeService
) {}
```

With `inject()`:

```typescript
private employeeService = inject(EmployeeService, {
  host: true
});
```

This is especially relevant in component and directive injection scenarios involving host boundaries.

## 10.5 Modifier Comparison

| Modifier | Behavior |
|---|---|
| `@Optional()` | Returns `null` if no provider is found |
| `@Self()` | Searches only the current injector |
| `@SkipSelf()` | Starts searching from the parent injector |
| `@Host()` | Limits lookup at the host boundary |

### Combining Modifiers

```typescript
private logger = inject(LoggerService, {
  optional: true,
  skipSelf: true
});
```

This means:

1. Skip the current injector.
2. Search the parent hierarchy.
3. Return `null` if no matching provider is found.

**Interview point:** These modifiers control where Angular searches for a dependency; they do not change the implementation registered for that token.

---

# 11. Hierarchical Dependency Injection

Angular uses a hierarchical injector system.

This means a component can receive a dependency from:

1. Its own injector.
2. A parent component injector.
3. A higher-level injector.
4. The application environment injector.

If a provider exists at multiple levels, Angular generally uses the nearest matching provider.

## 11.1 Example: Root Service

```typescript
@Injectable({
  providedIn: 'root'
})
export class EmployeeService {

  getEmployees(): string[] {
    return ['Naren', 'Rahul'];
  }
}
```

Both components inject the same root-level service instance, provided they resolve it through the same root injector and no nearer provider overrides it.

```typescript
@Component({
  selector: 'app-employee-list',
  standalone: true,
  template: `Employee List`
})
export class EmployeeListComponent {

  employeeService = inject(EmployeeService);
}
```

```typescript
@Component({
  selector: 'app-employee-details',
  standalone: true,
  template: `Employee Details`
})
export class EmployeeDetailsComponent {

  employeeService = inject(EmployeeService);
}
```

## 11.2 Example: Component-Level Provider

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  providers: [EmployeeService],
  template: `Employee Component`
})
export class EmployeeComponent {

  employeeService = inject(EmployeeService);
}
```

This creates a component-scoped instance.

If a child component injects the same service and does not provide its own instance, it can receive the parent's component-scoped instance.

## 11.3 Provider Override Example

```typescript
@Injectable({
  providedIn: 'root'
})
export class LoggerService {

  log(message: string): void {
    console.log('Root Logger:', message);
  }
}
```

Child implementation:

```typescript
@Injectable()
export class DebugLoggerService {

  log(message: string): void {
    console.log('Debug Logger:', message);
  }
}
```

Parent:

```typescript
@Component({
  selector: 'app-parent',
  standalone: true,
  providers: [
    {
      provide: LoggerService,
      useClass: DebugLoggerService
    }
  ],
  template: `
    <app-child></app-child>
  `
})
export class ParentComponent {

  logger = inject(LoggerService);

  constructor() {
    this.logger.log('Parent');
  }
}
```

Child:

```typescript
@Component({
  selector: 'app-child',
  standalone: true,
  template: `Child`
})
export class ChildComponent {

  logger = inject(LoggerService);

  constructor() {
    this.logger.log('Child');
  }
}
```

Both parent and child receive the `DebugLoggerService` implementation from the nearest applicable provider.

---

# 12. Injector Types and Service Scope

Angular's modern DI system includes two important injector hierarchies:

1. Environment injector hierarchy.
2. Element injector hierarchy.

## 12.1 Environment Injector

Environment injectors are used outside the component/directive element tree.

Examples include:

- Root application providers.
- Route-level providers.
- Environment providers.

Typical registrations:

```typescript
bootstrapApplication(AppComponent, {
  providers: [
    EmployeeService
  ]
});
```

Route-level example:

```typescript
export const routes: Routes = [
  {
    path: 'employees',
    component: EmployeeComponent,
    providers: [
      EmployeeService
    ]
  }
];
```

## 12.2 Element Injector

Angular creates element injectors for component and directive instances.

Component-level provider:

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  providers: [EmployeeService],
  template: `Employee`
})
export class EmployeeComponent {}
```

This provider is associated with the component's element injector.

## 12.3 Service Scope Comparison

| Registration location | Scope | Instance behavior |
|---|---|---|
| `providedIn: 'root'` | Application root | One per root injector |
| Application `providers` | Application environment | One per relevant environment injector |
| Route `providers` | Route environment | Scoped to that route environment |
| Component `providers` | Component element injector | New instance per component instance |
| Component `viewProviders` | Component view-provider scope | New instance per component instance, with restricted visibility |
| Directive `providers` | Directive's element injector | Available through its element injector hierarchy |

### Important: A Root Service Is Not Necessarily a Global Singleton Across Everything

A service registered in the root injector is shared within that root injector.

However:

- A second Angular application can have a different root injector.
- A child injector can provide another instance of the same token.
- A component-level provider can override the root provider for that component subtree.

---

# 13. Component Providers vs View Providers

Angular supports two component-level provider properties:

- `providers`
- `viewProviders`

They differ in visibility to projected content.

## 13.1 `providers`

```typescript
@Component({
  selector: 'app-parent',
  standalone: true,
  providers: [EmployeeService],
  template: `
    <ng-content></ng-content>
  `
})
export class ParentComponent {}
```

The provider is available to the component and eligible descendants, including projected content under the applicable element-injector lookup rules.

## 13.2 `viewProviders`

```typescript
@Component({
  selector: 'app-parent',
  standalone: true,
  viewProviders: [EmployeeService],
  template: `
    <ng-content></ng-content>
  `
})
export class ParentComponent {}
```

The provider is available to the component's own view and its view children, but is not visible to projected content in the same way.

## 13.3 Comparison

| Feature | `providers` | `viewProviders` |
|---|---|---|
| Component itself | Yes | Yes |
| Component view children | Yes | Yes |
| Projected content | Can be visible | Not visible through this provider |
| Typical use | Shared component subtree dependency | Internal view-only dependency |

### Practical Use Case

Suppose a reusable form-field component has an internal form-control helper service.

You want the service available to its internal view children, but not to externally projected content.

Use `viewProviders`.

```typescript
@Component({
  selector: 'app-form-field',
  standalone: true,
  viewProviders: [FormFieldInternalService],
  template: `
    <label>
      <ng-content select="[label]"></ng-content>
    </label>

    <ng-content></ng-content>
  `
})
export class FormFieldComponent {}
```

---

# 14. Service Instance Sharing and Lifecycle

A common interview question is:

**If a service is provided in root and also in a component, how many instances are created?**

Consider:

```typescript
@Injectable({
  providedIn: 'root'
})
export class EmployeeService {

  constructor() {
    console.log('EmployeeService created');
  }
}
```

Component:

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  providers: [EmployeeService],
  template: `Employee`
})
export class EmployeeComponent {

  employeeService = inject(EmployeeService);
}
```

The component gets its own component-scoped instance, not the root instance.

The root instance is created only if something resolves the root provider.

### Instance Scenarios

| Scenario | Result |
|---|---|
| Two components inject root service | Same root instance |
| Two instances of a component provide the service locally | Separate local instances |
| Parent provides service, child does not | Child can receive parent instance |
| Parent and child both provide service | Child gets its own instance |
| Component overrides root service | Component subtree resolves local implementation |
| Two Angular applications each have root providers | Separate root instances |

### Service Lifecycle

A service instance is normally destroyed when its owning injector is destroyed.

You can implement `OnDestroy`:

```typescript
@Injectable()
export class EmployeeService implements OnDestroy {

  constructor() {
    console.log('Service created');
  }

  ngOnDestroy(): void {
    console.log('Service destroyed');
  }
}
```

For a root-provided service, destruction generally happens when its application/root injector is destroyed.

For a component-provided service, destruction happens when its owning component injector is destroyed.

---

# 15. Provider Dependencies Using `deps`

The `deps` property specifies the dependencies passed to a factory provider.

Example:

```typescript
export function employeeServiceFactory(
  http: HttpClient,
  config: AppConfig
): EmployeeApiService {

  return new EmployeeApiService(
    http,
    config.apiUrl
  );
}
```

Provider:

```typescript
providers: [
  {
    provide: EmployeeApiService,
    useFactory: employeeServiceFactory,
    deps: [HttpClient, APP_CONFIG]
  }
]
```

Angular resolves the dependencies and passes them to the factory in the same order.

### `deps` vs `inject()`

| `deps` | `inject()` |
|---|---|
| Declares factory dependencies in provider configuration | Resolves dependencies from an injection context |
| Useful for explicit factory dependency declarations | Useful in functional factories |
| Dependencies are passed as function arguments | Dependencies are retrieved directly |

Both approaches are valid.

---

# 16. Multi Providers

Multi providers allow multiple providers to contribute values to the same injection token.

Use `multi: true`.

## 16.1 Basic Example

```typescript
export const APP_INITIALIZERS =
  new InjectionToken<Function[]>('APP_INITIALIZERS');
```

Providers:

```typescript
providers: [
  {
    provide: APP_INITIALIZERS,
    useValue: () => console.log('Initialize authentication'),
    multi: true
  },
  {
    provide: APP_INITIALIZERS,
    useValue: () => console.log('Initialize analytics'),
    multi: true
  }
]
```

Injection:

```typescript
export class AppComponent {

  initializers = inject(APP_INITIALIZERS);

  constructor() {
    this.initializers.forEach(initializer => initializer());
  }
}
```

This example demonstrates aggregation; it does not automatically integrate these functions into Angular's application initialization lifecycle.

## 16.2 Real-World Example: Plugin Registry

```typescript
export interface AppPlugin {
  name: string;
  initialize(): void;
}

export const APP_PLUGINS =
  new InjectionToken<AppPlugin[]>('APP_PLUGINS');
```

Implementations:

```typescript
@Injectable()
export class AnalyticsPlugin implements AppPlugin {

  name = 'Analytics';

  initialize(): void {
    console.log('Analytics initialized');
  }
}
```

```typescript
@Injectable()
export class LoggingPlugin implements AppPlugin {

  name = 'Logging';

  initialize(): void {
    console.log('Logging initialized');
  }
}
```

Providers:

```typescript
providers: [
  {
    provide: APP_PLUGINS,
    useClass: AnalyticsPlugin,
    multi: true
  },
  {
    provide: APP_PLUGINS,
    useClass: LoggingPlugin,
    multi: true
  }
]
```

Consumer:

```typescript
export class AppComponent {

  plugins = inject(APP_PLUGINS);

  constructor() {
    this.plugins.forEach(plugin => plugin.initialize());
  }
}
```

The consumer receives an array of registered plugin instances.

### Important Multi-Provider Rules

1. Every contribution to the same multi-provider token should use `multi: true`.
2. Angular aggregates the registered contributions.
3. Mixing regular and multi providers for the same token in one injector is invalid and can result in a provider configuration error.
4. Multi providers are useful for extensible architectures.

---

# 17. Factory Providers and Dynamic Configuration

One of the most useful real-world DI patterns is choosing an implementation based on application configuration.

## 17.1 Example: Payment Gateway

Define an abstraction:

```typescript
export abstract class PaymentGateway {

  abstract pay(amount: number): void;
}
```

Implementations:

```typescript
@Injectable()
export class RazorpayGateway extends PaymentGateway {

  pay(amount: number): void {
    console.log('Razorpay payment:', amount);
  }
}
```

```typescript
@Injectable()
export class StripeGateway extends PaymentGateway {

  pay(amount: number): void {
    console.log('Stripe payment:', amount);
  }
}
```

Configuration:

```typescript
export interface PaymentConfig {
  provider: 'razorpay' | 'stripe';
}

export const PAYMENT_CONFIG =
  new InjectionToken<PaymentConfig>('PAYMENT_CONFIG');
```

Factory:

```typescript
export function paymentGatewayFactory(
  config: PaymentConfig
): PaymentGateway {

  if (config.provider === 'razorpay') {
    return new RazorpayGateway();
  }

  return new StripeGateway();
}
```

Provider:

```typescript
providers: [
  {
    provide: PAYMENT_CONFIG,
    useValue: {
      provider: 'razorpay'
    }
  },
  {
    provide: PaymentGateway,
    useFactory: paymentGatewayFactory,
    deps: [PAYMENT_CONFIG]
  }
]
```

Consumer:

```typescript
export class CheckoutComponent {

  private paymentGateway = inject(PaymentGateway);

  checkout(): void {
    this.paymentGateway.pay(5000);
  }
}
```

### Important Improvement

If the gateway implementations have injected dependencies, avoid constructing them manually with `new`.

Instead, inject the implementation instances into the factory:

```typescript
export function paymentGatewayFactory(
  config: PaymentConfig,
  razorpay: RazorpayGateway,
  stripe: StripeGateway
): PaymentGateway {

  return config.provider === 'razorpay'
    ? razorpay
    : stripe;
}
```

Provider:

```typescript
providers: [
  RazorpayGateway,
  StripeGateway,
  {
    provide: PaymentGateway,
    useFactory: paymentGatewayFactory,
    deps: [
      PAYMENT_CONFIG,
      RazorpayGateway,
      StripeGateway
    ]
  }
]
```

This preserves Angular's ability to resolve the dependencies of both gateway services.

---

# 18. Existing Provider and Alias Providers

A common migration scenario:

Initially:

```typescript
@Injectable({
  providedIn: 'root'
})
export class OldEmployeeService {

  getEmployees() {
    return [];
  }
}
```

Later, the team introduces:

```typescript
@Injectable({
  providedIn: 'root'
})
export class EmployeeApiService {

  getEmployees() {
    return [];
  }
}
```

Some old components still depend on `OldEmployeeService`.

You can maintain an alias:

```typescript
providers: [
  EmployeeApiService,
  {
    provide: OldEmployeeService,
    useExisting: EmployeeApiService
  }
]
```

Now both tokens can resolve to the same instance.

This is useful for:

- Service migration.
- Backward compatibility.
- Multiple tokens for one implementation.
- Abstract service contracts.
- Shared implementation across features.

---

# 19. Forward References and Circular Dependencies

## 19.1 What is `forwardRef()`?

Sometimes a token or class reference is needed before the declaration is available.

Angular provides `forwardRef()` to defer resolving that reference.

Example:

```typescript
import { forwardRef, Inject } from '@angular/core';

@Component({
  selector: 'app-parent',
  standalone: true,
  template: `Parent`
})
export class ParentComponent {

  constructor(
    @Inject(forwardRef(() => ChildComponent))
    private child: ChildComponent
  ) {}
}
```

This example demonstrates deferred reference resolution, but it does not automatically create a child component or guarantee that a child instance exists. Use a view query to access a child in the component's own template.

A common use case is referencing a class declared later in a file or resolving certain circular declaration references.

## 19.2 Circular Dependency

Consider:

```typescript
@Injectable({
  providedIn: 'root'
})
export class EmployeeService {

  constructor(
    private departmentService: DepartmentService
  ) {}
}
```

```typescript
@Injectable({
  providedIn: 'root'
})
export class DepartmentService {

  constructor(
    private employeeService: EmployeeService
  ) {}
}
```

This creates a circular dependency.

```text
EmployeeService
      |
      v
DepartmentService
      |
      v
EmployeeService
```

Angular may throw a circular dependency error.

### How to Solve Circular Dependencies

**Option 1: Extract common logic**

```typescript
@Injectable({
  providedIn: 'root'
})
export class EmployeeDepartmentService {}
```

Both services depend on the common service instead of depending on each other.

**Option 2: Introduce an abstraction**

Use an interface represented by an `InjectionToken` to reduce direct coupling.

**Option 3: Use an event-based communication mechanism**

Use a shared state service, RxJS subject, or another event-driven design where appropriate.

**Interview point:** `forwardRef()` solves deferred reference problems. It is not a general solution for circular runtime service dependencies.

---

# 20. Environment Providers

Environment providers allow registration of providers at an application or route environment level.

## 20.1 Application-Level Providers

Angular standalone applications commonly use `bootstrapApplication()` and `ApplicationConfig`.

`app.config.ts`:

```typescript
import {
  ApplicationConfig
} from '@angular/core';

export const appConfig: ApplicationConfig = {
  providers: [
    EmployeeService,
    LoggerService
  ]
};
```

`main.ts`:

```typescript
import { bootstrapApplication } from '@angular/platform-browser';

bootstrapApplication(AppComponent, appConfig)
  .catch(error => console.error(error));
```

## 20.2 Route-Level Providers

```typescript
import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: 'employees',
    component: EmployeeComponent,
    providers: [
      EmployeeService,
      EmployeePermissionService
    ]
  }
];
```

These providers are available in the route's environment injector and applicable descendants.

Use cases:

- Feature-specific services.
- Route-level configuration.
- Feature-specific caching.
- Feature-specific permission logic.
- Isolated state for a route subtree.

## 20.3 `EnvironmentProviders`

Some provider configuration functions return `EnvironmentProviders`, which are intended for environment-level registration.

Example:

```typescript
export const appConfig: ApplicationConfig = {
  providers: [
    provideHttpClient()
  ]
};
```

Do not place environment-only providers in component-level `providers`.

---

# 21. Dependency Injection with HTTP Interceptors

HTTP interceptors are a practical example of DI-based extensibility.

They can be used for:

- Adding authorization tokens.
- Logging HTTP requests.
- Handling errors.
- Adding common headers.
- Measuring request duration.

## 21.1 Functional Interceptor

```typescript
import {
  HttpInterceptorFn
} from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn =
  (request, next) => {

    const tokenService = inject(AuthService);

    const token = tokenService.getToken();

    const authRequest = request.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`
      }
    });

    return next(authRequest);
  };
```

Register:

```typescript
import { provideHttpClient, withInterceptors } from '@angular/common/http';

export const appConfig: ApplicationConfig = {
  providers: [
    provideHttpClient(
      withInterceptors([authInterceptor])
    )
  ]
};
```

## 21.2 Multiple Functional Interceptors

```typescript
export const appConfig: ApplicationConfig = {
  providers: [
    provideHttpClient(
      withInterceptors([
        authInterceptor,
        loggingInterceptor,
        errorInterceptor
      ])
    )
  ]
};
```

The order in the interceptor chain matters.

## 21.3 Class-Based Interceptor

```typescript
@Injectable()
export class LoggingInterceptor implements HttpInterceptor {

  intercept(
    request: HttpRequest<unknown>,
    next: HttpHandler
  ): Observable<HttpEvent<unknown>> {

    console.log('Request:', request.url);

    return next.handle(request);
  }
}
```

Register with:

```typescript
provideHttpClient(
  withInterceptorsFromDi()
)
```

And:

```typescript
{
  provide: HTTP_INTERCEPTORS,
  useClass: LoggingInterceptor,
  multi: true
}
```

**Interview point:** Functional interceptors are the recommended approach for many modern standalone applications. Class-based interceptors remain supported, particularly in existing applications.

---

# 22. Dependency Injection in Functional Guards and Resolvers

Modern Angular supports functional route guards and resolvers.

## 22.1 Functional Guard

```typescript
import {
  CanActivateFn,
  Router
} from '@angular/router';

export const authGuard: CanActivateFn = () => {

  const authService = inject(AuthService);
  const router = inject(Router);

  if (authService.isLoggedIn()) {
    return true;
  }

  return router.createUrlTree(['/login']);
};
```

Route:

```typescript
export const routes: Routes = [
  {
    path: 'employees',
    component: EmployeeComponent,
    canActivate: [authGuard]
  }
];
```

## 22.2 Functional Resolver

```typescript
import {
  ResolveFn
} from '@angular/router';

export const employeeResolver: ResolveFn<Employee[]> = () => {

  const employeeService = inject(EmployeeService);

  return employeeService.getEmployees();
};
```

Route:

```typescript
export const routes: Routes = [
  {
    path: 'employees',
    component: EmployeeComponent,
    resolve: {
      employees: employeeResolver
    }
  }
];
```

The route can access resolved data through `ActivatedRoute`.

---

# 23. Configurable Plugin Architecture Using DI

This is an important advanced topic for senior-level Angular interviews.

Imagine an application that supports multiple independent plugins:

- Analytics plugin.
- Logging plugin.
- Notification plugin.
- Export plugin.
- Payment plugin.
- Reporting plugin.

The core application should not directly depend on every plugin implementation.

Instead, use:

- A common plugin contract.
- `InjectionToken`.
- Multi providers.
- Runtime configuration.
- A plugin registry.

## 23.1 Define the Plugin Contract

```typescript
export interface AppPlugin {

  id: string;

  initialize(): void;

  execute?(): void;
}
```

## 23.2 Define the Injection Token

```typescript
export const APP_PLUGINS =
  new InjectionToken<AppPlugin[]>('APP_PLUGINS');
```

## 23.3 Create Plugin Implementations

Analytics plugin:

```typescript
@Injectable()
export class AnalyticsPlugin implements AppPlugin {

  id = 'analytics';

  initialize(): void {
    console.log('Analytics plugin initialized');
  }

  execute(): void {
    console.log('Tracking application analytics');
  }
}
```

Logging plugin:

```typescript
@Injectable()
export class LoggingPlugin implements AppPlugin {

  id = 'logging';

  initialize(): void {
    console.log('Logging plugin initialized');
  }

  execute(): void {
    console.log('Application logging started');
  }
}
```

Export plugin:

```typescript
@Injectable()
export class ExportPlugin implements AppPlugin {

  id = 'export';

  initialize(): void {
    console.log('Export plugin initialized');
  }

  execute(): void {
    console.log('Export functionality executed');
  }
}
```

## 23.4 Register Plugins Using Multi Providers

```typescript
export const appConfig: ApplicationConfig = {
  providers: [
    {
      provide: APP_PLUGINS,
      useClass: AnalyticsPlugin,
      multi: true
    },
    {
      provide: APP_PLUGINS,
      useClass: LoggingPlugin,
      multi: true
    },
    {
      provide: APP_PLUGINS,
      useClass: ExportPlugin,
      multi: true
    }
  ]
};
```

## 23.5 Create a Plugin Registry

```typescript
@Injectable({
  providedIn: 'root'
})
export class PluginRegistryService {

  private plugins = inject(APP_PLUGINS);

  initializePlugins(): void {

    this.plugins.forEach(plugin => {
      plugin.initialize();
    });
  }

  executePlugin(id: string): void {

    const plugin = this.plugins.find(
      item => item.id === id
    );

    plugin?.execute?.();
  }

  getPlugins(): AppPlugin[] {
    return this.plugins;
  }
}
```

## 23.6 Use the Plugin Registry

```typescript
@Component({
  selector: 'app-root',
  standalone: true,
  template: `
    <h2>Plugin Management</h2>

    @for (plugin of plugins; track plugin.id) {
      <button (click)="execute(plugin.id)">
        {{ plugin.id }}
      </button>
    }
  `
})
export class AppComponent {

  private registry = inject(PluginRegistryService);

  plugins = this.registry.getPlugins();

  constructor() {
    this.registry.initializePlugins();
  }

  execute(id: string): void {
    this.registry.executePlugin(id);
  }
}
```

### Architecture

```text
                 AppComponent
                      |
                      v
             PluginRegistryService
                      |
                      v
                 APP_PLUGINS
                 Multi Provider
                      |
          ------------+------------
          |           |            |
          v           v            v
      Analytics    Logging       Export
       Plugin       Plugin        Plugin
```

### Why is this architecture useful?

1. Core application does not depend directly on individual plugin classes.
2. New plugins can be registered without changing the registry.
3. Each plugin follows a common contract.
4. Multiple implementations can be contributed through DI.
5. It supports modular and extensible application architecture.

---

# 24. JSON-Driven Dynamic Plugin Configuration

A common requirement is to enable or disable plugins based on configuration.

For example:

```json
{
  "plugins": [
    {
      "id": "analytics",
      "enabled": true
    },
    {
      "id": "logging",
      "enabled": true
    },
    {
      "id": "export",
      "enabled": false
    }
  ]
}
```

The application should initialize only enabled plugins.

**Important distinction:** JSON configuration can select, enable, disable, or configure implementations that are already registered. JSON cannot safely create arbitrary Angular classes merely by containing a class name. The application must maintain an explicit mapping from allowed plugin identifiers to registered implementations.

## 24.1 Define the Configuration Model

```typescript
export interface PluginConfig {
  id: string;
  enabled: boolean;
}

export interface AppConfig {
  apiUrl: string;
  plugins: PluginConfig[];
}

export const APP_CONFIG =
  new InjectionToken<AppConfig>('APP_CONFIG');
```

## 24.2 Provide Configuration

```typescript
{
  provide: APP_CONFIG,
  useValue: {
    apiUrl: 'https://api.example.com',
    plugins: [
      { id: 'analytics', enabled: true },
      { id: 'logging', enabled: true },
      { id: 'export', enabled: false }
    ]
  }
}
```

## 24.3 Define Plugin Contract

```typescript
export interface AppPlugin {
  id: string;
  initialize(): void;
}
```

## 24.4 Implement Plugins

```typescript
@Injectable()
export class AnalyticsPlugin implements AppPlugin {

  id = 'analytics';

  initialize(): void {
    console.log('Analytics enabled');
  }
}
```

```typescript
@Injectable()
export class LoggingPlugin implements AppPlugin {

  id = 'logging';

  initialize(): void {
    console.log('Logging enabled');
  }
}
```

```typescript
@Injectable()
export class ExportPlugin implements AppPlugin {

  id = 'export';

  initialize(): void {
    console.log('Export enabled');
  }
}
```

## 24.5 Register Implementations

```typescript
providers: [
  {
    provide: APP_PLUGINS,
    useClass: AnalyticsPlugin,
    multi: true
  },
  {
    provide: APP_PLUGINS,
    useClass: LoggingPlugin,
    multi: true
  },
  {
    provide: APP_PLUGINS,
    useClass: ExportPlugin,
    multi: true
  }
]
```

## 24.6 Filter Plugins Using Configuration

```typescript
@Injectable({
  providedIn: 'root'
})
export class PluginManagerService {

  private plugins = inject(APP_PLUGINS);
  private config = inject(APP_CONFIG);

  initializeEnabledPlugins(): void {

    const enabledPluginIds = new Set(
      this.config.plugins
        .filter(plugin => plugin.enabled)
        .map(plugin => plugin.id)
    );

    this.plugins
      .filter(plugin => enabledPluginIds.has(plugin.id))
      .forEach(plugin => plugin.initialize());
  }
}
```

## 24.7 Result

Given this configuration:

```json
{
  "plugins": [
    { "id": "analytics", "enabled": true },
    { "id": "logging", "enabled": true },
    { "id": "export", "enabled": false }
  ]
}
```

Output:

```text
Analytics enabled
Logging enabled
```

The export plugin is registered but not initialized.

### Architecture

```text
        Application Configuration
                 |
                 v
              APP_CONFIG
                 |
                 v
          PluginManagerService
                 |
                 v
             APP_PLUGINS
                 |
                 v
          Filter Enabled Plugins
                 |
          -------+--------
          |      |        |
          v      v        v
       Analytics Logging  Export
        Enabled  Enabled  Disabled
```

### 24.8 Loading Configuration from a Backend

If configuration comes from an API, do not assume it is available synchronously during provider creation.

A common approach is:

1. Load the configuration before bootstrapping the application.
2. Provide the loaded configuration using an `InjectionToken`.
3. Register plugins using the normal DI mechanism.
4. Let the plugin manager initialize only the enabled plugins.

For example, using a configuration fetch before bootstrap:

```typescript
async function bootstrap() {

  const response = await fetch('/assets/app-config.json');

  const config = await response.json();

  bootstrapApplication(AppComponent, {
    providers: [
      {
        provide: APP_CONFIG,
        useValue: config
      },
      {
        provide: APP_PLUGINS,
        useClass: AnalyticsPlugin,
        multi: true
      },
      {
        provide: APP_PLUGINS,
        useClass: LoggingPlugin,
        multi: true
      },
      {
        provide: APP_PLUGINS,
        useClass: ExportPlugin,
        multi: true
      }
    ]
  });
}

bootstrap();
```

In a real application, ensure the bootstrap code imports the relevant classes and handles fetch and bootstrap errors.

### 24.9 When to Use This Architecture

| Requirement | Solution |
|---|---|
| Multiple plugin implementations | Multi providers |
| Plugin identification | Plugin contract with ID |
| Enable/disable plugins | JSON configuration |
| Plugin registration | `APP_PLUGINS` token |
| Centralized plugin management | Plugin registry service |
| Runtime configuration | `APP_CONFIG` token |
| Different implementations | `useClass` or `useFactory` |

**Senior-level interview point:** DI provides the extensibility mechanism; configuration determines which registered capabilities should be active. For truly runtime-loaded remote plugins, additional module loading, security, compatibility, and lifecycle design are required.

---

# 25. Real-World Use Cases

| Use case | DI concept | Why it is useful |
|---|---|---|
| Shared employee API service | `providedIn: 'root'` | Reuse one application-level instance |
| Component-specific form state | Component `providers` | Isolate state between component instances |
| Environment-specific logger | `useClass` | Select different implementations |
| Application configuration | `InjectionToken` + `useValue` | Inject typed configuration |
| Dynamic payment gateway | `useFactory` | Select implementation from configuration |
| Old service compatibility | `useExisting` | Alias an existing provider |
| Plugin architecture | Multi providers | Aggregate multiple implementations |
| Optional analytics | `optional` | Allow feature to work without analytics |
| Parent-level service access | `skipSelf` | Skip local provider |
| Local-only dependency | `self` | Prevent parent lookup |
| Internal component service | `viewProviders` | Restrict access from projected content |
| Feature-specific API service | Route providers | Scope dependency to a route |
| Authorization headers | HTTP interceptor | Centralize authentication |
| Route authentication | Functional guard + `inject()` | Inject services in guard functions |
| Backend-driven features | Configuration token | Enable features through configuration |
| Unit testing | `useValue` / `useClass` | Replace dependencies with mocks |

---

# 26. Common DI Mistakes and Best Practices

| Mistake | Correct approach |
|---|---|
| Using an interface as an injection token | Use `InjectionToken` |
| Creating services manually using `new` in components | Use Angular DI |
| Registering the same class with `useClass` under two tokens and expecting one instance | Use `useExisting` when aliasing |
| Providing a shared service at every component | Use root or appropriate shared scope |
| Assuming root service is shared across all Angular applications | Understand root injector boundaries |
| Using `providedIn: 'any'` in new code | Prefer explicit injector scopes |
| Calling `inject()` from arbitrary methods | Use it in an injection context |
| Mixing multi and non-multi providers for the same token | Use consistent multi-provider configuration |
| Creating circular service dependencies | Refactor shared logic or introduce abstractions |
| Using `useFactory` with `new` for classes requiring DI | Inject dependencies into the factory |
| Using `viewProviders` when projected content needs the service | Use `providers` if appropriate |
| Treating JSON class names as executable plugin definitions | Use a safe registry of registered implementations |

### Best Practices

1. Use `providedIn: 'root'` for services that should be application-wide.
2. Use component providers when each component instance needs isolated state.
3. Use route providers for route-specific dependencies.
4. Prefer `InjectionToken` for configuration and interface-based contracts.
5. Use `useExisting` for aliases rather than creating duplicate instances.
6. Use `useFactory` when initialization depends on other injected values.
7. Use multi providers to implement extensible registries.
8. Keep services focused on one responsibility.
9. Avoid circular dependencies.
10. Use constructor injection or property-based `inject()` consistently.
11. Do not confuse TypeScript access modifiers with Angular DI visibility.
12. Keep runtime configuration separate from implementation registration.

---

# 27. Angular DI vs TypeScript Access Modifiers

This is an important distinction because interviewers sometimes ask about service accessibility.

## 27.1 TypeScript Access Modifiers

| Modifier | Meaning |
|---|---|
| `public` | Accessible from anywhere permitted by the type |
| `private` | Accessible only within the declaring class |
| `protected` | Accessible within the declaring class and subclasses |
| `readonly` | Prevents reassignment after initialization; not an access modifier |

Example:

```typescript
export class EmployeeComponent {

  constructor(
    public employeeService: EmployeeService,
    private loggerService: LoggerService,
    protected authService: AuthService
  ) {}
}
```

These modifiers control access to class members.

They do not determine whether Angular can inject the service.

## 27.2 Angular DI Visibility

Angular DI visibility is controlled by:

- Injector hierarchy.
- Provider registration location.
- `providers`.
- `viewProviders`.
- Injection modifiers.
- Environment and element injector boundaries.

### Example

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  providers: [EmployeeService],
  template: `Employee`
})
export class EmployeeComponent {

  private employeeService = inject(EmployeeService);
}
```

The `private` keyword prevents other TypeScript code from accessing the property directly.

It does not prevent Angular from resolving `EmployeeService`.

### Interview Answer

**Question:** What is the difference between `private` and Angular DI visibility?

**Answer:** `private` is a TypeScript access modifier controlling access to a class member. Angular DI visibility determines whether a dependency can be resolved from an injector hierarchy. They solve completely different problems.

---

# 28. Angular DI Interview Questions and Answers

## Fundamentals

### Q1. What is Dependency Injection?

DI is a design pattern in which dependencies are provided to a class instead of being created directly by that class.

### Q2. Why does Angular use Dependency Injection?

It reduces coupling, improves testability, supports reusable services, and centralizes object creation and lifecycle management.

### Q3. What are the three main parts of Angular DI?

- Provider.
- Injector.
- Dependency.

### Q4. What is an Angular service?

A reusable class used for business logic, shared state, API communication, and common application functionality.

### Q5. What does `@Injectable()` do?

It makes a class available for Angular DI metadata and can declare where the class should be provided.

## Provider Types

### Q6. What are the different provider types?

- `useClass`
- `useValue`
- `useFactory`
- `useExisting`

### Q7. What is the difference between `useClass` and `useValue`?

`useClass` tells Angular which class to instantiate. `useValue` provides an already-created value or object.

### Q8. What is the difference between `useClass` and `useExisting`?

`useClass` creates or resolves a provider using a class. `useExisting` aliases another registered token and returns its instance.

### Q9. When should we use `useFactory`?

When dependency creation depends on configuration, other injected services, environment settings, or custom logic.

### Q10. What is `multi: true`?

It allows multiple providers to contribute values to one injection token, which Angular aggregates.

### Q11. What is `deps`?

It specifies the dependencies that Angular should resolve and pass into a factory provider.

## InjectionToken and Inject

### Q12. Why do we need `InjectionToken`?

Interfaces and other compile-time-only TypeScript types do not exist at runtime. An `InjectionToken` provides a runtime identity for those dependencies.

### Q13. Can two InjectionTokens have the same description?

Yes, but they are different tokens because Angular compares token object identity, not the description string.

### Q14. What is the difference between `@Inject()` and `inject()`?

`@Inject()` is a parameter decorator used with constructor injection to specify a token. `inject()` is a function that retrieves a dependency within an injection context.

### Q15. Can we call `inject()` inside any method?

No. It must be called in an Angular injection context.

### Q16. Can we use `inject()` in functional guards?

Yes. Functional guards execute in an injection context.

## Injector Hierarchy

### Q17. What is hierarchical dependency injection?

Angular resolves dependencies through a hierarchy of injectors, generally using the nearest matching provider.

### Q18. What happens if a service is provided in root and a component?

The component resolves its local component-level instance. Other consumers without a nearer provider can resolve the root instance.

### Q19. What is the difference between `providers` and `viewProviders`?

`providers` can be visible to projected content under the applicable lookup rules. `viewProviders` is restricted to the component's view and is not exposed to projected content in the same way.

### Q20. What is the difference between `providedIn: 'root'` and component providers?

Root provides an application-level instance. Component providers create instances associated with individual component injectors.

### Q21. What are environment injectors?

They provide dependencies outside the component/directive element tree, such as application-level and route-level dependencies.

## Injection Modifiers

### Q22. What is `@Optional()`?

It makes a dependency optional and returns `null` when no matching provider is found.

### Q23. What is `@Self()`?

It restricts dependency lookup to the current injector.

### Q24. What is `@SkipSelf()`?

It skips the current injector and starts lookup from the parent.

### Q25. What is `@Host()`?

It limits dependency lookup to the host boundary according to Angular's host-resolution rules.

## Advanced Scenarios

### Q26. How do you implement multiple plugin services?

Use a common contract, an `InjectionToken`, and multiple providers registered with `multi: true`.

### Q27. How do you select an implementation based on configuration?

Use `useFactory` with an injected configuration token.

### Q28. How do you replace a real service with a mock?

Use `useValue` or `useClass` in the relevant testing provider configuration.

### Q29. How do you avoid duplicate service instances when using multiple tokens?

Use `useExisting` to alias one token to an already registered provider.

### Q30. What is a circular dependency?

It occurs when dependencies depend on each other directly or indirectly, making their creation dependent on an unresolved cycle.

### Q31. Does `forwardRef()` solve all circular dependencies?

No. It defers reference resolution but does not generally solve circular runtime service dependencies.

### Q32. What is the difference between Angular DI access and TypeScript access modifiers?

TypeScript modifiers control class member accessibility. Angular DI visibility is determined by injector hierarchy and provider registration.

---

# 29. Practical Coding Exercises

| Level | Exercise | Concepts |
|---|---|---|
| Beginner | Create EmployeeService and inject into two components | `@Injectable`, `providedIn` |
| Beginner | Provide an application title | `InjectionToken`, `useValue` |
| Beginner | Replace a service with a mock | `useValue` |
| Intermediate | Implement Email and SMS notification services | `useClass` |
| Intermediate | Create environment-based logger | `useFactory` |
| Intermediate | Create two tokens pointing to one service | `useExisting` |
| Intermediate | Implement feature configuration | `InjectionToken` |
| Intermediate | Demonstrate root vs component service scope | Hierarchical DI |
| Intermediate | Demonstrate `Self`, `SkipSelf`, and `Optional` | Injection modifiers |
| Advanced | Build a payment gateway selector | Factory provider |
| Advanced | Create a plugin registry | Multi providers |
| Advanced | Build a JSON-driven feature toggle system | Configuration + DI |
| Advanced | Implement route-specific services | Route providers |
| Advanced | Create functional HTTP interceptors | Functional DI |
| Advanced | Build an extensible notification architecture | Tokens + factories + multi providers |

---

# 30. Final Revision Checklist

## DI Fundamentals

- [ ] Dependency Injection definition
- [ ] Why DI is needed
- [ ] Provider, injector, dependency
- [ ] Angular DI architecture
- [ ] Service creation and lifecycle

## Services and Scopes

- [ ] `@Injectable()`
- [ ] `providedIn: 'root'`
- [ ] `providedIn: 'platform'`
- [ ] Deprecated `providedIn: 'any'`
- [ ] Application providers
- [ ] Route providers
- [ ] Component providers
- [ ] Directive providers
- [ ] `viewProviders`
- [ ] Service instance sharing
- [ ] Service destruction

## Provider Types

- [ ] `useClass`
- [ ] `useValue`
- [ ] `useFactory`
- [ ] `useExisting`
- [ ] `multi: true`
- [ ] `deps`
- [ ] Provider shorthand
- [ ] Provider override

## Injection APIs

- [ ] Constructor injection
- [ ] `inject()`
- [ ] `InjectionToken`
- [ ] `@Inject()`
- [ ] InjectionToken factory
- [ ] Optional injection

## Injection Modifiers

- [ ] `@Optional()`
- [ ] `@Self()`
- [ ] `@SkipSelf()`
- [ ] `@Host()`
- [ ] Equivalent `inject()` options

## Advanced Concepts

- [ ] Hierarchical DI
- [ ] Environment injector
- [ ] Element injector
- [ ] `EnvironmentProviders`
- [ ] Factory-based configuration
- [ ] Multi-provider plugin registry
- [ ] JSON-driven plugin configuration
- [ ] HTTP interceptors
- [ ] Functional guards
- [ ] Functional resolvers
- [ ] Circular dependencies
- [ ] `forwardRef()`
- [ ] DI testing and mocks
- [ ] TypeScript access modifiers vs DI visibility

---

# 31. Recommended Learning Order

For 5+ years of Angular experience, follow this sequence:

1. Understand DI fundamentals and why Angular uses DI.
2. Learn `@Injectable()` and service registration.
3. Understand root, component, route, and application-level scopes.
4. Master all four provider types: `useClass`, `useValue`, `useFactory`, `useExisting`.
5. Practise `InjectionToken` with configuration objects and interfaces.
6. Understand constructor injection vs `inject()`.
7. Master `Optional`, `Self`, `SkipSelf`, and `Host`.
8. Understand hierarchical injectors and service instance sharing.
9. Learn `providers` vs `viewProviders`.
10. Practise factory providers with `deps`.
11. Understand multi providers and plugin architecture.
12. Implement a JSON-configurable plugin manager.
13. Learn DI in HTTP interceptors, guards, and resolvers.
14. Understand circular dependencies and testing.

**Senior-level interview expectation:** You should be able to explain how Angular resolves a dependency, predict which service instance a component receives, select the correct provider strategy, and design a configurable, extensible architecture using DI.