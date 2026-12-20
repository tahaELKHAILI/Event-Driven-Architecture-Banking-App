# Event-Driven Architecture Banking App (CQRS & Event Sourcing)

A practical implementation of **Event Sourcing** and **CQRS (Command Query Responsibility Segregation)** using **Spring Boot**, **Axon Framework**, and **Axon Server**.

This banking account management application supports creating and activating accounts, executing credit and debit transactions, updating account statuses, consulting account statements, and streaming live operations in real time via Server-Sent Events (SSE).

---

## 🏗 Architecture Overview

The application strictly separates write operations from read operations and relies on immutable domain events as the single source of truth:

* **Command Side:** Handles account creation, crediting, and debiting through Axon Aggregates (`AccountAggregate`). Every state change is persisted as an immutable domain event in **Axon Server**.
* **Event Store & Message Broker:** **Axon Server** acts as both the event store and the distributed routing mechanism for commands, events, and queries (default gRPC port `8124`, HTTP dashboard `8024`).
* **Query Side:** Listens to domain events via `@EventHandler` components to update a relational read model using **Spring Data JPA**, and serves read requests and live updates via `@QueryHandler` and subscription queries.

---

## 🛠 Tech Stack

* **Language:** Java 21
* **Framework:** Spring Boot (Spring Web, Spring Data JPA)
* **CQRS & Event Sourcing:** Axon Framework & Axon Server
* **Database & Admin:** PostgreSQL & PgAdmin (via Docker Compose)
* **Reactive Streaming:** Project Reactor (`reactor-core`)
* **Serialization:** Jackson (JSON event payload serialization)
* **API Documentation:** Springdoc OpenAPI (Swagger UI)
* **Utilities:** Lombok, Maven

---

## 📂 Project Structure

```text
Event-Driven-Architecture-Banking-App/
└── bankappcqrsaxom/
    ├── src/main/java/
    │   └── .../
    │       ├── command/
    │       │   ├── aggregates/      # AccountAggregate (@CommandHandler, @EventSourcingHandler)
    │       │   ├── commands/        # AddAccountCommand, CreditAccountCommand, DebitAccountCommand, UpdateAccountStatusCommand
    │       │   ├── controllers/     # AccountCommandController
    │       │   └── dtos/             # Command request DTOs
    │       │   └── enums/             # enumerated types
    │       ├── events/              # AccountCreatedEvent, AccountActivatedEvent, AccountCreditedEvent, AccountDebitedEvent, AccountStatusUpdatedEvent
    │       └── query/
    │           ├── controllers/     # AccountQueryController (REST + SSE /watch)
    │           ├── dtos/             # AccountStatementDTO, etc.
    │           ├── entities/        # Account, AccountOperation (JPA)
    │           ├── handlers/        # AccountEventHandler, AccountQueryHandler
    │           ├── queries/         # GetAllAccountsQuery, GetAccountStatementQuery, WatchEventQuery
    │           └── repository/    # AccountRepository, AccountOperationRepository
    ├── src/main/resources/
    │   └── application.properties
    ├── docker-compose.yml           # PostgreSQL, PgAdmin, and Axon Server services
    └── pom.xml
```

---

## 🚀 Getting Started

### Prerequisites

* **Java 21**
* **Maven 3.8+**
* **Docker & Docker Compose**

### 1. Start Infrastructure (Axon Server, PostgreSQL & PgAdmin)

Launch the required containers using Docker Compose:

```bash
cd Event-Driven-Architecture-Banking-App/bank-app-cqrs-axom
docker-compose up -d
```

Once running, the infrastructure dashboards are available at:
* **Axon Server Dashboard:** `http://localhost:8024` (gRPC port `8124`)
* **PgAdmin:** Check `http://localhost:8088`
* **PostgreSQL:** `localhost:5432`

### 2. Clone and run the Spring Boot Application

```bash
git clone https://github.com/tahaELKHAILI/Event-Driven-Architecture-Banking-App
cd Event-Driven-Architecture-Banking-App/bank-app-cqrs-axom
./mvnw spring-boot:run
```

Access the interactive API documentation via **Swagger UI** at:
`http://localhost:8080/swagger-ui.html`

---

## 🔌 Core Features & API Overview

### Command Endpoints (`AccountCommandController`)
* **Create Account** (`AddAccountCommand`) — Creates an account with an initial balance and triggers automatic activation (`AccountCreatedEvent` → `AccountActivatedEvent`).
* **Credit Account** (`CreditAccountCommand`) — Validates that the account is `ACTIVATED` and the amount is positive, emitting `AccountCreditedEvent`.
* **Debit Account** (`DebitAccountCommand`) — Validates that the account is `ACTIVATED` and has sufficient balance, emitting `AccountDebitedEvent`.
* **Update Account Status** (`UpdateAccountStatusCommand`) — Updates the account lifecycle status (`CREATED`, `ACTIVATED`, `SUSPENDED`, `BLOCKED`), emitting `AccountStatusUpdatedEvent`.

### Query & Streaming Endpoints (`AccountQueryController`)
* **List All Accounts** (`GetAllAccountsQuery`) — Retrieves all projected accounts from PostgreSQL.
* **Account Statement** (`GetAccountStatementQuery`) — Retrieves account details along with its full operation history (`Account` + `AccountOperation` list).
* **Live Transaction Watch** (`WatchEventQuery` / SSE) — Subscribes to real-time `AccountOperation` updates pushed by `QueryUpdateEmitter` as a reactive `Flux<AccountOperation>`.

---

## 📸 Screenshots & Demo

### 1. Axon Server
![Axon Server](screenshots/axon-server.png)

### 2. Axon Server Event Store
![Axon Server Events](screenshots/axon-server-events.png)

### 3. Swagger UI — Command & Query Endpoints
![Swagger UI](screenshots/swagger-ui.png)

### 4. PostgreSQL Read Model (PgAdmin)
![PostgreSQL Read Model](screenshots/pgadmin-table.png)

### 5. Real-Time Transaction Stream (SSE)
![SSE Live Stream](screenshots/sse-stream.png)

---

## 📄 License

This project was developed as a practical lab on Event-Driven Architecture, CQRS, and Event Sourcing with Spring Boot and Axon Framework.
