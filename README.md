# 🏎️ Performance Garage API

A high-performance, enterprise-grade Spring Boot REST API designed to manage automotive repair, performance tuning, and diagnostic operations.

This project goes beyond basic CRUD functionality by implementing strict architectural patterns, data integrity safeguards, and a robust, scalable service layer.

## 🏗️ Architecture & Best Practices

This API is built using **Domain-Driven Design (DDD)** principles and adheres to modern enterprise standards:

* **Strict Data Transfer Objects (DTOs):** Complete isolation between database entities and the client. All incoming data is rigorously validated using `@Valid` annotations to prevent bad data from reaching the service layer.
* **Global Exception Handling:** A centralized `@ControllerAdvice` layer intercepts validation failures and runtime exceptions, returning clean, standardized, and polite JSON error responses instead of server stack traces.
* **Auditing & Soft Deletes:** All entities inherit from a `BaseEntity` mapped superclass, automatically tracking creation and update timestamps. Records are never hard-deleted; instead, `@SQLDelete` and `@SQLRestriction` seamlessly handle soft-deleting and filtering out removed data.
* **Service Layer Orchestration:** Controllers act strictly as traffic cops. All complex business logic and cross-repository relational mapping (like linking Cars to Diagnostic Codes via Work Orders) are handled by dedicated Services.
* **Scalable Data Retrieval:** All list-based endpoints utilize Spring Data's `Pageable` interface to return paginated and sortable data, ensuring the server remains performant as the database grows.

## 🛠️ Tech Stack

* **Language:** Java 25
* **Framework:** Spring Boot 4.1.0
* **Data Access:** Spring Data JPA, Hibernate
* **Security:** Spring Security (Basic Authentication)
* **Testing:** JUnit 5, Mockito
* **Utilities:** Lombok, Maven

## 📂 Domain Structure

The application is modularized by domain to ensure high cohesion and loose coupling:
* `car` - Manages vehicle profiles (Make, Model, Year).
* `engine` - Manages engine specifications and hardware swaps.
* `diagnostic` - Tracks OBD-II diagnostic trouble codes (e.g., P0300).
* `workorder` - The core relational hub connecting cars, specific diagnostic events, and repair statuses.

## 🚀 Getting Started

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/yourusername/performance-garage.git](https://github.com/yourusername/performance-garage.git)
   ```

2. **Configure the Database:**
   Update the `src/main/resources/application.properties` file with your local MySQL credentials.

3. **Run the Application:**
   Execute the Spring Boot application via your IDE or Maven:
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Test the API:**
   A comprehensive, executable HTTP request suite is provided in the root directory (`api-tests.http`). You can run these requests directly inside IntelliJ IDEA or VS Code to interact with the fully populated API.