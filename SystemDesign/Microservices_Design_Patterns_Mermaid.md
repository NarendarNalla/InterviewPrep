I'll consolidate the complete microservices design patterns guide into one Markdown document, including all explanations, examples, comparisons, interview questions, and Spring Boot implementation topics.


For diagrams, I'll use ****Mermaid architecture diagrams**** with dotted arrows (`-.->`) wherever asynchronous communication, event flow, or optional relationships are represented. This will keep the diagrams editable and easy to copy.


# Microservices Design Patterns — Complete Interview Guide
## 1. Introduction
Microservices design patterns are reusable architectural solutions used to build scalable, reliable, loosely coupled, and independently deployable services.


When building a microservices application, services communicate with each other, manage their own data, handle failures, and process transactions across distributed systems.


Design patterns help solve these challenges.


For backend Java / Spring Boot interviews, understand:


1. What problem does the pattern solve?

2. Why do we need it?

3. How does it work internally?

4. When should we use it?

5. How do we implement it using Spring Boot, Kafka, Redis, etc.?


---


# 2. Microservices Design Patterns — Classification
| Category               | Patterns                                                 |
| ---------------------- | -------------------------------------------------------- |
| Decomposition          | Business Capability, Subdomain                           |
| Communication          | API Gateway, BFF, Service Discovery                      |
| Data Management        | Database per Service, CQRS, Event Sourcing               |
| Transaction Management | Saga, Transactional Outbox, Idempotency                  |
| Reliability            | Circuit Breaker, Retry, Timeout, Bulkhead, Fallback      |
| Scalability            | Caching, Load Balancing, Rate Limiting                   |
| Integration            | Aggregator, API Composition, Choreography, Orchestration |
| Observability          | Centralized Logging, Distributed Tracing, Health Check   |
| Deployment             | Strangler Fig, Sidecar, Blue-Green, Canary               |


---


# 3. Decomposition Patterns
These patterns help decide how to split a monolithic application into microservices.


## 3.1 Decompose by Business Capability
****Problem:**** In a monolithic application, all business functionalities are implemented inside one application.


Example: E-commerce application.


- User Management

- Product Management

- Order Management

- Payment Management

- Inventory Management


****Solution:**** Split the application based on business capabilities.


### Before — Monolithic Architecture
```mermaid
flowchart TB
    subgraph MONO["Ecommerce Monolith"]
        U[User Management]
        P[Product Management]
        O[Order Management]
        PAY[Payment Management]
        I[Inventory Management]
    end
    style MONO fill:transparent,stroke:#64748b,stroke-width:2px,stroke-dasharray: 5 5
```
### After — Microservices Architecture
```mermaid
flowchart TB

C[Client] --> G[API Gateway]


G --> U[User Service]

G --> P[Product Service]

G --> O[Order Service]

G --> PAY[Payment Service]

G --> I[Inventory Service]


U -.-> UDB[(User DB)]

P -.-> PDB[(Product DB)]

O -.-> ODB[(Order DB)]

PAY -.-> PAYDB[(Payment DB)]

I -.-> IDB[(Inventory DB)]
```
****Example:****


- Order Service handles order creation.

- Payment Service handles payment processing.

- Inventory Service manages stock.


****When to use:**** When breaking a monolithic application into independently deployable business services.


## 3.2 Decompose by Subdomain
This pattern uses Domain-Driven Design (DDD).


A large business domain is divided into smaller subdomains.


Example: E-commerce.


| Subdomain | Responsibility      |
| --------- | ------------------- |
| Catalog   | Product information |
| Ordering  | Order lifecycle     |
| Payment   | Payment processing  |
| Shipping  | Delivery management |


Each subdomain can become a bounded context and potentially a separate microservice.


****Interview point:****


- Business capability focuses on what the business does.

- Subdomain decomposition focuses on identifying distinct areas of business knowledge and rules.


---


# 4. Communication Patterns
These patterns help services communicate with clients and other services.


## 4.1 API Gateway Pattern
****Priority: Must Know****


****Problem:**** Clients need to communicate with multiple microservices individually.


Without an API Gateway:


```mermaid
flowchart TB
    C[Client] -.-> U[User Service]
    C -.-> O[Order Service]
    C -.-> P[Payment Service]
    C -.-> PR[Product Service]
```
Problems:


- Client needs to know individual service URLs.

- Authentication logic may be duplicated.

- Multiple network calls are required.

- Managing APIs becomes difficult.


****Solution:**** Introduce an API Gateway as a single entry point.


### Architecture
```mermaid
flowchart TB

C[Client] --> G[API Gateway]


G --> U[User Service]

G --> O[Order Service]

G --> P[Product Service]

G --> PAY[Payment Service]
```
****Responsibilities:****


1. Request routing.

2. Authentication and authorization.

3. Rate limiting.

4. SSL termination.

5. Request/response transformation.

6. Logging and monitoring.


****Technologies:****


- Spring Cloud Gateway

- Kong

- NGINX

- AWS API Gateway


### API Gateway vs Load Balancer
| API Gateway                                    | Load Balancer                                             |
| ---------------------------------------------- | --------------------------------------------------------- |
| API entry point                                | Distributes traffic                                       |
| Routes based on API paths and request details  | Distributes requests across instances                     |
| Authentication, rate limiting, transformations | Health checks, traffic distribution                       |
| Can route to different services                | Usually distributes traffic for a particular backend pool |


## 4.2 Backend for Frontend (BFF) Pattern
****Problem:**** Web, mobile, and other clients may need different APIs and response structures.


****Solution:**** Create a dedicated backend for each frontend.


### Architecture
```mermaid
flowchart TB

W[Web Application] --> WB[Web BFF]

M[Mobile Application] --> MB[Mobile BFF]


WB --> U[User Service]

WB --> O[Order Service]

WB --> P[Product Service]


MB --> U

MB --> O

MB --> P
```
****Example:****


- Web dashboard needs detailed order information.

- Mobile application needs a smaller response with limited fields.

- Each BFF aggregates and transforms data for its client.


****When to use:**** When multiple client applications have significantly different API requirements.


## 4.3 Service Discovery Pattern
****Problem:**** Microservice instances may have dynamic IP addresses and ports.


Example:


```
Order Service:


Instance 1 -> 192.168.1.10

Instance 2 -> 192.168.1.11

Instance 3 -> 192.168.1.12
```
If instances change frequently, hardcoding IP addresses becomes difficult.


****Solution:**** Use a Service Registry.


### Architecture
```mermaid
flowchart TB

R[(Service Registry / Eureka)]


O[Order Service] -->|Register| R

P[Payment Service] -->|Register| R


C[Service Client] -->|Discover Payment Service| R

R -.->|Available Instances| C


C --> P
```
****Working:****


1. Service starts.

2. Service registers itself with the registry.

3. Another service requests the registry for its location.

4. Registry returns available instances.

5. Client communicates with a selected instance.


****Technologies:****


- Netflix Eureka

- Consul

- Kubernetes Service Discovery


****Interview point:**** Kubernetes commonly provides service discovery through DNS and Services rather than requiring every application to use a separate Eureka registry.


---


# 5. Data Management Patterns
One of the biggest challenges in microservices is managing data across independent services.


## 5.1 Database per Service Pattern
****Priority: Must Know****


****Problem:**** If multiple microservices share the same database, they become tightly coupled.


### Without Database per Service
```mermaid
flowchart TB

O[Order Service]

P[Payment Service]

U[User Service]


O --> DB[(Shared Database)]

P --> DB

U --> DB
```
Problems:


- One service can directly modify another service's data.

- Database schema changes can break multiple services.

- Services cannot evolve independently.

- Database becomes a source of tight coupling.


****Solution:**** Each microservice owns its own database.


### With Database per Service
```mermaid
flowchart TB

O[Order Service] --> ODB[(Order DB)]

P[Payment Service] --> PDB[(Payment DB)]

U[User Service] --> UDB[(User DB)]

I[Inventory Service] --> IDB[(Inventory DB)]
```
****Example:****


When an order is created:


1. Order Service stores order details in Order DB.

2. Payment Service stores payment details in Payment DB.

3. Inventory Service maintains stock in Inventory DB.


If Order Service needs payment information, it communicates with Payment Service instead of directly querying Payment DB.


****Important interview points:****


- Each service owns its data.

- Other services access data through APIs or events.

- Different services can use different database technologies.

- Cross-service joins are not directly available.


****When to use:**** When independent deployment, data ownership, and service autonomy are important.


## 5.2 CQRS Pattern — Command Query Responsibility Segregation
****Priority: Must Know****


****Problem:**** The same data model handles both read and write operations.


Example:


- Writes: Create orders, update orders, cancel orders.

- Reads: Display order history, order reports, dashboards.


Read and write operations may have different performance and scaling requirements.


****Solution:**** Separate the write model and read model.


### Architecture
```mermaid
flowchart TB

C[Client] --> A[Application]


A --> CMD[Command Side]

A --> Q[Query Side]


CMD --> W[Write Model]

Q --> R[Read Model]


W --> WDB[(Write DB)]

R --> RDB[(Read DB)]


W -.->|Events / Synchronization| R
```
****Working:****


1. Client sends a command to update data.

2. Command side validates and processes the operation.

3. Write database gets updated.

4. Events or another synchronization mechanism update the read model.

5. Queries are served from the read database.


****Example:****


| Operation             | Model   |
| --------------------- | ------- |
| Place Order           | Command |
| Cancel Order          | Command |
| Update Order          | Command |
| View Order History    | Query   |
| Generate Order Report | Query   |


****Benefits:****


- Independent read/write scaling.

- Optimized read models.

- Complex queries can be simplified.

- Different data structures can serve different use cases.


****Important:**** CQRS does not necessarily require two different databases. You can use separate models with the same database.


## 5.3 Event Sourcing Pattern
****Problem:**** Traditional databases generally store the latest state of an entity. It may be difficult to reconstruct how that entity reached its current state.


****Solution:**** Store every state-changing operation as an immutable event.


### Traditional Approach
```
Account Balance = 5000
```
### Event Sourcing Approach
```
Event 1: Account Created       +0

Event 2: Money Deposited       +5000

Event 3: Money Withdrawn       -1000

Event 4: Money Deposited       +1000


Current Balance = 5000
```
### Architecture
```mermaid
flowchart TB

C[Command] --> A[Application / Aggregate]

A --> E[(Event Store)]


E -.->|Replay Events| S[Current State]

E -.->|Publish Events| P[Event Consumers]
```
****Working:****


1. An operation occurs.

2. The application creates an event.

3. The event is stored in an append-only event store.

4. The current state is reconstructed by replaying events or using snapshots.


****Benefits:****


- Complete audit history.

- Historical state reconstruction.

- Event-driven integration.

- Ability to replay events.


****When to use:****


- Banking systems.

- Financial transactions.

- Audit-heavy applications.

- Systems requiring historical state reconstruction.


### CQRS vs Event Sourcing
| CQRS                             | Event Sourcing                 |
| -------------------------------- | ------------------------------ |
| Separates reads and writes       | Stores changes as events       |
| Can use traditional databases    | Uses an event store            |
| Does not require events          | Events are the source of truth |
| Can be implemented independently | Can be combined with CQRS      |


---


# 6. Transaction Management Patterns
One of the most important microservices interview topics.


## 6.1 Saga Pattern
****Priority: Must Know****


****Problem:**** In a monolithic application, multiple database operations can be handled through a single ACID transaction.


But in microservices, each service owns its own database.


Consider placing an order:


```mermaid
flowchart TB
    O[Order Service] -.-> P[Payment Service]
    P -.-> I[Inventory Service]
    I -.-> S[Shipping Service]
```
What happens if:


- Order is created successfully.

- Payment succeeds.

- Inventory reservation fails.


We cannot simply roll back all services using one normal database transaction.


****Solution:**** Use the Saga Pattern.


A Saga is a sequence of local transactions. Each transaction has a corresponding compensating transaction to handle failures.


### Successful Flow
```mermaid
flowchart TD

A[Create Order] --> B[Process Payment]

B --> C[Reserve Inventory]

C --> D[Arrange Shipping]

D --> E[Order Confirmed]
```
### Failure Flow
```mermaid
flowchart TD

A[Create Order - SUCCESS] --> B[Process Payment - SUCCESS]

B --> C[Reserve Inventory - FAILED]

C --> D[Refund Payment - COMPENSATION]

D --> E[Cancel Order - COMPENSATION]
```
Notice that compensation is not a database rollback. It is a new business operation that semantically reverses an earlier operation.


### Two Types of Saga Implementation
#### A. Choreography-based Saga
Services communicate through events without a central coordinator.


```mermaid
flowchart TD

O[Order Service]

K[(Kafka / Event Bus)]

P[Payment Service]

I[Inventory Service]

S[Shipping Service]


O -->|OrderCreated| K

K -.-> P

P -->|PaymentCompleted| K

K -.-> I

I -->|InventoryReserved| K

K -.-> S
```
Each service listens for events and decides what to do next.


Example technologies:


- Apache Kafka

- RabbitMQ

- Spring Cloud Stream


Advantages:


- Loose coupling.

- No central coordinator.

- Suitable for relatively simple workflows.


Disadvantages:


- Difficult to understand complex flows.

- Distributed debugging is harder.

- Event dependencies can become difficult to manage.


#### B. Orchestration-based Saga
A central orchestrator controls the entire workflow.


```mermaid
flowchart TB

O[Order Service]

S[Saga Orchestrator]

P[Payment Service]

I[Inventory Service]

SH[Shipping Service]


S -->|Create Order| O

S -->|Process Payment| P

S -->|Reserve Inventory| I

S -->|Arrange Shipping| SH


P -.->|Result| S

I -.->|Result| S

SH -.->|Result| S
```
Working:


1. Orchestrator asks Order Service to create an order.

2. Orchestrator asks Payment Service to process payment.

3. Orchestrator asks Inventory Service to reserve stock.

4. If inventory fails, orchestrator initiates compensation.


Advantages:


- Centralized workflow management.

- Easier to understand complex transactions.

- Better visibility into transaction status.


Disadvantages:


- Additional orchestration component.

- Orchestrator needs to be highly available.

- Can become overly complex if it owns too much business logic.


### Choreography vs Orchestration
| Choreography             | Orchestration                         |
| ------------------------ | ------------------------------------- |
| Event-driven             | Command-driven                        |
| No central coordinator   | Central coordinator                   |
| Services react to events | Orchestrator controls workflow        |
| Good for simpler flows   | Good for complex workflows            |
| Debugging can be harder  | Workflow is easier to track centrally |


****Interview question:**** Is Saga equivalent to a distributed ACID transaction?


No. Saga provides distributed business transaction management using local transactions and compensating actions. It does not provide automatic global ACID rollback.


## 6.2 Transactional Outbox Pattern
****Priority: Must Know****


****Problem:**** A service needs to update its database and publish an event to Kafka.


Consider:


```
orderRepository.save(order);


kafkaTemplate.send("order-created", event);
```
What happens if:


- Database save succeeds.

- Kafka publishing fails.


Now the order exists, but downstream services never receive the event.


This is called the dual-write problem.


****Solution:**** Use the Transactional Outbox Pattern.


### Architecture
```mermaid
flowchart TD

O[Order Service] --> TX[Single DB Transaction]


TX --> OT[(Orders Table)]

TX --> OUT[(Outbox Table)]


OUT -.->|Poll / CDC| RELAY[Outbox Relay]

RELAY -.-> K[(Kafka)]

K -.-> C[Consumer Services]
```
****Working:****


1. Order Service receives an order request.

2. Saves the order in Order DB.

3. Saves an event in the Outbox table.

4. Both database operations happen in one local database transaction.

5. A background publisher or CDC mechanism reads the Outbox table.

6. It publishes the event to Kafka.

7. The event is eventually delivered to subscribers.


****Example Outbox Table:****


| Event ID | Event Type     | Payload    | Status  |
| -------- | -------------- | ---------- | ------- |
| 101      | OrderCreated   | Order JSON | Pending |
| 102      | OrderCancelled | Order JSON | Pending |


****Technologies:****


- Kafka

- Debezium

- PostgreSQL

- Spring Boot


****Important interview points:****


- Solves the database + message broker dual-write problem.

- Prevents the database update from succeeding without recording the corresponding event.

- Message publishing can happen more than once.

- Consumers should be idempotent.

- Delivery is generally at least once, not automatically exactly once.


## 6.3 Idempotency Pattern
****Problem:**** A client retries a payment request because of a network timeout.


The original request may already have succeeded.


Without protection:


```
Request 1 -> Payment ₹1000 SUCCESS

Request 2 -> Payment ₹1000 SUCCESS

Request 3 -> Payment ₹1000 SUCCESS
```
The customer might be charged multiple times.


****Solution:**** Use an idempotency key.


### Architecture
```mermaid
flowchart TD

C[Client] -->|Request + Idempotency Key| P[Payment Service]

P --> CH{Key Already Processed?}


CH -->|Yes| R[Return Previous Result]

CH -->|No| TX[Process Payment]


TX --> DB[(Save Result Against Key)]

DB --> RESP[Return Response]
```
Example:


```
POST /payments


Idempotency-Key: ABC123
```
If the same request arrives again with the same key, return the stored result rather than processing a duplicate payment.


****When to use:****


- Payment processing.

- Order creation.

- Booking systems.

- Retryable APIs.

- Message consumers.


---


# 7. Resilience Patterns
Microservices communicate over networks. Networks fail, services become unavailable, and requests time out.


Resilience patterns prevent one service failure from bringing down the entire application.


## 7.1 Circuit Breaker Pattern
****Priority: Must Know****


****Problem:**** Order Service continuously calls Payment Service.


Payment Service becomes unavailable.


Without protection:


```mermaid
flowchart TB
    O1[Order Service] -->|Request| P[Payment Service - Down]
    P -->|Timeout| O2[Order Service]
    O2 -.->|Next request| P
```
Repeated requests consume threads, connections, and resources.


****Solution:**** Circuit Breaker temporarily stops calls to the failing service.


### Three Circuit Breaker States
```mermaid
stateDiagram-v2

[*] --> Closed


Closed --> Open: Failure threshold reached

Open --> HalfOpen: Wait duration elapsed


HalfOpen --> Closed: Test requests succeed

HalfOpen --> Open: Test requests fail
```
| State     | Behaviour                         |
| --------- | --------------------------------- |
| Closed    | Requests are allowed              |
| Open      | Requests are blocked immediately  |
| Half-Open | Limited test requests are allowed |


****Working:****


1. Initially, circuit is Closed.

2. Payment Service starts failing.

3. Failure threshold is reached.

4. Circuit changes to Open.

5. Requests are rejected or fallback is executed.

6. After a configured wait duration, circuit becomes Half-Open.

7. Test requests are sent.

8. If successful, circuit becomes Closed again.

9. If failures continue, it returns to Open.


****Spring Boot technology:**** Resilience4j.


Example:


```
@CircuitBreaker(

    name = "paymentService",

    fallbackMethod = "paymentFallback"

)

public String processPayment() {


    return paymentClient.processPayment();

}


public String paymentFallback(Exception ex) {


    return "Payment service temporarily unavailable";

}
```
****Interview question:**** What is the difference between Circuit Breaker and Retry?


- Retry tries the failed operation again.

- Circuit Breaker stops calling a service when it is consistently failing.


## 7.2 Retry Pattern
****Problem:**** A temporary network failure causes a request to fail.


****Solution:**** Retry the operation after a delay.


```mermaid
flowchart TD

A[Request] --> B[Service Call]

B --> C{Success?}


C -->|Yes| D[Return Response]

C -->|No| E[Wait / Backoff]

E --> F{Retry Limit Reached?}


F -->|No| B

F -->|Yes| G[Return Failure]
```
Common retry strategies:


| Strategy            | Meaning                            |
| ------------------- | ---------------------------------- |
| Fixed Delay         | Retry after a fixed duration       |
| Exponential Backoff | Increase delay after every failure |
| Jitter              | Add randomness to retry delay      |


Example exponential backoff:


```
Attempt 1 -> Immediately

Attempt 2 -> 1 second

Attempt 3 -> 2 seconds

Attempt 4 -> 4 seconds
```
****Important:**** Do not blindly retry non-idempotent operations. Also, configure retry limits to prevent retry storms.


## 7.3 Timeout Pattern
****Problem:**** A service waits indefinitely for another service's response.


****Solution:**** Define a maximum waiting duration.


```mermaid
flowchart TB
    O[Order Service] -->|Request| P[Payment Service]
    P -.->|No response within 3 seconds| T[Timeout Exception]
```
Example:


```
// Conceptual HTTP client configuration


connectTimeout = 2 seconds;

responseTimeout = 3 seconds;
```
****Why needed?****


- Prevents resource exhaustion.

- Avoids indefinitely blocked requests.

- Improves system responsiveness.


## 7.4 Bulkhead Pattern
****Problem:**** If one downstream service becomes slow, it consumes all available application threads and affects unrelated services.


****Solution:**** Isolate resources for different dependencies.


The name comes from ship compartments: damage in one compartment should not sink the entire ship.


### Architecture
```mermaid
flowchart TB

O[Order Service]


O --> PP[Payment Thread Pool]

O --> IP[Inventory Thread Pool]

O --> NP[Notification Thread Pool]


PP --> P[Payment Service]

IP --> I[Inventory Service]

NP --> N[Notification Service]
```
If Payment Service becomes slow, its thread pool fills up, but Inventory and Notification can continue operating.


****Technologies:**** Resilience4j Bulkhead, separate thread pools, connection pool isolation.


## 7.5 Fallback Pattern
****Problem:**** A dependent service is unavailable, and the application cannot provide the requested result.


****Solution:**** Return an alternative response or execute an alternative business flow.


### Example
```mermaid
flowchart TD

P[Product Service] --> R[Recommendation Service]

R --> C{Available?}


C -->|Yes| D[Return Recommendations]

C -->|No| F[Fallback]

F --> POP[Return Popular Products]
```
Fallback examples:


- Return cached data.

- Return default recommendations.

- Display a graceful error message.

- Queue a non-critical operation for later processing.


****Important:**** Fallback should not hide critical business failures. Never return fake success for a failed payment.


---


# 8. Integration Patterns
These patterns help combine data and functionality from multiple microservices.


## 8.1 Aggregator Pattern
****Problem:**** A client needs information from multiple microservices.


Example: An order details page requires:


- Order information.

- Customer information.

- Payment information.

- Product information.


Without aggregation:


```mermaid
flowchart TB
    C[Client] -.-> O[Order Service]
    C -.-> U[User Service]
    C -.-> P[Payment Service]
    C -.-> PR[Product Service]
```
The client must make multiple calls and combine the responses.


****Solution:**** Create an aggregator that calls the required services and combines their responses.


### Architecture
```mermaid
flowchart TB

C[Client] --> A[Aggregator]


A --> O[Order Service]

A --> U[User Service]

A --> P[Payment Service]


O -.-> A

U -.-> A

P -.-> A


A --> R[Combined Response]
```
Example response:


```
{

  "orderId": 101,

  "customerName": "John",

  "paymentStatus": "SUCCESS",

  "totalAmount": 2500

}
```
****When to use:**** When a single client request requires data from multiple services.


****Important:**** API Gateway and Aggregator are not identical. A gateway primarily provides an entry point and cross-cutting concerns; an aggregator performs business-level composition of data.


## 8.2 API Composition Pattern
This pattern is closely related to aggregation.


It combines data retrieved from multiple services to answer a query.


Example:


```mermaid
flowchart TD

C[Client] --> A[API Composer]


A --> U[Customer Service]

A --> O[Order Service]

A --> P[Payment Service]


U -.-> A

O -.-> A

P -.-> A


A --> R[Combined Query Result]
```
****Difference to remember:****


- Aggregator is a component or service that combines responses.

- API Composition is the broader approach of composing a query result from multiple services.


## 8.3 Event-Driven Architecture Pattern
****Problem:**** Services become tightly coupled when they synchronously call each other for every operation.


****Solution:**** Services communicate through asynchronous events.


### Architecture
```mermaid
flowchart TB

O[Order Service] -->|OrderCreated| K[(Kafka / Event Bus)]


K -.-> P[Payment Service]

K -.-> I[Inventory Service]

K -.-> N[Notification Service]


P -.->|Payment Events| K

I -.->|Inventory Events| K
```
Example:


When an order is created:


1. Order Service publishes `OrderCreated`.

2. Payment Service listens and processes payment.

3. Inventory Service listens and reserves stock.

4. Notification Service listens and sends confirmation.


****Benefits:****


- Loose coupling.

- Asynchronous processing.

- Better scalability.

- Services can process events independently.


****Technologies:****


- Apache Kafka

- RabbitMQ

- AWS SNS/SQS


****Important:**** Event-driven communication introduces eventual consistency, duplicate delivery handling, ordering considerations, and more complex debugging.


---


# 9. Scalability Patterns
These patterns help handle increasing traffic and large amounts of data.


## 9.1 Caching Pattern
****Problem:**** Frequently requested data is repeatedly fetched from the database, increasing latency and database load.


****Solution:**** Store frequently accessed data in a cache.


### Cache-Aside Architecture
```mermaid
flowchart TD

C[Client] --> S[Product Service]

S --> CH{Check Redis Cache}


CH -->|HIT| R[Return Cached Data]

CH -->|MISS| DB[(Database)]


DB --> SAVE[Store in Cache]

SAVE --> R
```
****Common caching strategies:****


| Strategy      | Explanation                                                       |
| ------------- | ----------------------------------------------------------------- |
| Cache-Aside   | Application checks cache; on miss, fetches DB and updates cache   |
| Read-Through  | Cache automatically loads data from DB on a miss                  |
| Write-Through | Data is written to cache and database together                    |
| Write-Behind  | Data is written to cache first and persisted to DB asynchronously |


****Technologies:**** Redis, Hazelcast, Caffeine, Memcached.


****Interview point:**** Cache invalidation, TTL, stale data, and cache stampede are important challenges.


## 9.2 Load Balancing Pattern
****Problem:**** One service instance cannot handle all incoming requests.


****Solution:**** Distribute incoming requests across multiple instances.


### Architecture
```mermaid
flowchart TB

C[Client] --> LB[Load Balancer]


LB --> I1[Instance 1]

LB --> I2[Instance 2]

LB --> I3[Instance 3]
```
Common algorithms:


| Algorithm            | Explanation                                    |
| -------------------- | ---------------------------------------------- |
| Round Robin          | Distributes requests sequentially              |
| Weighted Round Robin | Distributes based on assigned weights          |
| Least Connections    | Selects instance with fewer active connections |
| IP Hash              | Uses client IP to select an instance           |
| Random               | Selects an instance randomly                   |


****Technologies:**** NGINX, HAProxy, Kubernetes Services, cloud load balancers.


## 9.3 Rate Limiting Pattern
****Problem:**** A client sends too many requests, causing service overload.


****Solution:**** Restrict the number of requests allowed within a specified time window.


Example:


```
API Rate Limit:


100 requests per minute per user
```
```
User A -> 80 requests  -> ALLOWED

User B -> 100 requests -> ALLOWED

User C -> 150 requests -> EXCEEDED
```
Common algorithms:


- Fixed Window Counter.

- Sliding Window Log.

- Sliding Window Counter.

- Token Bucket.

- Leaky Bucket.


****Technologies:**** Redis, Spring Cloud Gateway, API Gateway.


Typical HTTP response when a rate limit is exceeded:


```
429 Too Many Requests
```
---


# 10. Deployment Patterns
These patterns help migrate applications and manage service deployments.


## 10.1 Strangler Fig Pattern
****Priority: Must Know****


****Problem:**** An organization has a large legacy monolithic application. Rewriting the entire application at once is risky and expensive.


****Solution:**** Gradually replace monolithic functionalities with new microservices.


### Initial Architecture
```mermaid
flowchart TD

C[Client] --> M[Monolithic Application]
```
### During Migration
```mermaid
flowchart TD

C[Client] --> G[API Gateway]


G --> M[Legacy Monolith]


G --> O[New Order Service]

G --> P[New Payment Service]
```
### Final Architecture
```mermaid
flowchart TD

C[Client] --> G[API Gateway]


G --> U[User Service]

G --> O[Order Service]

G --> P[Payment Service]

G --> I[Inventory Service]
```
****Working:****


1. Identify a business functionality.

2. Implement it as an independent microservice.

3. Route relevant traffic to the new service.

4. Gradually remove the corresponding functionality from the monolith.

5. Repeat until migration is complete.


****Benefits:****


- Gradual migration.

- Lower migration risk.

- Business continuity.

- Incremental modernization.


****When to use:**** Migrating legacy monolithic applications to microservices.


## 10.2 Sidecar Pattern
****Problem:**** Every microservice needs common infrastructure capabilities such as logging, monitoring, proxying, and security.


Implementing these independently in every service creates duplication.


****Solution:**** Deploy a helper component alongside the main application.


### Architecture
```mermaid
flowchart TB

subgraph POD["Kubernetes Pod"]

APP[Main Application Container]

SIDE[Sidecar Container]

APP <-->|Local Communication| SIDE

end


SIDE -.->|Proxy / Telemetry| INFRA[Infrastructure]
```
Both containers share the same Pod and can communicate through localhost.


Example responsibilities:


- Logging agent.

- Service mesh proxy.

- Monitoring agent.

- Security-related infrastructure.


****Technologies:****


- Envoy

- Istio

- Linkerd


****Interview point:**** A sidecar provides supporting functionality without embedding all infrastructure logic into the application itself.


## 10.3 Blue-Green Deployment Pattern
****Problem:**** Deploying a new version can cause downtime or expose users to an unstable release.


****Solution:**** Maintain two environments.


### Architecture
```mermaid
flowchart TB

C[Incoming Traffic] --> LB[Load Balancer]


LB --> B[Blue - Version 1]

LB -.-> G[Green - Version 2]
```
Working:


1. Blue environment handles production traffic.

2. Deploy new version to Green.

3. Test Green.

4. Switch traffic to Green.

5. If something goes wrong, switch back to Blue.


****Benefits:****


- Minimal downtime.

- Fast rollback.

- Safer releases.


## 10.4 Canary Deployment Pattern
****Problem:**** Releasing a new version to all users at once can introduce widespread failures.


****Solution:**** Release the new version to a small percentage of traffic first.


### Architecture
```mermaid
flowchart TB

C[Incoming Traffic] --> LB[Load Balancer]


LB -->|95%| V1[Stable Version 1]

LB -.->|5%| V2[Canary Version 2]
```
If the new version performs well:


```
5% -> 20% -> 50% -> 100%
```
If errors increase, route traffic back to the stable version.


### Blue-Green vs Canary
| Blue-Green                      | Canary                             |
| ------------------------------- | ---------------------------------- |
| Two environments                | Gradual traffic rollout            |
| Switch traffic between versions | Route a small percentage initially |
| Easy rollback                   | Early production validation        |
| Often all-or-nothing switch     | Progressive release                |


---


# 11. Observability Patterns
Microservices introduce distributed execution. A single user request may pass through five or more services.


We need to understand what happened across the entire request flow.


## 11.1 Centralized Logging Pattern
****Problem:**** Every microservice maintains its own logs. Troubleshooting requires checking multiple servers.


****Solution:**** Collect logs from all services into a centralized logging platform.


### Architecture
```mermaid
flowchart TB

O[Order Service] -.-> L[Centralized Logging]

P[Payment Service] -.-> L

I[Inventory Service] -.-> L


L --> DB[(Log Storage)]

DB --> D[Search Dashboard]
```
****Technologies:****


- ELK Stack (Elasticsearch, Logstash, Kibana).

- EFK Stack (Elasticsearch, Fluentd, Kibana).

- Grafana Loki.


## 11.2 Distributed Tracing Pattern
****Problem:**** A request travels through multiple services, and it is difficult to identify where the latency or failure occurred.


****Solution:**** Assign a trace ID to the complete request and span IDs to individual operations.


### Architecture
```mermaid
flowchart TD

C[Client Request] --> O[Order Service]

O --> P[Payment Service]

P --> I[Inventory Service]


O -.-> T[Tracing Platform]

P -.-> T

I -.-> T


T --> D[Trace Visualization]
```
Example:


```mermaid
flowchart TB
    C[Client Request<br/>Trace ID: T123] --> O[Order Service<br/>Span 1 - 100 ms]
    O --> P[Payment Service<br/>Span 2 - 500 ms]
    P --> I[Inventory Service<br/>Span 3 - 100 ms]
    C -.-> T[Distributed Trace]
    O -.-> T
    P -.-> T
    I -.-> T
```
Total processing time: 700 ms, excluding any unaccounted overhead.


You can identify that Payment Service is responsible for most of the latency.


****Technologies:****


- OpenTelemetry

- Jaeger

- Zipkin

- Grafana Tempo


### Logging vs Monitoring vs Tracing
| Logging           | Monitoring                    | Tracing                       |
| ----------------- | ----------------------------- | ----------------------------- |
| What happened?    | How is the system performing? | Where did the request travel? |
| Events and errors | Metrics and alerts            | Request execution path        |
| ELK, Loki         | Prometheus, Grafana           | Jaeger, Tempo                 |


## 11.3 Health Check Pattern
****Problem:**** A service may be running but unable to process requests because its database or another dependency is unavailable.


****Solution:**** Expose health endpoints.


Spring Boot Actuator:


```
GET /actuator/health
```
Common health checks:


- Liveness: Is the application process alive?

- Readiness: Is the application ready to receive traffic?


Example:


```
{

  "status": "UP"

}
```
****Technologies:**** Spring Boot Actuator, Kubernetes Probes.


---


# 12. Complete Microservices Patterns — Quick Revision
Use this section for last-minute interview preparation.


| Pattern                          | Problem it solves                     | Key concept                               |
| -------------------------------- | ------------------------------------- | ----------------------------------------- |
| Decompose by Business Capability | Large monolithic application          | Split by business functionality           |
| Database per Service             | Shared database coupling              | Independent database ownership            |
| API Gateway                      | Multiple client entry points          | Single entry point                        |
| BFF                              | Different frontend requirements       | Backend per frontend                      |
| Service Discovery                | Dynamic service locations             | Service Registry                          |
| CQRS                             | Read/write performance differences    | Separate command and query models         |
| Event Sourcing                   | Losing historical state changes       | Store events                              |
| Saga                             | Distributed transactions              | Local transactions + compensation         |
| Transactional Outbox             | Database and Kafka dual-write         | Store event in same DB transaction        |
| Idempotency                      | Duplicate operations                  | Same request produces one business effect |
| Circuit Breaker                  | Repeated calls to failing service     | Closed, Open, Half-Open                   |
| Retry                            | Temporary failures                    | Retry with backoff                        |
| Timeout                          | Indefinite waiting                    | Maximum waiting duration                  |
| Bulkhead                         | Failure spreading across resources    | Resource isolation                        |
| Fallback                         | Dependency unavailable                | Alternative response                      |
| Aggregator                       | Multiple service responses            | Combine data                              |
| Event-Driven Architecture        | Tight synchronous coupling            | Asynchronous events                       |
| Caching                          | Repeated database access              | Store frequently accessed data            |
| Load Balancing                   | Uneven traffic                        | Distribute requests                       |
| Rate Limiting                    | Excessive requests                    | Control request rate                      |
| Strangler Fig                    | Legacy monolith migration             | Gradual replacement                       |
| Sidecar                          | Repeated infrastructure functionality | Helper component                          |
| Blue-Green                       | Risky deployments                     | Switch between environments               |
| Canary                           | Risky new releases                    | Gradual traffic rollout                   |
| Centralized Logging              | Distributed logs                      | One logging platform                      |
| Distributed Tracing              | Difficult request debugging           | Trace ID and spans                        |
| Health Check                     | Unhealthy service instances           | Liveness and readiness                    |


---


# 13. Important Pattern Combinations in Real Projects
Understanding individual patterns is important, but interviews often focus on how you combine them in a real application.


Consider an e-commerce application built using Spring Boot.


### Overall Architecture
```mermaid
flowchart TB

C[Client] --> G[API Gateway]


G --> O[Order Service]

G --> P[Product Service]

G --> PAY[Payment Service]

G --> I[Inventory Service]

G --> N[Notification Service]


O --> ODB[(Order DB)]

P --> PDB[(Product DB)]

PAY --> PAYDB[(Payment DB)]

I --> IDB[(Inventory DB)]


O -.->|Order Events| K[(Kafka)]

PAY -.->|Payment Events| K

I -.->|Inventory Events| K


K -.-> N


O -.-> R[(Redis Cache)]

P -.-> R


O -.-> T[Tracing / Monitoring]

PAY -.-> T

I -.-> T
```
### Pattern Mapping
| Requirement                       | Patterns used             |
| --------------------------------- | ------------------------- |
| Route incoming requests           | API Gateway               |
| Find service instances            | Service Discovery         |
| Maintain independent data         | Database per Service      |
| Handle order transactions         | Saga                      |
| Publish reliable Kafka events     | Transactional Outbox      |
| Prevent duplicate payments        | Idempotency               |
| Handle service failures           | Circuit Breaker           |
| Handle temporary network failures | Retry + Timeout           |
| Isolate service resources         | Bulkhead                  |
| Improve read performance          | Caching + CQRS            |
| Handle asynchronous workflows     | Event-Driven Architecture |
| Monitor request execution         | Distributed Tracing       |
| Migrate monolith                  | Strangler Fig             |
| Deploy new releases safely        | Canary / Blue-Green       |


---


# 14. How to Prepare These Patterns for Interviews
## Priority 1 — Must Know
1. API Gateway

2. Service Discovery

3. Database per Service

4. Saga Pattern

5. CQRS

6. Event Sourcing

7. Circuit Breaker

8. Retry and Timeout

9. Transactional Outbox

10. Event-Driven Architecture


## Priority 2 — Important
11. Bulkhead

12. Idempotency

13. Aggregator / API Composition

14. Caching

15. Load Balancing

16. Rate Limiting

17. Choreography vs Orchestration


## Priority 3 — Additional
18. BFF

19. Strangler Fig

20. Sidecar

21. Blue-Green Deployment

22. Canary Deployment

23. Centralized Logging

24. Distributed Tracing

25. Health Checks


---


# 15. Scenario-Based Interview Questions
These are particularly important for backend and microservices interviews.


| Interview question                                                        | Pattern to identify          |
| ------------------------------------------------------------------------- | ---------------------------- |
| Payment service is down. How do you prevent repeated requests?            | Circuit Breaker              |
| How do you avoid duplicate payment processing?                            | Idempotency                  |
| Order saved in DB, but Kafka publishing failed. What do you do?           | Transactional Outbox         |
| How do you handle transactions across multiple services?                  | Saga                         |
| How do you roll back a successful payment if inventory reservation fails? | Saga + Compensation          |
| How do you split a monolithic application?                                | Strangler Fig                |
| How do you handle different frontend API requirements?                    | BFF                          |
| How do you avoid hardcoding service IP addresses?                         | Service Discovery            |
| How do you improve read performance?                                      | CQRS + Caching               |
| How do you maintain historical changes to an account?                     | Event Sourcing               |
| How do you stop one slow service from affecting others?                   | Bulkhead                     |
| How do you gradually release a new application version?                   | Canary Deployment            |
| How do you combine data from multiple microservices?                      | Aggregator / API Composition |
| How do you debug a request passing through multiple services?             | Distributed Tracing          |
| How do you protect an API from excessive requests?                        | Rate Limiting                |


---


# 16. Suggested Hands-on Spring Boot Learning Sequence
For practical understanding, build one small e-commerce application and implement the patterns progressively.


| Module | Implementation                                |
| ------ | --------------------------------------------- |
| 1      | Order, Payment, Inventory microservices       |
| 2      | Spring Cloud Gateway                          |
| 3      | Eureka Service Discovery                      |
| 4      | Database per Service using PostgreSQL         |
| 5      | OpenFeign / REST communication                |
| 6      | Kafka event communication                     |
| 7      | Saga orchestration                            |
| 8      | Transactional Outbox using Debezium           |
| 9      | Resilience4j Circuit Breaker, Retry, Bulkhead |
| 10     | Redis caching                                 |
| 11     | Distributed tracing using OpenTelemetry       |
| 12     | Docker and Kubernetes deployment              |


---


# 17. Final Interview Preparation Strategy
Don't memorize all 25 patterns independently.


Understand the problem each pattern solves and implement the top 10 in a Spring Boot project.


Focus especially on this workflow:


```mermaid
flowchart TB
    C[Customer Places Order] --> G[API Gateway]
    G --> O[Order Service]
    O -->|Save order| ODB[(Order DB)]
    O -.->|Publish OrderCreated| K[Kafka]
    K -.-> P[Payment Service]
    K -.-> I[Inventory Service]
    P --> PDB[(Payment DB)]
    I --> IDB[(Inventory DB)]
    P -.-> W[Order Workflow]
    I -.-> W
    W -.-> N[Notification]
```
Understand how the following patterns work together:


1. API Gateway — Entry point.

2. Database per Service — Data ownership.

3. Saga — Distributed transaction.

4. Kafka — Asynchronous communication.

5. Transactional Outbox — Reliable event publishing.

6. Idempotency — Duplicate request protection.

7. Circuit Breaker — Failure protection.

8. Retry + Timeout — Temporary failure handling.

9. CQRS — Read/write separation.

10. Distributed Tracing — End-to-end debugging.


****Interview tip:**** For every pattern, prepare one real-world problem, one architecture diagram, one working example, one advantage, one disadvantage, and one Spring Boot implementation approach.


****Note:**** The Mermaid diagrams are provided as editable source. They use dotted connectors for asynchronous events, event propagation, synchronization, and supporting infrastructure relationships, while solid connectors represent primary request or control flows. They can be rendered in Mermaid-compatible Markdown editors such as GitHub or supported Markdown preview tools.
