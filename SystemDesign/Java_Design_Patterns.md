# Java Design Patterns — Complete Interview Preparation Guide

## 1. Introduction to Design Patterns

Design Patterns are reusable, proven solutions to commonly occurring software design problems.

They provide standard approaches for designing classes, objects and their interactions.

### Why do we need Design Patterns?

- Code reusability.
- Loose coupling.
- High maintainability.
- Better extensibility.
- Separation of concerns.
- Easier testing.
- Consistent software architecture.

### Example: Without a Design Pattern

Consider an e-commerce application supporting multiple payment methods.

```java
class PaymentService {

    public void pay(String type) {

        if (type.equals("UPI")) {
            // UPI payment logic
        }
        else if (type.equals("CARD")) {
            // Card payment logic
        }
        else if (type.equals("NET_BANKING")) {
            // Net banking logic
        }
    }
}
```

**Problems:**

1. Every new payment method requires modifying existing code.
2. Tight coupling between payment service and implementations.
3. Difficult to maintain and test.
4. Violates the Open/Closed Principle.

**Solution:** Strategy Pattern.

---

## 2. Classification of Design Patterns

The Gang of Four (GoF) introduced 23 classic design patterns.

They are classified into three categories.

```mermaid
flowchart TD
    A["Design Patterns - GoF (23)"]

    A --> B["Creational (5)"]
    A --> C["Structural (7)"]
    A --> D["Behavioral (11)"]

    B --> B1["Singleton"]
    B --> B2["Factory Method"]
    B --> B3["Abstract Factory"]
    B --> B4["Builder"]
    B --> B5["Prototype"]

    C --> C1["Adapter"]
    C --> C2["Bridge"]
    C --> C3["Composite"]
    C --> C4["Decorator"]
    C --> C5["Facade"]
    C --> C6["Flyweight"]
    C --> C7["Proxy"]

    D --> D1["Chain of Responsibility"]
    D --> D2["Command"]
    D --> D3["Interpreter"]
    D --> D4["Iterator"]
    D --> D5["Mediator"]
    D --> D6["Memento"]
    D --> D7["Observer"]
    D --> D8["State"]
    D --> D9["Strategy"]
    D --> D10["Template Method"]
    D --> D11["Visitor"]
```

### 2.1 Creational Patterns

Purpose: How objects are created.

| Pattern | Purpose |
|---|---|
| Singleton | Only one instance |
| Factory Method | Delegate object creation |
| Abstract Factory | Create related object families |
| Builder | Construct complex objects step by step |
| Prototype | Clone existing objects |

### 2.2 Structural Patterns

Purpose: How classes and objects are organized.

| Pattern | Purpose |
|---|---|
| Adapter | Convert incompatible interfaces |
| Bridge | Separate abstraction and implementation |
| Composite | Organize objects into tree structures |
| Decorator | Add functionality dynamically |
| Facade | Simplify complex subsystems |
| Flyweight | Share objects to reduce memory |
| Proxy | Control access to an object |

### 2.3 Behavioral Patterns

Purpose: How objects communicate and distribute responsibilities.

| Pattern | Purpose |
|---|---|
| Chain of Responsibility | Pass requests through handlers |
| Command | Encapsulate requests as objects |
| Interpreter | Interpret a grammar |
| Iterator | Traverse collections |
| Mediator | Centralize communication |
| Memento | Save and restore object state |
| Observer | Notify multiple subscribers |
| State | Change behavior based on state |
| Strategy | Interchange algorithms |
| Template Method | Define an algorithm skeleton |
| Visitor | Add operations to object structures |

---

# 3. Creational Design Patterns

Creational patterns deal with object creation and initialization.

## 3.1 Singleton Pattern

### Purpose

Ensure that a class has only one instance and provide a global access point to it.

**Real-world examples:**

- Logger.
- Application configuration.
- Cache manager.
- Shared service registry.

### Problem

Multiple parts of an application independently create configuration objects.

```java
class DatabaseConfig {

    public void connect() {
        System.out.println("Database Connected");
    }
}

class UserService {
    DatabaseConfig config = new DatabaseConfig();
}

class OrderService {
    DatabaseConfig config = new DatabaseConfig();
}
```

**Problem:** Multiple instances are created independently.

### Solution

Restrict object creation and expose one shared instance.

### Class Diagram

```mermaid
classDiagram
    class DatabaseConfig {
        <<Singleton>>
        -DatabaseConfig()
        +INSTANCE DatabaseConfig
        +connect() void
    }

    class UserService {
        -DatabaseConfig config
    }

    class OrderService {
        -DatabaseConfig config
    }

    UserService --> DatabaseConfig : uses
    OrderService --> DatabaseConfig : uses
```

### After Pattern — Enum Singleton

```java
enum DatabaseConfig {

    INSTANCE;

    public void connect() {
        System.out.println("Database Connected");
    }
}

public class Main {

    public static void main(String[] args) {

        DatabaseConfig db1 = DatabaseConfig.INSTANCE;
        DatabaseConfig db2 = DatabaseConfig.INSTANCE;

        db1.connect();

        System.out.println(db1 == db2); // true
    }
}
```

**Output**

```text
Database Connected
true
```

### How it works

- `INSTANCE` is the single enum constant.
- Java initializes the enum constant once.
- Every caller accesses the same instance.
- Enum initialization is thread-safe.

### Important Interview Points

- Only one instance is created per enum constant.
- Enum Singleton is thread-safe.
- Protected against ordinary serialization and reflection-based instance duplication.
- Other implementations include eager initialization, static holder and double-checked locking.
- Double-checked locking requires `volatile`.

**Important:** A Java Singleton normally means one instance per class loader, not necessarily one instance across an entire distributed application.

---

## 3.2 Factory Method Pattern

### Purpose

Define an interface for creating an object while allowing subclasses to decide which concrete object to instantiate.

**Real-world example:**

Notification service:

- Email Notification.
- SMS Notification.
- Push Notification.

### Problem

A notification service directly creates notification implementations using conditional logic.

```java
interface Notification {
    void send();
}

class EmailNotification implements Notification {
    public void send() {
        System.out.println("Email Sent");
    }
}

class SMSNotification implements Notification {
    public void send() {
        System.out.println("SMS Sent");
    }
}

class NotificationService {

    public void notifyUser(String type) {

        Notification notification;

        if (type.equalsIgnoreCase("EMAIL")) {
            notification = new EmailNotification();
        }
        else if (type.equalsIgnoreCase("SMS")) {
            notification = new SMSNotification();
        }
        else {
            throw new IllegalArgumentException("Invalid type");
        }

        notification.send();
    }
}
```

**Problem:**

- Service knows concrete notification classes.
- New notification types require modifying the service.
- Object creation and business logic are coupled.

### Solution

Delegate object creation to creator subclasses through a factory method.

### Class Diagram

```mermaid
classDiagram
    class Notification {
        <<interface>>
        +send() void
    }

    class EmailNotification {
        +send() void
    }

    class SMSNotification {
        +send() void
    }

    class NotificationCreator {
        <<abstract>>
        #createNotification() Notification
        +notifyUser() void
    }

    class EmailCreator {
        #createNotification() Notification
    }

    class SMSCreator {
        #createNotification() Notification
    }

    Notification <|.. EmailNotification
    Notification <|.. SMSNotification

    NotificationCreator <|-- EmailCreator
    NotificationCreator <|-- SMSCreator

    NotificationCreator ..> Notification : creates
```

### After Pattern — Actual GoF Factory Method

```java
interface Notification {
    void send();
}

class EmailNotification implements Notification {

    public void send() {
        System.out.println("Email Sent");
    }
}

class SMSNotification implements Notification {

    public void send() {
        System.out.println("SMS Sent");
    }
}

abstract class NotificationCreator {

    protected abstract Notification createNotification();

    public void notifyUser() {

        Notification notification = createNotification();

        notification.send();
    }
}

class EmailCreator extends NotificationCreator {

    protected Notification createNotification() {
        return new EmailNotification();
    }
}

class SMSCreator extends NotificationCreator {

    protected Notification createNotification() {
        return new SMSNotification();
    }
}

public class Main {

    public static void main(String[] args) {

        NotificationCreator creator = new EmailCreator();
        creator.notifyUser();

        creator = new SMSCreator();
        creator.notifyUser();
    }
}
```

**Output**

```text
Email Sent
SMS Sent
```

### How it works

1. Creator declares the factory method.
2. Concrete creators decide which object to instantiate.
3. The business operation uses the product interface.
4. The creator does not depend on a specific notification implementation.

### Important Interview Points

- The original `NotificationFactory.create(type)` implementation is a **Simple Factory**, not the strict GoF Factory Method.
- GoF Factory Method delegates creation to an overridable factory method, typically implemented by creator subclasses.
- Factory Method focuses on creating a product through a creation method.

### Simple Factory vs Factory Method

| Simple Factory | Factory Method |
|---|---|
| Usually one factory class | Creator hierarchy |
| Often uses conditions | Subclasses override creation method |
| Centralized selection logic | Creation delegated to subclasses |
| Not one of original GoF 23 | GoF Creational pattern |

---

## 3.3 Abstract Factory Pattern

### Purpose

Provide an interface for creating families of related objects without specifying their concrete classes.

**Real-world example: Cross-platform UI**

- Windows Button + Windows Checkbox.
- Mac Button + Mac Checkbox.

### Problem

The application independently selects concrete UI components and may accidentally mix incompatible product families.

### Class Diagram

```mermaid
classDiagram
    class UIFactory {
        <<interface>>
        +createButton() Button
        +createCheckbox() Checkbox
    }

    class WindowsFactory
    class MacFactory

    class Button {
        <<interface>>
        +render() void
    }

    class Checkbox {
        <<interface>>
        +render() void
    }

    class WindowsButton
    class MacButton
    class WindowsCheckbox
    class MacCheckbox

    UIFactory <|.. WindowsFactory
    UIFactory <|.. MacFactory

    Button <|.. WindowsButton
    Button <|.. MacButton

    Checkbox <|.. WindowsCheckbox
    Checkbox <|.. MacCheckbox

    WindowsFactory ..> WindowsButton : creates
    WindowsFactory ..> WindowsCheckbox : creates
    MacFactory ..> MacButton : creates
    MacFactory ..> MacCheckbox : creates
```

### Before Pattern

```java
Button button = new WindowsButton();
Checkbox checkbox = new MacCheckbox();
```

**Problem:** The application can mix components from different platforms.

### Solution

Create a factory for each product family.

### After Pattern

```java
interface Button {
    void render();
}

interface Checkbox {
    void render();
}

class WindowsButton implements Button {
    public void render() {
        System.out.println("Windows Button");
    }
}

class WindowsCheckbox implements Checkbox {
    public void render() {
        System.out.println("Windows Checkbox");
    }
}

class MacButton implements Button {
    public void render() {
        System.out.println("Mac Button");
    }
}

class MacCheckbox implements Checkbox {
    public void render() {
        System.out.println("Mac Checkbox");
    }
}

interface UIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

class WindowsFactory implements UIFactory {

    public Button createButton() {
        return new WindowsButton();
    }

    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}

class MacFactory implements UIFactory {

    public Button createButton() {
        return new MacButton();
    }

    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}

class Application {

    private final Button button;
    private final Checkbox checkbox;

    Application(UIFactory factory) {
        button = factory.createButton();
        checkbox = factory.createCheckbox();
    }

    public void renderUI() {
        button.render();
        checkbox.render();
    }
}

public class Main {

    public static void main(String[] args) {

        UIFactory factory = new WindowsFactory();

        Application app = new Application(factory);
        app.renderUI();
    }
}
```

**Output**

```text
Windows Button
Windows Checkbox
```

### How it works

- `UIFactory` defines product creation methods.
- `WindowsFactory` creates Windows products.
- `MacFactory` creates Mac products.
- Application depends on the factory abstraction.

### Important Interview Points

- Creates related product families.
- Keeps product implementations compatible.
- Useful when supporting multiple platforms or configurations.
- Factory Method focuses on a product creation method; Abstract Factory creates families of related products.

---

## 3.4 Builder Pattern

### Purpose

Construct complex objects step by step.

Useful when an object has many optional parameters.

**Real-world examples:**

- API request objects.
- Configuration objects.
- Immutable DTOs.
- Employee objects with optional fields.

### Problem

A constructor with many parameters becomes difficult to read and maintain.

### Before Pattern

```java
class Employee {

    private int id;
    private String name;
    private String department;
    private String location;

    Employee(int id, String name,
             String department, String location) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.location = location;
    }
}
```

**Problem:**

- Too many constructor parameters.
- Parameter order mistakes.
- Optional fields create many constructor overloads.
- Difficult to read.

### Class Diagram

```mermaid
classDiagram
    class Employee {
        -int id
        -String name
        -String department
        -String location
        -Employee(Builder)
    }

    class Builder {
        -int id
        -String name
        -String department
        -String location
        +id(int) Builder
        +name(String) Builder
        +department(String) Builder
        +location(String) Builder
        +build() Employee
    }

    Builder ..> Employee : constructs
```

### After Pattern

```java
class Employee {

    private final int id;
    private final String name;
    private final String department;
    private final String location;

    private Employee(Builder builder) {

        this.id = builder.id;
        this.name = builder.name;
        this.department = builder.department;
        this.location = builder.location;
    }

    static class Builder {

        private int id;
        private String name;
        private String department;
        private String location;

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder department(String department) {
            this.department = department;
            return this;
        }

        public Builder location(String location) {
            this.location = location;
            return this;
        }

        public Employee build() {
            return new Employee(this);
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Employee employee = new Employee.Builder()
                .id(101)
                .name("John")
                .department("IT")
                .location("Hyderabad")
                .build();
    }
}
```

### How it works

1. Client creates a Builder.
2. Builder methods set fields and return the same Builder.
3. `build()` creates the final object.
4. Private constructor controls object construction.

### Important Interview Points

- Avoids telescoping constructors.
- Improves readability.
- Supports immutable object construction.
- Lombok provides `@Builder`.
- Validate mandatory fields inside `build()`.
- Commonly uses method chaining.

---

## 3.5 Prototype Pattern

### Purpose

Create new objects by cloning an existing object.

**Real-world examples:**

- Document templates.
- Configuration cloning.
- Duplicate graphical objects.

### Problem

Creating multiple similar objects may repeat expensive initialization.

### Class Diagram

```mermaid
classDiagram
    class Prototype {
        <<interface>>
        +clone() Prototype
    }

    class Employee {
        -int id
        -String name
        +clone() Employee
    }

    Prototype <|.. Employee
```

### After Pattern

```java
class Employee implements Cloneable {

    private int id;
    private String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public Employee clone() {

        try {
            return (Employee) super.clone();
        }
        catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public void display() {
        System.out.println(id + " " + name);
    }
}

public class Main {

    public static void main(String[] args) {

        Employee prototype = new Employee(101, "John");

        Employee e1 = prototype.clone();
        Employee e2 = prototype.clone();

        e1.display();
        e2.display();

        System.out.println(e1 == e2); // false
    }
}
```

### How it works

- An existing object acts as the prototype.
- `clone()` creates another object using the existing object's state.
- The copied object is a separate instance.

### Important Interview Points

- Uses cloning instead of creating objects from scratch.
- Java supports shallow copying through `Object.clone()`.
- Deep copy requires separately copying nested mutable objects.
- `Cloneable` is a marker interface.
- Copy constructors or explicit copy methods are often clearer alternatives in production Java.

### Shallow Copy vs Deep Copy

| Shallow Copy | Deep Copy |
|---|---|
| Copies field values | Copies nested mutable objects too |
| Nested references are shared | Nested objects are independent |
| Faster and simpler | More work but independent object graph |

---

# 4. Structural Design Patterns

Structural patterns deal with how classes and objects are combined to form larger structures.

## 4.1 Adapter Pattern

### Purpose

Convert one interface into another interface expected by the client.

**Real-world example:** Integrating a third-party payment gateway into an existing payment system.

### Problem

Application expects `pay()`, but third-party gateway exposes `makePayment()`.

### Before Pattern

```java
class ThirdPartyGateway {

    public void makePayment(double amount) {
        System.out.println("Paid: " + amount);
    }
}
```

The client cannot use the gateway through its expected `PaymentProcessor` interface.

### Class Diagram

```mermaid
classDiagram
    class PaymentProcessor {
        <<interface>>
        +pay(double) void
    }

    class ThirdPartyGateway {
        +makePayment(double) void
    }

    class PaymentAdapter {
        -ThirdPartyGateway gateway
        +pay(double) void
    }

    class PaymentService {
        -PaymentProcessor processor
        +checkout(double) void
    }

    PaymentProcessor <|.. PaymentAdapter
    PaymentAdapter --> ThirdPartyGateway
    PaymentService --> PaymentProcessor
```

### After Pattern

```java
interface PaymentProcessor {
    void pay(double amount);
}

class ThirdPartyGateway {

    public void makePayment(double amount) {
        System.out.println("Paid: " + amount);
    }
}

class PaymentAdapter implements PaymentProcessor {

    private final ThirdPartyGateway gateway;

    public PaymentAdapter(ThirdPartyGateway gateway) {
        this.gateway = gateway;
    }

    public void pay(double amount) {
        gateway.makePayment(amount);
    }
}

class PaymentService {

    private final PaymentProcessor processor;

    PaymentService(PaymentProcessor processor) {
        this.processor = processor;
    }

    public void checkout(double amount) {
        processor.pay(amount);
    }
}

public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor =
                new PaymentAdapter(new ThirdPartyGateway());

        PaymentService service = new PaymentService(processor);
        service.checkout(1500);
    }
}
```

### How it works

- `PaymentProcessor` is the expected interface.
- `ThirdPartyGateway` is the incompatible class.
- `PaymentAdapter` translates calls.
- The service depends only on the expected interface.

### Important Interview Points

- Adapter makes incompatible interfaces compatible.
- Common in third-party and legacy system integration.
- Object Adapter uses composition.
- Class Adapter uses inheritance where supported.
- Adapter changes the interface presented to the client.

---

## 4.2 Bridge Pattern

### Purpose

Separate abstraction from implementation so both can evolve independently.

**Real-world example:** Different remote controls working with different devices.

- Abstraction: Remote Control.
- Implementations: TV, Radio.

### Problem

Creating every combination of remote type and device leads to class explosion.

### Before Pattern

```java
class BasicTVRemote { }
class AdvancedTVRemote { }

class BasicRadioRemote { }
class AdvancedRadioRemote { }
```

Adding more device types and remote types multiplies the number of classes.

### Class Diagram

```mermaid
classDiagram
    class Device {
        <<interface>>
        +turnOn() void
        +turnOff() void
    }

    class TV {
        +turnOn() void
        +turnOff() void
    }

    class Radio {
        +turnOn() void
        +turnOff() void
    }

    class Remote {
        #Device device
        +powerOn() void
        +powerOff() void
    }

    class AdvancedRemote {
        +mute() void
    }

    Device <|.. TV
    Device <|.. Radio

    Remote --> Device : bridge
    Remote <|-- AdvancedRemote
```

### After Pattern

```java
interface Device {
    void turnOn();
    void turnOff();
}

class TV implements Device {

    public void turnOn() {
        System.out.println("TV ON");
    }

    public void turnOff() {
        System.out.println("TV OFF");
    }
}

class Radio implements Device {

    public void turnOn() {
        System.out.println("Radio ON");
    }

    public void turnOff() {
        System.out.println("Radio OFF");
    }
}

class Remote {

    protected final Device device;

    Remote(Device device) {
        this.device = device;
    }

    public void powerOn() {
        device.turnOn();
    }

    public void powerOff() {
        device.turnOff();
    }
}

class AdvancedRemote extends Remote {

    AdvancedRemote(Device device) {
        super(device);
    }

    public void mute() {
        System.out.println("Muted");
    }
}

public class Main {

    public static void main(String[] args) {

        Remote remote = new AdvancedRemote(new TV());

        remote.powerOn();
        remote.powerOff();
    }
}
```

### How it works

- `Device` is the implementation interface.
- `TV` and `Radio` implement the device.
- `Remote` is the abstraction.
- `AdvancedRemote` extends the abstraction.
- Composition connects both hierarchies.

### Important Interview Points

- Separates abstraction and implementation.
- Uses composition to connect the two hierarchies.
- Avoids large inheritance hierarchies.
- Useful when two dimensions must vary independently.

---

## 4.3 Composite Pattern

### Purpose

Treat individual objects and groups of objects uniformly.

**Real-world examples:**

- File and folder structure.
- Organization hierarchy.
- Menu and submenu.

### Problem

A folder can contain files, but without a common abstraction it cannot naturally contain another folder.

### Class Diagram

```mermaid
classDiagram
    class FileSystemItem {
        <<interface>>
        +show() void
    }

    class File {
        -String name
        +show() void
    }

    class Folder {
        -String name
        -List~FileSystemItem~ children
        +add(FileSystemItem) void
        +show() void
    }

    FileSystemItem <|.. File
    FileSystemItem <|.. Folder
    Folder o-- FileSystemItem : contains
```

### After Pattern

```java
import java.util.*;

interface FileSystemItem {
    void show();
}

class File implements FileSystemItem {

    private final String name;

    File(String name) {
        this.name = name;
    }

    public void show() {
        System.out.println("File: " + name);
    }
}

class Folder implements FileSystemItem {

    private final String name;
    private final List<FileSystemItem> children = new ArrayList<>();

    Folder(String name) {
        this.name = name;
    }

    public void add(FileSystemItem item) {
        children.add(item);
    }

    public void show() {

        System.out.println("Folder: " + name);

        for (FileSystemItem item : children) {
            item.show();
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Folder root = new Folder("Root");
        Folder documents = new Folder("Documents");

        documents.add(new File("resume.pdf"));

        root.add(documents);
        root.add(new File("photo.png"));

        root.show();
    }
}
```

### How it works

- `FileSystemItem` is the common component.
- `File` is a leaf.
- `Folder` is a composite.
- A composite can contain other components.
- Client treats leaves and composites uniformly.

### Important Interview Points

- Represents part-whole hierarchies.
- Commonly used for tree structures.
- Leaf represents an individual object.
- Composite represents a group of objects.
- Allows uniform treatment of individual and composite objects.

---

## 4.4 Decorator Pattern

### Purpose

Add new functionality to an existing object dynamically without modifying its original class.

**Real-world example:** Coffee ordering.

- Basic Coffee.
- Coffee + Milk.
- Coffee + Sugar.
- Coffee + Milk + Sugar.

### Problem

Creating subclasses for every combination leads to class explosion.

### Before Pattern

```java
class Coffee {
    double cost() {
        return 50;
    }
}

class MilkCoffee extends Coffee {
    double cost() {
        return 60;
    }
}

class SugarMilkCoffee extends Coffee {
    double cost() {
        return 65;
    }
}
```

### Class Diagram

```mermaid
classDiagram
    class Coffee {
        <<interface>>
        +cost() double
    }

    class BasicCoffee {
        +cost() double
    }

    class CoffeeDecorator {
        <<abstract>>
        #Coffee coffee
        +cost() double
    }

    class MilkDecorator {
        +cost() double
    }

    class SugarDecorator {
        +cost() double
    }

    Coffee <|.. BasicCoffee
    Coffee <|.. CoffeeDecorator

    CoffeeDecorator <|-- MilkDecorator
    CoffeeDecorator <|-- SugarDecorator

    CoffeeDecorator --> Coffee : wraps
```

### After Pattern

```java
interface Coffee {
    double cost();
}

class BasicCoffee implements Coffee {

    public double cost() {
        return 50;
    }
}

abstract class CoffeeDecorator implements Coffee {

    protected final Coffee coffee;

    CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

class MilkDecorator extends CoffeeDecorator {

    MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    public double cost() {
        return coffee.cost() + 10;
    }
}

class SugarDecorator extends CoffeeDecorator {

    SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    public double cost() {
        return coffee.cost() + 5;
    }
}

public class Main {

    public static void main(String[] args) {

        Coffee coffee = new BasicCoffee();

        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);

        System.out.println(coffee.cost()); // 65.0
    }
}
```

### How it works

- `Coffee` is the common interface.
- `BasicCoffee` is the original object.
- Decorators implement the same interface.
- Each decorator wraps another Coffee object and adds behavior.

### Important Interview Points

- Adds functionality dynamically at runtime.
- Uses composition and wrapping.
- Avoids subclass combinations.
- Decorators implement the same interface as the wrapped object.
- Java I/O streams are a common example.
- Decorator adds behavior; Adapter changes an interface.

---

## 4.5 Facade Pattern

### Purpose

Provide a simplified interface to a complex subsystem.

**Real-world example:** Order processing.

- Inventory.
- Payment.
- Shipping.
- Notification.

### Problem

The client directly coordinates several subsystem classes.

```java
class Client {

    void checkout() {

        new Inventory().checkStock();
        new Payment().pay();
        new Shipping().ship();
    }
}
```

**Problem:** Client knows the internal workflow.

### Class Diagram

```mermaid
classDiagram
    class Client

    class OrderFacade {
        -Inventory inventory
        -Payment payment
        -Shipping shipping
        +checkout() void
    }

    class Inventory {
        +checkStock() void
    }

    class Payment {
        +pay() void
    }

    class Shipping {
        +ship() void
    }

    Client --> OrderFacade
    OrderFacade --> Inventory
    OrderFacade --> Payment
    OrderFacade --> Shipping
```

### After Pattern

```java
class Inventory {

    void checkStock() {
        System.out.println("Stock checked");
    }
}

class Payment {

    void pay() {
        System.out.println("Payment completed");
    }
}

class Shipping {

    void ship() {
        System.out.println("Order shipped");
    }
}

class OrderFacade {

    private final Inventory inventory = new Inventory();
    private final Payment payment = new Payment();
    private final Shipping shipping = new Shipping();

    public void checkout() {

        inventory.checkStock();
        payment.pay();
        shipping.ship();
    }
}

public class Main {

    public static void main(String[] args) {

        OrderFacade facade = new OrderFacade();
        facade.checkout();
    }
}
```

### How it works

The client calls one method, `checkout()`. The facade coordinates the internal subsystem operations.

### Important Interview Points

- Simplifies interaction with complex subsystems.
- Provides a unified entry point.
- Reduces coupling between client and subsystem classes.
- Does not necessarily prevent direct subsystem access.
- Facade simplifies an interface; Adapter converts an incompatible interface.

---

## 4.6 Flyweight Pattern

### Purpose

Reduce memory consumption by sharing common objects instead of creating duplicates.

**Real-world examples:**

- Character objects in a text editor.
- Tree objects in games.
- Shared immutable objects.

### Problem

Every character stores the same font name, size and style repeatedly.

### Class Diagram

```mermaid
classDiagram
    class CharacterStyle {
        -String font
        -int size
        +display(char, int) void
    }

    class CharacterStyleFactory {
        -Map~String, CharacterStyle~ styles
        +getStyle(String, int) CharacterStyle
    }

    class Client

    Client --> CharacterStyleFactory : requests
    CharacterStyleFactory --> CharacterStyle : reuses
```

### After Pattern

```java
import java.util.*;

class CharacterStyle {

    private final String font;
    private final int size;

    CharacterStyle(String font, int size) {
        this.font = font;
        this.size = size;
    }

    public void display(char symbol, int position) {
        System.out.println(symbol + " " + font + " " + size + " " + position);
    }
}

class CharacterStyleFactory {

    private static final Map<String, CharacterStyle> styles =
            new HashMap<>();

    public static CharacterStyle getStyle(String font, int size) {

        String key = font + "-" + size;

        return styles.computeIfAbsent(
                key,
                k -> new CharacterStyle(font, size)
        );
    }
}

public class Main {

    public static void main(String[] args) {

        CharacterStyle style1 =
                CharacterStyleFactory.getStyle("Arial", 12);

        CharacterStyle style2 =
                CharacterStyleFactory.getStyle("Arial", 12);

        style1.display('A', 1);
        style2.display('B', 2);

        System.out.println(style1 == style2); // true
    }
}
```

### How it works

- `CharacterStyle` stores shared state.
- Factory caches and reuses style objects.
- Symbol and position are passed externally.
- Shared state is intrinsic state.
- Unique state is extrinsic state.

### Important Interview Points

- Intrinsic state: Shared state.
- Extrinsic state: Context-specific state.
- Reduces memory consumption by sharing reusable objects.
- Shared objects should generally be immutable.
- A factory or cache commonly manages shared instances.

---

## 4.7 Proxy Pattern

### Purpose

Provide a substitute object that controls access to the original object.

**Real-world examples:**

- Lazy loading.
- Access control.
- Caching.
- Remote service calls.

### Problem

Loading a large document immediately can waste resources when it is never used.

### Class Diagram

```mermaid
classDiagram
    class Image {
        <<interface>>
        +display() void
    }

    class RealImage {
        -String fileName
        +display() void
        -loadFromDisk() void
    }

    class ImageProxy {
        -String fileName
        -RealImage realImage
        +display() void
    }

    Image <|.. RealImage
    Image <|.. ImageProxy
    ImageProxy --> RealImage : lazy access
```

### After Pattern

```java
interface Image {
    void display();
}

class RealImage implements Image {

    private final String fileName;

    RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Loading " + fileName);
    }

    public void display() {
        System.out.println("Displaying " + fileName);
    }
}

class ImageProxy implements Image {

    private final String fileName;
    private RealImage realImage;

    ImageProxy(String fileName) {
        this.fileName = fileName;
    }

    public void display() {

        if (realImage == null) {
            realImage = new RealImage(fileName);
        }

        realImage.display();
    }
}

public class Main {

    public static void main(String[] args) {

        Image image = new ImageProxy("photo.png");

        System.out.println("Proxy created");

        image.display();
        image.display();
    }
}
```

### How it works

- `Image` is the common interface.
- `RealImage` performs the actual work.
- `ImageProxy` controls access to the real object.
- Real image is loaded on first use and reused afterward.

### Important Interview Points

- Proxy controls access to the original object.
- Virtual Proxy delays expensive object creation.
- Protection Proxy controls permissions.
- Remote Proxy represents an object in another address space.
- Spring uses proxies for declarative transaction management and other method interception.

---

# 5. Behavioral Design Patterns

Behavioral patterns deal with how objects communicate and distribute responsibilities.

## 5.1 Chain of Responsibility Pattern

### Purpose

Pass a request through a chain of handlers until one handler processes it or the chain ends.

**Real-world example:** Leave approval workflow.

Employee → Team Lead → Manager → Director.

### Problem

One service contains all validation and approval logic.

### Before Pattern

```java
class RequestService {

    public void process(String role) {

        if (role.equals("ADMIN")) {
            System.out.println("Admin request processed");
        }
        else if (role.equals("USER")) {
            System.out.println("User request processed");
        }
        else {
            System.out.println("Access denied");
        }
    }
}
```

### Class Diagram

```mermaid
classDiagram
    class Handler {
        <<abstract>>
        #Handler next
        +setNext(Handler) Handler
        +handle(String) void
    }

    class AdminHandler {
        +handle(String) void
    }

    class UserHandler {
        +handle(String) void
    }

    Handler <|-- AdminHandler
    Handler <|-- UserHandler

    Handler --> Handler : next handler
```

### After Pattern

```java
abstract class Handler {

    protected Handler next;

    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }

    public abstract void handle(String role);
}

class AdminHandler extends Handler {

    public void handle(String role) {

        if (role.equals("ADMIN")) {
            System.out.println("Admin request processed");
        }
        else if (next != null) {
            next.handle(role);
        }
    }
}

class UserHandler extends Handler {

    public void handle(String role) {

        if (role.equals("USER")) {
            System.out.println("User request processed");
        }
        else if (next != null) {
            next.handle(role);
        }
        else {
            System.out.println("Access denied");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Handler admin = new AdminHandler();
        Handler user = new UserHandler();

        admin.setNext(user);

        admin.handle("USER");
    }
}
```

### How it works

1. Request enters the first handler.
2. Handler processes it if applicable.
3. Otherwise, forwards it to the next handler.
4. Request ends when handled or when the chain is exhausted.

### Important Interview Points

- Each handler decides whether to process or forward the request.
- Reduces direct coupling between sender and receiver.
- Common in servlet filters and Spring Security filter chains.
- Handler ordering can affect behavior.
- A request may remain unhandled if no handler accepts it.

---

## 5.2 Command Pattern

### Purpose

Encapsulate a request as an object.

**Real-world examples:**

- Undo/Redo.
- Remote control operations.
- Task scheduling.
- Queued operations.

### Problem

Invoker directly calls receiver methods and contains business-specific conditional logic.

### Class Diagram

```mermaid
classDiagram
    class Command {
        <<interface>>
        +execute() void
    }

    class PlaceOrderCommand {
        -OrderService receiver
        +execute() void
    }

    class CancelOrderCommand {
        -OrderService receiver
        +execute() void
    }

    class OrderService {
        +placeOrder() void
        +cancelOrder() void
    }

    class Button {
        -Command command
        +setCommand(Command) void
        +click() void
    }

    Command <|.. PlaceOrderCommand
    Command <|.. CancelOrderCommand

    PlaceOrderCommand --> OrderService
    CancelOrderCommand --> OrderService
    Button --> Command
```

### After Pattern

```java
interface Command {
    void execute();
}

class OrderService {

    void placeOrder() {
        System.out.println("Order placed");
    }

    void cancelOrder() {
        System.out.println("Order cancelled");
    }
}

class PlaceOrderCommand implements Command {

    private final OrderService service;

    PlaceOrderCommand(OrderService service) {
        this.service = service;
    }

    public void execute() {
        service.placeOrder();
    }
}

class CancelOrderCommand implements Command {

    private final OrderService service;

    CancelOrderCommand(OrderService service) {
        this.service = service;
    }

    public void execute() {
        service.cancelOrder();
    }
}

class Button {

    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void click() {
        command.execute();
    }
}

public class Main {

    public static void main(String[] args) {

        OrderService service = new OrderService();

        Button button = new Button();

        button.setCommand(new PlaceOrderCommand(service));
        button.click();

        button.setCommand(new CancelOrderCommand(service));
        button.click();
    }
}
```

### How it works

- `Command` defines the operation.
- Concrete commands encapsulate requests.
- `OrderService` is the receiver.
- `Button` is the invoker.
- Invoker does not know business implementation details.

### Important Interview Points

- Separates request sender and executor.
- Supports undo/redo implementations.
- Requests can be queued, logged or scheduled.
- Commands can be stored for later execution.

---

## 5.3 Interpreter Pattern

### Purpose

Define a grammar and provide an interpreter to evaluate expressions in that grammar.

**Real-world examples:**

- Mathematical expressions.
- Simple query languages.
- Rule engines.

### Problem

Expression evaluation logic is hardcoded into conditions.

### Before Pattern

```java
class Calculator {

    public int evaluate(String expression) {

        if (expression.equals("5 + 3")) {
            return 8;
        }

        throw new IllegalArgumentException("Invalid expression");
    }
}
```

### Class Diagram

```mermaid
classDiagram
    class Expression {
        <<interface>>
        +interpret() int
    }

    class NumberExpression {
        -int value
        +interpret() int
    }

    class AddExpression {
        -Expression left
        -Expression right
        +interpret() int
    }

    class SubtractExpression {
        -Expression left
        -Expression right
        +interpret() int
    }

    Expression <|.. NumberExpression
    Expression <|.. AddExpression
    Expression <|.. SubtractExpression

    AddExpression --> Expression : left and right
    SubtractExpression --> Expression : left and right
```

### After Pattern

```java
interface Expression {
    int interpret();
}

class NumberExpression implements Expression {

    private final int value;

    NumberExpression(int value) {
        this.value = value;
    }

    public int interpret() {
        return value;
    }
}

class AddExpression implements Expression {

    private final Expression left;
    private final Expression right;

    AddExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    public int interpret() {
        return left.interpret() + right.interpret();
    }
}

class SubtractExpression implements Expression {

    private final Expression left;
    private final Expression right;

    SubtractExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    public int interpret() {
        return left.interpret() - right.interpret();
    }
}

public class Main {

    public static void main(String[] args) {

        Expression expression =
                new AddExpression(
                    new NumberExpression(5),
                    new NumberExpression(3)
                );

        System.out.println(expression.interpret()); // 8
    }
}
```

### How it works

- `Expression` defines the interpretation contract.
- `NumberExpression` represents a terminal expression.
- Add and subtract expressions represent grammar rules.
- Expression tree evaluates recursively.

### Important Interview Points

- Defines a grammar and an interpreter for that grammar.
- Commonly represents expressions as an object tree.
- Useful for simple languages and expression evaluation.
- Can become difficult to maintain for complex grammars.
- Complex languages are generally better handled using parser frameworks.

---

## 5.4 Iterator Pattern

### Purpose

Traverse elements of a collection without exposing its internal structure.

**Real-world example:** Iterating over employees without knowing whether they are stored in an array or list.

### Problem

Client accesses internal collection data directly.

### Before Pattern

```java
class EmployeeCollection {
    String[] employees = {"John", "David", "Sam"};
}
```

The client must know the array representation.

### Class Diagram

```mermaid
classDiagram
    class Iterable {
        <<interface>>
        +iterator() Iterator
    }

    class Iterator {
        <<interface>>
        +hasNext() boolean
        +next() Object
    }

    class EmployeeCollection {
        -List~String~ employees
        +iterator() Iterator
    }

    Iterable <|.. EmployeeCollection
    EmployeeCollection ..> Iterator : creates
```

### After Pattern

```java
import java.util.*;

class EmployeeCollection implements Iterable<String> {

    private final List<String> employees =
            Arrays.asList("John", "David", "Sam");

    public Iterator<String> iterator() {
        return employees.iterator();
    }
}

public class Main {

    public static void main(String[] args) {

        EmployeeCollection collection = new EmployeeCollection();

        for (String employee : collection) {
            System.out.println(employee);
        }
    }
}
```

### How it works

- Collection provides an iterator.
- Client traverses through `hasNext()` and `next()`.
- Internal storage remains hidden.

### Important Interview Points

- Java Collections use the Iterator abstraction.
- `hasNext()` checks whether another element exists.
- `next()` retrieves the next element.
- `Iterable` allows enhanced for loop usage.
- Fail-fast iterators commonly detect structural modifications and may throw `ConcurrentModificationException`.

---

## 5.5 Mediator Pattern

### Purpose

Centralize communication between multiple objects.

**Real-world example:** Chat application.

### Problem

Objects communicate directly with one another, producing many dependencies.

### Before Pattern

```java
class User {

    void send(User receiver, String message) {
        receiver.receive(message);
    }

    void receive(String message) {
        System.out.println(message);
    }
}
```

### Class Diagram

```mermaid
classDiagram
    class ChatMediator {
        <<interface>>
        +sendMessage(String, User) void
    }

    class ChatRoom {
        -List~User~ users
        +addUser(User) void
        +sendMessage(String, User) void
    }

    class User {
        -String name
        -ChatMediator mediator
        +send(String) void
        +receive(String) void
    }

    ChatMediator <|.. ChatRoom
    User --> ChatMediator
    ChatRoom o-- User : manages
```

### After Pattern

```java
import java.util.*;

interface ChatMediator {
    void sendMessage(String message, User sender);
}

class ChatRoom implements ChatMediator {

    private final List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public void sendMessage(String message, User sender) {

        for (User user : users) {

            if (user != sender) {
                user.receive(message);
            }
        }
    }
}

class User {

    private final String name;
    private final ChatMediator mediator;

    User(String name, ChatMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public void send(String message) {
        mediator.sendMessage(name + ": " + message, this);
    }

    public void receive(String message) {
        System.out.println(name + " received: " + message);
    }
}

public class Main {

    public static void main(String[] args) {

        ChatRoom room = new ChatRoom();

        User user1 = new User("John", room);
        User user2 = new User("David", room);
        User user3 = new User("Sam", room);

        room.addUser(user1);
        room.addUser(user2);
        room.addUser(user3);

        user1.send("Hello everyone");
    }
}
```

### How it works

- Users do not communicate directly.
- `ChatRoom` is the mediator.
- It manages message distribution.
- New users can be added without changing existing user classes.

### Important Interview Points

- Objects communicate through a mediator.
- Reduces direct dependencies.
- Useful for complex object interactions.
- Mediator can become overly complex if it handles too many responsibilities.

---

## 5.6 Memento Pattern

### Purpose

Capture and restore an object's previous state without exposing its internal implementation.

**Real-world examples:**

- Undo functionality.
- Game save points.
- Editor history.

### Problem

Client directly accesses internal state to save and restore it.

### Before Pattern

```java
class Editor {

    String content;

    void setContent(String content) {
        this.content = content;
    }
}
```

### Class Diagram

```mermaid
classDiagram
    class Editor {
        -String content
        +write(String) void
        +save() Memento
        +restore(Memento) void
    }

    class Memento {
        -String state
    }

    class Caretaker {
        -Memento backup
        +save(Editor) void
        +undo(Editor) void
    }

    Editor ..> Memento : creates
    Caretaker o-- Memento : stores
    Caretaker --> Editor : restores
```

### After Pattern

```java
class Editor {

    private String content;

    public void write(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public Memento save() {
        return new Memento(content);
    }

    public void restore(Memento memento) {
        content = memento.getState();
    }

    static class Memento {

        private final String state;

        private Memento(String state) {
            this.state = state;
        }

        private String getState() {
            return state;
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Editor editor = new Editor();

        editor.write("Hello");

        Editor.Memento backup = editor.save();

        editor.write("Hello World");

        System.out.println(editor.getContent());

        editor.restore(backup);

        System.out.println(editor.getContent());
    }
}
```

### How it works

- Editor is the originator.
- Memento stores a snapshot.
- Client keeps the snapshot.
- Originator restores its state from the snapshot.

### Important Interview Points

- Memento provides snapshots and rollback.
- Supports undo functionality.
- Preserves object encapsulation.
- Originator creates and restores memento.
- Care is needed when snapshots contain large amounts of data.

---

## 5.7 Observer Pattern

### Purpose

Define a one-to-many relationship where multiple observers are notified when an object's state changes.

**Real-world examples:**

- Stock price notifications.
- Event notifications.
- Subscription systems.

### Problem

Publisher directly knows all notification implementations.

### Before Pattern

```java
class StockService {

    void updatePrice(double price) {

        EmailService email = new EmailService();
        SMSService sms = new SMSService();

        email.send(price);
        sms.send(price);
    }
}
```

### Class Diagram

```mermaid
classDiagram
    class Observer {
        <<interface>>
        +update(double) void
    }

    class EmailObserver {
        +update(double) void
    }

    class SMSObserver {
        +update(double) void
    }

    class StockService {
        -List~Observer~ observers
        +subscribe(Observer) void
        +unsubscribe(Observer) void
        +setPrice(double) void
        +notifyObservers() void
    }

    Observer <|.. EmailObserver
    Observer <|.. SMSObserver
    StockService o-- Observer : notifies
```

### After Pattern

```java
import java.util.*;

interface Observer {
    void update(double price);
}

class EmailObserver implements Observer {

    public void update(double price) {
        System.out.println("Email: " + price);
    }
}

class SMSObserver implements Observer {

    public void update(double price) {
        System.out.println("SMS: " + price);
    }
}

class StockService {

    private final List<Observer> observers = new ArrayList<>();

    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    public void setPrice(double price) {

        for (Observer observer : observers) {
            observer.update(price);
        }
    }
}

public class Main {

    public static void main(String[] args) {

        StockService stock = new StockService();

        stock.subscribe(new EmailObserver());
        stock.subscribe(new SMSObserver());

        stock.setPrice(1500);
    }
}
```

### How it works

- `StockService` is the subject or publisher.
- Observers register with the subject.
- Subject notifies all registered observers when the price changes.
- Observers can subscribe and unsubscribe dynamically.

### Important Interview Points

- One publisher notifies multiple subscribers.
- Supports loose coupling.
- Common examples include event listeners and notification systems.
- Java event-listener APIs use observer-style concepts.
- Consider thread safety, notification ordering and subscriber lifecycle management.

---

## 5.8 State Pattern

### Purpose

Allow an object to change its behavior when its internal state changes.

**Real-world example:** Order lifecycle.

Created → Paid → Shipped → Delivered.

### Problem

A class contains multiple conditional statements based on its current state.

### Before Pattern

```java
class Order {

    String state = "CREATED";

    void next() {

        if (state.equals("CREATED")) {
            state = "PAID";
        }
        else if (state.equals("PAID")) {
            state = "SHIPPED";
        }
        else if (state.equals("SHIPPED")) {
            state = "DELIVERED";
        }

        System.out.println(state);
    }
}
```

### State Diagram

```mermaid
stateDiagram-v2
    [*] --> CREATED
    CREATED --> PAID
    PAID --> SHIPPED
    SHIPPED --> DELIVERED
    CREATED --> CANCELLED
    PAID --> CANCELLED
    DELIVERED --> [*]
    CANCELLED --> [*]
```

### Class Diagram

```mermaid
classDiagram
    class OrderState {
        <<interface>>
        +next(Order) void
    }

    class CreatedState {
        +next(Order) void
    }

    class PaidState {
        +next(Order) void
    }

    class ShippedState {
        +next(Order) void
    }

    class DeliveredState {
        +next(Order) void
    }

    class Order {
        -OrderState state
        +setState(OrderState) void
        +next() void
    }

    OrderState <|.. CreatedState
    OrderState <|.. PaidState
    OrderState <|.. ShippedState
    OrderState <|.. DeliveredState

    Order --> OrderState : current state
```

### After Pattern

```java
interface OrderState {
    void next(Order order);
}

class CreatedState implements OrderState {

    public void next(Order order) {
        System.out.println("Payment completed");
        order.setState(new PaidState());
    }
}

class PaidState implements OrderState {

    public void next(Order order) {
        System.out.println("Order shipped");
        order.setState(new ShippedState());
    }
}

class ShippedState implements OrderState {

    public void next(Order order) {
        System.out.println("Order delivered");
        order.setState(new DeliveredState());
    }
}

class DeliveredState implements OrderState {

    public void next(Order order) {
        System.out.println("Order already delivered");
    }
}

class Order {

    private OrderState state = new CreatedState();

    public void setState(OrderState state) {
        this.state = state;
    }

    public void next() {
        state.next(this);
    }
}

public class Main {

    public static void main(String[] args) {

        Order order = new Order();

        order.next();
        order.next();
        order.next();
        order.next();
    }
}
```

### How it works

- Order maintains its current state.
- Each state implements its own behavior.
- Calling `next()` delegates to the current state.
- State transition replaces the current state object.

### Important Interview Points

- Each state has its own behavior.
- Reduces complex conditional statements.
- State transitions can be encapsulated in state objects.
- Useful for workflows, order processing and vending machines.
- State differs from Strategy: State represents an object's condition and may transition automatically; Strategy represents an interchangeable algorithm.

---

## 5.9 Strategy Pattern

### Purpose

Define a family of algorithms, encapsulate each one, and make them interchangeable.

**Real-world examples:**

- Payment methods.
- Sorting algorithms.
- Discount calculation.
- Route selection.

### Problem

Payment service contains multiple conditional statements.

### Before Pattern

```java
class PaymentService {

    public void pay(String type, double amount) {

        if (type.equals("UPI")) {
            System.out.println("UPI: " + amount);
        }
        else if (type.equals("CARD")) {
            System.out.println("Card: " + amount);
        }
        else if (type.equals("NET_BANKING")) {
            System.out.println("Net Banking: " + amount);
        }
    }
}
```

### Class Diagram

```mermaid
classDiagram
    class PaymentStrategy {
        <<interface>>
        +pay(double) void
    }

    class UpiPayment {
        +pay(double) void
    }

    class CardPayment {
        +pay(double) void
    }

    class NetBankingPayment {
        +pay(double) void
    }

    class PaymentService {
        -PaymentStrategy strategy
        +checkout(double) void
    }

    PaymentStrategy <|.. UpiPayment
    PaymentStrategy <|.. CardPayment
    PaymentStrategy <|.. NetBankingPayment

    PaymentService --> PaymentStrategy
```

### After Pattern

```java
interface PaymentStrategy {
    void pay(double amount);
}

class UpiPayment implements PaymentStrategy {

    public void pay(double amount) {
        System.out.println("UPI payment: " + amount);
    }
}

class CardPayment implements PaymentStrategy {

    public void pay(double amount) {
        System.out.println("Card payment: " + amount);
    }
}

class NetBankingPayment implements PaymentStrategy {

    public void pay(double amount) {
        System.out.println("Net Banking payment: " + amount);
    }
}

class PaymentService {

    private final PaymentStrategy strategy;

    PaymentService(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void checkout(double amount) {
        strategy.pay(amount);
    }
}

public class Main {

    public static void main(String[] args) {

        PaymentService service =
                new PaymentService(new UpiPayment());

        service.checkout(1500);

        service =
                new PaymentService(new CardPayment());

        service.checkout(2500);
    }
}
```

### How it works

- `PaymentStrategy` defines the common algorithm interface.
- Each payment class implements its algorithm.
- `PaymentService` delegates execution to the strategy.
- Strategy can be selected at runtime.

### Important Interview Points

- Encapsulates interchangeable algorithms.
- Supports the Open/Closed Principle.
- Uses composition instead of inheritance to vary behavior.
- Common examples include payment, sorting and compression strategies.
- Strategy is selected by the client or application; State behavior is determined by the object's current state.

---

## 5.10 Template Method Pattern

### Purpose

Define the skeleton of an algorithm in a parent class while allowing subclasses to implement specific steps.

**Real-world example:** Different payment processing workflows following the same steps.

### Problem

Multiple classes duplicate the same workflow but differ in a few steps.

### Before Pattern

```java
class UpiPayment {

    void process() {
        System.out.println("Validate");
        System.out.println("UPI processing");
        System.out.println("Generate receipt");
    }
}

class CardPayment {

    void process() {
        System.out.println("Validate");
        System.out.println("Card processing");
        System.out.println("Generate receipt");
    }
}
```

### Class Diagram

```mermaid
classDiagram
    class PaymentProcessor {
        <<abstract>>
        +processPayment() final
        -validate() void
        #process() void
        -generateReceipt() void
    }

    class UpiPayment {
        #process() void
    }

    class CardPayment {
        #process() void
    }

    PaymentProcessor <|-- UpiPayment
    PaymentProcessor <|-- CardPayment
```

### After Pattern

```java
abstract class PaymentProcessor {

    public final void processPayment() {

        validate();
        process();
        generateReceipt();
    }

    private void validate() {
        System.out.println("Validate payment");
    }

    protected abstract void process();

    private void generateReceipt() {
        System.out.println("Generate receipt");
    }
}

class UpiPayment extends PaymentProcessor {

    protected void process() {
        System.out.println("UPI processing");
    }
}

class CardPayment extends PaymentProcessor {

    protected void process() {
        System.out.println("Card processing");
    }
}

public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor = new UpiPayment();
        processor.processPayment();
    }
}
```

### How it works

- Parent defines the fixed algorithm sequence.
- Subclasses provide variable implementation.
- `processPayment()` is the template method.
- `final` prevents subclasses from changing the overall sequence.

### Important Interview Points

- Defines an algorithm skeleton in a parent class.
- Subclasses override selected steps.
- Promotes code reuse and avoids workflow duplication.
- Template Method uses inheritance.
- Strategy uses composition and allows algorithms to be swapped more flexibly.

---

## 5.11 Visitor Pattern

### Purpose

Add new operations to an existing object structure without changing the element classes.

**Real-world example:** Applying different operations to employee types, such as calculating bonuses or generating reports.

### Problem

Every new operation requires adding more methods to existing classes.

### Before Pattern

```java
class Developer {

    void calculateSalary() {
        System.out.println("Developer salary calculated");
    }

    void generateReport() {
        System.out.println("Developer report generated");
    }
}

class Manager {

    void calculateSalary() {
        System.out.println("Manager salary calculated");
    }

    void generateReport() {
        System.out.println("Manager report generated");
    }
}
```

### Class Diagram

```mermaid
classDiagram
    class Employee {
        <<interface>>
        +accept(EmployeeVisitor) void
    }

    class Developer {
        +accept(EmployeeVisitor) void
    }

    class Manager {
        +accept(EmployeeVisitor) void
    }

    class EmployeeVisitor {
        <<interface>>
        +visit(Developer) void
        +visit(Manager) void
    }

    class SalaryVisitor {
        +visit(Developer) void
        +visit(Manager) void
    }

    class ReportVisitor {
        +visit(Developer) void
        +visit(Manager) void
    }

    Employee <|.. Developer
    Employee <|.. Manager

    EmployeeVisitor <|.. SalaryVisitor
    EmployeeVisitor <|.. ReportVisitor

    Developer ..> EmployeeVisitor : accepts
    Manager ..> EmployeeVisitor : accepts
```

### After Pattern

```java
interface EmployeeVisitor {

    void visit(Developer developer);

    void visit(Manager manager);
}

interface Employee {
    void accept(EmployeeVisitor visitor);
}

class Developer implements Employee {

    public void accept(EmployeeVisitor visitor) {
        visitor.visit(this);
    }
}

class Manager implements Employee {

    public void accept(EmployeeVisitor visitor) {
        visitor.visit(this);
    }
}

class SalaryVisitor implements EmployeeVisitor {

    public void visit(Developer developer) {
        System.out.println("Developer salary calculated");
    }

    public void visit(Manager manager) {
        System.out.println("Manager salary calculated");
    }
}

class ReportVisitor implements EmployeeVisitor {

    public void visit(Developer developer) {
        System.out.println("Developer report generated");
    }

    public void visit(Manager manager) {
        System.out.println("Manager report generated");
    }
}

public class Main {

    public static void main(String[] args) {

        Employee[] employees = {
            new Developer(),
            new Manager()
        };

        EmployeeVisitor visitor = new SalaryVisitor();

        for (Employee employee : employees) {
            employee.accept(visitor);
        }
    }
}
```

### How it works

1. Each employee implements `accept()`.
2. Visitor contains operations for each concrete employee type.
3. Employee passes itself to the visitor.
4. Visitor executes the corresponding operation.

### Important Interview Points

- Separates operations from the object structure.
- Adds new operations without modifying existing element classes.
- Uses double dispatch.
- Useful when object structure is relatively stable but operations change frequently.
- Adding a new element type requires updating visitor interfaces and implementations.

---

# 6. Design Patterns Used in Spring Boot

Spring Framework internally uses many design patterns.

Understanding these examples is important for Java backend interviews.

| Design Pattern | Spring Example | Usage |
|---|---|---|
| Singleton | `@Service`, `@Component` | Default bean scope |
| Factory | `BeanFactory`, `ApplicationContext` | Bean creation and management |
| Proxy | `@Transactional` | Method interception |
| Proxy | `@Cacheable` | Caching behavior |
| Template Method | `JdbcTemplate` | Database operation workflow |
| Observer | Application Events | Event notification |
| Adapter | Spring MVC adapters | Integrating handler types |
| Chain of Responsibility | Spring Security filters | Filter chain processing |
| Front Controller | `DispatcherServlet` | Central request handling |
| Builder | `ResponseEntity` | Fluent object construction |
| Decorator | Servlet wrappers | Additional request/response behavior |

Note: These are common framework-level applications and analogies. Not every framework class is a textbook implementation of only one pattern.

## 6.1 Spring Bean Lifecycle and Singleton

```mermaid
flowchart TD
    A["Spring Application Starts"]
    B["ApplicationContext"]
    C["Bean Creation"]
    D["Dependency Injection"]
    E["Initialization"]
    F["Bean Available"]
    G["Bean Used by Components"]

    A --> B --> C --> D --> E --> F --> G
```

**Important:**

Spring's default Singleton scope means one bean instance per Spring IoC container, not necessarily one instance per JVM.

## 6.2 Proxy Pattern — `@Transactional`

```mermaid
sequenceDiagram
    participant C as Client
    participant P as Spring Proxy
    participant T as Transaction Manager
    participant S as Service
    participant DB as Database

    C->>P: call service method
    P->>T: begin transaction
    P->>S: invoke target method
    S->>DB: execute SQL
    DB-->>S: result
    S-->>P: return
    P->>T: commit or rollback
    P-->>C: return result
```

**Important Interview Points**

- Spring commonly uses proxies for declarative transaction management.
- Proxy intercepts method calls.
- Transaction starts before the target method executes.
- Commit or rollback depends on execution outcome and transaction rules.
- Self-invocation generally bypasses proxy interception in the default proxy-based model.

---

# 7. Design Patterns and SOLID Principles

Design Patterns and SOLID principles complement each other.

| SOLID Principle | Meaning | Related Patterns |
|---|---|---|
| SRP | Single Responsibility Principle | Command, Facade |
| OCP | Open/Closed Principle | Strategy, Decorator |
| LSP | Liskov Substitution Principle | Strategy, Factory |
| ISP | Interface Segregation Principle | Adapter, Strategy |
| DIP | Dependency Inversion Principle | Strategy, Bridge, Factory |

### Example — Dependency Inversion with Strategy

```java
interface PaymentStrategy {
    void pay(double amount);
}

class UpiPayment implements PaymentStrategy {

    public void pay(double amount) {
        System.out.println("UPI Payment");
    }
}

class PaymentService {

    private final PaymentStrategy strategy;

    public PaymentService(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void checkout(double amount) {
        strategy.pay(amount);
    }
}
```

`PaymentService` depends on the abstraction `PaymentStrategy`, not on a specific payment implementation.

**Benefits:**

- Loose coupling.
- Easier testing.
- Easy extension.
- Supports Dependency Inversion Principle.

---

# 8. Differences Between Commonly Confused Patterns

## 8.1 Factory Method vs Abstract Factory

| Factory Method | Abstract Factory |
|---|---|
| Creates objects through a factory method | Creates families of related objects |
| Delegates creation to creator subclasses | Provides multiple related creation methods |
| Focuses on a product creation method | Focuses on product families |

## 8.2 Factory vs Builder

| Factory | Builder |
|---|---|
| Encapsulates object creation | Builds complex objects step by step |
| Focuses on which object to create | Focuses on how to construct an object |
| Example: Payment implementation | Example: Employee configuration |

## 8.3 Adapter vs Decorator vs Proxy

| Adapter | Decorator | Proxy |
|---|---|---|
| Converts interface | Adds functionality | Controls access |
| Makes incompatible interfaces compatible | Extends behavior dynamically | Acts as a substitute |
| Third-party integration | Coffee toppings | Lazy loading |

## 8.4 Strategy vs State

| Strategy | State |
|---|---|
| Selects an algorithm | Represents internal state |
| Client selects or supplies strategy | State determines behavior |
| Algorithms are interchangeable | Behavior changes with state |
| Payment method | Order lifecycle |

## 8.5 Observer vs Mediator

| Observer | Mediator |
|---|---|
| One-to-many notifications | Centralized communication |
| Publisher notifies subscribers | Objects communicate through mediator |
| Event listeners | Chat room |

## 8.6 Template Method vs Strategy

| Template Method | Strategy |
|---|---|
| Uses inheritance | Uses composition |
| Parent defines algorithm skeleton | Separate strategy objects define algorithms |
| Subclasses customize steps | Algorithms can be exchanged |
| Fixed workflow structure | Runtime selection is common |

## 8.7 Command vs Strategy

| Command | Strategy |
|---|---|
| Encapsulates a request | Encapsulates an algorithm |
| Represents an operation | Represents a way of performing a task |
| Supports queuing, logging and undo | Supports algorithm interchange |
| Place Order | UPI or Card Payment |

## 8.8 Facade vs Mediator

| Facade | Mediator |
|---|---|
| Simplifies access to a subsystem | Coordinates communication between objects |
| Client calls a unified interface | Colleagues communicate through mediator |
| Hides subsystem complexity | Reduces direct colleague dependencies |

---

# 9. How to Identify the Correct Design Pattern

Use this scenario-based identification table during interviews.

| Requirement / Problem | Pattern |
|---|---|
| Only one instance should exist | Singleton |
| Need centralized object creation | Factory Method |
| Need families of related objects | Abstract Factory |
| Many optional constructor parameters | Builder |
| Need to clone an existing object | Prototype |
| Incompatible interfaces | Adapter |
| Abstraction and implementation should evolve independently | Bridge |
| Tree-like object hierarchy | Composite |
| Add behavior without modifying original class | Decorator |
| Simplify complex subsystem operations | Facade |
| Share objects to save memory | Flyweight |
| Control access to an object | Proxy |
| Pass requests through multiple handlers | Chain of Responsibility |
| Encapsulate operation as an object | Command |
| Interpret a grammar | Interpreter |
| Traverse a collection | Iterator |
| Centralize object communication | Mediator |
| Save and restore object state | Memento |
| Notify multiple subscribers | Observer |
| Behavior depends on internal state | State |
| Switch algorithms dynamically | Strategy |
| Define algorithm skeleton in parent class | Template Method |
| Add operations to existing object structures | Visitor |

---

# 10. Interview Questions

## Basic Questions

1. What are Design Patterns?
2. Why do we need Design Patterns?
3. What are the three categories of GoF patterns?
4. What are the 23 GoF Design Patterns?
5. Difference between Creational, Structural and Behavioral patterns?
6. How are design patterns related to SOLID principles?

## Creational Pattern Questions

7. Explain Singleton Pattern with Java implementation.
8. How do you implement a thread-safe Singleton?
9. What is Double-Checked Locking?
10. Why is `volatile` required in Double-Checked Locking?
11. Difference between Factory Method and Abstract Factory?
12. Difference between Factory and Builder?
13. Explain Prototype Pattern.
14. What is shallow copy vs deep copy?

## Structural Pattern Questions

15. Explain Adapter Pattern with a real-world example.
16. Difference between Adapter, Decorator and Proxy?
17. Explain Bridge Pattern.
18. What is Composite Pattern?
19. How does Decorator Pattern work internally?
20. Explain Facade Pattern with an order-processing example.
21. What is Flyweight Pattern?
22. How does Proxy Pattern work?

## Behavioral Pattern Questions

23. Explain Strategy Pattern with payment processing.
24. Difference between Strategy and State?
25. Explain Observer Pattern.
26. Difference between Observer and Mediator?
27. Explain Chain of Responsibility.
28. What is Command Pattern?
29. Difference between Template Method and Strategy?
30. Explain Memento Pattern.
31. What is Visitor Pattern?

## Spring Boot Questions

32. Which design patterns are used in Spring Framework?
33. How does Spring implement Singleton?
34. How does `@Transactional` use Proxy Pattern?
35. What is the role of `BeanFactory`?
36. How does `JdbcTemplate` relate to Template Method?
37. How does Spring Security use Chain of Responsibility?
38. How does Spring Application Event work?
39. What is the Front Controller Pattern in Spring MVC?

## Scenario-Based Questions

40. How would you design a payment system supporting multiple payment methods?
41. How would you design a notification system supporting email, SMS and push notifications?
42. How would you implement an order lifecycle?
43. How would you design a logging and auditing mechanism?
44. How would you integrate multiple third-party payment gateways?
45. How would you design a configurable report generation system?
46. How would you implement undo/redo in a text editor?

---

# 11. Recommended Learning Order for Java Backend Interviews

| Phase | Patterns | Objective |
|---|---|---|
| 1 | Singleton, Factory Method, Builder | Object creation |
| 2 | Strategy, Observer, Template Method | Behavioral design |
| 3 | Adapter, Decorator, Proxy, Facade | Structural design |
| 4 | Chain of Responsibility, State, Command | Real-world workflows |
| 5 | Abstract Factory, Prototype, Bridge, Composite | Advanced object design |
| 6 | Remaining GoF patterns | Complete conceptual coverage |
| 7 | Spring Boot implementation | Framework-level understanding |
| 8 | Scenario-based LLD | Interview application |

---

# 12. Final Quick Revision Cheat Sheet

| Category | Pattern | One-Line Revision |
|---|---|---|
| Creational | Singleton | One instance |
| Creational | Factory Method | Delegate object creation |
| Creational | Abstract Factory | Create related object families |
| Creational | Builder | Build complex objects step by step |
| Creational | Prototype | Clone existing objects |
| Structural | Adapter | Convert interfaces |
| Structural | Bridge | Separate abstraction and implementation |
| Structural | Composite | Tree structure |
| Structural | Decorator | Add functionality dynamically |
| Structural | Facade | Simplify subsystem access |
| Structural | Flyweight | Share objects to save memory |
| Structural | Proxy | Control object access |
| Behavioral | Chain of Responsibility | Pass requests through handlers |
| Behavioral | Command | Encapsulate requests |
| Behavioral | Interpreter | Interpret grammar |
| Behavioral | Iterator | Traverse collections |
| Behavioral | Mediator | Centralize communication |
| Behavioral | Memento | Save and restore state |
| Behavioral | Observer | Notify subscribers |
| Behavioral | State | Change behavior based on state |
| Behavioral | Strategy | Interchange algorithms |
| Behavioral | Template Method | Define algorithm skeleton |
| Behavioral | Visitor | Add operations to object structures |

---

# 13. How to Explain Any Design Pattern in an Interview

For every pattern, prepare these five points:

1. **Problem:** What design problem does it solve?
2. **Purpose:** Why is this pattern needed?
3. **Structure:** What are the classes and their relationships?
4. **Implementation:** How do you implement it in Java?
5. **Application:** Where have you used it in Spring Boot or real-world projects?

### Example — Strategy Pattern Interview Answer

**Problem:** Multiple payment methods require different payment algorithms.

**Purpose:** Avoid tightly coupled conditional logic.

**Structure:** PaymentStrategy interface, UpiPayment, CardPayment and PaymentService.

**Implementation:** Use interface-based polymorphism and constructor injection.

**Application:** E-commerce payment processing, discount calculation and route selection.

---

## Final Preparation Strategy

Do not just memorize all 23 patterns.

For Java backend interviews, focus on:

- Understanding the problem each pattern solves.
- Implementing it in Java.
- Drawing its class diagram.
- Identifying its trade-offs.
- Recognizing its use in Spring Boot.
- Applying it to real-world Low-Level Design scenarios.

**Target outcome:** Be able to explain a pattern in 2–3 minutes, write its Java implementation, draw its class diagram, and apply it to a real-world LLD scenario.

---

## Diagram Reference — Mermaid Class Diagram Relationships

| Mermaid relationship | Meaning | Example |
|---|---|---|
| `A <|-- B` | Inheritance | Creator → Concrete Creator |
| `A <|.. B` | Interface implementation | PaymentStrategy → UpiPayment |
| `A --> B` | Association / uses | Service → Strategy |
| `A *-- B` | Composition / strong ownership | Object owns component lifecycle |
| `A o-- B` | Aggregation / has collection | Folder → FileSystemItem |
| `A ..> B` | Dependency / uses temporarily | Factory creates product |

**Note:** Relationship choice depends on the actual ownership and lifecycle semantics. Use composition or aggregation only when that relationship is genuinely represented by the implementation.
