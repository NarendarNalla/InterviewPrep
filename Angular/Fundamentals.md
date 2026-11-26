
# Angular 18 — Components, Templates, Styling & Directives

**Target:** 5+ Years Experience | Senior Full Stack Developer
**Version:** Angular 18
**Example Application:** Employee Management Portal
**Stack:** Angular 18, TypeScript, HTML, CSS, RxJS

---

# TABLE OF CONTENTS

1. Angular Components Fundamentals
2. Component Architecture
3. Component Creation and Configuration
4. Component Metadata
5. Component Lifecycle Hooks
6. Component Lifecycle Execution Order
7. Component Communication
8. Input Decorator
9. Output Decorator
10. EventEmitter
11. Input and Output Aliases
12. Two-Way Component Communication
13. Component Interaction Using Services
14. ViewChild and ViewChildren
15. ContentChild and ContentChildren
16. Host Element and HostBinding
17. HostListener
18. Standalone Components
19. Component Inheritance
20. Dynamic Component Loading
21. Angular Templates Fundamentals
22. Interpolation
23. Property Binding
24. Event Binding
25. Attribute Binding
26. Class Binding
27. Style Binding
28. Two-Way Data Binding
29. Template Reference Variables
30. Template Expressions and Statements
31. Angular Control Flow
32. ngIf, ngFor and ngSwitch
33. Angular Template Variables
34. ng-template
35. ng-container
36. ngTemplateOutlet
37. Template-driven Forms
38. Angular Styling Fundamentals
39. Component Style Encapsulation
40. ViewEncapsulation
41. Global vs Component Styles
42. CSS Class and Style Binding
43. ::ng-deep and Its Alternatives
44. CSS Variables and Theming
45. Responsive Design
46. Angular Directives Fundamentals
47. Structural Directives
48. Attribute Directives
49. Built-in Directives
50. Custom Attribute Directives
51. Custom Structural Directives
52. Directive Composition API
53. Host Directives
54. Directive Dependency Injection
55. Renderer2
56. TemplateRef and ViewContainerRef
57. Directive vs Component vs Pipe
58. Performance Optimization
59. Real-World Employee Management Implementation
60. Senior-Level Interview Questions
61. Practical Coding Tasks
62. Final Revision Checklist

---

# 1. ANGULAR COMPONENTS FUNDAMENTALS

## 1.1 What is a Component?

A component is the fundamental building block of an Angular application.

A component controls a portion of the user interface.

Every Angular component generally consists of:

1. TypeScript class
2. HTML template
3. CSS styles
4. Component metadata

Example:

Employee Management Portal:

- HeaderComponent
- SidebarComponent
- DashboardComponent
- EmployeeListComponent
- EmployeeDetailsComponent
- EmployeeFormComponent
- FooterComponent

## 1.2 Component Architecture

```text
Employee Management Application
            |
            v
        AppComponent
            |
      -----------------
      |       |       |
      v       v       v
    Header  Sidebar  Dashboard
                      |
                -------------
                |           |
                v           v
           EmployeeList  DepartmentList
                |
                v
          EmployeeDetails
```

## 1.3 Component File Structure

```text
employee/
│
├── employee-list/
│   ├── employee-list.component.ts
│   ├── employee-list.component.html
│   ├── employee-list.component.css
│   └── employee-list.component.spec.ts
│
├── employee-details/
│   ├── employee-details.component.ts
│   ├── employee-details.component.html
│   └── employee-details.component.css
│
└── employee.service.ts
```

## 1.4 Creating Components

Angular CLI:

```bash
ng generate component employee-list
```

Shortcut:

```bash
ng g c employee-list
```

Generate standalone component:

```bash
ng g c employee-list --standalone
```

---

# 2. COMPONENT CREATION AND CONFIGURATION

## 2.1 Basic Component

employee.component.ts:

```typescript
import { Component } from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `
    <h1>Employee Management</h1>
    <p>Welcome to Employee Portal</p>
  `,
  styles: [`
    h1 {
      color: blue;
    }
  `]
})
export class EmployeeComponent {

  employeeName = 'Naren';

}
```

## 2.2 External Template and CSS

employee.component.ts:

```typescript
import { Component } from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  templateUrl: './employee.component.html',
  styleUrl: './employee.component.css'
})
export class EmployeeComponent {

  employeeName = 'Naren';

}
```

employee.component.html:

```html
<h1>Employee Management</h1>

<p>Employee Name: {{ employeeName }}</p>
```

employee.component.css:

```css
h1 {
  color: blue;
}

p {
  font-size: 16px;
}
```

## 2.3 Component Metadata

| Property | Purpose |
|---|---|
| selector | Component HTML selector |
| standalone | Defines standalone component |
| template | Inline HTML |
| templateUrl | External HTML file |
| styles | Inline CSS |
| styleUrl | External CSS file |
| styleUrls | Multiple external style files |
| imports | Template dependencies |
| providers | Component-level dependency providers |
| encapsulation | CSS encapsulation strategy |
| changeDetection | Change detection strategy |
| host | Host element bindings |

Example:

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  imports: [],
  templateUrl: './employee.component.html',
  styleUrl: './employee.component.css',
  providers: [],
  changeDetection: ChangeDetectionStrategy.OnPush,
  encapsulation: ViewEncapsulation.Emulated
})
export class EmployeeComponent {}
```

---

# 3. COMPONENT LIFECYCLE HOOKS

## 3.1 What are Lifecycle Hooks?

Angular components have a lifecycle from creation to destruction.

Lifecycle hooks allow developers to execute logic at different stages.

Example use cases:

- Initialize component data.
- Subscribe to observables.
- React to input changes.
- Access child components.
- Perform DOM-related operations.
- Clean up subscriptions.

## 3.2 Lifecycle Hooks

| Hook | Purpose |
|---|---|
| ngOnChanges | Called when input-bound properties change |
| ngOnInit | Called once after initial input initialization |
| ngDoCheck | Custom change detection |
| ngAfterContentInit | Called after projected content initialization |
| ngAfterContentChecked | Called after projected content checking |
| ngAfterViewInit | Called after component view initialization |
| ngAfterViewChecked | Called after component view checking |
| ngOnDestroy | Called before component destruction |

## 3.3 ngOnChanges

Called when Angular changes input-bound properties.

```typescript
import {
  Component,
  Input,
  OnChanges,
  SimpleChanges
} from '@angular/core';

@Component({
  selector: 'app-employee-details',
  standalone: true,
  template: `<p>{{ employeeName }}</p>`
})
export class EmployeeDetailsComponent implements OnChanges {

  @Input() employeeName = '';

  ngOnChanges(changes: SimpleChanges): void {

    console.log(changes['employeeName']);

  }

}
```

SimpleChanges contains:

- previousValue
- currentValue
- firstChange

Important: ngOnChanges detects changes to input references/values, not arbitrary mutation of nested properties inside an object.

## 3.4 ngOnInit

Called once after initial input properties have been initialized.

```typescript
import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `<h2>Employee List</h2>`
})
export class EmployeeComponent implements OnInit {

  ngOnInit(): void {

    console.log('Component initialized');

  }

}
```

Use cases:

- Initial API calls.
- Initializing component state.
- Loading dropdown values.
- Setting initial configuration.

## 3.5 ngDoCheck

Allows custom change detection logic.

```typescript
import { Component, DoCheck } from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `Employee Component`
})
export class EmployeeComponent implements DoCheck {

  ngDoCheck(): void {

    console.log('Custom change detection');

  }

}
```

Important: Runs frequently. Avoid expensive operations.

## 3.6 ngAfterContentInit

Called after Angular initializes projected content.

```typescript
import {
  Component,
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

  ngAfterContentInit(): void {

    console.log('Projected content initialized');

  }

}
```

## 3.7 ngAfterViewInit

Called after Angular initializes the component view and its child views.

```typescript
import {
  Component,
  AfterViewInit,
  ViewChild,
  ElementRef
} from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `
    <input #employeeInput />
  `
})
export class EmployeeComponent implements AfterViewInit {

  @ViewChild('employeeInput')
  input!: ElementRef<HTMLInputElement>;

  ngAfterViewInit(): void {

    this.input.nativeElement.focus();

  }

}
```

## 3.8 ngOnDestroy

Called before Angular destroys the component.

```typescript
import {
  Component,
  OnDestroy
} from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `Employee Component`
})
export class EmployeeComponent implements OnDestroy {

  ngOnDestroy(): void {

    console.log('Component destroyed');

  }

}
```

Use cases:

- Unsubscribe from manual subscriptions.
- Clear external event listeners.
- Release resources.
- Stop timers.

Modern alternative:

```typescript
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { DestroyRef, inject } from '@angular/core';

export class EmployeeComponent {

  private destroyRef = inject(DestroyRef);

  constructor(employeeService: EmployeeService) {

    employeeService.getEmployees()
      .pipe(
        takeUntilDestroyed(this.destroyRef)
      )
      .subscribe(data => {
        console.log(data);
      });

  }

}
```

## 3.9 Lifecycle Execution Order

Typical initial lifecycle sequence:

```text
Constructor
    |
    v
ngOnChanges
    |
    v
ngOnInit
    |
    v
ngDoCheck
    |
    v
ngAfterContentInit
    |
    v
ngAfterContentChecked
    |
    v
ngAfterViewInit
    |
    v
ngAfterViewChecked
```

Subsequent change detection cycles can invoke:

```text
ngOnChanges (when input changes)
    |
    v
ngDoCheck
    |
    v
ngAfterContentChecked
    |
    v
ngAfterViewChecked
```

Destruction:

```text
ngOnDestroy
```

Note: Constructor is a TypeScript class lifecycle stage, not an Angular lifecycle hook.

---

# 4. COMPONENT COMMUNICATION

Angular supports different mechanisms for communication between components.

| Relationship | Mechanism |
|---|---|
| Parent to Child | Input |
| Child to Parent | Output |
| Parent to Child with two-way binding | Model input |
| Sibling Components | Shared service |
| Unrelated Components | Shared service |
| Parent accessing child | ViewChild |
| Parent projected content access | ContentChild |
| Cross-component state | Signals / RxJS service |

## 4.1 Parent to Child Using @Input

Parent component:

```typescript
@Component({
  selector: 'app-parent',
  standalone: true,
  imports: [EmployeeDetailsComponent],
  template: `
    <app-employee-details
      [employeeName]="name">
    </app-employee-details>
  `
})
export class ParentComponent {

  name = 'Naren';

}
```

Child component:

```typescript
import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-employee-details',
  standalone: true,
  template: `
    <h2>{{ employeeName }}</h2>
  `
})
export class EmployeeDetailsComponent {

  @Input() employeeName = '';

}
```

## 4.2 Modern Input API

Angular also supports input().

```typescript
import { Component, input } from '@angular/core';

@Component({
  selector: 'app-employee-details',
  standalone: true,
  template: `
    <h2>{{ employeeName() }}</h2>
  `
})
export class EmployeeDetailsComponent {

  employeeName = input<string>('');

}
```

Required input:

```typescript
employeeId = input.required<number>();
```

Input values are signals and are read by calling them.

## 4.3 Child to Parent Using @Output

Child:

```typescript
import {
  Component,
  Output,
  EventEmitter
} from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `
    <button (click)="selectEmployee()">
      Select Employee
    </button>
  `
})
export class EmployeeComponent {

  @Output()
  employeeSelected = new EventEmitter<number>();

  selectEmployee(): void {

    this.employeeSelected.emit(101);

  }

}
```

Parent:

```typescript
@Component({
  selector: 'app-parent',
  standalone: true,
  imports: [EmployeeComponent],
  template: `
    <app-employee
      (employeeSelected)="onEmployeeSelected($event)">
    </app-employee>
  `
})
export class ParentComponent {

  onEmployeeSelected(id: number): void {

    console.log('Selected employee:', id);

  }

}
```

## 4.4 Modern Output API

Angular provides output().

```typescript
import { Component, output } from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `
    <button (click)="select()">Select</button>
  `
})
export class EmployeeComponent {

  employeeSelected = output<number>();

  select(): void {

    this.employeeSelected.emit(101);

  }

}
```

## 4.5 Two-Way Component Communication

Traditional approach:

```typescript
@Input() value = '';

@Output() valueChange = new EventEmitter<string>();
```

Parent:

```html
<app-custom-input
  [value]="employeeName"
  (valueChange)="employeeName = $event">
</app-custom-input>
```

Modern approach with model():

```typescript
import { Component, model } from '@angular/core';

@Component({
  selector: 'app-custom-input',
  standalone: true,
  template: `
    <input
      [value]="value()"
      (input)="value.set($any($event.target).value)"
    />
  `
})
export class CustomInputComponent {

  value = model<string>('');

}
```

Parent:

```html
<app-custom-input [(value)]="employeeName" />
```

Important: model() provides a writable signal input and automatically creates the corresponding change output.

## 4.6 Input Aliases

```typescript
@Input('employee-name')
employeeName = '';
```

Usage:

```html
<app-employee
  [employee-name]="name">
</app-employee>
```

Modern input:

```typescript
employeeName = input('', {
  alias: 'employee-name'
});
```

## 4.7 Output Aliases

```typescript
@Output('employee-clicked')
employeeClicked = new EventEmitter<number>();
```

Modern output:

```typescript
employeeClicked = output<number>({
  alias: 'employee-clicked'
});
```

## 4.8 Communication Using Shared Service

Service:

```typescript
import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class EmployeeCommunicationService {

  private selectedEmployeeSubject =
    new BehaviorSubject<number | null>(null);

  selectedEmployee$ =
    this.selectedEmployeeSubject.asObservable();

  selectEmployee(id: number): void {

    this.selectedEmployeeSubject.next(id);

  }

}
```

Component A:

```typescript
constructor(
  private communicationService: EmployeeCommunicationService
) {}

selectEmployee(): void {

  this.communicationService.selectEmployee(101);

}
```

Component B:

```typescript
constructor(
  private communicationService: EmployeeCommunicationService
) {

  this.communicationService.selectedEmployee$
    .subscribe(id => {
      console.log(id);
    });

}
```

Modern alternative: Use a service containing writable signals for shared application state.

---

# 5. VIEWCHILD AND VIEWCHILDREN

## 5.1 ViewChild

ViewChild accesses a child component, directive, or DOM element from the component view.

```typescript
import {
  Component,
  ViewChild,
  ElementRef,
  AfterViewInit
} from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `
    <input #employeeName />
  `
})
export class EmployeeComponent implements AfterViewInit {

  @ViewChild('employeeName')
  employeeInput!: ElementRef<HTMLInputElement>;

  ngAfterViewInit(): void {

    console.log(this.employeeInput.nativeElement);

  }

}
```

## 5.2 ViewChildren

Accesses multiple matching elements.

```typescript
import {
  Component,
  ViewChildren,
  QueryList,
  ElementRef,
  AfterViewInit
} from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `
    <input #employeeInput />
    <input #employeeInput />
    <input #employeeInput />
  `
})
export class EmployeeComponent implements AfterViewInit {

  @ViewChildren('employeeInput')
  inputs!: QueryList<ElementRef>;

  ngAfterViewInit(): void {

    console.log(this.inputs.length);

  }

}
```

## 5.3 Signal-Based View Queries

Modern Angular supports:

```typescript
import {
  Component,
  viewChild,
  viewChildren
} from '@angular/core';

export class EmployeeComponent {

  employeeInput = viewChild<ElementRef<HTMLInputElement>>(
    'employeeInput'
  );

  allInputs = viewChildren<ElementRef<HTMLInputElement>>(
    'employeeInput'
  );

}
```

Template:

```html
<input #employeeInput />
```

Important: Signal queries are reactive and return signals. Query results can be unavailable before the relevant view is initialized.

---

# 6. CONTENTCHILD AND CONTENTCHILDREN

## 6.1 What is Content Projection?

Content projection allows a parent to pass HTML content into a child component.

Child:

```typescript
@Component({
  selector: 'app-card',
  standalone: true,
  template: `
    <div class="card">
      <ng-content></ng-content>
    </div>
  `
})
export class CardComponent {}
```

Parent:

```html
<app-card>
  <h2>Employee Details</h2>
  <p>Employee ID: 101</p>
</app-card>
```

## 6.2 Multiple Content Projection Slots

Child:

```html
<div class="card">
  <header>
    <ng-content select="[card-title]"></ng-content>
  </header>

  <section>
    <ng-content select="[card-body]"></ng-content>
  </section>

  <footer>
    <ng-content select="[card-footer]"></ng-content>
  </footer>
</div>
```

Parent:

```html
<app-card>
  <h2 card-title>Employee Information</h2>

  <p card-body>Employee Name: Naren</p>

  <button card-footer>View Details</button>
</app-card>
```

## 6.3 ContentChild

```typescript
@ContentChild('projectedContent')
content!: ElementRef;
```

Parent:

```html
<app-card>
  <p #projectedContent>
    Projected employee content
  </p>
</app-card>
```

## 6.4 ContentChildren

```typescript
@ContentChildren('employee')
employees!: QueryList<ElementRef>;
```

Useful for accessing multiple projected elements.

---

# 7. COMPONENT HOST ELEMENT

## 7.1 HostBinding

HostBinding binds a property of the host element.

```typescript
import {
  Component,
  HostBinding
} from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `Employee Component`
})
export class EmployeeComponent {

  @HostBinding('class.active')
  isActive = true;

}
```

## 7.2 HostListener

HostListener listens to events on the host element.

```typescript
import {
  Component,
  HostListener
} from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `Employee Component`
})
export class EmployeeComponent {

  @HostListener('click')
  onClick(): void {

    console.log('Host clicked');

  }

}
```

## 7.3 Modern host Metadata

Preferred for many simple host bindings:

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  template: `Employee Component`,
  host: {
    '[class.active]': 'isActive',
    '(click)': 'onClick()'
  }
})
export class EmployeeComponent {

  isActive = true;

  onClick(): void {
    console.log('Clicked');
  }

}
```

---

# 8. STANDALONE COMPONENTS

## 8.1 What is a Standalone Component?

Standalone components do not require an NgModule declaration.

They directly import the components, directives, and pipes needed by their templates.

Example:

```typescript
import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-employee',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './employee.component.html'
})
export class EmployeeComponent {}
```

Standalone components are the default in Angular 19 and later. In Angular 18, explicitly specifying standalone: true is common.

## 8.2 Standalone vs NgModule

| Standalone | NgModule |
|---|---|
| No declaration required | Requires declarations |
| Direct imports | Module imports |
| Simpler feature organization | Module-based organization |
| Recommended modern Angular approach | Supported for existing applications |

---

# 9. COMPONENT INHERITANCE

Angular components can extend TypeScript classes.

Base component:

```typescript
export class BaseComponent {

  loading = false;

  showLoading(): void {

    this.loading = true;

  }

}
```

Child component:

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  template: `Employee Component`
})
export class EmployeeComponent extends BaseComponent {

  employeeName = 'Naren';

}
```

Use cases:

- Shared component behavior.
- Reusable base functionality.
- Common state management.

Caution: Avoid excessive component inheritance. Prefer composition and services when they provide clearer separation of responsibilities.

---

# 10. DYNAMIC COMPONENT LOADING

Dynamic component loading allows components to be created programmatically.

Example:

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
    <button (click)="loadComponent()">
      Load Employee
    </button>

    <ng-container #container></ng-container>
  `
})
export class DashboardComponent {

  @ViewChild('container', {
    read: ViewContainerRef
  })
  container!: ViewContainerRef;

  async loadComponent(): Promise<void> {

    const { EmployeeComponent } =
      await import('./employee.component');

    this.container.clear();

    this.container.createComponent(EmployeeComponent);

  }

}
```

Use cases:

- Dynamic dashboards.
- Plugin architectures.
- Configurable widgets.
- Modal content.
- Feature-driven UI rendering.

---

# 11. ANGULAR TEMPLATES FUNDAMENTALS

## 11.1 What is a Template?

An Angular template defines the HTML structure of a component.

It supports:

- Interpolation.
- Property binding.
- Event binding.
- Attribute binding.
- Class binding.
- Style binding.
- Directives.
- Pipes.
- Control flow.

Example:

```html
<h1>{{ title }}</h1>

<input [value]="employeeName" />

<button (click)="saveEmployee()">
  Save
</button>
```

---

# 12. INTERPOLATION

Interpolation displays component values in HTML.

Syntax:

```html
{{ expression }}
```

Example:

```typescript
export class EmployeeComponent {

  employeeName = 'Naren';

  employeeId = 101;

}
```

Template:

```html
<h2>{{ employeeName }}</h2>

<p>Employee ID: {{ employeeId }}</p>
```

Interpolation supports expressions:

```html
<p>{{ 10 + 20 }}</p>

<p>{{ employeeName.toUpperCase() }}</p>
```

Important:

Interpolation converts the expression result into text.

---

# 13. PROPERTY BINDING

Property binding dynamically assigns values to DOM or component properties.

Syntax:

```html
[property]="expression"
```

Example:

```html
<input [value]="employeeName" />

<button [disabled]="isDisabled">
  Save
</button>
```

Component:

```typescript
export class EmployeeComponent {

  employeeName = 'Naren';

  isDisabled = false;

}
```

## 13.1 Component Property Binding

Parent:

```html
<app-employee-details
  [employeeName]="name">
</app-employee-details>
```

## 13.2 Interpolation vs Property Binding

| Interpolation | Property Binding |
|---|---|
| {{ value }} | [property]="value" |
| Converts result to text | Assigns property value |
| Commonly used for displaying text | Used for DOM and component properties |

---

# 14. EVENT BINDING

Event binding listens to DOM events.

Syntax:

```html
(event)="method()"
```

Example:

```html
<button (click)="saveEmployee()">
  Save
</button>
```

Component:

```typescript
export class EmployeeComponent {

  saveEmployee(): void {

    console.log('Employee saved');

  }

}
```

## 14.1 Event Object

```html
<input (input)="onInput($event)" />
```

Component:

```typescript
onInput(event: Event): void {

  const value =
    (event.target as HTMLInputElement).value;

  console.log(value);

}
```

## 14.2 Common Events

| Event | Purpose |
|---|---|
| click | Mouse click |
| input | Input value changed |
| change | Control value committed |
| submit | Form submitted |
| keyup | Key released |
| keydown | Key pressed |
| mouseenter | Mouse enters element |
| mouseleave | Mouse leaves element |
| focus | Element receives focus |
| blur | Element loses focus |

---

# 15. ATTRIBUTE BINDING

Attribute binding dynamically changes HTML attributes.

Syntax:

```html
[attr.attributeName]="value"
```

Example:

```html
<button
  [attr.aria-label]="buttonLabel">
  Save
</button>
```

Table example:

```html
<td [attr.colspan]="columnCount">
  Employee Details
</td>
```

Important distinction:

- Property binding modifies DOM properties.
- Attribute binding modifies HTML attributes.

Use attribute binding for attributes such as aria-label, colspan, and custom attributes.

---

# 16. CLASS BINDING

## 16.1 Single Class Binding

```html
<div [class.active]="isActive">
  Employee
</div>
```

## 16.2 Multiple Class Binding

```html
<div
  [class]="{
    active: isActive,
    disabled: isDisabled,
    highlighted: isHighlighted
  }">
  Employee
</div>
```

## 16.3 ngClass

```html
<div
  [ngClass]="{
    active: isActive,
    disabled: isDisabled
  }">
  Employee
</div>
```

Component:

```typescript
isActive = true;

isDisabled = false;
```

---

# 17. STYLE BINDING

## 17.1 Single Style Binding

```html
<p [style.color]="textColor">
  Employee Name
</p>
```

## 17.2 Style Binding with Units

```html
<div [style.width.px]="width">
  Employee
</div>
```

## 17.3 Multiple Style Binding

```html
<div
  [style]="{
    color: textColor,
    backgroundColor: backgroundColor,
    fontSize: fontSize + 'px'
  }">
  Employee
</div>
```

## 17.4 ngStyle

```html
<div
  [ngStyle]="{
    color: textColor,
    fontSize: '20px'
  }">
  Employee
</div>
```

---

# 18. TWO-WAY DATA BINDING

Two-way binding synchronizes data between the component and the template.

Syntax:

```html
[(ngModel)]="property"
```

Import FormsModule:

```typescript
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-employee',
  standalone: true,
  imports: [FormsModule],
  template: `
    <input [(ngModel)]="employeeName" />

    <p>{{ employeeName }}</p>
  `
})
export class EmployeeComponent {

  employeeName = '';

}
```

## 18.1 How Does Two-Way Binding Work?

Banana-in-a-box syntax:

```html
[(ngModel)]="employeeName"
```

Equivalent:

```html
[ngModel]="employeeName"
(ngModelChange)="employeeName = $event"
```

## 18.2 Property Binding vs Two-Way Binding

| Property Binding | Two-Way Binding |
|---|---|
| Component to template | Component and template |
| [value] | [(ngModel)] |
| One-way | Two-way |

---

# 19. TEMPLATE REFERENCE VARIABLES

Template reference variables provide access to DOM elements, components, or directives in a template.

Syntax:

```html
#variableName
```

Example:

```html
<input #employeeInput />

<button (click)="showValue(employeeInput.value)">
  Show
</button>
```

Component:

```typescript
showValue(value: string): void {

  console.log(value);

}
```

Component reference:

```html
<app-employee-details #employeeDetails></app-employee-details>

<button (click)="employeeDetails.loadEmployee()">
  Load
</button>
```

---

# 20. TEMPLATE EXPRESSIONS AND STATEMENTS

## 20.1 Template Expressions

Used in interpolation and property binding.

Examples:

```html
{{ employeeName }}

{{ salary * 12 }}

{{ employeeName.toUpperCase() }}
```

Avoid expensive method calls in templates.

## 20.2 Template Statements

Used in event binding.

```html
<button (click)="saveEmployee()">
  Save
</button>
```

Template statements can invoke component methods and assign supported values.

Important: Angular templates are not unrestricted JavaScript. They have their own expression syntax and execution rules.

---

# 21. ANGULAR CONTROL FLOW

Angular 17 introduced the new built-in control flow syntax, available in Angular 18.

Main blocks:

- @if
- @else
- @for
- @empty
- @switch
- @case
- @default

## 21.1 @if

```html
@if (isLoggedIn) {

  <h2>Welcome User</h2>

} @else {

  <h2>Please Login</h2>

}
```

## 21.2 @else if

```html
@if (role === 'ADMIN') {

  <p>Admin Dashboard</p>

} @else if (role === 'MANAGER') {

  <p>Manager Dashboard</p>

} @else {

  <p>Employee Dashboard</p>

}
```

## 21.3 @for

```html
@for (employee of employees; track employee.id) {

  <p>{{ employee.name }}</p>

}
```

Important:

The track expression helps Angular identify list items and efficiently update the DOM.

## 21.4 @empty

```html
@for (employee of employees; track employee.id) {

  <p>{{ employee.name }}</p>

} @empty {

  <p>No employees found</p>

}
```

## 21.5 @for Contextual Variables

Angular provides:

- $index
- $first
- $last
- $even
- $odd
- $count

Example:

```html
@for (employee of employees; track employee.id) {

  <p>
    {{ $index + 1 }}.
    {{ employee.name }}

    @if ($first) {
      <span>First Employee</span>
    }

    @if ($last) {
      <span>Last Employee</span>
    }

  }

}
```

## 21.6 @switch

```html
@switch (employeeStatus) {

  @case ('ACTIVE') {
    <p>Employee Active</p>
  }

  @case ('INACTIVE') {
    <p>Employee Inactive</p>
  }

  @case ('PENDING') {
    <p>Employee Pending</p>
  }

  @default {
    <p>Unknown Status</p>
  }

}
```

---

# 22. LEGACY STRUCTURAL DIRECTIVES

## 22.1 ngIf

```html
<div *ngIf="isLoggedIn">
  Welcome User
</div>
```

With else:

```html
<div *ngIf="isLoggedIn; else loginTemplate">
  Dashboard
</div>

<ng-template #loginTemplate>
  Please Login
</ng-template>
```

## 22.2 ngFor

```html
<div *ngFor="let employee of employees; let i = index">

  {{ i + 1 }} - {{ employee.name }}

</div>
```

TrackBy:

```typescript
trackByEmployeeId(
  index: number,
  employee: Employee
): number {

  return employee.id;

}
```

```html
<div
  *ngFor="
    let employee of employees;
    trackBy: trackByEmployeeId
  ">
  {{ employee.name }}
</div>
```

## 22.3 ngSwitch

```html
<div [ngSwitch]="employeeStatus">

  <p *ngSwitchCase="'ACTIVE'">Active</p>

  <p *ngSwitchCase="'INACTIVE'">Inactive</p>

  <p *ngSwitchDefault>Unknown</p>

</div>
```

Note: These directives remain supported. New Angular applications can use built-in control flow for most conditional and iterative rendering.

---

# 23. NG-TEMPLATE

ng-template defines a template that is not rendered automatically.

Example:

```html
<ng-template #employeeTemplate>

  <h2>Employee Details</h2>

  <p>Employee Name: Naren</p>

</ng-template>
```

Render using ngTemplateOutlet:

```html
<ng-container
  *ngTemplateOutlet="employeeTemplate">
</ng-container>
```

Use cases:

- Reusable templates.
- Conditional templates.
- Dynamic template rendering.
- Custom structural directives.

---

# 24. NG-CONTAINER

ng-container is a logical grouping element that does not create an actual DOM element.

Example:

```html
<ng-container *ngIf="isLoggedIn">

  <h2>Dashboard</h2>

  <p>Welcome User</p>

</ng-container>
```

Use cases:

- Avoid unnecessary DOM elements.
- Group multiple elements.
- Combine template conditions.
- Work with structural directives.

---

# 25. NG-TEMPLATE-OUTLET

Allows dynamic rendering of templates.

Example:

```html
<ng-template #employeeTemplate let-name="name">

  <h2>Employee: {{ name }}</h2>

</ng-template>

<ng-container
  *ngTemplateOutlet="
    employeeTemplate;
    context: { name: 'Naren' }
  ">
</ng-container>
```

---

# 26. TEMPLATE-DRIVEN FORMS

Template-driven forms are driven primarily by template directives.

Import FormsModule:

```typescript
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-employee-form',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './employee-form.component.html'
})
export class EmployeeFormComponent {

  employee = {
    name: '',
    email: ''
  };

  save(): void {

    console.log(this.employee);

  }

}
```

Template:

```html
<form #employeeForm="ngForm" (ngSubmit)="save()">

  <input
    name="name"
    [(ngModel)]="employee.name"
    required
  />

  <input
    name="email"
    [(ngModel)]="employee.email"
    required
    email
  />

  <button
    type="submit"
    [disabled]="employeeForm.invalid">
    Save
  </button>

</form>
```

Important:

Each ngModel control inside a template-driven form generally requires a name attribute unless configured as standalone.

---

# 27. ANGULAR STYLING FUNDAMENTALS

## 27.1 Component-Level CSS

employee.component.css:

```css
.employee-card {

  padding: 20px;

  border: 1px solid #ddd;

  border-radius: 8px;

}
```

Template:

```html
<div class="employee-card">

  <h2>Employee Details</h2>

</div>
```

## 27.2 Global Styles

styles.css:

```css
body {

  margin: 0;

  font-family: Arial, sans-serif;

}

button {

  cursor: pointer;

}
```

Global styles apply across the application, subject to CSS cascade and specificity.

## 27.3 Component Styles vs Global Styles

| Component Styles | Global Styles |
|---|---|
| Defined inside component metadata | Defined in styles.css |
| Scoped by default under emulated encapsulation | Generally available globally |
| Feature-specific styles | Common application styles |
| Easier component isolation | Useful for shared themes |

---

# 28. VIEW ENCAPSULATION

Angular provides three encapsulation modes.

## 28.1 Emulated

Default mode.

Angular adds generated attributes to scope component styles.

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  template: `<h2>Employee</h2>`,
  styles: [`h2 { color: blue; }`],
  encapsulation: ViewEncapsulation.Emulated
})
export class EmployeeComponent {}
```

## 28.2 ShadowDom

Uses native Shadow DOM.

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  template: `<h2>Employee</h2>`,
  styles: [`h2 { color: blue; }`],
  encapsulation: ViewEncapsulation.ShadowDom
})
export class EmployeeComponent {}
```

Advantages:

- Native style isolation.
- Stronger component boundaries.
- Shadow DOM encapsulation.

## 28.3 None

Disables Angular style encapsulation.

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  template: `<h2>Employee</h2>`,
  styles: [`h2 { color: blue; }`],
  encapsulation: ViewEncapsulation.None
})
export class EmployeeComponent {}
```

Styles behave like global styles.

## 28.4 Comparison

| Mode | Behavior |
|---|---|
| Emulated | Angular-scoped CSS |
| ShadowDom | Native Shadow DOM |
| None | No style encapsulation |

---

# 29. CSS CLASS AND STYLE BINDING

Class binding:

```html
<div [class.active]="isActive">
  Employee
</div>
```

Style binding:

```html
<p [style.color]="color">
  Employee Name
</p>
```

ngClass:

```html
<div [ngClass]="employeeClasses">
  Employee
</div>
```

ngStyle:

```html
<div [ngStyle]="employeeStyles">
  Employee
</div>
```

Prefer direct class/style bindings when they are simple. Use ngClass/ngStyle for more dynamic combinations.

---

# 30. NG-DEEP AND ITS ALTERNATIVES

::ng-deep allows styles to cross Angular's emulated component style boundary.

Example:

```css
::ng-deep .child-component {

  color: red;

}
```

Important:

- ::ng-deep is deprecated.
- Avoid using it in new applications.
- Prefer styling APIs exposed by the child component.
- Use CSS custom properties for configurable visual styles.
- Use global styles when global styling is intentional.

---

# 31. CSS VARIABLES AND THEMING

Define global variables:

```css
:root {

  --primary-color: #1976d2;

  --secondary-color: #424242;

  --background-color: #f5f5f5;

}
```

Use:

```css
.employee-card {

  background: var(--background-color);

  color: var(--secondary-color);

}
```

Component-level override:

```css
:host {

  --primary-color: #008577;

}
```

Dynamic style:

```html
<div [style.--employee-color]="employeeColor">

  Employee Details

</div>
```

---

# 32. RESPONSIVE DESIGN

Use media queries:

```css
.employee-container {

  display: grid;

  grid-template-columns: repeat(3, 1fr);

  gap: 20px;

}

@media (max-width: 768px) {

  .employee-container {

    grid-template-columns: 1fr;

  }

}
```

Use cases:

- Desktop layouts.
- Tablet layouts.
- Mobile layouts.
- Adaptive dashboards.

---

# 33. ANGULAR DIRECTIVES FUNDAMENTALS

## 33.1 What is a Directive?

A directive is a class that adds behavior to DOM elements or changes how elements are rendered.

Types:

1. Component directives.
2. Attribute directives.
3. Structural directives.

Components are directives with templates.

## 33.2 Directive Types

| Type | Purpose | Example |
|---|---|---|
| Component | Controls UI and template | app-employee |
| Attribute Directive | Changes element appearance or behavior | ngClass |
| Structural Directive | Changes DOM structure | ngIf |

---

# 34. STRUCTURAL DIRECTIVES

Structural directives change the DOM layout by adding or removing elements.

Examples:

- ngIf
- ngFor
- ngSwitch

Syntax:

```html
<div *ngIf="isActive">
  Employee Active
</div>
```

The asterisk syntax is syntactic sugar for an ng-template.

Conceptually:

```html
<ng-template [ngIf]="isActive">

  <div>
    Employee Active
  </div>

</ng-template>
```

Important:

Only one structural directive can be applied using the shorthand * syntax on the same host element. Use ng-container to combine structural behavior.

---

# 35. ATTRIBUTE DIRECTIVES

Attribute directives change the appearance or behavior of existing elements.

Examples:

- ngClass
- ngStyle
- ngModel
- Custom directives

## 35.1 ngClass

```html
<p [ngClass]="{
  active: isActive,
  inactive: !isActive
}">
  Employee Status
</p>
```

## 35.2 ngStyle

```html
<p [ngStyle]="{
  color: isActive ? 'green' : 'red'
}">
  Employee Status
</p>
```

## 35.3 ngModel

```html
<input [(ngModel)]="employeeName" />
```

Requires FormsModule.

---

# 36. CUSTOM ATTRIBUTE DIRECTIVE

Example: Highlight Directive.

## 36.1 Create Directive

```bash
ng generate directive highlight
```

## 36.2 Implementation

```typescript
import {
  Directive,
  ElementRef,
  HostListener,
  Renderer2
} from '@angular/core';

@Directive({
  selector: '[appHighlight]',
  standalone: true
})
export class HighlightDirective {

  constructor(
    private elementRef: ElementRef,
    private renderer: Renderer2
  ) {}

  @HostListener('mouseenter')
  onMouseEnter(): void {

    this.renderer.setStyle(
      this.elementRef.nativeElement,
      'backgroundColor',
      'yellow'
    );

  }

  @HostListener('mouseleave')
  onMouseLeave(): void {

    this.renderer.removeStyle(
      this.elementRef.nativeElement,
      'backgroundColor'
    );

  }

}
```

## 36.3 Usage

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  imports: [HighlightDirective],
  template: `
    <p appHighlight>
      Employee Information
    </p>
  `
})
export class EmployeeComponent {}
```

## 36.4 Custom Directive with Input

```typescript
import {
  Directive,
  ElementRef,
  Input,
  OnChanges,
  Renderer2
} from '@angular/core';

@Directive({
  selector: '[appHighlight]',
  standalone: true
})
export class HighlightDirective implements OnChanges {

  @Input() appHighlight = 'yellow';

  constructor(
    private element: ElementRef,
    private renderer: Renderer2
  ) {}

  ngOnChanges(): void {

    this.renderer.setStyle(
      this.element.nativeElement,
      'backgroundColor',
      this.appHighlight
    );

  }

}
```

Usage:

```html
<p [appHighlight]="'lightblue'">
  Employee Details
</p>
```

---

# 37. CUSTOM STRUCTURAL DIRECTIVE

Example: appUnless.

The directive displays content when the condition is false.

## 37.1 Implementation

```typescript
import {
  Directive,
  Input,
  TemplateRef,
  ViewContainerRef
} from '@angular/core';

@Directive({
  selector: '[appUnless]',
  standalone: true
})
export class UnlessDirective {

  private hasView = false;

  constructor(
    private templateRef: TemplateRef<unknown>,
    private viewContainer: ViewContainerRef
  ) {}

  @Input()
  set appUnless(condition: boolean) {

    if (!condition && !this.hasView) {

      this.viewContainer.createEmbeddedView(
        this.templateRef
      );

      this.hasView = true;

    } else if (condition && this.hasView) {

      this.viewContainer.clear();

      this.hasView = false;

    }

  }

}
```

## 37.2 Usage

```html
<div *appUnless="isLoggedIn">

  Please Login

</div>
```

Important concepts:

- TemplateRef represents the template.
- ViewContainerRef manages embedded views.
- createEmbeddedView() creates the view.
- clear() removes embedded views.

---

# 38. DIRECTIVE COMPOSITION API

Angular supports combining behavior through hostDirectives.

Example:

```typescript
import {
  Directive,
  Component
} from '@angular/core';

@Directive({
  selector: '[appHighlight]',
  standalone: true,
  host: {
    '[class.highlighted]': 'true'
  }
})
export class HighlightDirective {}
```

Use in component:

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  hostDirectives: [HighlightDirective],
  template: `
    Employee Details
  `
})
export class EmployeeComponent {}
```

Benefits:

- Reuse directive behavior.
- Composition instead of inheritance.
- Cleaner component implementations.

---

# 39. HOST DIRECTIVES WITH INPUT AND OUTPUT EXPOSURE

```typescript
@Directive({
  selector: '[appTooltip]',
  standalone: true,
  inputs: ['tooltipText'],
  outputs: ['tooltipClicked']
})
export class TooltipDirective {

  tooltipText = '';

  tooltipClicked = new EventEmitter<void>();

}
```

Composition:

```typescript
@Component({
  selector: 'app-employee',
  standalone: true,
  hostDirectives: [
    {
      directive: TooltipDirective,
      inputs: ['tooltipText'],
      outputs: ['tooltipClicked']
    }
  ],
  template: `Employee Details`
})
export class EmployeeComponent {}
```

---

# 40. DIRECTIVE DEPENDENCY INJECTION

Directives can use Angular dependency injection.

Example:

```typescript
@Directive({
  selector: '[appHighlight]',
  standalone: true
})
export class HighlightDirective {

  private element = inject(ElementRef);

  private renderer = inject(Renderer2);

}
```

Common injected dependencies:

- ElementRef
- Renderer2
- ViewContainerRef
- TemplateRef
- Injector
- DestroyRef
- Services

---

# 41. RENDERER2

Renderer2 provides an abstraction for manipulating DOM elements.

Example:

```typescript
import {
  Directive,
  ElementRef,
  Renderer2
} from '@angular/core';

@Directive({
  selector: '[appHighlight]',
  standalone: true
})
export class HighlightDirective {

  constructor(
    private element: ElementRef,
    private renderer: Renderer2
  ) {

    this.renderer.setStyle(
      this.element.nativeElement,
      'color',
      'blue'
    );

  }

}
```

Common methods:

| Method | Purpose |
|---|---|
| setStyle | Set CSS style |
| removeStyle | Remove CSS style |
| addClass | Add CSS class |
| removeClass | Remove CSS class |
| setAttribute | Set HTML attribute |
| removeAttribute | Remove HTML attribute |
| setProperty | Set DOM property |
| listen | Attach event listener |
| createElement | Create element |
| appendChild | Append child |

Best practice:

Prefer Angular template bindings for normal UI changes. Use Renderer2 when imperative DOM manipulation is genuinely necessary.

---

# 42. TEMPLATEREF AND VIEWCONTAINERREF

## TemplateRef

Represents an embedded template.

```typescript
constructor(
  private templateRef: TemplateRef<unknown>
) {}
```

## ViewContainerRef

Creates and manages views.

```typescript
constructor(
  private viewContainer: ViewContainerRef
) {}
```

Create view:

```typescript
this.viewContainer.createEmbeddedView(
  this.templateRef
);
```

Clear view:

```typescript
this.viewContainer.clear();
```

Use cases:

- Custom structural directives.
- Dynamic component rendering.
- Conditional rendering.
- Dynamic templates.

---

# 43. DIRECTIVE VS COMPONENT VS PIPE

| Feature | Component | Directive | Pipe |
|---|---|---|---|
| Purpose | UI building block | Add behavior | Transform data |
| Template | Has template | No own template | No template |
| Selector | Yes | Yes | Pipe name |
| DOM behavior | Controls UI | Modifies behavior/structure | Transforms displayed value |
| Example | EmployeeComponent | HighlightDirective | DatePipe |

---

# 44. PERFORMANCE OPTIMIZATION

Important concepts:

1. Use OnPush change detection where appropriate.
2. Use signals for reactive component state.
3. Use @for with stable track expressions.
4. Avoid expensive template method calls.
5. Avoid unnecessary component creation.
6. Use lazy-loaded feature components.
7. Use async pipe for observable subscriptions.
8. Clean up manually managed subscriptions.
9. Avoid unnecessary DOM manipulation.
10. Use reusable components and directives.

## 44.1 OnPush Change Detection

```typescript
import {
  Component,
  ChangeDetectionStrategy
} from '@angular/core';

@Component({
  selector: 'app-employee',
  standalone: true,
  template: `
    <h2>{{ employeeName }}</h2>
  `,
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class EmployeeComponent {

  employeeName = 'Naren';

}
```

OnPush reduces unnecessary component checks in supported scenarios.

It works especially well with immutable state updates and signals.

---

# 45. REAL-WORLD EMPLOYEE MANAGEMENT IMPLEMENTATION

Suggested component hierarchy:

```text
AppComponent
│
├── HeaderComponent
│
├── SidebarComponent
│
├── DashboardComponent
│
├── EmployeeComponent
│   │
│   ├── EmployeeListComponent
│   │
│   ├── EmployeeDetailsComponent
│   │
│   ├── EmployeeFormComponent
│   │
│   └── EmployeeCardComponent
│
├── DepartmentComponent
│
└── FooterComponent
```

Suggested responsibilities:

| Component | Responsibility |
|---|---|
| HeaderComponent | Application navigation |
| SidebarComponent | Feature navigation |
| DashboardComponent | Summary and analytics |
| EmployeeListComponent | Employee listing |
| EmployeeDetailsComponent | Employee details |
| EmployeeFormComponent | Create and edit employees |
| EmployeeCardComponent | Reusable employee UI |
| DepartmentComponent | Department management |

Suggested reusable directives:

| Directive | Responsibility |
|---|---|
| appHighlight | Highlight selected elements |
| appHasRole | Conditional UI based on role |
| appDebounceClick | Debounced click behavior |
| appAutofocus | Automatically focus input |
| appPermission | Control element visibility based on permission |

Note: UI visibility directives improve user experience but do not replace backend authorization.

---

# 46. SENIOR-LEVEL INTERVIEW QUESTIONS

## Components

1. What is an Angular component?
2. Explain component architecture.
3. What is component metadata?
4. Difference between template and templateUrl?
5. What are standalone components?
6. Standalone components vs NgModules?
7. Explain component lifecycle hooks.
8. What is the execution order of lifecycle hooks?
9. Difference between constructor and ngOnInit?
10. Difference between ngOnChanges and ngDoCheck?
11. When does ngAfterViewInit execute?
12. Why is ngOnDestroy important?
13. What is component inheritance?
14. How do you dynamically create components?
15. What is ViewContainerRef?

## Component Communication

16. How does parent-to-child communication work?
17. How does child-to-parent communication work?
18. What is @Input?
19. What is @Output?
20. What is EventEmitter?
21. What is the modern input() API?
22. What is the modern output() API?
23. What is model()?
24. What is two-way component binding?
25. How do sibling components communicate?
26. How do you share data between unrelated components?
27. What is ViewChild?
28. Difference between ViewChild and ViewChildren?
29. Difference between ContentChild and ViewChild?
30. What is content projection?
31. What is ng-content?
32. What are multiple projection slots?
33. What is HostBinding?
34. What is HostListener?

## Templates

35. What is an Angular template?
36. What is interpolation?
37. Difference between interpolation and property binding?
38. What is event binding?
39. What is attribute binding?
40. Difference between attribute and property binding?
41. What is two-way data binding?
42. How does [(ngModel)] work internally?
43. What is a template reference variable?
44. What is the difference between template expressions and statements?
45. What is the new Angular control flow?
46. Difference between @if and *ngIf?
47. Difference between @for and *ngFor?
48. Why is track important in @for?
49. What is @empty?
50. What are contextual variables in @for?
51. What is ng-template?
52. What is ng-container?
53. What is ngTemplateOutlet?

## Styling

54. How does component styling work?
55. What is ViewEncapsulation?
56. Explain Emulated encapsulation.
57. Explain ShadowDom encapsulation.
58. Explain None encapsulation.
59. Difference between global and component styles?
60. What is ::ng-deep?
61. Why should ::ng-deep be avoided?
62. How do you implement dynamic styles?
63. Difference between ngClass and class binding?
64. Difference between ngStyle and style binding?
65. How do you implement application-wide themes?
66. How do CSS custom properties help component styling?

## Directives

67. What is an Angular directive?
68. Explain the types of directives.
69. Difference between structural and attribute directives?
70. What is a structural directive?
71. What is the * syntax?
72. How does ngIf work internally?
73. How does ngFor work internally?
74. What is a custom attribute directive?
75. How do you create a custom structural directive?
76. What is TemplateRef?
77. What is ViewContainerRef?
78. Difference between ElementRef and Renderer2?
79. What is HostListener?
80. What is HostBinding?
81. What is Directive Composition API?
82. What are hostDirectives?
83. How do you pass inputs to host directives?
84. Can a directive inject a service?
85. Component vs directive vs pipe?

## Scenario-Based Questions

86. How would you design a reusable employee card component?
87. How would you share data between sibling components?
88. How would you prevent unnecessary child component rendering?
89. How would you implement a reusable permission directive?
90. How would you create a dynamic dashboard with configurable widgets?
91. How would you implement a reusable modal component?
92. How would you create a reusable table with sorting and pagination?
93. How would you implement multiple content projection slots?
94. How would you handle DOM manipulation safely?
95. How would you build a configurable component library?
96. How would you optimize a component containing thousands of records?
97. How would you implement reusable form controls?
98. How would you implement dynamic templates based on configuration?
99. How would you avoid memory leaks in components?
100. How would you design a scalable component architecture?

---

# 47. PRACTICAL CODING TASKS

## Components

1. Create an EmployeeListComponent.
2. Create a reusable EmployeeCardComponent.
3. Implement lifecycle hooks and log their execution order.
4. Implement parent-to-child communication.
5. Implement child-to-parent communication.
6. Implement two-way binding using model().
7. Implement sibling communication using a shared service.
8. Implement ViewChild and ViewChildren.
9. Implement ContentChild and ContentChildren.
10. Implement multiple content projection slots.
11. Dynamically load components using ViewContainerRef.

## Templates

12. Implement interpolation and property binding.
13. Implement event binding.
14. Implement two-way binding using ngModel.
15. Implement attribute and class binding.
16. Implement dynamic style binding.
17. Implement @if, @for and @switch.
18. Implement reusable templates using ngTemplateOutlet.
19. Implement a dynamic employee table.
20. Implement a template-driven employee form.

## Styling

21. Implement component-level styling.
22. Demonstrate all three ViewEncapsulation modes.
23. Implement a dark/light theme using CSS variables.
24. Implement responsive employee cards.
25. Implement dynamic class and style bindings.

## Directives

26. Create a custom highlight directive.
27. Create an autofocus directive.
28. Create a permission-based structural directive.
29. Create an appUnless structural directive.
30. Implement a directive using Renderer2.
31. Implement a directive using HostListener.
32. Implement a directive using HostBinding.
33. Implement behavior composition using hostDirectives.

---

# 48. FINAL REVISION CHECKLIST

## Components
- [ ] Component architecture
- [ ] Component metadata
- [ ] Standalone components
- [ ] Lifecycle hooks
- [ ] Component communication
- [ ] Input and Output
- [ ] input() and output()
- [ ] model()
- [ ] ViewChild and ViewChildren
- [ ] ContentChild and ContentChildren
- [ ] Content projection
- [ ] HostBinding and HostListener
- [ ] Dynamic component loading
- [ ] Component inheritance

## Templates
- [ ] Interpolation
- [ ] Property binding
- [ ] Event binding
- [ ] Attribute binding
- [ ] Class binding
- [ ] Style binding
- [ ] Two-way binding
- [ ] Template reference variables
- [ ] @if
- [ ] @for
- [ ] @switch
- [ ] ng-template
- [ ] ng-container
- [ ] ngTemplateOutlet
- [ ] Template-driven forms

## Styling
- [ ] Component CSS
- [ ] Global CSS
- [ ] ViewEncapsulation
- [ ] Emulated
- [ ] ShadowDom
- [ ] None
- [ ] ngClass
- [ ] ngStyle
- [ ] CSS variables
- [ ] Theming
- [ ] Responsive design
- [ ] ::ng-deep alternatives

## Directives
- [ ] Component directives
- [ ] Structural directives
- [ ] Attribute directives
- [ ] ngIf
- [ ] ngFor
- [ ] ngSwitch
- [ ] Custom attribute directives
- [ ] Custom structural directives
- [ ] TemplateRef
- [ ] ViewContainerRef
- [ ] ElementRef
- [ ] Renderer2
- [ ] HostBinding
- [ ] HostListener
- [ ] Directive Composition API
- [ ] hostDirectives

---

END OF GUIDE
