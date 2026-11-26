# Angular 18 – Content Projection, Dynamic Templates, View Queries & Dynamic Components

**Target:** 5+ Years Experience | Senior Angular Developer | Product-Based Company Interviews

**Example Application:** Dynamic Dashboard / Widget Management System

---

# Table of Contents

1. Content Projection
2. ng-content
3. Multiple Content Projection
4. ng-content select
5. ngProjectAs
6. Content Projection vs Input Properties
7. ng-template
8. TemplateRef
9. ngTemplateOutlet
10. ngTemplateOutletContext
11. ng-container
12. ViewContainerRef
13. createEmbeddedView()
14. Dynamic Component Creation
15. createComponent()
16. ViewChild
17. ViewChildren
18. ContentChild
19. ContentChildren
20. ViewChild vs ContentChild
21. static – Static vs Dynamic Queries
22. read Option
23. QueryList
24. ElementRef
25. Renderer2
26. Angular Lifecycle Hooks and Queries
27. Complete Concept Comparison
28. End-to-End Dynamic Dashboard Project
29. ngComponentOutlet
30. Additional Important Concepts
31. Signal-Based Queries
32. Senior Angular Interview Questions
33. Scenario-Based Interview Questions
34. Practical Coding Exercises
35. Final Revision Checklist

---

# 1. Understanding the Three Rendering Mechanisms

Angular provides different mechanisms to render reusable and dynamic UI.

## 1.1 Content Projection – ng-content

The parent provides HTML content, and the child decides where that content appears.

```html
<!-- Parent -->
<app-card>
  <h2>Employee Details</h2>
  <p>John - Java Developer</p>
</app-card>
```

```html
<!-- Child -->
<div class="card">
  <ng-content></ng-content>
</div>
```

Use cases:
- Reusable cards.
- Modals.
- Dialog boxes.
- Custom layouts.
- Reusable tables.

## 1.2 Template Rendering – ngTemplateOutlet

The parent defines a template, and Angular renders it when required.

```html
<ng-template #employeeTemplate>
  <h2>Employee Details</h2>
</ng-template>

<ng-container
  *ngTemplateOutlet="employeeTemplate">
</ng-container>
```

Use cases:
- Reusable table rows.
- Dynamic dashboard templates.
- Custom dropdown options.
- Loading and error templates.

## 1.3 Dynamic View Creation – ViewContainerRef

Angular creates and manages views programmatically.

```typescript
this.container.createEmbeddedView(
  this.employeeTemplate
);
```

Or create a component:

```typescript
this.container.createComponent(
  EmployeeWidgetComponent
);
```

Use cases:
- Dynamic dashboards.
- Plugin-based applications.
- Dynamic forms.
- Configurable widgets.
- Runtime component loading.

## 1.4 Key Differences

| Feature | ng-content | ngTemplateOutlet | ViewContainerRef |
|---|---|---|---|
| Purpose | Project parent content | Render an existing template | Manage dynamic views |
| Rendering | Projection | Template instantiation | Programmatic creation |
| Runtime creation | No | Yes, declaratively | Yes, programmatically |
| Data context | Parent bindings | Template context | Embedded view context |
| Component creation | No | No | Yes |
| Best use case | Reusable layouts | Reusable templates | Dynamic component management |

---

# 2. Content Projection – ng-content

## 2.1 What is Content Projection?

Content projection is an Angular mechanism that allows a parent component to pass HTML content into a child component.

Instead of hardcoding content inside the child, we define a placeholder using ng-content.

### Real-world use cases

- Reusable modal components.
- Custom cards.
- Dialog boxes.
- Reusable page layouts.
- Custom dropdowns.
- Reusable table components.

### Example: Basic Content Projection

**card.component.ts**

```typescript
import { Component } from '@angular/core';

@Component({
  selector: 'app-card',
  standalone: true,
  template: `
    <div class="card">
      <h2>Employee Card</h2>

      <ng-content></ng-content>
    </div>
  `
})
export class CardComponent {}
```

**app.component.ts**

```typescript
import { Component } from '@angular/core';
import { CardComponent } from './card.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CardComponent],
  template: `
    <app-card>
      <h3>John</h3>
      <p>Software Engineer</p>
      <button>View Profile</button>
    </app-card>
  `
})
export class AppComponent {}
```

**Rendered output:**

```html
<div class="card">
  <h2>Employee Card</h2>

  <h3>John</h3>
  <p>Software Engineer</p>
  <button>View Profile</button>
</div>
```

### Internal execution

1. Parent provides HTML inside app-card.
2. Angular identifies the ng-content placeholder.
3. Angular projects the supplied content into the placeholder.
4. Child controls the layout.
5. Parent controls the projected content.

Important: Projected content belongs to the parent's view and retains the parent's binding and injection context.

---

# 3. Multiple Content Projection – ng-content select

What if a reusable component has different sections?

For example, a modal needs:
- Header.
- Body.
- Footer.

We can use multiple ng-content elements with select.

### Child – modal.component.ts

```typescript
import { Component } from '@angular/core';

@Component({
  selector: 'app-modal',
  standalone: true,
  template: `
    <div class="modal">

      <div class="modal-header">
        <ng-content select="[modal-header]"></ng-content>
      </div>

      <div class="modal-body">
        <ng-content select="[modal-body]"></ng-content>
      </div>

      <div class="modal-footer">
        <ng-content select="[modal-footer]"></ng-content>
      </div>

    </div>
  `
})
export class ModalComponent {}
```

### Parent – app.component.ts

```typescript
import { Component } from '@angular/core';
import { ModalComponent } from './modal.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [ModalComponent],
  template: `
    <app-modal>

      <h2 modal-header>
        Delete Employee
      </h2>

      <p modal-body>
        Are you sure you want to delete this employee?
      </p>

      <div modal-footer>
        <button>Cancel</button>
        <button>Delete</button>
      </div>

    </app-modal>
  `
})
export class AppComponent {}
```

## 3.1 Selector Variations

| Selector | Meaning |
|---|---|
| select="h2" | Selects h2 elements |
| select=".header" | Selects elements with header class |
| select="#title" | Selects element with title ID |
| select="[header]" | Selects elements with header attribute |
| select="button.primary" | Selects primary buttons |
| select="[header], [title]" | Selects either matching attribute |
| select="app-header" | Selects a component element |

## 3.2 Important Interview Points

1. A single ng-content is enough for basic projection.
2. Multiple placeholders support named projection slots.
3. Angular matches projected content against projection selectors.
4. Unmatched content can go into an unqualified ng-content slot.
5. If no matching slot exists, unmatched content is not rendered.
6. Content projection is not a runtime template creation mechanism.

---

# 4. ngProjectAs

## 4.1 What is ngProjectAs?

ngProjectAs allows us to override the selector used by Angular to match projected content.

Consider the child component:

```html
<ng-content select="[modal-header]"></ng-content>
```

But the parent has a different element:

```html
<app-title>
  Delete Employee
</app-title>
```

We can use ngProjectAs:

```html
<app-modal>

  <app-title ngProjectAs="[modal-header]">
    Delete Employee
  </app-title>

</app-modal>
```

Angular treats this element as if it matched the modal-header selector for projection purposes.

### Important points

- Changes projection matching.
- Does not change the actual DOM element.
- Does not add the modal-header attribute.
- Accepts a static selector.
- Does not dynamically evaluate selectors.

### Real-world use case

Integrating an existing custom component with a reusable component that expects a specific projection selector.

---

# 5. Content Projection vs Input Properties

These are two different ways of passing information from parent to child.

| Input Properties | Content Projection |
|---|---|
| Passes data | Passes HTML/content |
| Uses @Input() | Uses ng-content |
| Child controls data rendering | Parent provides content structure |
| Useful for configuration | Useful for reusable layouts |

Example:

```typescript
@Input() title = '';
```

```html
<app-card title="Employee Details">
  <p>Employee information</p>
</app-card>
```

Use Input for data and configuration.

Use content projection when the parent should customize the actual markup.

---

# 6. ng-template

## 6.1 What is ng-template?

ng-template defines a template that Angular does not render immediately.

It is a reusable template definition that can be instantiated later.

```html
<ng-template>
  <h2>Hello Angular</h2>
  <p>This content is not rendered automatically.</p>
</ng-template>
```

The content will not appear in the DOM simply because it is declared.

It needs to be instantiated using:

- ngTemplateOutlet.
- ViewContainerRef.createEmbeddedView().
- Structural directives or other Angular rendering mechanisms.

## 6.2 ng-template vs Normal HTML

| Normal HTML | ng-template |
|---|---|
| Renders immediately | Does not render automatically |
| Creates DOM elements | Defines a template |
| Can be styled directly | Only rendered content creates DOM |
| Used for normal UI | Used for reusable/dynamic UI |

---

# 7. TemplateRef

## 7.1 What is TemplateRef?

TemplateRef is an Angular class representing an embedded template.

It allows us to reference a declared ng-template and instantiate it.

### Example

```typescript
import {
  Component,
  TemplateRef,
  ViewChild
} from '@angular/core';

@Component({
  selector: 'app-root',
  standalone: true,
  template: `
    <ng-template #employeeTemplate>
      <h3>John</h3>
      <p>Java Developer</p>
    </ng-template>
  `
})
export class AppComponent {

  @ViewChild('employeeTemplate')
  employeeTemplate!: TemplateRef<any>;

}
```

Explanation:

- #employeeTemplate is a template reference variable.
- @ViewChild accesses the template.
- TemplateRef represents the template definition.
- Accessing the template does not render it automatically.

### Real-world usage

- Reusable table row templates.
- Dynamic dashboard widgets.
- Custom dropdown options.
- Dynamic email previews.
- Reusable loading and empty-state templates.

---

# 8. ngTemplateOutlet

## 8.1 What is ngTemplateOutlet?

ngTemplateOutlet is an Angular directive that renders an existing ng-template.

It is useful when the same template needs to be displayed in multiple locations or with different data.

### Basic Example

```typescript
import { Component } from '@angular/core';
import { NgTemplateOutlet } from '@angular/common';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [NgTemplateOutlet],
  template: `
    <ng-template #welcomeTemplate>
      <h2>Welcome to Angular</h2>
    </ng-template>

    <ng-container
      *ngTemplateOutlet="welcomeTemplate">
    </ng-container>
  `
})
export class AppComponent {}
```

### Execution flow

1. Angular declares welcomeTemplate.
2. Template is not initially rendered.
3. ngTemplateOutlet receives TemplateRef.
4. Angular creates an embedded view.
5. Template content appears in the DOM.

---

# 9. ngTemplateOutletContext

## 9.1 Passing Data into a Template

What if we want to pass dynamic data to a template?

We can use ngTemplateOutletContext.

### Example: Employee List

```typescript
import { Component } from '@angular/core';
import { NgTemplateOutlet } from '@angular/common';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [NgTemplateOutlet],
  template: `
    <ng-template
      #employeeTemplate
      let-employee
      let-role="role">

      <h3>{{ employee.name }}</h3>
      <p>{{ employee.department }}</p>
      <p>{{ role }}</p>

    </ng-template>

    <ng-container
      *ngTemplateOutlet="
        employeeTemplate;
        context: {
          $implicit: {
            name: 'John',
            department: 'IT'
          },
          role: 'Senior Developer'
        }
      ">
    </ng-container>
  `
})
export class AppComponent {}
```

## 9.2 Context Mapping

```typescript
context: {
  $implicit: employee,
  role: 'Senior Developer'
}
```

Corresponding template:

```html
<ng-template
  #employeeTemplate
  let-employee
  let-role="role">

  {{ employee.name }}
  {{ role }}

</ng-template>
```

| Context Property | Template Variable |
|---|---|
| $implicit | let-employee |
| role | let-role="role" |
| department | let-department="department" |
| status | let-status="status" |

### What is $implicit?

$implicit is the default context property.

When we use let-employee without specifying an explicit property name, Angular assigns the $implicit value to it.

## 9.3 Reusing One Template with Multiple Data Objects

```typescript
import { Component } from '@angular/core';
import { NgTemplateOutlet } from '@angular/common';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [NgTemplateOutlet],
  template: `
    <ng-template #employeeTemplate let-emp>
      <div class="employee-card">
        <h3>{{ emp.name }}</h3>
        <p>{{ emp.role }}</p>
      </div>
    </ng-template>

    <h2>Engineering Team</h2>

    <ng-container
      *ngTemplateOutlet="
        employeeTemplate;
        context: { $implicit: employees[0] }
      ">
    </ng-container>

    <ng-container
      *ngTemplateOutlet="
        employeeTemplate;
        context: { $implicit: employees[1] }
      ">
    </ng-container>
  `
})
export class AppComponent {

  employees = [
    { name: 'John', role: 'Java Developer' },
    { name: 'David', role: 'Angular Developer' }
  ];

}
```

Why is this useful?

Instead of writing the same employee card HTML multiple times, define it once and supply different data.

---

# 10. ng-container

## 10.1 What is ng-container?

ng-container is a logical grouping element that does not create an actual DOM element.

It is useful when we need to apply Angular directives without adding unnecessary wrapper elements.

### Example

```html
<ng-container *ngIf="isLoggedIn">
  <h2>Welcome</h2>
  <p>Dashboard</p>
</ng-container>
```

Rendered DOM when true:

```html
<h2>Welcome</h2>
<p>Dashboard</p>
```

There is no ng-container element in the actual DOM.

## 10.2 Why Not Use a div?

```html
<div *ngIf="isLoggedIn">
  <h2>Welcome</h2>
  <p>Dashboard</p>
</div>
```

Rendered output:

```html
<div>
  <h2>Welcome</h2>
  <p>Dashboard</p>
</div>
```

## 10.3 Real-World Use Cases

- Avoid unnecessary wrapper elements.
- Group conditional UI.
- Use multiple structural directives through nested containers.
- Render templates using ngTemplateOutlet.
- Preserve clean table and list structures.

## 10.4 Multiple Structural Directives

Incorrect:

```html
<div *ngIf="isLoggedIn" *ngFor="let user of users">
  {{ user.name }}
</div>
```

Correct:

```html
<ng-container *ngIf="isLoggedIn">

  <div *ngFor="let user of users">
    {{ user.name }}
  </div>

</ng-container>
```

### Angular 18 Control Flow

```html
@if (isLoggedIn) {
  @for (user of users; track user.id) {
    <div>{{ user.name }}</div>
  }
}
```

ng-container remains useful with the new control flow syntax.

---

# 11. ViewContainerRef

## 11.1 What is ViewContainerRef?

ViewContainerRef represents a container where Angular views can be dynamically inserted.

It allows us to:

- Create embedded views.
- Create components dynamically.
- Insert views.
- Move views.
- Detach views.
- Remove views.
- Clear views.

## 11.2 Important Methods

| Method | Purpose |
|---|---|
| createEmbeddedView() | Creates a view from TemplateRef |
| createComponent() | Creates a component dynamically |
| insert() | Inserts an existing view |
| move() | Moves a view |
| detach() | Removes a view without destroying it |
| remove() | Removes and destroys a view |
| clear() | Removes all views |
| indexOf() | Gets a view's position |

## 11.3 Dynamically Rendering a Template

**app.component.html**

```html
<ng-template #employeeTemplate>
  <h3>Employee loaded dynamically</h3>
  <p>John - Java Developer</p>
</ng-template>

<ng-container #container></ng-container>

<button (click)="loadEmployee()">
  Load Employee
</button>
```

**app.component.ts**

```typescript
import {
  Component,
  TemplateRef,
  ViewChild,
  ViewContainerRef
} from '@angular/core';

@Component({
  selector: 'app-root',
  standalone: true,
  templateUrl: './app.component.html'
})
export class AppComponent {

  @ViewChild('employeeTemplate')
  employeeTemplate!: TemplateRef<any>;

  @ViewChild('container', {
    read: ViewContainerRef
  })
  container!: ViewContainerRef;

  loadEmployee(): void {

    this.container.clear();

    this.container.createEmbeddedView(
      this.employeeTemplate
    );

  }

}
```

### Execution flow

1. Angular identifies the ng-template.
2. Angular gets TemplateRef.
3. Angular identifies the container.
4. ViewContainerRef is obtained using read.
5. createEmbeddedView() creates the view.
6. The view is inserted into the container.

## 11.4 Passing Data Using createEmbeddedView()

```typescript
loadEmployee(): void {

  const employee = {
    name: 'John',
    role: 'Java Developer'
  };

  this.container.createEmbeddedView(
    this.employeeTemplate,
    {
      $implicit: employee
    }
  );

}
```

Template:

```html
<ng-template #employeeTemplate let-employee>

  <h3>{{ employee.name }}</h3>
  <p>{{ employee.role }}</p>

</ng-template>
```

## 11.5 Dynamic View Management

```typescript
// Create a view
const view = this.container.createEmbeddedView(
  this.employeeTemplate
);

// Remove all views and destroy them
this.container.clear();

// Remove a specific view by index
this.container.remove(0);

// Detach without destroying
const detachedView = this.container.detach(0);

// Insert a previously detached view
if (detachedView) {
  this.container.insert(detachedView);
}
```

### remove() vs detach()

| remove() | detach() |
|---|---|
| Removes a view | Removes a view |
| Destroys the view | Does not destroy the view |
| Cannot reinsert the destroyed view | Can reinsert the detached view |

---

# 12. Dynamic Component Creation

## 12.1 Why Dynamic Components?

Sometimes we need to load an entire component based on user selection or application state.

Real-world scenarios:

- Dynamic dashboard widgets.
- Plugin-based applications.
- Dynamic forms.
- Configurable reporting dashboards.
- Conditional feature components.
- Dynamic popup components.

## 12.2 Create Two Components

**employee-widget.component.ts**

```typescript
import { Component } from '@angular/core';

@Component({
  selector: 'app-employee-widget',
  standalone: true,
  template: `
    <div class="widget">
      <h3>Employee Widget</h3>
      <p>Total Employees: 150</p>
    </div>
  `
})
export class EmployeeWidgetComponent {}
```

**sales-widget.component.ts**

```typescript
import { Component } from '@angular/core';

@Component({
  selector: 'app-sales-widget',
  standalone: true,
  template: `
    <div class="widget">
      <h3>Sales Widget</h3>
      <p>Total Sales: ₹10,00,000</p>
    </div>
  `
})
export class SalesWidgetComponent {}
```

## 12.3 Parent Component

**app.component.html**

```html
<button (click)="loadEmployeeWidget()">
  Employee Widget
</button>

<button (click)="loadSalesWidget()">
  Sales Widget
</button>

<ng-container #widgetContainer></ng-container>
```

**app.component.ts**

```typescript
import {
  Component,
  ViewChild,
  ViewContainerRef
} from '@angular/core';

import { EmployeeWidgetComponent } from './employee-widget.component';
import { SalesWidgetComponent } from './sales-widget.component';

@Component({
  selector: 'app-root',
  standalone: true,
  templateUrl: './app.component.html'
})
export class AppComponent {

  @ViewChild('widgetContainer', {
    read: ViewContainerRef
  })
  container!: ViewContainerRef;

  loadEmployeeWidget(): void {

    this.container.clear();

    this.container.createComponent(
      EmployeeWidgetComponent
    );

  }

  loadSalesWidget(): void {

    this.container.clear();

    this.container.createComponent(
      SalesWidgetComponent
    );

  }

}
```

### What happens?

When the user clicks Employee Widget:

1. Existing views are cleared.
2. Angular creates EmployeeWidgetComponent.
3. Angular creates its component view.
4. Component is inserted into the container.
5. Widget is displayed.

When the user selects Sales Widget, the previous component is removed and the new component is rendered.

### Important distinction

- createEmbeddedView() creates a view from an existing template.
- createComponent() creates a new component instance.

---

# 13. ViewChild

## 13.1 What is @ViewChild()?

@ViewChild() accesses the first matching element, directive, component or template reference variable inside the component's own view.

It can access:

- HTML elements.
- Child components.
- Directives.
- TemplateRef.
- ViewContainerRef.

## 13.2 Example: Accessing a DOM Element

HTML:

```html
<input #usernameInput type="text" />

<button (click)="focusInput()">
  Focus Input
</button>
```

TypeScript:

```typescript
import {
  Component,
  ElementRef,
  ViewChild
} from '@angular/core';

@Component({
  selector: 'app-root',
  standalone: true,
  templateUrl: './app.component.html'
})
export class AppComponent {

  @ViewChild('usernameInput')
  usernameInput!: ElementRef<HTMLInputElement>;

  focusInput(): void {

    this.usernameInput.nativeElement.focus();

  }

}
```

Explanation:

- #usernameInput is a template reference variable.
- @ViewChild retrieves the first matching reference.
- ElementRef provides access to the native DOM element.
- nativeElement.focus() focuses the input.

Prefer Angular bindings and Renderer2 for DOM manipulation where appropriate.

## 13.3 Accessing a Child Component

**child.component.ts**

```typescript
import { Component } from '@angular/core';

@Component({
  selector: 'app-child',
  standalone: true,
  template: `
    <h3>Child Component</h3>
  `
})
export class ChildComponent {

  message = 'Hello from Child';

  getMessage(): string {
    return this.message;
  }

}
```

**app.component.ts**

```typescript
import {
  Component,
  ViewChild,
  AfterViewInit
} from '@angular/core';

import { ChildComponent } from './child.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [ChildComponent],
  template: `
    <app-child></app-child>
  `
})
export class AppComponent implements AfterViewInit {

  @ViewChild(ChildComponent)
  child!: ChildComponent;

  ngAfterViewInit(): void {

    console.log(this.child.message);

    console.log(this.child.getMessage());

  }

}
```

Important: ViewChild provides direct access to a child component instance. For normal communication, prefer @Input() and @Output().

---

# 14. ViewChildren

## 14.1 What is @ViewChildren()?

@ViewChildren() retrieves all matching elements, directives or component instances from the current component's view.

Unlike ViewChild, it returns a QueryList.

### Example: Access Multiple Child Components

**employee.component.ts**

```typescript
import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `
    <h3>{{ name }}</h3>
  `
})
export class EmployeeComponent {

  @Input() name = '';

}
```

**app.component.ts**

```typescript
import {
  Component,
  ViewChildren,
  QueryList,
  AfterViewInit
} from '@angular/core';

import { EmployeeComponent } from './employee.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [EmployeeComponent],
  template: `
    <app-employee name="John"></app-employee>
    <app-employee name="David"></app-employee>
    <app-employee name="Smith"></app-employee>
  `
})
export class AppComponent implements AfterViewInit {

  @ViewChildren(EmployeeComponent)
  employees!: QueryList<EmployeeComponent>;

  ngAfterViewInit(): void {

    console.log(this.employees.length);

    this.employees.forEach(employee => {
      console.log(employee.name);
    });

  }

}
```

Output:

```text
3
John
David
Smith
```

## 14.2 ViewChild vs ViewChildren

| ViewChild | ViewChildren |
|---|---|
| Returns first match | Returns all matches |
| Single object | QueryList |
| Used for one child | Used for multiple children |
| Updates when the first match changes | Updates when the collection changes |

---

# 15. ContentChild

## 15.1 What is @ContentChild()?

@ContentChild() retrieves the first matching element, directive, component or template reference from content projected into the component using ng-content.

It searches projected content, not the component's own template.

### Example

**card.component.ts**

```typescript
import {
  Component,
  ContentChild,
  ElementRef,
  AfterContentInit
} from '@angular/core';

@Component({
  selector: 'app-card',
  standalone: true,
  template: `
    <div class="card">
      <ng-content></ng-content>
    </div>
  `
})
export class CardComponent implements AfterContentInit {

  @ContentChild('cardTitle')
  title!: ElementRef<HTMLHeadingElement>;

  ngAfterContentInit(): void {

    console.log(
      this.title.nativeElement.textContent
    );

  }

}
```

**Parent:**

```html
<app-card>

  <h2 #cardTitle>
    Employee Details
  </h2>

  <p>John - Java Developer</p>

</app-card>
```

### Execution flow

1. Parent supplies projected HTML.
2. Child declares ng-content.
3. Angular projects parent content.
4. ContentChild queries projected content.
5. ngAfterContentInit() runs after initial content query initialization.

### Use cases

- Reusable tabs.
- Custom form fields.
- Modal components.
- Reusable card components.
- Components that accept custom templates.

---

# 16. ContentChildren

## 16.1 What is @ContentChildren()?

@ContentChildren() retrieves all matching projected elements, directives or components.

It returns QueryList.

### Real-world example: Dynamic Tabs

**tab.component.ts**

```typescript
import {
  Component,
  Input
} from '@angular/core';

@Component({
  selector: 'app-tab',
  standalone: true,
  template: `
    <ng-content></ng-content>
  `
})
export class TabComponent {

  @Input() title = '';

}
```

**tabs.component.ts**

```typescript
import {
  Component,
  ContentChildren,
  QueryList,
  AfterContentInit
} from '@angular/core';

import { TabComponent } from './tab.component';

@Component({
  selector: 'app-tabs',
  standalone: true,
  template: `
    <div class="tab-headers">

      @for (tab of tabs; track tab) {
        <button>
          {{ tab.title }}
        </button>
      }

    </div>

    <div class="tab-content">
      <ng-content></ng-content>
    </div>
  `
})
export class TabsComponent implements AfterContentInit {

  @ContentChildren(TabComponent)
  tabs!: QueryList<TabComponent>;

  ngAfterContentInit(): void {

    console.log('Total tabs:', this.tabs.length);

    this.tabs.forEach(tab => {
      console.log(tab.title);
    });

  }

}
```

**app.component.ts**

```typescript
import { Component } from '@angular/core';

import { TabsComponent } from './tabs.component';
import { TabComponent } from './tab.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [TabsComponent, TabComponent],
  template: `
    <app-tabs>

      <app-tab title="Profile">
        <h3>Employee Profile</h3>
      </app-tab>

      <app-tab title="Projects">
        <h3>Employee Projects</h3>
      </app-tab>

      <app-tab title="Settings">
        <h3>Employee Settings</h3>
      </app-tab>

    </app-tabs>
  `
})
export class AppComponent {}
```

This example collects tab components and displays their titles.

A production tab implementation would additionally require active-tab state and conditional panel rendering.

---

# 17. ViewChild vs ContentChild

One of the most frequently asked Angular interview questions.

## ViewChild

Searches inside the component's own template.

```html
<h2 #title>My Title</h2>
```

```typescript
@ViewChild('title')
title!: ElementRef;
```

## ContentChild

Searches inside projected content.

```html
<app-card>

  <h2 #title>Projected Title</h2>

</app-card>
```

```typescript
@ContentChild('title')
title!: ElementRef;
```

### Comparison

| Feature | ViewChild | ContentChild |
|---|---|---|
| Searches | Component view | Projected content |
| Defined in | Child component template | Parent-provided content |
| Returns | First matching result | First matching result |
| Lifecycle | ngAfterViewInit | ngAfterContentInit |

Similarly:

| Multiple Query | Searches |
|---|---|
| ViewChildren | Multiple matches in component view |
| ContentChildren | Multiple matches in projected content |

---

# 18. static – Static vs Dynamic Queries

Both ViewChild and ContentChild support the static option.

```typescript
@ViewChild('myElement', { static: true })
element!: ElementRef;
```

```typescript
@ViewChild('myElement', { static: false })
element!: ElementRef;
```

## 18.1 What Does Static Mean?

| static: true | static: false |
|---|---|
| Resolves before change detection and before ngOnInit | Resolves before ngAfterViewInit |
| Query result does not update for later structural changes | Query result updates when view changes |
| Suitable for elements always present | Suitable for conditionally rendered elements |
| Can access in ngOnInit | Access after view initialization |

## 18.2 Example: Static Query

HTML:

```html
<h2 #title>Employee Dashboard</h2>
```

TypeScript:

```typescript
import {
  Component,
  ViewChild,
  ElementRef,
  OnInit
} from '@angular/core';

@Component({
  selector: 'app-root',
  standalone: true,
  template: `
    <h2 #title>Employee Dashboard</h2>
  `
})
export class AppComponent implements OnInit {

  @ViewChild('title', { static: true })
  title!: ElementRef<HTMLHeadingElement>;

  ngOnInit(): void {

    console.log(
      this.title.nativeElement.textContent
    );

  }

}
```

Since the element is always present, Angular can resolve the query before ngOnInit.

## 18.3 Example: Dynamic Query with *ngIf

HTML:

```html
<div *ngIf="showElement">
  <h2 #title>Employee Dashboard</h2>
</div>
```

TypeScript:

```typescript
import {
  Component,
  ViewChild,
  ElementRef,
  AfterViewInit
} from '@angular/core';

@Component({
  selector: 'app-root',
  standalone: true,
  template: `
    <div *ngIf="showElement">
      <h2 #title>Employee Dashboard</h2>
    </div>
  `
})
export class AppComponent implements AfterViewInit {

  showElement = true;

  @ViewChild('title', { static: false })
  title!: ElementRef<HTMLHeadingElement>;

  ngAfterViewInit(): void {

    console.log(this.title.nativeElement);

  }

}
```

With static false, Angular updates the query when the view changes.

If the element disappears, the query becomes undefined. If it appears again, the query resolves again.

With static true, Angular resolves the query only once and does not track later structural changes.

Interview tip: Prefer static false unless you specifically need a query before ngOnInit and the queried element is guaranteed to exist.

---

# 19. read Option in Angular Queries

## 19.1 What is read?

The read option tells Angular which token to retrieve from the matched element.

For example, we may query a template reference variable but want its ViewContainerRef instead of its default value.

## 19.2 Reading ElementRef

```html
<input #username />
```

```typescript
@ViewChild('username', {
  read: ElementRef
})
username!: ElementRef<HTMLInputElement>;
```

## 19.3 Reading TemplateRef

```html
<ng-template #employeeTemplate>
  <h3>Employee Details</h3>
</ng-template>
```

```typescript
@ViewChild('employeeTemplate', {
  read: TemplateRef
})
employeeTemplate!: TemplateRef<any>;
```

## 19.4 Reading ViewContainerRef

```html
<ng-container #container></ng-container>
```

```typescript
@ViewChild('container', {
  read: ViewContainerRef
})
container!: ViewContainerRef;
```

## 19.5 Reading a Directive

Directive:

```typescript
import { Directive } from '@angular/core';

@Directive({
  selector: '[highlight]',
  standalone: true
})
export class HighlightDirective {}
```

HTML:

```html
<p highlight #highlightRef>
  Angular Content
</p>
```

TypeScript:

```typescript
@ViewChild('highlightRef', {
  read: HighlightDirective
})
highlight!: HighlightDirective;
```

### Comparison

| Query | Retrieves |
|---|---|
| Default element query | ElementRef |
| read: ElementRef | Native element wrapper |
| read: TemplateRef | Template reference |
| read: ViewContainerRef | View container |
| read: HighlightDirective | Directive instance |
| Component type query | Component instance |

Important: read does not change which element is matched. It changes which token Angular retrieves from that matched node. The requested token must be available on the matched node.

---

# 20. QueryList

## 20.1 What is QueryList?

QueryList is an Angular class that represents a collection of query results.

It is returned by:

- ViewChildren().
- ContentChildren().

It automatically updates when query results change.

## 20.2 Important Properties and Methods

| Property / Method | Purpose |
|---|---|
| length | Number of results |
| first | First result |
| last | Last result |
| get(index) | Get result by index |
| toArray() | Convert to array |
| forEach() | Iterate |
| map() | Transform |
| filter() | Filter |
| find() | Find an item |
| changes | Observable notifying query changes |

## 20.3 Example

```typescript
@ViewChildren(EmployeeComponent)
employees!: QueryList<EmployeeComponent>;
```

```typescript
ngAfterViewInit(): void {

  console.log(this.employees.length);

  console.log(this.employees.first);

  console.log(this.employees.last);

  console.log(this.employees.toArray());

}
```

## 20.4 QueryList Changes

Suppose we dynamically add employee components using Angular control flow.

```typescript
import {
  Component,
  ViewChildren,
  QueryList,
  AfterViewInit,
  OnDestroy
} from '@angular/core';

import { Subscription } from 'rxjs';
import { EmployeeComponent } from './employee.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [EmployeeComponent],
  template: `
    @for (employee of employees; track employee.id) {
      <app-employee [name]="employee.name" />
    }

    <button (click)="addEmployee()">
      Add Employee
    </button>
  `
})
export class AppComponent implements AfterViewInit, OnDestroy {

  employees = [
    { id: 1, name: 'John' },
    { id: 2, name: 'David' }
  ];

  @ViewChildren(EmployeeComponent)
  employeeComponents!: QueryList<EmployeeComponent>;

  private querySubscription?: Subscription;

  ngAfterViewInit(): void {

    this.querySubscription =
      this.employeeComponents.changes.subscribe(
        (components: QueryList<EmployeeComponent>) => {

          console.log(
            'Updated count:',
            components.length
          );

        }
      );

  }

  addEmployee(): void {

    this.employees = [
      ...this.employees,
      {
        id: Date.now(),
        name: 'Smith'
      }
    ];

  }

  ngOnDestroy(): void {
    this.querySubscription?.unsubscribe();
  }

}
```

### What Happens?

1. Initially two employee components are rendered.
2. ViewChildren collects both instances.
3. User adds another employee.
4. Angular updates the view.
5. QueryList updates.
6. changes emits the updated collection.

Important: QueryList.changes emits when the query result collection changes, not whenever an individual component's input changes.

---

# 21. ElementRef

## 21.1 What is ElementRef?

ElementRef is a wrapper around a native DOM element.

It provides access using:

```typescript
elementRef.nativeElement
```

### Example

```typescript
@ViewChild('title')
title!: ElementRef<HTMLHeadingElement>;
```

```typescript
ngAfterViewInit(): void {

  this.title.nativeElement.style.color = 'blue';

}
```

### When Should We Use It?

- Focus an input.
- Measure element dimensions.
- Integrate third-party libraries.
- Access native DOM properties.
- Implement custom rendering behaviour.

### Security Consideration

Direct DOM manipulation can introduce security risks, especially when inserting untrusted content.

Prefer:

- Angular property and attribute bindings.
- Angular directives.
- Renderer2 for supported DOM operations.
- Sanitization APIs when handling untrusted HTML.

Avoid directly assigning untrusted values to innerHTML.

---

# 22. Renderer2

Renderer2 provides an abstraction for DOM manipulation.

### Example

```typescript
import {
  Component,
  ElementRef,
  Renderer2,
  ViewChild,
  AfterViewInit
} from '@angular/core';

@Component({
  selector: 'app-root',
  standalone: true,
  template: `
    <h2 #title>Angular Dashboard</h2>
  `
})
export class AppComponent implements AfterViewInit {

  @ViewChild('title')
  title!: ElementRef<HTMLHeadingElement>;

  constructor(private renderer: Renderer2) {}

  ngAfterViewInit(): void {

    this.renderer.setStyle(
      this.title.nativeElement,
      'color',
      'blue'
    );

    this.renderer.addClass(
      this.title.nativeElement,
      'active'
    );

  }

}
```

### ElementRef vs Renderer2

| ElementRef | Renderer2 |
|---|---|
| Provides access to native element | Provides DOM manipulation APIs |
| Uses nativeElement | Uses setStyle(), addClass() etc. |
| Direct DOM access | Abstracted DOM operations |
| Must be used carefully | Preferred for renderer-based manipulation |

---

# 23. Lifecycle Hooks Related to Queries

Understanding lifecycle timing is essential for correctly using ViewChild, ContentChild and their plural versions.

## 23.1 Simplified Component Lifecycle

1. Constructor – Component instance is created.
2. ngOnChanges – Input changes are processed.
3. ngOnInit – Static view and content queries are available.
4. ngAfterContentInit – Projected content is initialized; content queries are available.
5. ngAfterContentChecked – Projected content has been checked.
6. ngAfterViewInit – Component view is initialized; view queries are available.
7. ngAfterViewChecked – Component view has been checked.
8. ngOnDestroy – Component is destroyed.


## 23.2 Which Hook Should You Use?

| Requirement | Recommended lifecycle hook |
|---|---|
| Access a static `@ViewChild` query | `ngOnInit()` |
| Access a dynamic `@ViewChild` query | `ngAfterViewInit()` |
| Access a static `@ContentChild` query | `ngOnInit()` |
| Access a dynamic `@ContentChild` query | `ngAfterContentInit()` |
| React to projected content collection changes | `ngAfterContentInit()` and `QueryList.changes` |
| React to view children collection changes | `ngAfterViewInit()` and `QueryList.changes` |

**Important:** Avoid changing template-bound values directly inside `ngAfterViewInit()` or `ngAfterContentInit()` if that causes `ExpressionChangedAfterItHasBeenCheckedError`. Use an appropriate state update strategy rather than relying on repeated lifecycle hooks.

---

## 24. Signal-Based Queries in Angular

Angular provides signal-based query APIs as a modern alternative to decorator-based queries.

The available APIs are:

- `viewChild()`
- `viewChildren()`
- `contentChild()`
- `contentChildren()`

These return signals, allowing query results to be consumed reactively.

### 24.1 `viewChild()`

```typescript
import { Component, ElementRef, viewChild } from '@angular/core';

@Component({
  selector: 'app-search',
  standalone: true,
  template: `
    <input #searchInput placeholder="Search employees">

    <button (click)="focusInput()">Focus</button>
  `
})
export class SearchComponent {

  searchInput = viewChild<ElementRef<HTMLInputElement>>('searchInput');

  focusInput(): void {
    this.searchInput()?.nativeElement.focus();
  }
}
```

### 24.2 `viewChildren()`

```typescript
import { Component, viewChildren } from '@angular/core';

@Component({
  selector: 'app-list',
  standalone: true,
  template: `
    @for (item of items; track item) {
      <div #itemElement>{{ item }}</div>
    }
  `
})
export class ListComponent {

  items = ['Java', 'Angular', 'Spring Boot'];

  itemElements = viewChildren('itemElement');

  printCount(): void {
    console.log(this.itemElements().length);
  }
}
```

### 24.3 `contentChild()`

```typescript
import { Component, contentChild, TemplateRef } from '@angular/core';

@Component({
  selector: 'app-template-container',
  standalone: true,
  template: `
    <ng-content></ng-content>
  `
})
export class TemplateContainerComponent {

  customTemplate = contentChild<TemplateRef<unknown>>('customTemplate');
}
```

Usage:

```html
<app-template-container>
  <ng-template #customTemplate>
    Custom projected template
  </ng-template>
</app-template-container>
```

### 24.4 `contentChildren()`

```typescript
import { Component, contentChildren } from '@angular/core';

@Component({
  selector: 'app-tab-container',
  standalone: true,
  template: `
    <ng-content></ng-content>
  `
})
export class TabContainerComponent {

  tabs = contentChildren(TabDirective);
}
```

### 24.5 Decorator Queries vs Signal Queries

| Feature | Decorator queries | Signal queries |
|---|---|---|
| Single view query | `@ViewChild` | `viewChild()` |
| Multiple view queries | `@ViewChildren` | `viewChildren()` |
| Single content query | `@ContentChild` | `contentChild()` |
| Multiple content queries | `@ContentChildren` | `contentChildren()` |
| Result access | Property | Signal invocation |
| Collection type | `QueryList` | Readonly signal containing an array |
| Change handling | `QueryList.changes` | Reactive signal updates |
| Static option | Supported | Not applicable |

Example:

```typescript
// Decorator query
@ViewChild('myElement')
myElement!: ElementRef;

// Access
this.myElement.nativeElement;

// Signal query
myElement = viewChild<ElementRef>('myElement');

// Access
this.myElement()?.nativeElement;
```

**Interview point:** Signal queries are useful when you want query results to participate naturally in Angular's signal-based reactivity. Decorator queries remain valid and widely used.

---

## 25. `ngComponentOutlet` – Dynamic Component Rendering

`ngComponentOutlet` allows you to render a component dynamically using a component type.

It is useful when the component to display depends on runtime conditions.

### 25.1 Basic Example

```typescript
import { Component } from '@angular/core';
import { NgComponentOutlet } from '@angular/common';

@Component({
  selector: 'app-employee-widget',
  standalone: true,
  template: `<h3>Employee Widget</h3>`
})
export class EmployeeWidgetComponent {}

@Component({
  selector: 'app-sales-widget',
  standalone: true,
  template: `<h3>Sales Widget</h3>`
})
export class SalesWidgetComponent {}

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [NgComponentOutlet],
  template: `
    <ng-container
      *ngComponentOutlet="selectedComponent">
    </ng-container>
  `
})
export class DashboardComponent {

  selectedComponent = EmployeeWidgetComponent;
}
```

### 25.2 Dynamically Change the Component

```typescript
import { Component } from '@angular/core';
import { NgComponentOutlet } from '@angular/common';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [NgComponentOutlet],
  template: `
    <button (click)="showEmployee()">Employee</button>
    <button (click)="showSales()">Sales</button>

    <ng-container
      *ngComponentOutlet="selectedComponent">
    </ng-container>
  `
})
export class DashboardComponent {

  selectedComponent: any = EmployeeWidgetComponent;

  showEmployee(): void {
    this.selectedComponent = EmployeeWidgetComponent;
  }

  showSales(): void {
    this.selectedComponent = SalesWidgetComponent;
  }
}
```

### 25.3 Passing Inputs Using `ngComponentOutletInputs`

Angular supports passing inputs through `ngComponentOutletInputs`.

```typescript
import { Component, input } from '@angular/core';
import { NgComponentOutlet } from '@angular/common';

@Component({
  selector: 'app-user-widget',
  standalone: true,
  template: `
    <h3>{{ name() }}</h3>
    <p>{{ role() }}</p>
  `
})
export class UserWidgetComponent {

  name = input('Unknown');
  role = input('User');
}

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [NgComponentOutlet],
  template: `
    <ng-container
      *ngComponentOutlet="
        UserWidgetComponent;
        inputs: widgetInputs
      ">
    </ng-container>
  `
})
export class DashboardComponent {

  UserWidgetComponent = UserWidgetComponent;

  widgetInputs = {
    name: 'Naren',
    role: 'Software Engineer'
  };
}
```

### 25.4 `ngComponentOutlet` vs `ViewContainerRef.createComponent()`

| Feature | `ngComponentOutlet` | `ViewContainerRef.createComponent()` |
|---|---|---|
| Purpose | Declarative dynamic rendering | Programmatic dynamic rendering |
| Component selection | Template expression | TypeScript |
| Input passing | `ngComponentOutletInputs` | `setInput()` |
| Dynamic component creation | Yes | Yes |
| Fine-grained view control | Limited | Extensive |
| Component reference | Not directly exposed in the same way | Returns `ComponentRef` |
| Best use case | Conditional widgets and simple dynamic rendering | Plugin systems, dashboards, dynamic forms |

**Interview tip:** Use `ngComponentOutlet` when dynamic rendering is straightforward. Prefer `ViewContainerRef` when you need lifecycle control, component references, programmatic insertion, removal, or event subscriptions.

---

## 26. `ViewContainerRef` – Important APIs

`ViewContainerRef` represents a container where one or more views can be attached.

It supports both embedded views and component views.

### 26.1 Important Methods

| Method | Purpose |
|---|---|
| `createEmbeddedView()` | Creates a view from a `TemplateRef` |
| `createComponent()` | Creates a component dynamically |
| `insert()` | Inserts an existing view |
| `move()` | Moves a view to another position |
| `detach()` | Removes a view without destroying it |
| `remove()` | Removes and destroys a view |
| `clear()` | Removes and destroys all views |
| `get()` | Retrieves a view by index |
| `indexOf()` | Finds the index of a view |
| `length` | Number of attached views |

### 26.2 `createEmbeddedView()`

```typescript
import {
  Component,
  TemplateRef,
  ViewChild,
  ViewContainerRef
} from '@angular/core';

@Component({
  selector: 'app-template-demo',
  standalone: true,
  template: `
    <ng-template #messageTemplate>
      <p>Embedded view created dynamically!</p>
    </ng-template>

    <ng-container #container></ng-container>

    <button (click)="render()">Render</button>
  `
})
export class TemplateDemoComponent {

  @ViewChild('messageTemplate')
  messageTemplate!: TemplateRef<unknown>;

  @ViewChild('container', { read: ViewContainerRef })
  container!: ViewContainerRef;

  render(): void {
    this.container.createEmbeddedView(this.messageTemplate);
  }
}
```

### 26.3 `clear()` vs `remove()` vs `detach()`

```typescript
// Destroy all views
this.container.clear();

// Destroy the view at index 0
this.container.remove(0);

// Detach the view without destroying it
const detachedView = this.container.detach(0);

// Insert the detached view again
if (detachedView) {
  this.container.insert(detachedView);
}
```

| Method | Removes from container | Destroys view |
|---|---|---|
| `clear()` | All views | Yes |
| `remove()` | Selected view | Yes |
| `detach()` | Selected view | No |
| `insert()` | Inserts view | No |
| `move()` | Changes position | No |

**Real-world example:** Use `detach()` when you want to temporarily remove a view and later reinsert the same view instead of destroying and recreating it.

---

## 27. `ElementRef` vs `TemplateRef` vs `ViewContainerRef`

These three APIs are frequently asked together in Angular interviews.

| API | Represents | Typical use |
|---|---|---|
| `ElementRef` | Reference to a DOM element | Focus, access native element |
| `TemplateRef` | Reference to an Angular template | Create embedded views |
| `ViewContainerRef` | Container for Angular views | Insert, remove, and create views |

### 27.1 `ElementRef`

```typescript
import {
  Component,
  ElementRef,
  ViewChild
} from '@angular/core';

@Component({
  selector: 'app-focus',
  standalone: true,
  template: `
    <input #username>
    <button (click)="focus()">Focus</button>
  `
})
export class FocusComponent {

  @ViewChild('username')
  username!: ElementRef<HTMLInputElement>;

  focus(): void {
    this.username.nativeElement.focus();
  }
}
```

### 27.2 `TemplateRef`

```typescript
@ViewChild('employeeTemplate')
employeeTemplate!: TemplateRef<unknown>;
```

Used to reference an `<ng-template>` and instantiate it.

### 27.3 `ViewContainerRef`

```typescript
@ViewChild('container', { read: ViewContainerRef })
container!: ViewContainerRef;

render(): void {
  this.container.createEmbeddedView(this.employeeTemplate);
}
```

**Remember:**

- `ElementRef` gives access to an element.
- `TemplateRef` gives access to a template.
- `ViewContainerRef` gives control over where views are inserted.

---

## 28. Real-World Use Cases

| Use case | Angular concept | Why it is useful |
|---|---|---|
| Reusable card component | `ng-content` | Parent provides custom card content |
| Custom modal | Content projection | Parent supplies modal body and footer |
| Reusable data table | `ng-template` and `ngTemplateOutlet` | Parent provides custom row templates |
| Dynamic dashboard | `ViewContainerRef` | Load widgets based on configuration |
| Tabs component | `ContentChildren` | Discover projected tab components |
| Custom dropdown | `TemplateRef` | Render reusable option templates |
| Permission-based UI | `ngTemplateOutlet` | Display different templates based on permissions |
| Plugin architecture | `createComponent()` | Load components dynamically |
| Form field wrapper | Multi-slot content projection | Project label, input, and error content |
| Dynamic component rendering | `ngComponentOutlet` | Select component at runtime |

---

## 29. Common Interview Scenarios

### Scenario 1: Build a reusable card

**Requirement:** The parent should decide the title, body, and footer.

**Recommended approach:** Multi-slot content projection.

```html
<!-- card.component.html -->

<div class="card">
  <header>
    <ng-content select="[card-title]"></ng-content>
  </header>

  <main>
    <ng-content></ng-content>
  </main>

  <footer>
    <ng-content select="[card-footer]"></ng-content>
  </footer>
</div>
```

Parent:

```html
<app-card>
  <h3 card-title>Employee Details</h3>

  <p>Employee Name: Naren</p>

  <button card-footer>View Profile</button>
</app-card>
```

### Scenario 2: Build a reusable data table

**Requirement:** The table component should control the table structure, but the parent should customize each row.

**Recommended approach:** `TemplateRef` and `ngTemplateOutlet`.

```html
<!-- parent.component.html -->

<ng-template #employeeRow let-employee>
  <tr>
    <td>{{ employee.id }}</td>
    <td>{{ employee.name }}</td>
    <td>{{ employee.role }}</td>
  </tr>
</ng-template>

<app-data-table
  [employees]="employees"
  [rowTemplate]="employeeRow">
</app-data-table>
```

```typescript
// data-table.component.ts

import { Component, Input, TemplateRef } from '@angular/core';
import { NgTemplateOutlet } from '@angular/common';

interface Employee {
  id: number;
  name: string;
  role: string;
}

@Component({
  selector: 'app-data-table',
  standalone: true,
  imports: [NgTemplateOutlet],
  template: `
    <table>
      <tbody>
        @for (employee of employees; track employee.id) {
          <ng-container
            *ngTemplateOutlet="
              rowTemplate;
              context: { $implicit: employee }
            ">
          </ng-container>
        }
      </tbody>
    </table>
  `
})
export class DataTableComponent {

  @Input() employees: Employee[] = [];

  @Input() rowTemplate!: TemplateRef<unknown>;
}
```

### Scenario 3: Build a dynamic dashboard

**Requirement:** Load different widgets depending on user configuration.

**Recommended approach:** `ViewContainerRef.createComponent()`.

```typescript
import {
  Component,
  ViewChild,
  ViewContainerRef
} from '@angular/core';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  template: `
    <button (click)="loadEmployeeWidget()">
      Employee Widget
    </button>

    <button (click)="loadSalesWidget()">
      Sales Widget
    </button>

    <ng-container #widgetContainer></ng-container>
  `
})
export class DashboardComponent {

  @ViewChild('widgetContainer', {
    read: ViewContainerRef
  })
  widgetContainer!: ViewContainerRef;

  loadEmployeeWidget(): void {
    this.widgetContainer.clear();

    this.widgetContainer.createComponent(
      EmployeeWidgetComponent
    );
  }

  loadSalesWidget(): void {
    this.widgetContainer.clear();

    this.widgetContainer.createComponent(
      SalesWidgetComponent
    );
  }
}
```

### Scenario 4: Build a tabs component

**Requirement:** The parent declares multiple tabs, and the tabs container discovers them.

**Recommended approach:** `ContentChildren`.

```typescript
import { Component, Directive, Input } from '@angular/core';

@Directive({
  selector: '[appTab]',
  standalone: true
})
export class TabDirective {

  @Input() title = '';
}

@Component({
  selector: 'app-tabs',
  standalone: true,
  template: `
    <ng-content></ng-content>
  `
})
export class TabsComponent {}
```

```typescript
import {
  AfterContentInit,
  Component,
  ContentChildren,
  QueryList
} from '@angular/core';

@Component({
  selector: 'app-tabs',
  standalone: true,
  template: `
    <ng-content></ng-content>
  `
})
export class TabsComponent implements AfterContentInit {

  @ContentChildren(TabDirective)
  tabs!: QueryList<TabDirective>;

  ngAfterContentInit(): void {
    console.log('Number of tabs:', this.tabs.length);
  }
}
```

Parent:

```html
<app-tabs>
  <div appTab title="Employees">Employee content</div>
  <div appTab title="Departments">Department content</div>
  <div appTab title="Projects">Project content</div>
</app-tabs>
```

For a production tabs implementation, add active-tab state and a rendering strategy for the selected tab.

---

## 30. Common Mistakes and Important Notes

| Mistake | Correct understanding |
|---|---|
| Thinking `ng-content` creates a runtime view | It projects parent-provided content |
| Thinking `ng-template` renders automatically | It is instantiated only when used |
| Using `ElementRef` for every DOM operation | Prefer Angular bindings and appropriate abstractions |
| Assuming `ViewChild` accesses projected content | Use `ContentChild` for projected content |
| Assuming `ContentChild` accesses the component's own template | Use `ViewChild` |
| Using `static: true` for conditional elements | Use a dynamic query when the target may appear later |
| Assuming `detach()` destroys a view | It removes the view without destroying it |
| Assuming `clear()` only hides views | It removes and destroys all attached views |
| Directly assigning a dynamic component input | Prefer `ComponentRef.setInput()` |
| Using multiple structural directives with `*` on one element | Use `ng-container` or nested containers |
| Expecting `QueryList.changes` to detect property changes | It reports changes in query results, not arbitrary input changes |
| Putting `ng-content` inside a conditional block to lazily create projected content | Projection slots are not runtime view containers |

### Important security and performance considerations

1. Avoid unnecessary direct DOM manipulation.
2. Avoid using `ElementRef.nativeElement.innerHTML` with untrusted data.
3. Use Angular template bindings for text and attributes whenever possible.
4. Avoid expensive logic in `ngAfterViewChecked()` and `ngAfterContentChecked()`.
5. Destroy dynamically created components when they are no longer needed.
6. Use `track` with `@for` to maintain efficient list rendering.
7. Avoid repeatedly creating views when an existing view can be reused appropriately.

---

## 31. Angular Interview Questions and Answers

### Q1. What is content projection?

Content projection allows a component to display content supplied by its parent using `ng-content`.

### Q2. What is the difference between content projection and `@Input()`?

- `@Input()` passes data into a component.
- Content projection passes markup or Angular content into a component's projection slots.

### Q3. Can we have multiple `ng-content` elements?

Yes. Use `select` to define named projection slots.

### Q4. What is `ngProjectAs`?

It allows projected content to match a particular projection selector without changing the actual element's attributes.

### Q5. What is `ng-template`?

It defines a template that Angular does not render immediately. It can be instantiated using `ngTemplateOutlet` or `ViewContainerRef`.

### Q6. What is `TemplateRef`?

It represents an embedded template that can be instantiated dynamically.

### Q7. What is `ViewContainerRef`?

It represents a container that can host embedded views and dynamically created components.

### Q8. What is the difference between `ngTemplateOutlet` and `ngComponentOutlet`?

- `ngTemplateOutlet` renders a `TemplateRef`.
- `ngComponentOutlet` renders a component type.

### Q9. What is the difference between `ViewChild` and `ContentChild`?

- `ViewChild` queries elements or directives in the component's own view.
- `ContentChild` queries elements or directives projected into the component.

### Q10. What is the difference between `ViewChildren` and `ContentChildren`?

- `ViewChildren` retrieves multiple matches from the component's own view.
- `ContentChildren` retrieves multiple matches from projected content.

### Q11. What is `QueryList`?

It is an Angular collection returned by plural decorator queries. It provides methods such as `first`, `last`, `length`, `toArray()`, and `changes`.

### Q12. What is the purpose of `static` in `ViewChild`?

It determines when the query is resolved and whether it updates when the view changes.

- `static: true`: resolved before `ngOnInit`, does not update for structural changes.
- `static: false`: resolved before `ngAfterViewInit`, updates as the view changes.

### Q13. What is the purpose of `read` in Angular queries?

It specifies which token should be retrieved from the matched node.

```typescript
@ViewChild('container', {
  read: ViewContainerRef
})
container!: ViewContainerRef;
```

### Q14. What is the difference between `remove()` and `detach()`?

- `remove()` removes and destroys the view.
- `detach()` removes the view without destroying it.

### Q15. How do you create a component dynamically?

Use `ViewContainerRef.createComponent()`.

### Q16. How do you pass inputs to a dynamically created component?

Use `ComponentRef.setInput()`.

```typescript
const componentRef =
  this.container.createComponent(EmployeeComponent);

componentRef.setInput('employeeId', 101);
```

### Q17. Can we project a component into another component?

Yes. A component can be supplied as projected content, and its host element can match a projection selector.

### Q18. Does projected content belong to the child component's view?

No. Projected content belongs to the parent view, even though it is rendered inside the child component's projection slot.

### Q19. What happens if projected content does not match any slot?

It may remain unprojected. If the component has a wildcard `<ng-content>` slot without a selector, that slot can receive otherwise unmatched content.

### Q20. What are signal-based queries?

They are query APIs such as `viewChild()` and `contentChildren()` that expose query results as signals.

---

## 32. Practical Coding Exercises

Complete these exercises to gain hands-on experience.

| Level | Exercise | Concepts |
|---|---|---|
| Beginner | Create a reusable card component | `ng-content` |
| Beginner | Create a card with header, body, footer | Multi-slot projection |
| Beginner | Build a custom button with projected content | Content projection |
| Intermediate | Create a reusable employee row template | `ng-template` |
| Intermediate | Render the same template for multiple employees | `ngTemplateOutlet` |
| Intermediate | Pass employee data through template context | `$implicit`, `let-` |
| Intermediate | Build a reusable table with custom row templates | `TemplateRef` |
| Intermediate | Create a custom modal | Content projection |
| Advanced | Create a dynamic component loader | `ViewContainerRef` |
| Advanced | Build a dashboard with configurable widgets | `createComponent()` |
| Advanced | Create a tabs component | `ContentChildren`, `QueryList` |
| Advanced | Build a plugin-based component renderer | Dynamic components |
| Advanced | Build a reusable dropdown with custom option templates | `TemplateRef`, `ngTemplateOutlet` |

---

## 33. Final Revision Checklist

Before attending an Angular interview, make sure you can explain and implement the following without referring to notes.

### Content Projection

- [ ] What is content projection?
- [ ] Single-slot projection
- [ ] Multi-slot projection
- [ ] `select` attribute
- [ ] `ngProjectAs`
- [ ] Fallback content
- [ ] Projection vs `@Input()`
- [ ] Projection vs template rendering

### Templates and Embedded Views

- [ ] `ng-template`
- [ ] `TemplateRef`
- [ ] `ngTemplateOutlet`
- [ ] `ngTemplateOutletContext`
- [ ] `$implicit`
- [ ] `let-` variables
- [ ] `ng-container`
- [ ] `ViewContainerRef`
- [ ] `createEmbeddedView()`

### Dynamic Components

- [ ] `ngComponentOutlet`
- [ ] `ngComponentOutletInputs`
- [ ] `ViewContainerRef.createComponent()`
- [ ] `ComponentRef`
- [ ] `setInput()`
- [ ] Dynamic component output subscriptions
- [ ] `clear()`, `remove()`, `detach()`, `insert()`
- [ ] Component destruction

### Queries

- [ ] `@ViewChild`
- [ ] `@ViewChildren`
- [ ] `@ContentChild`
- [ ] `@ContentChildren`
- [ ] `static: true` and `static: false`
- [ ] `read`
- [ ] `QueryList`
- [ ] `QueryList.changes`
- [ ] `descendants`
- [ ] Query lifecycle hooks
- [ ] Signal-based queries

### DOM and Lifecycle

- [ ] `ElementRef`
- [ ] `Renderer2`
- [ ] `TemplateRef` vs `ElementRef`
- [ ] `ViewContainerRef` vs `TemplateRef`
- [ ] `ngAfterContentInit`
- [ ] `ngAfterViewInit`
- [ ] `ExpressionChangedAfterItHasBeenCheckedError`
- [ ] Safe DOM manipulation

---

## 34. Recommended Learning Order

For 5+ years of Angular experience, follow this order:

1. Understand content projection and all `ng-content` variations.
2. Understand `ng-template`, `TemplateRef`, and template context.
3. Practise `ngTemplateOutlet` with real-world table and dropdown examples.
4. Understand `ViewContainerRef` and embedded view creation.
5. Learn dynamic component creation using `createComponent()`.
6. Understand all four decorator-based query APIs.
7. Practise `static`, `read`, `descendants`, and `QueryList`.
8. Learn signal-based query APIs.
9. Compare `ngComponentOutlet` with `ViewContainerRef`.
10. Build a complete dynamic dashboard using these concepts.

**Interview preparation goal:** Be able to explain not only what each API does, but also why you would choose it over the alternatives in a real application.