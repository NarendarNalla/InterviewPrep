# Hibernate, JPA and Spring Data JPA — Complete Guide

**Target:** 5+ Years Experience | Java Full Stack Developer  
**Technology:** Java 17+, Spring Boot 3.x, Hibernate 6.x, Jakarta Persistence, Spring Data JPA, MySQL

---

# Table of Contents

1. [ORM, JDBC, JPA, Hibernate and Spring Data JPA](#1-orm-jdbc-jpa-hibernate-and-spring-data-jpa)
2. [JPA Architecture and Entity Lifecycle](#2-jpa-architecture-and-entity-lifecycle)
3. [Entity Mapping and Annotations](#3-entity-mapping-and-annotations)
4. [Primary Keys and ID Generation](#4-primary-keys-and-id-generation)
5. [Relationships and Association Mapping](#5-relationships-and-association-mapping)
6. [Owning Side and Bidirectional Relationships](#6-owning-side-and-bidirectional-relationships)
7. [Fetching Strategies and N+1 Problem](#7-fetching-strategies-and-n1-problem)
8. [Cascade Types and Orphan Removal](#8-cascade-types-and-orphan-removal)
9. [Persistence Context and Dirty Checking](#9-persistence-context-and-dirty-checking)
10. [Flush, Commit and Transactions](#10-flush-commit-and-transactions)
11. [JPQL, HQL and Native Queries](#11-jpql-hql-and-native-queries)
12. [Spring Data JPA Repository](#12-spring-data-jpa-repository)
13. [Derived Queries, Pagination and Sorting](#13-derived-queries-pagination-and-sorting)
14. [Projections and DTO Mapping](#14-projections-and-dto-mapping)
15. [Specifications and Dynamic Queries](#15-specifications-and-dynamic-queries)
16. [Optimistic and Pessimistic Locking](#16-optimistic-and-pessimistic-locking)
17. [Performance Optimization](#17-performance-optimization)
18. [Hibernate Caching](#18-hibernate-caching)
19. [Auditing](#19-auditing)
20. [Inheritance Mapping](#20-inheritance-mapping)
21. [Embedded Types and Value Objects](#21-embedded-types-and-value-objects)
22. [Transactions in Spring](#22-transactions-in-spring)
23. [Common Exceptions and Troubleshooting](#23-common-exceptions-and-troubleshooting)
24. [Practical End-to-End Example](#24-practical-end-to-end-example)
25. [Interview Questions and Answers](#25-interview-questions-and-answers)
26. [Quick Revision Cheat Sheet](#26-quick-revision-cheat-sheet)

---

# 1. ORM, JDBC, JPA, Hibernate and Spring Data JPA

## 1.1 What is ORM?

**ORM (Object-Relational Mapping)** maps Java objects to relational database tables.

| Java | Database |
|---|---|
| Class | Table |
| Object | Row |
| Field | Column |
| Object relationship | Foreign key relationship |

Example:

```java
public class Employee {
    private Long id;
    private String name;
}
```

Can map to:

```sql
CREATE TABLE employee (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100)
);
```

ORM reduces repetitive SQL and object-mapping code.

## 1.2 JDBC vs JPA vs Hibernate vs Spring Data JPA

| Technology | Responsibility |
|---|---|
| JDBC | Low-level database connectivity and SQL execution |
| JPA | Java specification for ORM |
| Hibernate | Popular implementation of JPA |
| Spring Data JPA | Repository abstraction that reduces data-access boilerplate |

### JDBC example

```java
String sql = "SELECT id, name FROM employee WHERE id = ?";

try (Connection connection = dataSource.getConnection();
     PreparedStatement statement = connection.prepareStatement(sql)) {

    statement.setLong(1, employeeId);

    try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
            Employee employee = new Employee();
            employee.setId(resultSet.getLong("id"));
            employee.setName(resultSet.getString("name"));
        }
    }
}
```

With JDBC, developers typically manage SQL, connections, statements, result sets, and mapping.

### JPA entity example

```java
@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}
```

### Spring Data JPA repository

```java
public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {
}
```

Spring Data JPA provides methods such as `save`, `findById`, `findAll`, `deleteById`, and pagination support.

## 1.3 Typical Spring Data JPA execution flow

```mermaid
flowchart TD
    A[Controller] --> B[Service]
    B --> C[Repository Interface]
    C --> D[Spring Data Repository Proxy]
    D --> E[EntityManager]
    E --> F[Hibernate]
    F --> G[JDBC]
    G --> H[(Database)]
```

**Important:** Spring Data JPA is not the ORM implementation. Hibernate commonly performs the actual ORM work.

---

# 2. JPA Architecture and Entity Lifecycle

## 2.1 EntityManager

`EntityManager` is the JPA API used to manage entities and interact with the persistence context.

Common methods:

| Method | Purpose |
|---|---|
| `persist(entity)` | Make a new entity managed |
| `find(Entity.class, id)` | Find by primary key |
| `merge(entity)` | Copy detached state into a managed entity |
| `remove(entity)` | Mark managed entity for deletion |
| `flush()` | Synchronize persistence-context changes with the database |
| `refresh(entity)` | Reload entity state from the database |
| `detach(entity)` | Remove entity from persistence context |
| `clear()` | Detach all managed entities |

## 2.2 Entity lifecycle states

An entity can be in one of four major states:

1. **Transient / New:** Created with `new`; not managed by JPA.
2. **Managed / Persistent:** Tracked by the persistence context.
3. **Detached:** Was managed, but is no longer tracked.
4. **Removed:** Managed entity marked for deletion.

```mermaid
stateDiagram-v2
    [*] --> Transient
    Transient --> Managed: persist()
    Managed --> Detached: detach() / clear() / close()
    Detached --> Managed: merge()
    Managed --> Removed: remove()
    Removed --> [*]: transaction commit
```

Example:

```java
Employee employee = new Employee(); // Transient

entityManager.persist(employee);    // Managed

entityManager.detach(employee);    // Detached

Employee managedEmployee = entityManager.merge(employee);
// managedEmployee is managed; employee remains detached
```

### Important interview point

`merge()` does not necessarily make the passed object managed. It returns a managed instance containing the copied state.

```java
Employee managed = entityManager.merge(detachedEmployee);
```

Use `managed` for subsequent changes.

## 2.3 Persistence context

The persistence context is a transactional workspace that tracks managed entities.

It provides:

- First-level cache
- Identity guarantee within the persistence context
- Dirty checking
- Deferred SQL execution
- Coordination of entity changes

Within the same persistence context:

```java
Employee first = entityManager.find(Employee.class, 1L);
Employee second = entityManager.find(Employee.class, 1L);

System.out.println(first == second); // Usually true
```

The same database identity is represented by the same managed Java object within that persistence context.

---

# 3. Entity Mapping and Annotations

## 3.1 `@Entity`

Marks a class as a JPA entity.

```java
@Entity
public class Employee {
    // ...
}
```

Requirements commonly expected in interviews:

- Must be a non-final class.
- Must have a public or protected no-argument constructor.
- Must have an identifier.
- Entity classes should not be final when proxy-based lazy loading is required.

## 3.2 `@Table`

Defines the table mapping.

```java
@Entity
@Table(
    name = "employee",
    schema = "company",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_employee_email", columnNames = "email")
    },
    indexes = {
        @Index(name = "idx_employee_name", columnList = "name")
    }
)
public class Employee {
}
```

Use it when the database table name, schema, indexes, or unique constraints need explicit mapping.

## 3.3 `@Id`

Defines the primary key.

```java
@Id
private Long id;
```

## 3.4 `@Column`

Customizes column mapping.

```java
@Column(
    name = "employee_name",
    nullable = false,
    length = 100,
    unique = true
)
private String name;
```

Common attributes:

| Attribute | Meaning |
|---|---|
| `name` | Database column name |
| `nullable` | Whether the column may contain SQL `NULL` |
| `length` | String column length |
| `unique` | Requests a unique constraint |
| `precision` | Decimal precision |
| `scale` | Decimal scale |
| `insertable` | Include column in generated INSERT |
| `updatable` | Include column in generated UPDATE |

`nullable`, `unique`, and similar mapping metadata do not replace database migrations or database constraints.

## 3.5 `@Transient`

Excludes a field from persistent mapping.

```java
@Transient
private String displayName;
```

This is different from Java's `transient` keyword, although both can affect persistence behavior depending on field/property access.

## 3.6 `@Enumerated`

Maps an enum.

```java
@Enumerated(EnumType.STRING)
private EmployeeStatus status;
```

Prefer `EnumType.STRING` over `ORDINAL`.

```java
public enum EmployeeStatus {
    ACTIVE,
    INACTIVE,
    ON_LEAVE
}
```

`ORDINAL` stores the enum position. Reordering enum constants can change the meaning of existing database values.

For custom database representations, use an `AttributeConverter`.

## 3.7 `@Temporal`

Historically used for `java.util.Date` and `Calendar`.

For modern Java applications, prefer Java Time types such as:

- `LocalDate`
- `LocalDateTime`
- `Instant`
- `OffsetDateTime`

`@Temporal` is not required for Java Time types.

## 3.8 `@Lob`

Maps large objects.

```java
@Lob
private String description;
```

Use cautiously for large content. Database-specific behavior and storage types can vary.

## 3.9 Field access vs property access

JPA determines access strategy based on where mapping annotations are placed.

### Field access

```java
@Entity
public class Employee {

    @Id
    private Long id;

    private String name;
}
```

JPA accesses fields directly.

### Property access

```java
@Entity
public class Employee {

    private Long id;
    private String name;

    @Id
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
```

JPA uses getters and setters.

Avoid mixing access strategies unintentionally. `@Access` can explicitly define the strategy.

---

# 4. Primary Keys and ID Generation

## 4.1 `@GeneratedValue`

```java
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
```

Common strategies:

| Strategy | Behavior |
|---|---|
| `IDENTITY` | Database identity/auto-increment column |
| `SEQUENCE` | Database sequence |
| `TABLE` | Uses a table to generate identifiers |
| `AUTO` | Provider chooses a strategy |

### IDENTITY

```java
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
```

The database generates the ID during insertion. This can limit Hibernate's ability to batch inserts because it may need the generated ID immediately.

### SEQUENCE

```java
@Id
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "employee_seq")
@SequenceGenerator(
    name = "employee_seq",
    sequenceName = "employee_sequence",
    allocationSize = 50
)
private Long id;
```

Sequence allocation can improve insert performance by reducing round trips.

### AUTO

```java
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private Long id;
```

The provider selects an appropriate strategy based on the database and provider configuration.

### Interview question: Which strategy is better?

There is no universal best strategy. Consider the database, identifier requirements, batching behavior, and provider support. Sequence-based generation can be efficient where supported; `IDENTITY` is common with MySQL auto-increment.

---

# 5. Relationships and Association Mapping

JPA supports:

- `@OneToOne`
- `@OneToMany`
- `@ManyToOne`
- `@ManyToMany`

## 5.1 Many employees belong to one department

```java
@Entity
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}
```

```java
@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;
}
```

The foreign key is stored in the `employee` table.

```mermaid
erDiagram
    DEPARTMENT ||--o{ EMPLOYEE : contains
    DEPARTMENT {
        bigint id PK
        varchar name
    }
    EMPLOYEE {
        bigint id PK
        varchar name
        bigint department_id FK
    }
```

`@JoinColumn` identifies the foreign-key column.

## 5.2 One department has many employees

```java
@Entity
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "department")
    private List<Employee> employees = new ArrayList<>();
}
```

`mappedBy = "department"` refers to the Java field in `Employee`, not the database column name.

## 5.3 One-to-one

Example: one employee has one profile.

```java
@Entity
public class EmployeeProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "employee_id", unique = true)
    private Employee employee;
}
```

The unique foreign key enforces the one-to-one relationship at the database level.

## 5.4 Many-to-many

Example: employees can work on multiple projects, and projects can have multiple employees.

```java
@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    @JoinTable(
        name = "employee_project",
        joinColumns = @JoinColumn(name = "employee_id"),
        inverseJoinColumns = @JoinColumn(name = "project_id")
    )
    private Set<Project> projects = new HashSet<>();
}
```

```java
@Entity
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany(mappedBy = "projects")
    private Set<Employee> employees = new HashSet<>();
}
```

For production systems, if the join table has attributes such as assignment date, role, or status, model it as a separate entity instead of using a direct many-to-many mapping.

---

# 6. Owning Side and Bidirectional Relationships

The **owning side** controls the database relationship update.

For a typical `@ManyToOne` relationship, the many side owns the relationship because it contains the foreign key.

```java
@ManyToOne
@JoinColumn(name = "department_id")
private Department department;
```

The inverse side uses `mappedBy`:

```java
@OneToMany(mappedBy = "department")
private List<Employee> employees;
```

Updating only the inverse side may not persist the relationship.

## Helper methods

Keep both sides consistent in Java:

```java
public void addEmployee(Employee employee) {
    employees.add(employee);
    employee.setDepartment(this);
}

public void removeEmployee(Employee employee) {
    employees.remove(employee);
    employee.setDepartment(null);
}
```

### Interview answer

- The owning side determines relationship updates.
- `mappedBy` marks the inverse side.
- The owning side normally contains the foreign key mapping.
- Keep both sides synchronized in application code.

---

# 7. Fetching Strategies and N+1 Problem

## 7.1 EAGER vs LAZY

```java
@ManyToOne(fetch = FetchType.LAZY)
private Department department;
```

- `LAZY`: Related data is loaded when accessed, subject to provider behavior.
- `EAGER`: Related data must be available eagerly; the provider may use joins or additional queries.

JPA defaults:

| Relationship | Default fetch |
|---|---|
| `@ManyToOne` | EAGER |
| `@OneToOne` | EAGER |
| `@OneToMany` | LAZY |
| `@ManyToMany` | LAZY |

A common practice is to explicitly use LAZY for associations and fetch the required data per use case.

## 7.2 N+1 query problem

Suppose there are 100 employees. First, one query loads employees. Accessing each employee's department may trigger another query.

```java
List<Employee> employees = employeeRepository.findAll();

for (Employee employee : employees) {
    System.out.println(employee.getDepartment().getName());
}
```

Potential query pattern:

```sql
SELECT * FROM employee;
SELECT * FROM department WHERE id = ?;
SELECT * FROM department WHERE id = ?;
-- repeated
```

This may produce 1 + N queries.

## 7.3 Solutions

### Fetch join

```java
@Query("""
    SELECT e
    FROM Employee e
    JOIN FETCH e.department
    WHERE e.id = :id
    """)
Optional<Employee> findByIdWithDepartment(@Param("id") Long id);
```

### Entity graph

```java
@EntityGraph(attributePaths = {"department"})
Optional<Employee> findById(Long id);
```

For an entity graph on a derived query, use a distinct method name if the repository already inherits a method with the same signature.

### DTO projection

Select only the data required by the response.

### Batch fetching

Hibernate can batch-load associations instead of issuing one query per entity.

```properties
spring.jpa.properties.hibernate.default_batch_fetch_size=50
```

Batch fetching is provider-specific and should be validated with SQL logging and measurements.

### Important caution

Fetch joins involving collections can multiply result rows. Combining collection fetch joins with pagination can produce incorrect or inefficient behavior. Consider DTO queries, two-step loading, or batch fetching.

---

# 8. Cascade Types and Orphan Removal

## 8.1 Cascade

Cascade propagates an entity operation to related entities.

```java
@OneToMany(
    mappedBy = "department",
    cascade = CascadeType.ALL
)
private List<Employee> employees = new ArrayList<>();
```

Common cascade types:

| Type | Meaning |
|---|---|
| `PERSIST` | Propagate persist |
| `MERGE` | Propagate merge |
| `REMOVE` | Propagate remove |
| `REFRESH` | Propagate refresh |
| `DETACH` | Propagate detach |
| `ALL` | All of the above |

Use cascade only when the lifecycle of the child is genuinely dependent on the parent.

## 8.2 Orphan removal

```java
@OneToMany(
    mappedBy = "department",
    cascade = CascadeType.ALL,
    orphanRemoval = true
)
private List<Employee> employees = new ArrayList<>();
```

Removing a child from the relationship can cause it to be deleted when the persistence context is synchronized.

```java
department.getEmployees().remove(employee);
```

### Cascade REMOVE vs orphan removal

- `CascadeType.REMOVE`: Removing the parent propagates removal to children.
- `orphanRemoval = true`: Removing a child from the relationship can delete that child.

Do not use orphan removal for entities that are shared by multiple parents or have an independent lifecycle.

---

# 9. Persistence Context and Dirty Checking

## 9.1 Dirty checking

Hibernate tracks changes to managed entities and generates updates when needed.

```java
@Transactional
public void updateEmployee(Long id) {
    Employee employee = employeeRepository.findById(id)
        .orElseThrow();

    employee.setName("Updated Name");
}
```

No explicit `save()` is required for a managed entity in the same transaction.

At flush time, Hibernate detects the changed state and issues an UPDATE.

## 9.2 What is a snapshot?

Hibernate commonly stores an original state snapshot for managed entities. At flush time, it compares current state with the snapshot to determine whether an update is required.

## 9.3 `save()` vs dirty checking

- `save()` is useful for inserting new entities and for Spring Data's save semantics.
- For an already managed entity, modifying it inside a transaction is usually sufficient.
- Calling `save()` repeatedly for managed entities is often unnecessary.

## 9.4 `persist()` vs `merge()`

| `persist()` | `merge()` |
|---|---|
| Used for new entities | Used to copy state from detached entities |
| Makes passed instance managed | Returns managed copy |
| INSERT is scheduled | INSERT or UPDATE may occur depending on entity state |
| Does not return an entity | Returns managed entity |

---

# 10. Flush, Commit and Transactions

## 10.1 Flush

Flush synchronizes persistence-context changes with the database.

It may execute SQL, but it does not commit the transaction.

```java
entityManager.flush();
```

## 10.2 Commit

Commit finalizes the database transaction.

```mermaid
sequenceDiagram
    participant S as Service
    participant EM as EntityManager
    participant DB as Database

    S->>EM: Modify managed entity
    S->>EM: flush()
    EM->>DB: INSERT / UPDATE / DELETE
    S->>DB: Commit transaction
```

## 10.3 Flush modes

JPA defines:

- `FlushModeType.AUTO`
- `FlushModeType.COMMIT`

With `AUTO`, the provider flushes when needed to ensure query results reflect relevant pending changes, and usually before transaction commit.

Hibernate also has provider-specific flush modes.

## 10.4 Why can SQL execute before commit?

Because Hibernate may flush before executing a query or when explicitly asked to flush.

The transaction can still roll back afterward.

---

# 11. JPQL, HQL and Native Queries

## 11.1 JPQL

JPQL queries entities and their properties, not tables and columns.

```java
@Query("""
    SELECT e
    FROM Employee e
    WHERE e.name = :name
    """)
List<Employee> findByName(@Param("name") String name);
```

## 11.2 HQL

HQL is Hibernate's query language. It is closely related to JPQL and includes Hibernate-specific features.

## 11.3 Native SQL

```java
@Query(
    value = "SELECT * FROM employee WHERE department_id = :departmentId",
    nativeQuery = true
)
List<Employee> findByDepartmentId(
    @Param("departmentId") Long departmentId
);
```

Use native SQL when database-specific features or SQL not conveniently expressed in JPQL are required.

## 11.4 Named parameters

Prefer named parameters for readability:

```java
@Query("""
    SELECT e
    FROM Employee e
    WHERE e.department.id = :departmentId
      AND e.status = :status
    """)
List<Employee> findEmployees(
    @Param("departmentId") Long departmentId,
    @Param("status") EmployeeStatus status
);
```

## 11.5 Bulk update

```java
@Modifying
@Query("""
    UPDATE Employee e
    SET e.status = :status
    WHERE e.department.id = :departmentId
    """)
int updateStatus(
    @Param("departmentId") Long departmentId,
    @Param("status") EmployeeStatus status
);
```

Bulk JPQL updates bypass normal entity dirty checking. The persistence context may become stale.

Consider:

```java
@Modifying(clearAutomatically = true, flushAutomatically = true)
```

Use these attributes when appropriate, and understand that clearing detaches managed entities.

---

# 12. Spring Data JPA Repository

## 12.1 Repository hierarchy

```mermaid
classDiagram
    Repository <|-- CrudRepository
    CrudRepository <|-- PagingAndSortingRepository
    PagingAndSortingRepository <|-- JpaRepository
```

The exact interface hierarchy can vary across Spring Data versions. `JpaRepository` provides common JPA repository operations.

## 12.2 Basic repository

```java
public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {
}
```

Common methods:

```java
save(entity);
saveAll(entities);
findById(id);
findAll();
findAll(Pageable pageable);
deleteById(id);
existsById(id);
count();
```

## 12.3 Service layer example

```java
@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Transactional(readOnly = true)
    public Employee getEmployee(Long id) {
        return employeeRepository.findById(id)
            .orElseThrow(() ->
                new EntityNotFoundException("Employee not found: " + id));
    }

    @Transactional
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
}
```

`@Transactional` is commonly placed at the service layer to define a business operation's transaction boundary.

---

# 13. Derived Queries, Pagination and Sorting

## 13.1 Derived query methods

```java
List<Employee> findByName(String name);

List<Employee> findByDepartmentId(Long departmentId);

List<Employee> findByStatusAndDepartmentId(
    EmployeeStatus status,
    Long departmentId
);

List<Employee> findByNameContainingIgnoreCase(String name);

List<Employee> findBySalaryGreaterThan(BigDecimal salary);

List<Employee> findTop5ByOrderBySalaryDesc();
```

Spring Data parses the method name and creates a query.

## 13.2 Pagination

```java
Page<Employee> findByDepartmentId(
    Long departmentId,
    Pageable pageable
);
```

Usage:

```java
Pageable pageable = PageRequest.of(
    0,
    20,
    Sort.by(Sort.Direction.ASC, "name")
);

Page<Employee> page =
    employeeRepository.findByDepartmentId(10L, pageable);
```

`Page` provides content, total elements, and total pages. It may require a count query.

`Slice` tells whether another slice exists and can avoid a total-count query.

## 13.3 Sorting

```java
Sort sort = Sort.by(
    Sort.Order.asc("name"),
    Sort.Order.desc("id")
);
```

Never directly concatenate untrusted user input into SQL ordering expressions. Validate allowed sort fields.

---

# 14. Projections and DTO Mapping

## 14.1 Why use projections?

Projections retrieve only the fields required by a use case, reducing unnecessary entity loading.

## 14.2 Interface projection

```java
public interface EmployeeSummary {
    Long getId();
    String getName();
}
```

```java
List<EmployeeSummary> findByDepartmentId(Long departmentId);
```

## 14.3 DTO projection with JPQL

```java
public record EmployeeDto(
    Long id,
    String name,
    String departmentName
) {}
```

```java
@Query("""
    SELECT new com.example.dto.EmployeeDto(
        e.id,
        e.name,
        e.department.name
    )
    FROM Employee e
    WHERE e.department.id = :departmentId
    """)
List<EmployeeDto> findEmployeeDtos(
    @Param("departmentId") Long departmentId
);
```

The DTO constructor must match the selected values.

## 14.4 Entity vs DTO

| Entity | DTO |
|---|---|
| Represents persistent state | Represents data for a use case |
| Managed by persistence context | Usually unmanaged |
| May contain lazy associations | Contains selected response fields |
| Useful for domain updates | Useful for API responses and read models |

Avoid returning JPA entities directly from REST controllers when it can expose internal fields, trigger lazy loading, or cause serialization cycles.

---

# 15. Specifications and Dynamic Queries

Use `JpaSpecificationExecutor` when filters are optional or dynamically combined.

```java
public interface EmployeeRepository
        extends JpaRepository<Employee, Long>,
                JpaSpecificationExecutor<Employee> {
}
```

Example specification:

```java
public class EmployeeSpecifications {

    public static Specification<Employee> hasStatus(EmployeeStatus status) {
        return (root, query, cb) ->
            status == null
                ? cb.conjunction()
                : cb.equal(root.get("status"), status);
    }

    public static Specification<Employee> nameContains(String name) {
        return (root, query, cb) ->
            name == null || name.isBlank()
                ? cb.conjunction()
                : cb.like(
                    cb.lower(root.get("name")),
                    "%" + name.toLowerCase() + "%"
                );
    }
}
```

Usage:

```java
Specification<Employee> specification =
    Specification.where(EmployeeSpecifications.hasStatus(status))
        .and(EmployeeSpecifications.nameContains(name));

Page<Employee> result =
    employeeRepository.findAll(specification, pageable);
```

Use Specifications for composable dynamic predicates. For complex reporting queries, consider explicit JPQL, Criteria, QueryDSL, or native SQL.

---

# 16. Optimistic and Pessimistic Locking

## 16.1 Why locking?

Locking prevents conflicting concurrent transactions from silently overwriting each other's changes.

## 16.2 Optimistic locking

Uses a version field.

```java
@Version
private Long version;
```

When updating, Hibernate checks the version. If another transaction has changed the row, an optimistic-lock exception can occur.

Typical use cases:

- Most business applications
- Low-to-moderate contention
- Short transactions
- Avoiding long-held database locks

## 16.3 Pessimistic locking

Locks database rows during a transaction.

```java
@Lock(LockModeType.PESSIMISTIC_WRITE)
@Query("SELECT e FROM Employee e WHERE e.id = :id")
Optional<Employee> findByIdForUpdate(@Param("id") Long id);
```

Use when contention is high and the operation requires stronger coordination. It can reduce concurrency and may cause blocking or deadlocks.

## 16.4 Comparison

| Optimistic | Pessimistic |
|---|---|
| Detects conflicts during update | Acquires database lock |
| Usually uses `@Version` | Uses lock modes |
| No long-held row lock in normal flow | Can block other transactions |
| Good for lower contention | Useful for high-contention critical operations |

---

# 17. Performance Optimization

## 17.1 Avoid N+1

Use fetch joins, entity graphs, DTO projections, or batch fetching based on the use case.

## 17.2 Select only needed columns

Use DTO projections instead of loading full entities when only a few fields are needed.

## 17.3 Pagination

Avoid loading large result sets into memory. Use `Pageable`, `Slice`, or keyset pagination where appropriate.

## 17.4 Batch inserts and updates

Hibernate batching can reduce database round trips.

Example configuration:

```properties
spring.jpa.properties.hibernate.jdbc.batch_size=50
spring.jpa.properties.hibernate.order_inserts=true
spring.jpa.properties.hibernate.order_updates=true
```

Batching behavior depends on the identifier strategy and driver.

## 17.5 Clear persistence context for large jobs

```java
for (int i = 0; i < employees.size(); i++) {
    entityManager.persist(employees.get(i));

    if (i > 0 && i % 50 == 0) {
        entityManager.flush();
        entityManager.clear();
    }
}
```

`clear()` detaches all managed entities. Do not clear before flushing changes that must be retained.

## 17.6 Indexes

Index columns used frequently in:

- `WHERE`
- `JOIN`
- `ORDER BY`
- Foreign-key lookups

Indexes improve reads but add storage and write overhead. Validate with execution plans.

## 17.7 Read-only transactions

```java
@Transactional(readOnly = true)
public List<Employee> getEmployees() {
    return employeeRepository.findAll();
}
```

This can communicate intent and allow provider/transaction optimizations. It does not universally guarantee that writes are impossible.

## 17.8 SQL logging

Development configuration:

```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

For production, use controlled logging and avoid exposing sensitive values. Logging bind parameters can reveal personal or confidential data.

---

# 18. Hibernate Caching

## 18.1 First-level cache

- Associated with the persistence context.
- Enabled by default.
- Not shared across EntityManagers.
- Ensures one managed instance per entity identity in a persistence context.

## 18.2 Second-level cache

- Optional.
- Shared across persistence contexts through a cache provider.
- Requires configuration.
- Useful for suitable read-heavy data.

## 18.3 Query cache

Caches query result information, not a general substitute for entity caching. It must be configured and used carefully because invalidation and data freshness matter.

## 18.4 First-level vs second-level cache

| First-level | Second-level |
|---|---|
| Persistence-context scoped | SessionFactory/EntityManagerFactory scoped |
| Always present in normal JPA usage | Optional |
| Stores managed entity instances | Provider/cache-provider managed |
| No cross-transaction sharing | Can be shared across sessions |

Do not enable caching indiscriminately. Measure hit rates, update frequency, and invalidation requirements.

---

# 19. Auditing

Spring Data JPA auditing can track creation and modification metadata.

```java
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class AuditableEntity {

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;

    @CreatedBy
    private String createdBy;

    @LastModifiedBy
    private String updatedBy;
}
```

Enable auditing:

```java
@Configuration
@EnableJpaAuditing
public class JpaAuditingConfig {
}
```

Provide an `AuditorAware` implementation when using `@CreatedBy` and `@LastModifiedBy`.

Auditing is useful for traceability, compliance, and operational debugging.

---

# 20. Inheritance Mapping

JPA supports three common inheritance strategies.

## 20.1 SINGLE_TABLE

```java
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "employee_type")
public abstract class Employee {
}
```

All subclasses share one table.

**Pros:** Simple queries and often efficient reads.  
**Cons:** Many nullable columns may be required.

## 20.2 JOINED

```java
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Employee {
}
```

Each class has a table; subclass tables join to the parent table.

**Pros:** Normalized schema.  
**Cons:** Queries may require joins.

## 20.3 TABLE_PER_CLASS

Each concrete class has its own table containing inherited fields.

**Pros:** Concrete tables are self-contained.  
**Cons:** Polymorphic queries can require unions and may be less efficient.

---

# 21. Embedded Types and Value Objects

## 21.1 `@Embeddable`

```java
@Embeddable
public class Address {

    private String street;
    private String city;
    private String postalCode;
}
```

## 21.2 `@Embedded`

```java
@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private Address address;
}
```

The embedded fields are stored in the owning entity's table.

Use `@AttributeOverride` when column names need customization:

```java
@Embedded
@AttributeOverrides({
    @AttributeOverride(
        name = "city",
        column = @Column(name = "office_city")
    )
})
private Address officeAddress;
```

## 21.3 `@ElementCollection`

For collections of basic or embeddable values:

```java
@ElementCollection
@CollectionTable(
    name = "employee_skill",
    joinColumns = @JoinColumn(name = "employee_id")
)
@Column(name = "skill")
private Set<String> skills = new HashSet<>();
```

This is not a collection of entities. Use it for value-like data without independent identity.

---

# 22. Transactions in Spring

## 22.1 `@Transactional`

```java
@Transactional
public void transfer(Long fromId, Long toId, BigDecimal amount) {
    // Read and update both accounts
}
```

A transaction groups database operations into a unit of work.

## 22.2 ACID

| Property | Meaning |
|---|---|
| Atomicity | All operations succeed or roll back |
| Consistency | Constraints and invariants remain valid |
| Isolation | Concurrent transactions are controlled |
| Durability | Committed data persists |

## 22.3 Propagation

| Propagation | Meaning |
|---|---|
| `REQUIRED` | Join existing transaction or create one |
| `REQUIRES_NEW` | Suspend existing transaction and create a new one |
| `SUPPORTS` | Join if one exists; otherwise run without one |
| `MANDATORY` | Require an existing transaction |
| `NOT_SUPPORTED` | Suspend existing transaction |
| `NEVER` | Fail if a transaction exists |
| `NESTED` | Use nested transaction semantics if supported |

Default propagation is `REQUIRED`.

## 22.4 Rollback rules

By default, Spring rolls back on unchecked exceptions (`RuntimeException` and `Error`), not all checked exceptions.

```java
@Transactional(rollbackFor = Exception.class)
public void process() throws Exception {
}
```

Use rollback rules deliberately.

## 22.5 Proxy limitation

In proxy-based transaction management, self-invocation usually bypasses the proxy:

```java
public void outer() {
    inner(); // May not activate inner's @Transactional advice
}

@Transactional
public void inner() {
}
```

A call from another Spring bean through the proxy is the usual supported path.

---

# 23. Common Exceptions and Troubleshooting

## `LazyInitializationException`

A lazy association is accessed after the persistence context is closed.

Solutions:

- Fetch required data within the transaction.
- Use fetch joins or entity graphs.
- Use DTO projections.
- Avoid relying on Open Session in View as a general fix.

## `TransientPropertyValueException`

A managed entity references a new transient entity that has not been persisted or cascaded.

Solutions:

- Persist the referenced entity first.
- Configure appropriate cascade if lifecycle ownership supports it.

## `NonUniqueResultException`

A query expected one result but returned multiple rows.

Solutions:

- Correct the query or data constraint.
- Return a collection if multiple results are valid.

## `OptimisticLockException`

A concurrent update changed the version.

Solutions:

- Retry only when safe.
- Inform the caller of the conflict.
- Re-read and reconcile business state.

## `ConstraintViolationException`

A database constraint was violated.

Examples:

- Duplicate unique key
- Null in a non-null column
- Foreign-key violation

Validate inputs, but keep database constraints as the final integrity guarantee.

## `MultipleBagFetchException`

Hibernate may reject fetching multiple bag-valued collections in one query.

Solutions:

- Fetch one collection at a time.
- Use batch fetching.
- Use DTO queries.
- Review whether collections should be `Set` or `List`, without changing semantics merely to bypass the error.

---

# 24. Practical End-to-End Example

## 24.1 Entity

```java
@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EmployeeStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    @Version
    private Long version;

    protected Employee() {
    }

    public Employee(String name, String email, EmployeeStatus status) {
        this.name = name;
        this.email = email;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public EmployeeStatus getStatus() {
        return status;
    }

    public void setStatus(EmployeeStatus status) {
        this.status = status;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
```

## 24.2 Repository

```java
public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    List<Employee> findByDepartmentId(Long departmentId);

    @EntityGraph(attributePaths = "department")
    Optional<Employee> findWithDepartmentById(Long id);
}
```

## 24.3 DTO

```java
public record CreateEmployeeRequest(
    String name,
    String email,
    EmployeeStatus status,
    Long departmentId
) {}
```

```java
public record EmployeeResponse(
    Long id,
    String name,
    String email,
    EmployeeStatus status,
    String departmentName
) {}
```

## 24.4 Service

```java
@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @Transactional
    public EmployeeResponse create(CreateEmployeeRequest request) {

        if (employeeRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Department department = departmentRepository
            .findById(request.departmentId())
            .orElseThrow(() ->
                new EntityNotFoundException("Department not found"));

        Employee employee = new Employee(
            request.name(),
            request.email(),
            request.status()
        );

        employee.setDepartment(department);

        Employee saved = employeeRepository.save(employee);

        return new EmployeeResponse(
            saved.getId(),
            saved.getName(),
            saved.getEmail(),
            saved.getStatus(),
            department.getName()
        );
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getById(Long id) {

        Employee employee = employeeRepository
            .findWithDepartmentById(id)
            .orElseThrow(() ->
                new EntityNotFoundException("Employee not found"));

        return new EmployeeResponse(
            employee.getId(),
            employee.getName(),
            employee.getEmail(),
            employee.getStatus(),
            employee.getDepartment().getName()
        );
    }
}
```

## 24.5 Request flow

```mermaid
sequenceDiagram
    participant C as Controller
    participant S as EmployeeService
    participant R as EmployeeRepository
    participant H as Hibernate
    participant DB as Database

    C->>S: create(request)
    S->>R: existsByEmail(email)
    R->>H: Execute query
    H->>DB: SELECT
    DB-->>H: Result
    H-->>R: Boolean
    S->>R: findById(departmentId)
    R->>H: Load Department
    H->>DB: SELECT
    DB-->>H: Department row
    S->>R: save(employee)
    R->>H: persist/merge
    H->>DB: INSERT (during flush)
    DB-->>H: Generated ID
    S-->>C: EmployeeResponse
```

**Important:** The exact SQL timing depends on identifier generation, flush mode, and transaction behavior. SQL may execute before the method returns, but commit happens when the transaction completes.

---

# 25. Interview Questions and Answers

## Q1. What is the difference between JPA and Hibernate?

**Answer:** JPA is a specification defining ORM APIs and behavior. Hibernate is an implementation of JPA and also provides additional features.

## Q2. What is Spring Data JPA?

**Answer:** It is a Spring abstraction that provides repository interfaces, derived queries, pagination, sorting, and integration with JPA. Hibernate commonly performs the ORM work underneath.

## Q3. What is the persistence context?

**Answer:** It is the set of managed entities associated with an EntityManager. It provides identity tracking, dirty checking, and first-level caching.

## Q4. What is dirty checking?

**Answer:** Hibernate detects changes to managed entities and generates SQL updates during flush without requiring an explicit update call.

## Q5. Is `save()` required after updating a managed entity?

**Answer:** Usually not. If the entity is managed and the change occurs within a transaction, dirty checking persists the change at flush time.

## Q6. What is the difference between `persist()` and `merge()`?

**Answer:** `persist()` makes a new entity managed. `merge()` copies state from a detached entity into a managed instance and returns that managed instance.

## Q7. What is the difference between flush and commit?

**Answer:** Flush synchronizes pending persistence-context changes with the database. Commit completes the transaction. A flushed transaction can still roll back.

## Q8. What is the N+1 problem?

**Answer:** One query loads the parent records, then additional queries load related records individually. It can be reduced with fetch joins, entity graphs, DTO projections, or batch fetching.

## Q9. Why is `FetchType.LAZY` often preferred?

**Answer:** It avoids loading associations that a use case does not need. The required data should then be fetched intentionally to avoid N+1 queries and lazy-loading failures.

## Q10. What is the owning side of a relationship?

**Answer:** The owning side controls the database relationship update. In a typical bidirectional one-to-many mapping, the `ManyToOne` side owns the foreign key.

## Q11. What does `mappedBy` mean?

**Answer:** It identifies the field on the owning side of a bidirectional association. It refers to the Java attribute name, not the database column.

## Q12. What is the difference between cascade and orphan removal?

**Answer:** Cascade propagates entity operations. Orphan removal deletes a child when it is removed from the parent relationship, subject to the mapping and persistence lifecycle.

## Q13. What is optimistic locking?

**Answer:** It uses a version field, commonly `@Version`, to detect conflicting updates. It is useful when conflicts are relatively uncommon.

## Q14. What is pessimistic locking?

**Answer:** It obtains a database lock to prevent conflicting access during a transaction. It can cause blocking and should be used for appropriate high-contention operations.

## Q15. What is the difference between `Page` and `Slice`?

**Answer:** `Page` provides total-count information and may require a count query. `Slice` focuses on whether more data exists and can avoid the total-count query.

## Q16. What is the difference between JPQL and native SQL?

**Answer:** JPQL queries entities and entity properties. Native SQL queries database tables and columns directly.

## Q17. Why use DTO projections?

**Answer:** They retrieve only required fields, reduce unnecessary entity loading, and avoid exposing persistence entities directly through API responses.

## Q18. What is the first-level cache?

**Answer:** It is the persistence-context cache, enabled in normal JPA usage. It is scoped to an EntityManager and avoids repeated loading of the same entity identity within that context.

## Q19. What is the second-level cache?

**Answer:** It is an optional cache shared across persistence contexts, typically configured through Hibernate and a cache provider.

## Q20. What causes `LazyInitializationException`?

**Answer:** A lazy association is accessed when its persistence context is no longer available. Fetch the required data within the transaction or use a projection/fetch plan.

## Q21. Why should entities generally not be returned directly from controllers?

**Answer:** They can expose internal fields, trigger lazy loading during serialization, create circular references, and couple the API to persistence structure. DTOs provide a controlled API contract.

## Q22. What is `@Version` used for?

**Answer:** It enables optimistic locking by checking whether an entity was modified by another transaction since it was read.

## Q23. Does `@Transactional(readOnly = true)` prevent writes?

**Answer:** Not universally. It communicates read-only intent and may enable optimizations, but it is not a general security or integrity boundary.

## Q24. Why can self-invocation bypass `@Transactional`?

**Answer:** Proxy-based Spring transaction advice is applied when a call goes through the proxy. A method calling another method on the same instance usually bypasses that proxy.

## Q25. How would you optimize a slow JPA endpoint?

**Answer:**
1. Inspect generated SQL and query count.
2. Identify N+1 queries.
3. Fetch only required fields.
4. Add suitable indexes based on execution plans.
5. Use pagination or keyset pagination for large datasets.
6. Check transaction duration and locking.
7. Consider batching for bulk operations.
8. Measure the change rather than assuming it improved performance.

---

# 26. Quick Revision Cheat Sheet

| Concept | Key point |
|---|---|
| JPA | ORM specification |
| Hibernate | JPA implementation |
| Spring Data JPA | Repository abstraction |
| EntityManager | Manages entities and persistence context |
| Persistence context | First-level cache and managed entities |
| Dirty checking | Detects managed entity changes |
| `persist()` | Makes new entity managed |
| `merge()` | Copies detached state to managed instance |
| `flush()` | Synchronizes changes with DB |
| Commit | Completes transaction |
| `mappedBy` | Marks inverse relationship side |
| Owning side | Controls relationship update |
| Cascade | Propagates entity operations |
| Orphan removal | Deletes removed child association |
| N+1 | Parent query plus repeated related queries |
| Fetch join | Loads association in query |
| Entity graph | Declares fetch plan |
| DTO projection | Retrieves selected data |
| `@Version` | Optimistic locking |
| Pessimistic lock | Database lock during transaction |
| `Page` | Content plus total-count metadata |
| `Slice` | Content plus has-next information |
| First-level cache | Persistence-context scoped |
| Second-level cache | Optional shared cache |
| `@Transactional` | Defines transaction boundary |

## Final interview preparation checklist

- Explain JDBC vs JPA vs Hibernate vs Spring Data JPA.
- Draw the repository-to-database execution flow.
- Explain all four entity lifecycle states.
- Explain `persist()` vs `merge()` and flush vs commit.
- Map one-to-one, one-to-many, many-to-one, and many-to-many.
- Explain owning side and `mappedBy`.
- Explain lazy loading, eager loading, and N+1.
- Demonstrate fetch join, entity graph, and DTO projection.
- Explain cascade and orphan removal with lifecycle examples.
- Explain optimistic and pessimistic locking.
- Explain pagination, Specifications, and bulk updates.
- Diagnose `LazyInitializationException` and `OptimisticLockException`.
- Describe how you would investigate and optimize a slow endpoint.