
# Angular 18 — Routing, Guards, HTTP Client, Interceptors, i18n & Advanced Concepts

**Target:** 5+ Years Experience | Senior Full Stack Developer
**Version:** Angular 18
**Example Application:** Employee Management Portal

---

# TABLE OF CONTENTS

1. Angular Routing Fundamentals
2. Route Configuration
3. Router Outlet and Router Links
4. Route Parameters and Query Parameters
5. Child Routes and Nested Routing
6. Lazy Loading and Preloading Strategies
7. Route Guards
8. Functional Guards vs Class-Based Guards
9. Route Resolvers
10. Route Data and Metadata
11. Programmatic Navigation
12. Advanced Routing Concepts
13. HTTP Client Fundamentals
14. HTTP Request Methods
15. HTTP Headers and Parameters
16. HTTP Error Handling
17. HTTP Interceptors
18. Functional vs Class-Based Interceptors
19. Authentication and JWT Interceptors
20. Request and Response Transformation
21. Retry, Timeout and Caching Interceptors
22. Multiple Interceptors and Execution Order
23. HTTP Client Testing
24. Internationalization (i18n)
25. Angular Localization
26. Dynamic Language Switching
27. Angular Pipes and Locale Formatting
28. Environment Configuration
29. Security Best Practices
30. Performance Optimization
31. Real-World Employee Management Implementation
32. Senior-Level Interview Questions

---

# 1. ANGULAR ROUTING FUNDAMENTALS

## 1.1 What is Angular Routing?

Angular Routing allows navigation between different components without reloading the entire browser page.

Angular applications are Single Page Applications (SPA).

Example:

Employee Management Portal:

- /login
- /dashboard
- /employees
- /employees/101
- /employees/101/edit
- /departments
- /settings

Routing dynamically loads the component associated with the requested URL.

### Traditional Navigation vs Angular Routing

| Traditional Navigation | Angular Routing |
|---|---|
| Reloads entire page | No full page reload |
| Server returns HTML | Angular changes component view |
| Slower navigation | Faster client-side navigation |
| Each page can be separate HTML | Components share application shell |

## 1.2 Angular Router Setup

Angular 18 standalone application:

### app.routes.ts

```typescript
import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: 'dashboard',
    component: DashboardComponent
  },
  {
    path: 'employees',
    component: EmployeeListComponent
  },
  {
    path: '',
    redirectTo: 'dashboard',
    pathMatch: 'full'
  },
  {
    path: '**',
    component: NotFoundComponent
  }
];
```

### app.config.ts

```typescript
import { ApplicationConfig } from '@angular/core';
import { provideRouter } from '@angular/router';
import { routes } from './app.routes';

export const appConfig: ApplicationConfig = {
  providers: [
    provideRouter(routes)
  ]
};
```

### main.ts

```typescript
import { bootstrapApplication } from '@angular/platform-browser';
import { AppComponent } from './app/app.component';
import { appConfig } from './app/app.config';

bootstrapApplication(AppComponent, appConfig);
```

## 1.3 Router Outlet

RouterOutlet is the placeholder where Angular renders the matched component.

### app.component.ts

```typescript
import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet],
  template: `
    <h1>Employee Management Portal</h1>
    <router-outlet></router-outlet>
  `
})
export class AppComponent {}
```

Important:

- RouterOutlet is a directive.
- Only the component matching the active route is rendered in the outlet.
- Multiple named outlets can be used for auxiliary routing.

---

# 2. ROUTE CONFIGURATION

## 2.1 Basic Route Configuration

```typescript
export const routes: Routes = [
  {
    path: 'employees',
    component: EmployeeListComponent
  },
  {
    path: 'departments',
    component: DepartmentListComponent
  }
];
```

## 2.2 Default Route

```typescript
{
  path: '',
  redirectTo: 'dashboard',
  pathMatch: 'full'
}
```

### What is pathMatch?

Angular supports:

- full
- prefix

`full`: Matches the complete URL path.

`prefix`: Matches when the URL starts with the configured path.

Example:

```typescript
{
  path: '',
  redirectTo: 'dashboard',
  pathMatch: 'full'
}
```

Why use full?

An empty path is a prefix of every URL. Without full matching, redirection can happen unexpectedly.

## 2.3 Wildcard Route

```typescript
{
  path: '**',
  component: NotFoundComponent
}
```

Used for invalid URLs.

Important: Wildcard routes should generally be placed at the end of the route configuration.

## 2.4 Route Ordering

Angular evaluates route configurations in order.

Example:

```typescript
export const routes: Routes = [
  {
    path: 'employees/new',
    component: CreateEmployeeComponent
  },
  {
    path: 'employees/:id',
    component: EmployeeDetailsComponent
  },
  {
    path: '**',
    component: NotFoundComponent
  }
];
```

Specific routes should generally come before parameterized or wildcard routes.

---

# 3. ROUTER LINK AND NAVIGATION

## 3.1 RouterLink

RouterLink enables navigation through HTML templates.

```typescript
import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-navigation',
  standalone: true,
  imports: [RouterLink],
  template: `
    <a routerLink="/dashboard">Dashboard</a>

    <a routerLink="/employees">Employees</a>

    <a routerLink="/departments">Departments</a>
  `
})
export class NavigationComponent {}
```

## 3.2 RouterLinkActive

Highlights the active navigation link.

```html
<a
  routerLink="/employees"
  routerLinkActive="active"
  [routerLinkActiveOptions]="{ exact: true }">
  Employees
</a>
```

## 3.3 RouterLink vs Router.navigate

| RouterLink | Router.navigate |
|---|---|
| Template-based navigation | TypeScript navigation |
| Declarative | Programmatic |
| Used in HTML | Used in component/service |
| Suitable for navigation links | Suitable for conditional navigation |

Example:

```typescript
import { Router } from '@angular/router';

export class EmployeeComponent {

  constructor(private router: Router) {}

  navigateToEmployees(): void {
    this.router.navigate(['/employees']);
  }
}
```

---

# 4. ROUTE PARAMETERS AND QUERY PARAMETERS

## 4.1 Route Parameters

Route parameters are used to identify a specific resource.

Example:

`/employees/101`

Configuration:

```typescript
{
  path: 'employees/:id',
  component: EmployeeDetailsComponent
}
```

Component:

```typescript
import { ActivatedRoute } from '@angular/router';

export class EmployeeDetailsComponent {

  employeeId!: string;

  constructor(private route: ActivatedRoute) {

    this.employeeId =
      this.route.snapshot.paramMap.get('id') ?? '';

  }
}
```

## 4.2 Snapshot vs Observable

Snapshot:

```typescript
const id = this.route.snapshot.paramMap.get('id');
```

Observable:

```typescript
this.route.paramMap.subscribe(params => {
  const id = params.get('id');
  console.log(id);
});
```

### Difference

| Snapshot | Observable |
|---|---|
| Reads current value once | Observes future changes |
| No subscription required | Requires subscription |
| Suitable when route instance is not reused with changing parameters | Suitable when parameters may change while component remains active |

Best practice: Use observable-based route parameters when the same component can receive different route parameter values.

## 4.3 Query Parameters

Example:

`/employees?page=2&size=10&status=active`

Reading query parameters:

```typescript
this.route.queryParamMap.subscribe(params => {

  const page = params.get('page');
  const size = params.get('size');
  const status = params.get('status');

});
```

## 4.4 Sending Query Parameters

```typescript
this.router.navigate(['/employees'], {
  queryParams: {
    page: 2,
    size: 10,
    status: 'active'
  }
});
```

## 4.5 Route Parameters vs Query Parameters

| Route Parameters | Query Parameters |
|---|---|
| Identify a resource | Filter or modify a resource view |
| Part of URL path | After ? |
| /employees/101 | /employees?page=2 |
| Usually required by route definition | Usually optional |

---

# 5. CHILD ROUTES AND NESTED ROUTING

Child routes allow components to render inside a parent route.

Example:

Employee module:

- /employees
- /employees/list
- /employees/create
- /employees/:id
- /employees/:id/edit

Configuration:

```typescript
export const routes: Routes = [
  {
    path: 'employees',
    component: EmployeeLayoutComponent,
    children: [
      {
        path: '',
        component: EmployeeListComponent
      },
      {
        path: 'create',
        component: CreateEmployeeComponent
      },
      {
        path: ':id',
        component: EmployeeDetailsComponent
      },
      {
        path: ':id/edit',
        component: EditEmployeeComponent
      }
    ]
  }
];
```

Parent component:

```typescript
@Component({
  selector: 'app-employee-layout',
  standalone: true,
  imports: [RouterOutlet],
  template: `
    <h2>Employee Management</h2>
    <router-outlet></router-outlet>
  `
})
export class EmployeeLayoutComponent {}
```

Important:

- Parent route renders the parent component.
- Child route renders inside the parent's RouterOutlet.
- Child routes support nested application layouts.

---

# 6. LAZY LOADING AND PRELOADING

## 6.1 What is Lazy Loading?

Lazy loading loads application features only when they are required.

Without lazy loading:

All eagerly imported application components may be included in the initial application bundle.

With lazy loading:

Feature code is loaded when the user navigates to the corresponding route.

Benefits:

- Smaller initial bundle.
- Faster initial loading.
- Better application scalability.
- Improved performance for large applications.

## 6.2 loadComponent

Angular standalone component lazy loading:

```typescript
export const routes: Routes = [
  {
    path: 'employees',
    loadComponent: () =>
      import('./employees/employee-list.component')
        .then(m => m.EmployeeListComponent)
  }
];
```

## 6.3 loadChildren

Lazy load a separate route configuration.

```typescript
export const routes: Routes = [
  {
    path: 'admin',
    loadChildren: () =>
      import('./admin/admin.routes')
        .then(m => m.ADMIN_ROUTES)
  }
];
```

admin.routes.ts:

```typescript
import { Routes } from '@angular/router';

export const ADMIN_ROUTES: Routes = [
  {
    path: 'users',
    loadComponent: () =>
      import('./users/user-list.component')
        .then(m => m.UserListComponent)
  }
];
```

## 6.4 Eager vs Lazy Loading

| Eager Loading | Lazy Loading |
|---|---|
| Loaded during initial application loading | Loaded when needed |
| Larger initial bundle possible | Smaller initial bundle possible |
| Useful for frequently required components | Useful for large feature areas |
| Simpler initial navigation | May require an additional network request |

## 6.5 Preloading Strategies

Angular provides:

- NoPreloading
- PreloadAllModules
- Custom preloading strategy

Configuration:

```typescript
import {
  provideRouter,
  withPreloading,
  PreloadAllModules
} from '@angular/router';

export const appConfig: ApplicationConfig = {
  providers: [
    provideRouter(
      routes,
      withPreloading(PreloadAllModules)
    )
  ]
};
```

Note: Preloading works with lazy-loaded route configurations and can download them in the background after initial navigation.

---

# 7. ROUTE GUARDS

## 7.1 What are Route Guards?

Route Guards control whether navigation to or away from a route is allowed.

Use cases:

- Authentication.
- Authorization.
- Role-based access.
- Preventing accidental navigation.
- Checking whether required data exists.
- Controlling access to lazy-loaded features.

Angular provides five major guard types:

| Guard | Purpose |
|---|---|
| CanActivate | Controls access to a route |
| CanActivateChild | Controls access to child routes |
| CanDeactivate | Controls navigation away from a component |
| CanMatch | Controls whether a route configuration can match |
| CanLoad | Legacy guard for lazy loading; deprecated in modern Angular |

Important: CanMatch is the recommended modern alternative for many lazy-route matching scenarios.

## 7.2 Functional Guard

Functional guards are recommended for modern Angular applications.

Example:

```typescript
import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';

export const authGuard: CanActivateFn = (route, state) => {

  const router = inject(Router);

  const isLoggedIn = !!localStorage.getItem('token');

  if (isLoggedIn) {
    return true;
  }

  return router.createUrlTree(['/login'], {
    queryParams: {
      returnUrl: state.url
    }
  });
};
```

Route configuration:

```typescript
{
  path: 'dashboard',
  component: DashboardComponent,
  canActivate: [authGuard]
}
```

## 7.3 CanActivate

Controls access to a route.

Example:

```typescript
export const adminGuard: CanActivateFn = () => {

  const role = localStorage.getItem('role');

  return role === 'ADMIN';

};
```

Usage:

```typescript
{
  path: 'admin',
  component: AdminComponent,
  canActivate: [adminGuard]
}
```

## 7.4 CanActivateChild

Controls navigation to child routes.

```typescript
export const employeeChildGuard: CanActivateChildFn =
  (childRoute, state) => {

    const isAuthorized =
      localStorage.getItem('token') !== null;

    return isAuthorized;
  };
```

Usage:

```typescript
{
  path: 'employees',
  component: EmployeeLayoutComponent,
  canActivateChild: [employeeChildGuard],
  children: [
    {
      path: 'list',
      component: EmployeeListComponent
    },
    {
      path: 'create',
      component: CreateEmployeeComponent
    }
  ]
}
```

## 7.5 CanDeactivate

Prevents users from accidentally leaving a component with unsaved changes.

Interface:

```typescript
export interface CanComponentDeactivate {
  canDeactivate: () => boolean;
}
```

Guard:

```typescript
import { CanDeactivateFn } from '@angular/router';

export const unsavedChangesGuard:
  CanDeactivateFn<CanComponentDeactivate> =
  component => {

    return component.canDeactivate()
      ? true
      : confirm('You have unsaved changes. Leave?');

  };
```

Component:

```typescript
export class EditEmployeeComponent
  implements CanComponentDeactivate {

  hasUnsavedChanges = true;

  canDeactivate(): boolean {

    if (this.hasUnsavedChanges) {
      return confirm('Discard your changes?');
    }

    return true;
  }
}
```

Route:

```typescript
{
  path: 'employees/:id/edit',
  component: EditEmployeeComponent,
  canDeactivate: [unsavedChangesGuard]
}
```

## 7.6 CanMatch

Determines whether a route can participate in route matching.

```typescript
import { CanMatchFn } from '@angular/router';

export const featureFlagGuard: CanMatchFn = () => {

  const featureEnabled = true;

  return featureEnabled;

};
```

Usage:

```typescript
{
  path: 'reports',
  canMatch: [featureFlagGuard],
  loadComponent: () =>
    import('./reports/reports.component')
      .then(m => m.ReportsComponent)
}
```

Important difference:

CanActivate prevents activation after a route has been matched.

CanMatch prevents a route from being selected during route matching. Angular can continue checking other matching route configurations.

## 7.7 Functional Guards vs Class-Based Guards

Functional guard:

```typescript
export const authGuard: CanActivateFn = () => {
  return inject(AuthService).isAuthenticated();
};
```

Legacy class-based approach:

```typescript
@Injectable({
  providedIn: 'root'
})
export class AuthGuard implements CanActivate {

  constructor(private authService: AuthService) {}

  canActivate(): boolean {
    return this.authService.isAuthenticated();
  }
}
```

| Functional Guards | Class-Based Guards |
|---|---|
| Function-based | Class-based |
| Uses inject() | Uses constructor injection |
| Recommended for modern Angular | Supported for compatibility |
| Less boilerplate | More boilerplate |

Important: Do not treat Angular route guards as backend security. APIs must independently validate JWTs, permissions, and roles.

---

# 8. ROUTE RESOLVERS

## 8.1 What is a Resolver?

A Resolver fetches required data before activating a route.

Example:

When opening:

`/employees/101`

Fetch employee details before displaying the employee details component.

Resolver:

```typescript
import { inject } from '@angular/core';
import { ResolveFn } from '@angular/router';

export const employeeResolver: ResolveFn<any> =
  (route, state) => {

    const employeeService = inject(EmployeeService);

    const id = route.paramMap.get('id')!;

    return employeeService.getEmployeeById(id);
  };
```

Route configuration:

```typescript
{
  path: 'employees/:id',
  component: EmployeeDetailsComponent,
  resolve: {
    employee: employeeResolver
  }
}
```

Component:

```typescript
import { ActivatedRoute } from '@angular/router';

export class EmployeeDetailsComponent {

  employee: any;

  constructor(private route: ActivatedRoute) {

    this.route.data.subscribe(data => {
      this.employee = data['employee'];
    });

  }
}
```

## 8.2 Resolver vs HTTP Call Inside Component

| Resolver | Component HTTP Call |
|---|---|
| Runs before route activation | Runs after component initialization |
| Data available when route activates | Component may show loading state |
| Useful for essential route data | Useful for optional or dynamic data |
| Can delay navigation | Allows component to render immediately |

Best practice:

Use resolvers when data is essential to render the page. For nonessential data, loading within the component can provide a better user experience.

---

# 9. ROUTE DATA AND METADATA

Static route data:

```typescript
{
  path: 'employees',
  component: EmployeeListComponent,
  data: {
    title: 'Employee Management',
    roles: ['ADMIN', 'MANAGER']
  }
}
```

Reading route data:

```typescript
this.route.data.subscribe(data => {
  console.log(data['title']);
  console.log(data['roles']);
});
```

Use cases:

- Page titles.
- Breadcrumbs.
- Role requirements.
- Navigation metadata.
- UI configuration.

---

# 10. PROGRAMMATIC NAVIGATION

## 10.1 Router.navigate()

```typescript
this.router.navigate(['/employees']);
```

## 10.2 Relative Navigation

```typescript
this.router.navigate(['edit'], {
  relativeTo: this.route
});
```

## 10.3 Navigate with Parameters

```typescript
this.router.navigate([
  '/employees',
  employeeId
]);
```

## 10.4 Navigate with Query Parameters

```typescript
this.router.navigate(['/employees'], {
  queryParams: {
    page: 1,
    status: 'active'
  }
});
```

## 10.5 Preserve Query Parameters

```typescript
this.router.navigate(['/employees'], {
  queryParams: {
    page: 2
  },
  queryParamsHandling: 'merge'
});
```

Options:

- merge: Merge existing query parameters.
- preserve: Preserve current query parameters.
- Default: Replace current query parameters.

## 10.6 Navigation Extras

```typescript
this.router.navigate(['/employees'], {

  state: {
    source: 'dashboard'
  },

  replaceUrl: true,

  skipLocationChange: false

});
```

Important:

- state: Pass navigation state.
- replaceUrl: Replace the current history entry.
- skipLocationChange: Navigate without adding the URL to browser history.

---

# 11. ADVANCED ROUTING CONCEPTS

## 11.1 Auxiliary Routes

Angular supports multiple named router outlets.

Example:

```html
<router-outlet></router-outlet>

<router-outlet name="sidebar"></router-outlet>
```

Route:

```typescript
{
  path: 'help',
  component: HelpComponent,
  outlet: 'sidebar'
}
```

Use cases:

- Side panels.
- Chat windows.
- Secondary navigation.
- Independent application views.

## 11.2 Router Events

Angular exposes navigation lifecycle events.

```typescript
import {
  Router,
  NavigationStart,
  NavigationEnd,
  NavigationCancel,
  NavigationError
} from '@angular/router';

constructor(private router: Router) {

  this.router.events.subscribe(event => {

    if (event instanceof NavigationStart) {
      console.log('Navigation started');
    }

    if (event instanceof NavigationEnd) {
      console.log('Navigation completed');
    }

    if (event instanceof NavigationCancel) {
      console.log('Navigation cancelled');
    }

    if (event instanceof NavigationError) {
      console.log('Navigation error');
    }

  });

}
```

Use cases:

- Global loading indicators.
- Analytics.
- Navigation tracking.
- Debugging.

## 11.3 Route Reuse Strategy

Route reuse allows Angular to retain and reuse component instances instead of destroying and recreating them.

Useful for:

- Complex dashboards.
- Preserving filter state.
- Expensive component initialization.

Custom implementation involves RouteReuseStrategy.

Use carefully because cached components can retain stale data or subscriptions.

## 11.4 Scroll Position Restoration

```typescript
provideRouter(
  routes,
  withInMemoryScrolling({
    scrollPositionRestoration: 'enabled',
    anchorScrolling: 'enabled'
  })
)
```

Options:

- disabled
- enabled
- top

---

# 12. HTTP CLIENT FUNDAMENTALS

## 12.1 What is HttpClient?

Angular HttpClient provides APIs for communicating with backend services over HTTP.

Common operations:

- GET
- POST
- PUT
- PATCH
- DELETE

Example backend:

Spring Boot REST API.

Base URL:

`https://api.example.com/api/employees`

## 12.2 Configure HttpClient

Angular 18 standalone application:

app.config.ts:

```typescript
import { ApplicationConfig } from '@angular/core';
import { provideHttpClient } from '@angular/common/http';

export const appConfig: ApplicationConfig = {
  providers: [
    provideHttpClient()
  ]
};
```

Import:

```typescript
import {
  HttpClient,
  HttpHeaders,
  HttpParams
} from '@angular/common/http';
```

## 12.3 Create an Employee Service

```typescript
import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Employee {
  id: number;
  name: string;
  email: string;
  department: string;
}

@Injectable({
  providedIn: 'root'
})
export class EmployeeService {

  private http = inject(HttpClient);

  private apiUrl =
    'https://api.example.com/api/employees';

  getEmployees(): Observable<Employee[]> {

    return this.http.get<Employee[]>(this.apiUrl);

  }

  getEmployeeById(id: number): Observable<Employee> {

    return this.http.get<Employee>(
      `${this.apiUrl}/${id}`
    );

  }

  createEmployee(employee: Employee): Observable<Employee> {

    return this.http.post<Employee>(
      this.apiUrl,
      employee
    );

  }

  updateEmployee(
    id: number,
    employee: Employee
  ): Observable<Employee> {

    return this.http.put<Employee>(
      `${this.apiUrl}/${id}`,
      employee
    );

  }

  updateEmployeePartial(
    id: number,
    data: Partial<Employee>
  ): Observable<Employee> {

    return this.http.patch<Employee>(
      `${this.apiUrl}/${id}`,
      data
    );

  }

  deleteEmployee(id: number): Observable<void> {

    return this.http.delete<void>(
      `${this.apiUrl}/${id}`
    );

  }

}
```

---

# 13. HTTP REQUEST METHODS

| Method | Purpose | Example |
|---|---|---|
| GET | Retrieve data | Get employee |
| POST | Create resource | Create employee |
| PUT | Replace resource | Update complete employee |
| PATCH | Partially update resource | Update employee email |
| DELETE | Delete resource | Delete employee |

## 13.1 GET Request

```typescript
this.http.get<Employee[]>(
  '/api/employees'
);
```

## 13.2 POST Request

```typescript
this.http.post<Employee>(
  '/api/employees',
  employee
);
```

## 13.3 PUT Request

```typescript
this.http.put<Employee>(
  '/api/employees/101',
  employee
);
```

## 13.4 PATCH Request

```typescript
this.http.patch<Employee>(
  '/api/employees/101',
  {
    email: 'new@example.com'
  }
);
```

## 13.5 DELETE Request

```typescript
this.http.delete<void>(
  '/api/employees/101'
);
```

---

# 14. HTTP HEADERS AND PARAMETERS

## 14.1 HttpHeaders

Headers carry metadata with HTTP requests.

Example:

```typescript
const headers = new HttpHeaders({
  'Content-Type': 'application/json',
  'Accept': 'application/json'
});

this.http.get<Employee[]>(
  '/api/employees',
  { headers }
);
```

## 14.2 HttpParams

Used to pass query parameters.

```typescript
const params = new HttpParams()
  .set('page', 1)
  .set('size', 10)
  .set('status', 'ACTIVE');

this.http.get<Employee[]>(
  '/api/employees',
  { params }
);
```

Generated URL:

`/api/employees?page=1&size=10&status=ACTIVE`

## 14.3 Custom Headers and Parameters

```typescript
const headers = new HttpHeaders()
  .set('X-Client-Version', '1.0');

const params = new HttpParams()
  .set('department', 'IT');

this.http.get<Employee[]>(
  '/api/employees',
  {
    headers,
    params
  }
);
```

Important: HttpHeaders and HttpParams are immutable. Methods such as set() and append() return new instances.

---

# 15. HTTP RESPONSE HANDLING

## 15.1 Observe Full Response

```typescript
this.http.get<Employee[]>(
  '/api/employees',
  {
    observe: 'response'
  }
).subscribe(response => {

  console.log(response.status);
  console.log(response.headers);
  console.log(response.body);

});
```

## 15.2 Response Types

HttpClient supports:

- body
- response
- events

Example:

```typescript
this.http.get('/api/employees', {
  observe: 'response'
});
```

For file downloads:

```typescript
this.http.get('/api/report', {
  responseType: 'blob'
});
```

For text:

```typescript
this.http.get('/api/message', {
  responseType: 'text'
});
```

---

# 16. HTTP ERROR HANDLING

## 16.1 HttpErrorResponse

Angular uses HttpErrorResponse to represent HTTP failures.

Common status codes:

| Status | Meaning |
|---|---|
| 400 | Bad Request |
| 401 | Unauthorized |
| 403 | Forbidden |
| 404 | Not Found |
| 409 | Conflict |
| 422 | Unprocessable Content |
| 500 | Internal Server Error |
| 502 | Bad Gateway |
| 503 | Service Unavailable |

## 16.2 Error Handling with catchError

```typescript
import { catchError, throwError } from 'rxjs';
import { HttpErrorResponse } from '@angular/common/http';

getEmployees(): Observable<Employee[]> {

  return this.http.get<Employee[]>(this.apiUrl).pipe(

    catchError((error: HttpErrorResponse) => {

      console.error('API Error:', error.message);

      return throwError(() => error);

    })

  );

}
```

## 16.3 Centralized Error Handling

Instead of handling every API error separately, implement a global HTTP interceptor.

Example:

```typescript
export const errorInterceptor: HttpInterceptorFn =
  (req, next) => {

    return next(req).pipe(

      catchError((error: HttpErrorResponse) => {

        if (error.status === 401) {
          console.log('Unauthorized');
        }

        if (error.status === 403) {
          console.log('Forbidden');
        }

        if (error.status >= 500) {
          console.log('Server error');
        }

        return throwError(() => error);

      })

    );

  };
```

---

# 17. HTTP INTERCEPTORS

## 17.1 What is an HTTP Interceptor?

An interceptor intercepts outgoing HTTP requests and incoming HTTP responses.

It provides a centralized mechanism for modifying or processing HTTP communication.

Architecture:

Angular Component
       |
       v
Angular Service
       |
       v
HTTP Interceptor
       |
       v
Backend API
       |
       v
HTTP Interceptor
       |
       v
Angular Service
       |
       v
Component

## 17.2 Common Use Cases

- Add JWT access token.
- Add common HTTP headers.
- Logging.
- Centralized error handling.
- Retry failed requests.
- Loading indicators.
- Request caching.
- Request/response transformation.
- Correlation IDs.

## 17.3 Functional HTTP Interceptor

Recommended modern approach:

```typescript
import { HttpInterceptorFn } from '@angular/common/http';

export const loggingInterceptor: HttpInterceptorFn =
  (req, next) => {

    console.log('Outgoing Request:', req.url);

    return next(req);

  };
```

Register:

```typescript
import {
  provideHttpClient,
  withInterceptors
} from '@angular/common/http';

export const appConfig: ApplicationConfig = {

  providers: [

    provideHttpClient(
      withInterceptors([
        loggingInterceptor
      ])
    )

  ]

};
```

## 17.4 Class-Based Interceptor

```typescript
import {
  HttpInterceptor,
  HttpRequest,
  HttpHandler,
  HttpEvent
} from '@angular/common/http';

import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable()
export class LoggingInterceptor
  implements HttpInterceptor {

  intercept(
    req: HttpRequest<any>,
    next: HttpHandler
  ): Observable<HttpEvent<any>> {

    console.log('Request:', req.url);

    return next.handle(req);

  }

}
```

Registration:

```typescript
import {
  provideHttpClient,
  withInterceptorsFromDi
} from '@angular/common/http';

export const appConfig: ApplicationConfig = {

  providers: [

    provideHttpClient(
      withInterceptorsFromDi()
    ),

    {
      provide: HTTP_INTERCEPTORS,
      useClass: LoggingInterceptor,
      multi: true
    }

  ]

};
```

Note: HTTP_INTERCEPTORS and HttpInterceptor must be imported from @angular/common/http.

## 17.5 Functional vs Class-Based Interceptors

| Functional | Class-Based |
|---|---|
| HttpInterceptorFn | HttpInterceptor |
| Uses inject() | Uses constructor injection |
| Registered using withInterceptors() | Registered using HTTP_INTERCEPTORS |
| Recommended for modern applications | Useful for existing applications |
| Less boilerplate | Class-based structure |

---

# 18. AUTHENTICATION AND JWT INTERCEPTOR

## 18.1 Why JWT Interceptor?

Suppose an application makes 20 API calls.

Without an interceptor, developers may manually add the Authorization header to each request.

With an interceptor, the token can be attached centrally.

## 18.2 Auth Service

```typescript
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  getAccessToken(): string | null {
    return sessionStorage.getItem('access_token');
  }

}
```

## 18.3 JWT Interceptor

```typescript
import { inject } from '@angular/core';
import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn =
  (req, next) => {

    const authService = inject(AuthService);

    const token = authService.getAccessToken();

    if (!token) {
      return next(req);
    }

    const clonedRequest = req.clone({

      setHeaders: {
        Authorization: `Bearer ${token}`
      }

    });

    return next(clonedRequest);

  };
```

Important:

- HttpRequest is immutable.
- Use clone() to modify the request.
- Do not attach tokens to unrelated external domains.
- Prefer secure token storage strategies appropriate to the application's threat model.
- HttpOnly, Secure, SameSite cookies can reduce JavaScript token exposure, but require CSRF protections where applicable.

## 18.4 Why clone()?

HttpRequest is immutable.

Incorrect:

```typescript
req.headers.set(
  'Authorization',
  'Bearer token'
);
```

Correct:

```typescript
const clonedRequest = req.clone({
  setHeaders: {
    Authorization: 'Bearer token'
  }
});
```

---

# 19. REQUEST AND RESPONSE TRANSFORMATION

## 19.1 Modify Request

```typescript
export const customHeaderInterceptor: HttpInterceptorFn =
  (req, next) => {

    const modifiedRequest = req.clone({

      setHeaders: {
        'X-Application': 'EmployeePortal'
      }

    });

    return next(modifiedRequest);

  };
```

## 19.2 Modify Response

```typescript
export const responseInterceptor: HttpInterceptorFn =
  (req, next) => {

    return next(req).pipe(

      map(event => {

        if (event instanceof HttpResponse) {

          console.log('Response:', event.body);

        }

        return event;

      })

    );

  };
```

Important:

Response transformation should preserve the expected response contract and should not unintentionally change the data expected by other services.

---

# 20. RETRY, TIMEOUT AND CACHING INTERCEPTORS

## 20.1 Retry Interceptor

Retry transient failures.

```typescript
export const retryInterceptor: HttpInterceptorFn =
  (req, next) => {

    return next(req).pipe(

      retry({
        count: 2,
        delay: 1000
      })

    );

  };
```

Important:

Do not blindly retry non-idempotent POST requests. A retry can create duplicate resources if the server processed the original request but the response was lost.

Use idempotency keys where appropriate.

## 20.2 Timeout Interceptor

```typescript
export const timeoutInterceptor: HttpInterceptorFn =
  (req, next) => {

    return next(req).pipe(
      timeout(10000)
    );

  };
```

## 20.3 Loading Indicator Interceptor

```typescript
export const loadingInterceptor: HttpInterceptorFn =
  (req, next) => {

    const loadingService = inject(LoadingService);

    loadingService.show();

    return next(req).pipe(

      finalize(() => {
        loadingService.hide();
      })

    );

  };
```

Important:

For concurrent requests, a boolean loading flag is insufficient. Use a request counter or reference-counted loading mechanism.

## 20.4 Caching Interceptor

Concept:

1. Check whether a GET request exists in cache.
2. If available, return cached response.
3. Otherwise call backend.
4. Store successful response.
5. Return response.

Example:

```typescript
@Injectable({
  providedIn: 'root'
})
export class HttpCacheService {

  private cache =
    new Map<string, HttpResponse<unknown>>();

  get(key: string) {
    return this.cache.get(key);
  }

  set(
    key: string,
    response: HttpResponse<unknown>
  ) {
    this.cache.set(key, response);
  }

  clear() {
    this.cache.clear();
  }

}
```

Production considerations:

- Cache only suitable requests.
- Include query parameters in cache keys.
- Set expiration policies.
- Invalidate after mutations.
- Avoid caching user-specific sensitive responses incorrectly.

---

# 21. MULTIPLE INTERCEPTORS AND EXECUTION ORDER

Configuration:

```typescript
provideHttpClient(
  withInterceptors([
    authInterceptor,
    loggingInterceptor,
    errorInterceptor
  ])
)
```

Request execution:

authInterceptor
      |
      v
loggingInterceptor
      |
      v
errorInterceptor
      |
      v
Backend API

Response execution is reversed:

Backend API
      |
      v
errorInterceptor
      |
      v
loggingInterceptor
      |
      v
authInterceptor

Important interview concept:

- Request processing follows the configured interceptor order.
- Response processing flows in reverse order.
- Interceptor chains allow each interceptor to perform logic before and after next(req).

---

# 22. HTTP CLIENT TESTING

Angular provides HttpTestingController to test HTTP requests without calling a real backend.

Configure testing:

```typescript
import { TestBed } from '@angular/core/testing';
import {
  provideHttpClient
} from '@angular/common/http';

import {
  provideHttpClientTesting,
  HttpTestingController
} from '@angular/common/http/testing';

beforeEach(() => {

  TestBed.configureTestingModule({

    providers: [
      EmployeeService,
      provideHttpClient(),
      provideHttpClientTesting()
    ]

  });

});
```

Test:

```typescript
describe('EmployeeService', () => {

  let service: EmployeeService;
  let httpMock: HttpTestingController;

  beforeEach(() => {

    service = TestBed.inject(EmployeeService);

    httpMock = TestBed.inject(HttpTestingController);

  });

  it('should fetch employees', () => {

    const mockEmployees = [
      {
        id: 1,
        name: 'Naren',
        email: 'naren@example.com',
        department: 'IT'
      }
    ];

    service.getEmployees().subscribe(employees => {

      expect(employees.length).toBe(1);
      expect(employees[0].name).toBe('Naren');

    });

    const req = httpMock.expectOne(
      'https://api.example.com/api/employees'
    );

    expect(req.request.method).toBe('GET');

    req.flush(mockEmployees);

    httpMock.verify();

  });

});
```

Important: Register provideHttpClient() before provideHttpClientTesting().

---

# 23. INTERNATIONALIZATION (i18n)

## 23.1 What is Internationalization?

Internationalization is the process of designing an application so that it can support multiple languages and regional formats.

Example:

Employee Management Portal:

- English
- Telugu
- Hindi
- French

Internationalization is commonly abbreviated as i18n.

Localization is commonly abbreviated as l10n.

## 23.2 Internationalization vs Localization

| Internationalization | Localization |
|---|---|
| Designing application for multiple locales | Adapting application for a specific locale |
| Technical preparation | Language and regional adaptation |
| Supports translation infrastructure | Provides translated content and regional formatting |

## 23.3 Angular Built-in i18n

Angular provides built-in internationalization support using:

- i18n attributes.
- $localize.
- Angular CLI extraction.
- XLIFF translation files.
- Locale-specific builds.

Example:

```html
<h1 i18n="@@employeeTitle">
  Employee Management
</h1>

<button i18n="@@addEmployee">
  Add Employee
</button>
```

## 23.4 i18n with Interpolation

```html
<p i18n="@@welcomeMessage">
  Welcome {{ employeeName }}!
</p>
```

## 23.5 i18n with Meaning and Description

```html
<h1 i18n="Page heading|Main dashboard title@@dashboardTitle">
  Dashboard
</h1>
```

Format:

```text
i18n="meaning|description@@customId"
```

- Meaning: Context for translators.
- Description: Additional information.
- Custom ID: Stable translation identifier.

## 23.6 i18n with Attributes

```html
<input
  placeholder="Enter employee name"
  i18n-placeholder="@@employeePlaceholder"
/>
```

## 23.7 i18n with $localize

TypeScript:

```typescript
const message =
  $localize`:@@welcomeMessage:Welcome to Employee Portal`;
```

Use in component:

```typescript
export class DashboardComponent {

  welcomeMessage =
    $localize`:@@welcome:Welcome to Dashboard`;

}
```

## 23.8 Extract Translation Files

Angular CLI:

```bash
ng extract-i18n
```

This extracts translatable text into an XLIFF file.

Example output:

```text
messages.xlf
```

## 23.9 Configure Locales

Example angular.json configuration:

```json
{
  "projects": {
    "employee-app": {
      "i18n": {
        "sourceLocale": "en-US",
        "locales": {
          "te": "src/locale/messages.te.xlf",
          "fr": "src/locale/messages.fr.xlf"
        }
      }
    }
  }
}
```

The exact build configuration depends on the Angular CLI project setup.

## 23.10 Build for Different Locales

```bash
ng build --localize
```

Angular creates locale-specific application builds.

Important:

Angular's built-in i18n is primarily build-time localization. It is not designed for seamless runtime language switching within the same already-built application instance.

For runtime switching, consider a runtime translation library or a custom translation service.

---

# 24. ANGULAR LOCALIZATION

## 24.1 Locale Registration

Angular uses locale data for formatting dates, numbers, and currencies.

Example:

```typescript
import {
  registerLocaleData
} from '@angular/common';

import localeFr from '@angular/common/locales/fr';

registerLocaleData(localeFr);
```

## 24.2 LOCALE_ID

```typescript
import {
  LOCALE_ID,
  ApplicationConfig
} from '@angular/core';

export const appConfig: ApplicationConfig = {

  providers: [

    {
      provide: LOCALE_ID,
      useValue: 'en-US'
    }

  ]

};
```

Important:

LOCALE_ID configures locale-sensitive formatting. Changing it dynamically is not the same as switching the language of all translated UI text.

## 24.3 DatePipe

```html
<p>{{ today | date:'fullDate' }}</p>
```

## 24.4 CurrencyPipe

```html
<p>{{ salary | currency:'INR' }}</p>
```

## 24.5 DecimalPipe

```html
<p>{{ amount | number:'1.2-2' }}</p>
```

## 24.6 PercentPipe

```html
<p>{{ completion | percent }}</p>
```

---

# 25. DYNAMIC LANGUAGE SWITCHING

For runtime language switching, a translation library such as ngx-translate can be used.

Install:

```bash
npm install @ngx-translate/core @ngx-translate/http-loader
```

Example translation files:

src/assets/i18n/en.json:

```json
{
  "TITLE": "Employee Management",
  "ADD_EMPLOYEE": "Add Employee",
  "DELETE_EMPLOYEE": "Delete Employee"
}
```

src/assets/i18n/te.json:

```json
{
  "TITLE": "ఉద్యోగుల నిర్వహణ",
  "ADD_EMPLOYEE": "ఉద్యోగిని జోడించండి",
  "DELETE_EMPLOYEE": "ఉద్యోగిని తొలగించండి"
}
```

Configure the translation loader according to the installed ngx-translate version.

Example component usage:

```typescript
import { Component, inject } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';

@Component({
  selector: 'app-root',
  standalone: true,
  template: `
    <h1>{{ 'TITLE' | translate }}</h1>

    <button (click)="changeLanguage('en')">
      English
    </button>

    <button (click)="changeLanguage('te')">
      తెలుగు
    </button>
  `
})
export class AppComponent {

  private translate = inject(TranslateService);

  constructor() {

    this.translate.addLangs(['en', 'te']);

    this.translate.setDefaultLang('en');

    this.translate.use('en');

  }

  changeLanguage(language: string): void {

    this.translate.use(language);

  }

}
```

Note: The exact provider and loader setup varies across ngx-translate versions. Verify the setup against the installed version.

## 25.1 Built-in i18n vs ngx-translate

| Angular i18n | ngx-translate |
|---|---|
| Built into Angular | Third-party library |
| Build-time localization | Runtime language switching |
| Locale-specific builds | Can change language without rebuilding |
| Strong CLI extraction support | JSON-based translation resources commonly used |
| Suitable for statically localized deployments | Suitable for applications requiring dynamic language changes |

---

# 26. ENVIRONMENT CONFIGURATION

Angular environments allow configuration for different deployment stages.

Typical environments:

- Development
- Testing
- Staging
- Production

Example:

environment.ts:

```typescript
export const environment = {

  production: false,

  apiUrl: 'http://localhost:8080/api'

};
```

environment.prod.ts:

```typescript
export const environment = {

  production: true,

  apiUrl: 'https://api.example.com/api'

};
```

Usage:

```typescript
import { environment } from '../environments/environment';

private apiUrl = environment.apiUrl;
```

Important:

Environment variables bundled into frontend code are publicly accessible. Never store passwords, private keys, or backend secrets in Angular environment files.

---

# 27. SECURITY BEST PRACTICES

## 27.1 Route Guards Are Not Backend Security

Angular guards control navigation in the client.

A user can modify frontend code or directly call backend APIs.

Therefore:

- Validate JWT on the backend.
- Validate roles and permissions on the backend.
- Apply authorization at API level.
- Never trust frontend role checks alone.

## 27.2 XSS Protection

Angular provides built-in sanitization for many template binding contexts.

Avoid:

```typescript
element.innerHTML = userInput;
```

Use Angular templates and safe binding mechanisms.

Avoid bypassSecurityTrustHtml unless the content has been appropriately reviewed and sanitized.

## 27.3 CSRF Protection

For cookie-based authentication:

- Configure SameSite cookies appropriately.
- Use Secure and HttpOnly flags.
- Implement CSRF protection.
- Validate Origin/Referer where appropriate.

## 27.4 CORS

CORS is enforced by browsers and configured on the backend.

Angular cannot independently bypass backend CORS restrictions.

---

# 28. PERFORMANCE OPTIMIZATION

Important Angular routing and HTTP performance techniques:

1. Lazy loading.
2. Preloading strategies.
3. Route-level code splitting.
4. Avoid unnecessary HTTP requests.
5. Cache suitable GET responses.
6. Use pagination.
7. Cancel obsolete HTTP requests.
8. Use RxJS switchMap for changing search queries.
9. Use OnPush change detection where appropriate.
10. Use trackBy or @for track expressions for efficient rendering.

Example:

```typescript
this.searchControl.valueChanges.pipe(

  debounceTime(300),

  distinctUntilChanged(),

  switchMap(search =>
    this.employeeService.searchEmployees(search ?? '')
  )

).subscribe(result => {

  this.employees = result;

});
```

Why switchMap?

When a new search value arrives, switchMap unsubscribes from the previous inner observable. This is useful for avoiding stale search responses and cancelling supported in-flight HTTP requests.

---

# 29. REAL-WORLD EMPLOYEE MANAGEMENT IMPLEMENTATION

## 29.1 Application Route Structure

```text
/
├── login
├── dashboard
├── employees
│   ├── list
│   ├── create
│   ├── :id
│   └── :id/edit
├── departments
├── reports
├── admin
│   ├── users
│   └── roles
└── settings
```

## 29.2 Suggested Guard Mapping

| Route | Guard |
|---|---|
| /login | Guest-only guard, if required |
| /dashboard | AuthGuard |
| /employees | AuthGuard |
| /employees/create | AuthGuard + role authorization |
| /admin | AuthGuard + AdminGuard |
| /reports | AuthGuard + permission check |

## 29.3 Suggested Interceptor Mapping

| Interceptor | Responsibility |
|---|---|
| AuthInterceptor | Attach authentication credentials |
| LoggingInterceptor | Log requests and responses |
| ErrorInterceptor | Centralized error handling |
| LoadingInterceptor | Manage global loading state |
| RetryInterceptor | Retry suitable transient failures |
| CacheInterceptor | Cache selected GET requests |

## 29.4 Suggested Architecture

```text
Angular Application
       |
       v
Components
       |
       v
Services
       |
       v
HttpClient
       |
       v
Interceptors
       |
       v
Spring Boot REST APIs
       |
       v
Security Filter Chain
       |
       v
JWT Authentication
       |
       v
Spring Security Authorization
       |
       v
Service Layer
       |
       v
Repository Layer
       |
       v
Database
```

---

# 30. SENIOR-LEVEL INTERVIEW QUESTIONS

## Routing

1. What is Angular Router?
2. Explain how Angular routing works internally.
3. What is RouterOutlet?
4. Difference between RouterLink and Router.navigate().
5. Difference between ActivatedRoute and Router.
6. Difference between snapshot and observable route parameters.
7. What are query parameters?
8. What are child routes?
9. Explain lazy loading.
10. Difference between loadComponent and loadChildren.
11. What is route preloading?
12. Explain PreloadAllModules.
13. What are auxiliary routes?
14. What is a wildcard route?
15. Explain pathMatch.
16. What are Router events?
17. How do you implement breadcrumbs?
18. How do you preserve query parameters?
19. What is RouteReuseStrategy?
20. How do you handle 404 pages?

## Route Guards

21. What are Angular route guards?
22. Explain CanActivate.
23. Explain CanActivateChild.
24. Explain CanDeactivate.
25. Explain CanMatch.
26. What is the difference between CanMatch and CanActivate?
27. What is the difference between CanLoad and CanMatch?
28. Functional guard vs class-based guard?
29. How do you implement role-based authorization?
30. How do you prevent navigation when a form is dirty?
31. Can a guard return an Observable?
32. Can a guard return a Promise?
33. What happens when a guard returns false?
34. Why should you return a UrlTree instead of manually navigating from a guard?
35. Are route guards sufficient for application security?

## Resolvers

36. What is a route resolver?
37. Why do we use resolvers?
38. Resolver vs API call inside a component?
39. Can a resolver return an Observable?
40. What happens if a resolver fails?
41. How do you access resolved data?

## HTTP Client

42. What is Angular HttpClient?
43. How do you configure HttpClient in standalone Angular?
44. Difference between GET and POST?
45. Difference between PUT and PATCH?
46. What are HttpHeaders?
47. What are HttpParams?
48. Why are HttpHeaders and HttpParams immutable?
49. What is HttpErrorResponse?
50. How do you handle HTTP errors?
51. What is observe: response?
52. What is responseType?
53. How do you download files using HttpClient?
54. How do you upload files?
55. How do you cancel HTTP requests?
56. How do you implement pagination?

## HTTP Interceptors

57. What is an HTTP interceptor?
58. What are the real-world use cases of interceptors?
59. Functional vs class-based interceptors?
60. How do you add JWT tokens?
61. Why is HttpRequest immutable?
62. Why do we use clone()?
63. How do you implement centralized error handling?
64. How do you implement a loading interceptor?
65. How do you implement retry logic?
66. How do multiple interceptors execute?
67. What is the request and response execution order?
68. How do you implement caching?
69. How do you avoid infinite interceptor loops?
70. How do you exclude external API requests from authentication headers?
71. Can interceptors modify responses?
72. How do you test interceptors?

## Internationalization

73. What is internationalization?
74. Difference between i18n and l10n?
75. What is Angular built-in i18n?
76. What is the i18n attribute?
77. What is $localize?
78. How do you extract translation files?
79. What is XLIFF?
80. What is LOCALE_ID?
81. What is registerLocaleData?
82. How do you format dates and currencies?
83. Built-in Angular i18n vs ngx-translate?
84. How do you implement runtime language switching?
85. How do you handle pluralization?
86. How do you handle date and number formats across locales?

## Architecture and Scenario-Based Questions

87. How would you design authentication in a large Angular application?
88. How would you implement role-based access control?
89. How would you protect admin routes?
90. How would you implement token refresh?
91. How would you prevent multiple simultaneous token refresh requests?
92. How would you handle a 401 response globally?
93. How would you implement global loading indicators?
94. How would you handle APIs that return different error formats?
95. How would you implement API request caching?
96. How would you prevent duplicate HTTP requests?
97. How would you implement language switching without reloading the application?
98. How would you implement lazy loading for a large enterprise application?
99. How would you optimize application startup?
100. How would you handle navigation when unsaved form data exists?

---

# 31. PRACTICAL CODING TASKS

Implement these tasks independently to prepare for senior-level interviews.

## Routing Tasks

1. Create an Employee Management routing configuration.
2. Implement nested child routes.
3. Implement lazy loading using loadChildren.
4. Implement standalone component lazy loading using loadComponent.
5. Read route parameters and query parameters.
6. Implement pagination using query parameters.
7. Implement a custom 404 component.
8. Implement navigation breadcrumbs.
9. Implement a global navigation loading indicator.
10. Implement route-level data resolvers.

## Guard Tasks

11. Implement an authentication guard.
12. Implement a role-based admin guard.
13. Implement a CanActivateChild guard.
14. Implement a CanDeactivate guard for unsaved forms.
15. Implement a CanMatch guard for feature flags.
16. Implement a returnUrl-based login redirection.

## HTTP Tasks

17. Create an EmployeeService with CRUD operations.
18. Implement pagination and filtering.
19. Implement centralized HTTP error handling.
20. Implement JWT authentication interceptor.
21. Implement a global loading interceptor.
22. Implement a retry interceptor.
23. Implement an HTTP caching interceptor.
24. Implement token refresh with concurrent request handling.
25. Write unit tests using HttpTestingController.

## i18n Tasks

26. Configure English and Telugu translations.
27. Extract Angular translation files.
28. Implement date and currency localization.
29. Implement runtime language switching.
30. Implement pluralization and translation parameters.

---

# 32. FINAL REVISION CHECKLIST

## Routing
- [ ] Routes configuration
- [ ] RouterOutlet
- [ ] RouterLink
- [ ] RouterLinkActive
- [ ] Route parameters
- [ ] Query parameters
- [ ] Child routes
- [ ] Lazy loading
- [ ] Preloading
- [ ] Auxiliary routes
- [ ] Router events
- [ ] Route resolvers

## Guards
- [ ] CanActivate
- [ ] CanActivateChild
- [ ] CanDeactivate
- [ ] CanMatch
- [ ] Functional guards
- [ ] Role-based authorization
- [ ] Unsaved form protection
- [ ] Redirect using UrlTree

## HTTP Client
- [ ] provideHttpClient
- [ ] GET
- [ ] POST
- [ ] PUT
- [ ] PATCH
- [ ] DELETE
- [ ] HttpHeaders
- [ ] HttpParams
- [ ] HttpErrorResponse
- [ ] Response handling
- [ ] HTTP testing

## Interceptors
- [ ] Functional interceptors
- [ ] Class-based interceptors
- [ ] JWT interceptor
- [ ] Error interceptor
- [ ] Logging interceptor
- [ ] Loading interceptor
- [ ] Retry interceptor
- [ ] Cache interceptor
- [ ] Interceptor execution order
- [ ] Token refresh

## Internationalization
- [ ] Angular built-in i18n
- [ ] i18n attributes
- [ ] $localize
- [ ] Translation extraction
- [ ] XLIFF
- [ ] LOCALE_ID
- [ ] registerLocaleData
- [ ] DatePipe
- [ ] CurrencyPipe
- [ ] Runtime language switching
- [ ] ngx-translate

---

END OF GUIDE
