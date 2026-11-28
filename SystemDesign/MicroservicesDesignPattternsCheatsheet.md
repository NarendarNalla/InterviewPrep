# **Microservices Design Patterns — Quick Revision Cheat Sheet**

**Purpose:** Last-minute interview revision. Focus on the problem, purpose, working, and when to identify each pattern.



Interview revision

Java / Spring Boot



# Microservices Design Patterns — Quick Revision Cheat Sheet

## 1. Decomposition Patterns

| Pattern             | Purpose                                           | When to Identify?                      |
| ------------------- | ------------------------------------------------- | -------------------------------------- |
| Business Capability | Split application based on business functionality | Monolith has multiple business modules |
| Subdomain           | Split domain into bounded contexts using DDD      | Large and complex business domain      |

**Remember:**

- Business Capability = What business functionality?
- Subdomain = What business domain and rules?

---

## 2. Communication Patterns

### 2.1 API Gateway

- **Problem:** Clients communicate with multiple microservices individually.
- **Purpose:** Single entry point for all client requests.
- **Responsibilities:** Routing, Authentication, Rate Limiting, SSL, Logging.
- **Technologies:** Spring Cloud Gateway, Kong, NGINX.

### 2.2 Backend for Frontend (BFF)

- **Problem:** Web and mobile clients need different API responses.
- **Purpose:** Dedicated backend for each frontend.
- **Example:** Web BFF, Mobile BFF.
- **Use:** Multiple frontend applications with different requirements.

### 2.3 Service Discovery

- **Problem:** Service IP addresses and ports change dynamically.
- **Purpose:** Automatically discover available service instances.
- **Working:** Register → Discover → Connect.
- **Technologies:** Eureka, Consul, Kubernetes DNS.

---

## 3. Data Management Patterns

### 3.1 Database per Service

- **Problem:** Shared database creates tight coupling.
- **Purpose:** Every microservice owns its database.
- **Benefits:** Independent schema, data ownership, loose coupling.
- **Example:** Order DB, Payment DB, User DB.

### 3.2 CQRS (Command Query Responsibility Segregation)

- **Problem:** Read and write operations have different requirements.
- **Purpose:** Separate Command (Write) and Query (Read) models.
- **Command:** Create, Update, Delete.
- **Query:** Fetch, Search, Reports.
- **Benefits:** Independent scaling and optimized reads.
- **Remember:** Separate models do not necessarily require separate databases.

### 3.3 Event Sourcing

- **Problem:** Difficult to reconstruct historical changes.
- **Purpose:** Store every state-changing operation as an immutable event.
- **Working:** Store Events → Replay Events → Reconstruct State.
- **Use:** Banking, financial systems, audit-heavy applications.

### CQRS vs Event Sourcing

| CQRS                    | Event Sourcing                 |
| ----------------------- | ------------------------------ |
| Separates read/write    | Stores state changes as events |
| Traditional DB possible | Event store is source of truth |
| Events not mandatory    | Events are fundamental         |
| Independent pattern     | Can be combined with CQRS      |

---

## 4. Transaction Management Patterns

### 4.1 Saga Pattern

- **Problem:** Distributed transactions across multiple databases.
- **Purpose:** Manage a business transaction using multiple local transactions.
- **Working:** Local Transaction → Next Service → Compensation on Failure.
- **Example:** Order → Payment → Inventory → Shipping.
- **Important:** Compensation is a new business operation, not a database rollback.

**Two types:**

| Choreography               | Orchestration                  |
| -------------------------- | ------------------------------ |
| Event-driven               | Coordinator-driven             |
| No central coordinator     | Central Saga Orchestrator      |
| Services react to events   | Orchestrator controls workflow |
| Good for simpler workflows | Good for complex workflows     |

### 4.2 Transactional Outbox

- **Problem:** Database save succeeds but Kafka publishing fails.
- **Purpose:** Reliably record business data and its corresponding event.
- **Working:** Save Business Data + Outbox Event in ONE DB Transaction → Publish Event.
- **Technologies:** Kafka, Debezium, PostgreSQL.
- **Remember:** Usually at-least-once delivery; consumers must handle duplicates.

### 4.3 Idempotency

- **Problem:** Retried requests cause duplicate operations.
- **Purpose:** Prevent duplicate business effects.
- **Working:** Idempotency Key → Check Existing Result → Return Previous Result or Process.
- **Use:** Payment, Booking, Order Creation.

---

## 5. Resilience Patterns

### 5.1 Circuit Breaker

- **Problem:** Repeated calls to a failing service waste resources.
- **Purpose:** Temporarily stop calls to an unhealthy service.
- **States:**
  - Closed → Requests allowed.
  - Open → Requests blocked.
  - Half-Open → Limited test requests.
- **Technology:** Resilience4j.

### 5.2 Retry

- **Problem:** Temporary network failure.
- **Purpose:** Try the failed operation again.
- **Strategies:** Fixed Delay, Exponential Backoff, Jitter.
- **Important:** Avoid blind retries for non-idempotent operations.

### 5.3 Timeout

- **Problem:** Service waits indefinitely for a response.
- **Purpose:** Define maximum waiting time.
- **Example:** Payment API response timeout = 3 seconds.

### 5.4 Bulkhead

- **Problem:** One slow service consumes all application resources.
- **Purpose:** Isolate resources using separate thread pools or connection pools.
- **Example:** Payment, Inventory, Notification have separate resource pools.

### 5.5 Fallback

- **Problem:** Dependent service is unavailable.
- **Purpose:** Provide an alternative response or operation.
- **Example:** Recommendation Service down → Return Popular Products.
- **Important:** Never return fake success for a failed payment.

### Resilience Patterns — Difference

| Pattern         | Main Purpose                  |
| --------------- | ----------------------------- |
| Circuit Breaker | Stop calls to failing service |
| Retry           | Try failed operation again    |
| Timeout         | Stop waiting after a limit    |
| Bulkhead        | Isolate resources             |
| Fallback        | Provide alternative response  |

---

## 6. Integration Patterns

### 6.1 Aggregator

- **Problem:** Client needs data from multiple microservices.
- **Purpose:** Collect and combine service responses.
- **Example:** Order + User + Payment → Order Details Response.

### 6.2 API Composition

- **Problem:** Query requires data from multiple services.
- **Purpose:** Compose a query result by retrieving data from multiple services.
- **Example:** Customer Order History.

### 6.3 Event-Driven Architecture

- **Problem:** Tight synchronous dependency between services.
- **Purpose:** Asynchronous communication through events.
- **Working:** Producer → Kafka / Event Bus → Consumers.
- **Benefits:** Loose coupling, asynchronous processing, independent scaling.
- **Technologies:** Kafka, RabbitMQ, SNS/SQS.

---

## 7. Scalability Patterns

### 7.1 Caching

- **Problem:** Repeated database queries increase latency and DB load.
- **Purpose:** Store frequently accessed data in memory.
- **Common Strategies:**
  - Cache-Aside
  - Read-Through
  - Write-Through
  - Write-Behind
- **Technologies:** Redis, Hazelcast, Caffeine.

### 7.2 Load Balancing

- **Problem:** One instance receives too much traffic.
- **Purpose:** Distribute requests across multiple instances.
- **Algorithms:** Round Robin, Weighted Round Robin, Least Connections, IP Hash, Random.
- **Technologies:** NGINX, HAProxy, Kubernetes Services.

### 7.3 Rate Limiting

- **Problem:** Excessive API requests overload services.
- **Purpose:** Restrict requests within a time window.
- **Algorithms:** Fixed Window, Sliding Window, Token Bucket, Leaky Bucket.
- **HTTP:** 429 Too Many Requests.
- **Technologies:** Redis, Spring Cloud Gateway.

---

## 8. Deployment Patterns

### 8.1 Strangler Fig

- **Problem:** Replacing a large monolith at once is risky.
- **Purpose:** Gradually migrate monolithic functionality into microservices.
- **Working:** Route selected functionality to new services → Gradually retire monolith.
- **Use:** Legacy modernization.

### 8.2 Sidecar

- **Problem:** Common infrastructure functionality is duplicated across services.
- **Purpose:** Deploy a helper component alongside the main application.
- **Example:** Proxy, Logging Agent, Monitoring Agent.
- **Technologies:** Envoy, Istio, Linkerd.

### 8.3 Blue-Green Deployment

- **Problem:** New deployment can cause downtime.
- **Purpose:** Maintain two environments and switch traffic.
- **Working:** Blue (Current) → Green (New) → Switch Traffic.
- **Benefit:** Fast rollback.

### 8.4 Canary Deployment

- **Problem:** Releasing a new version to everyone is risky.
- **Purpose:** Release to a small percentage of users first.
- **Working:** 5% → 20% → 50% → 100%.
- **Benefit:** Validate new release using real production traffic.

### Blue-Green vs Canary

| Blue-Green              | Canary                         |
| ----------------------- | ------------------------------ |
| Two environments        | Gradual traffic rollout        |
| Switch between versions | Increase traffic progressively |
| Fast rollback           | Early production validation    |

---

## 9. Observability Patterns

### 9.1 Centralized Logging

- **Problem:** Logs are distributed across multiple services.
- **Purpose:** Collect logs in one centralized location.
- **Technologies:** ELK, EFK, Grafana Loki.

### 9.2 Distributed Tracing

- **Problem:** Difficult to identify where a request fails or becomes slow.
- **Purpose:** Track a request across multiple services.
- **Concepts:** Trace ID + Span ID.
- **Technologies:** OpenTelemetry, Jaeger, Zipkin, Grafana Tempo.

### 9.3 Health Check

- **Problem:** A running service may not be ready to handle requests.
- **Purpose:** Check service health.
- **Liveness:** Is the application process alive?
- **Readiness:** Can the application receive traffic?
- **Technologies:** Spring Boot Actuator, Kubernetes Probes.

### Logging vs Monitoring vs Tracing

| Logging           | Monitoring                    | Tracing                       |
| ----------------- | ----------------------------- | ----------------------------- |
| What happened?    | How is the system performing? | Where did the request travel? |
| Events and errors | Metrics and alerts            | Request execution path        |
| ELK / Loki        | Prometheus / Grafana          | Jaeger / Tempo                |

---

# 10. Complete Pattern Recognition Table

| Scenario / Interview Question                 | Pattern                   |
| --------------------------------------------- | ------------------------- |
| Split monolithic application by functionality | Business Capability       |
| Split complex business domain                 | Subdomain                 |
| Single entry point for APIs                   | API Gateway               |
| Different backend for web and mobile          | BFF                       |
| Dynamic service IP addresses                  | Service Discovery         |
| Each service owns its database                | Database per Service      |
| Separate read and write operations            | CQRS                      |
| Store every historical state change           | Event Sourcing            |
| Transaction across multiple services          | Saga                      |
| DB save succeeds but Kafka publishing fails   | Transactional Outbox      |
| Avoid duplicate payment requests              | Idempotency               |
| Stop calling a failing service                | Circuit Breaker           |
| Retry temporary network failures              | Retry                     |
| Stop waiting indefinitely                     | Timeout                   |
| Isolate resources between dependencies        | Bulkhead                  |
| Return alternative response                   | Fallback                  |
| Combine multiple service responses            | Aggregator                |
| Compose data from multiple services           | API Composition           |
| Asynchronous service communication            | Event-Driven Architecture |
| Reduce repeated DB queries                    | Caching                   |
| Distribute requests across instances          | Load Balancing            |
| Restrict API requests                         | Rate Limiting             |
| Gradually replace monolith                    | Strangler Fig             |
| Attach helper component to service            | Sidecar                   |
| Switch between two deployment environments    | Blue-Green                |
| Release to small percentage of users          | Canary                    |
| Collect logs centrally                        | Centralized Logging       |
| Track requests across services                | Distributed Tracing       |
| Check application health                      | Health Check              |

---

# 11. Real-World E-Commerce Pattern Mapping

| Requirement                       | Pattern                   |
| --------------------------------- | ------------------------- |
| Route incoming requests           | API Gateway               |
| Find service instances            | Service Discovery         |
| Maintain independent data         | Database per Service      |
| Handle order transactions         | Saga                      |
| Publish reliable Kafka events     | Transactional Outbox      |
| Prevent duplicate payments        | Idempotency               |
| Handle service failures           | Circuit Breaker           |
| Handle temporary network failures | Retry + Timeout           |
| Isolate service resources         | Bulkhead                  |
| Improve read performance          | Caching + CQRS            |
| Handle asynchronous workflows     | Event-Driven Architecture |
| Monitor request execution         | Distributed Tracing       |
| Migrate monolith                  | Strangler Fig             |
| Deploy new releases safely        | Canary / Blue-Green       |

---

# 12. Interview Priority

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

# 13. Quick Memory Tricks

| Pattern              | Remember This                          |
| -------------------- | -------------------------------------- |
| API Gateway          | One entry point                        |
| BFF                  | One backend per frontend               |
| Service Discovery    | Find service dynamically               |
| Database per Service | Own your data                          |
| CQRS                 | Separate reads and writes              |
| Event Sourcing       | Store every change                     |
| Saga                 | Distributed transaction + compensation |
| Outbox               | DB + event in one transaction          |
| Idempotency          | No duplicate business effect           |
| Circuit Breaker      | Stop calling failing service           |
| Retry                | Try again                              |
| Timeout              | Don't wait forever                     |
| Bulkhead             | Isolate failures                       |
| Fallback             | Alternative response                   |
| Aggregator           | Combine responses                      |
| Event-Driven         | Communicate through events             |
| Caching              | Store frequently used data             |
| Load Balancer        | Distribute traffic                     |
| Rate Limiter         | Control request volume                 |
| Strangler Fig        | Replace monolith gradually             |
| Sidecar              | Helper beside application              |
| Blue-Green           | Switch environments                    |
| Canary               | Release gradually                      |
| Logging              | Record events                          |
| Tracing              | Follow request                         |
| Health Check         | Check readiness and liveness           |

---

# 14. Final Revision Checklist

Before attending a microservices interview, make sure you can explain:

- API Gateway vs Load Balancer
- BFF vs API Gateway
- Service Discovery working
- Database per Service advantages and challenges
- CQRS vs Event Sourcing
- Saga Choreography vs Orchestration
- Saga Compensation
- Transactional Outbox and Dual Write Problem
- Idempotency and Duplicate Requests
- Circuit Breaker — All Three States
- Retry vs Circuit Breaker
- Timeout vs Bulkhead
- Aggregator vs API Composition
- Kafka Event-Driven Architecture
- Cache-Aside vs Write-Through
- Load Balancing Algorithms
- Rate Limiting Algorithms
- Strangler Fig Migration
- Sidecar Architecture
- Blue-Green vs Canary
- Logging vs Monitoring vs Tracing
- Liveness vs Readiness

**Interview preparation tip:** For each pattern, prepare one real-world problem, one architecture diagram, one example, one advantage, one disadvantage, and one Spring Boot implementation approach.

**Revision strategy:** First revise the recognition table and memory tricks. Then spend extra time on Saga, Transactional Outbox, CQRS, Circuit Breaker, and Idempotency — these are particularly valuable for Java backend and microservices interviews.