# Insurance Pricing Service

This repository contains a high-performance, production-ready Microservice for insurance tariff calculations. It serves as a Proof of Concept (PoC) demonstrating a modern backend architecture using the absolute latest Java and Spring ecosystem.

## 🏗 Tech Stack & Architecture

This service is built for scalability and maintainability, leveraging the newest industry standards:

* **Java 25 (LTS):** Utilizing modern language features like Pattern Matching for switch and Records.
* **Spring Boot 4.0.x:** Built on the latest generation of the Spring Framework.
* **Modern Jackson Stack:** Fully migrated to the new `tools.jackson` namespace for enhanced modularity.
* **Database & Migrations:** * **PostgreSQL** as the primary datastore.
   * **Flyway** for reliable, versioned database schema migrations.
* **Container-First Development:** * Native **Docker Compose** integration for seamless local development.
   * Paketo Buildpacks for OCI-compliant image generation.

## 📖 API Documentation (Swagger / OpenAPI)

The service features self-documenting APIs. Once the application is running, you can explore and test the endpoints via the integrated Swagger UI:

🔗 **Swagger UI:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

## 🗣 Domain-Driven Design (Ubiquitous Language)

Consistent with **Domain-Driven Design (DDD)** principles, the project follows the concept of **Ubiquitous Language**:
* **Technical Infrastructure:** English (e.g., Controllers, Mappers, Repositories).
* **Domain Core:** German (e.g., `Versicherungsnehmer`, `Hausratprodukt`).
  This approach ensures zero "translation loss" when communicating with domain experts and business analysts in the German insurance market.

## 🧪 Quality Assurance & Testing

The project maintains a rigorous testing strategy to ensure reliability:
* **Integration Tests (IT):** Full-stack API tests using `MockMvc` and a dedicated `ApiTestClient` architecture for clean, readable test cases.
* **Unit Tests:** Isolated testing of business logic (e.g., tariff calculations) using `Mockito` and JUnit 5 `@ParameterizedTest`.
* **Database Testing:** Automated integration testing with a dedicated **H2** in-memory database profile.

## 🚀 Getting Started

### Prerequisites
* Docker & Docker Desktop
* Java 25 JDK

### Run the Application
Simply use the Maven Wrapper to start the service. Spring Boot will automatically spin up the required PostgreSQL container via Docker Compose:

```bash
./mvnw spring-boot:run