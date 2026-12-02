# Java JAX-WS SOAP Web Service (CRUD)

Bottom-up SOAP Web Service built in Java using JAX-WS and Maven, demonstrating a clean layered architecture and custom domain exception handling.

## Project Architecture

- `soap.model` – Domain entity (`Person` with ID, first name, age, and city).
- `soap.repository` – Data access abstraction (`PersonRepository` interface and `PersonRepositoryImpl`).
- `soap.service` – Business logic and CRUD operations (`PersonService` interface and `PersonServiceImpl`).
- `soap.exception` – Custom SOAP fault/domain exceptions (`InvalidAgeException`, `InvalidNameException`, `PersonExistsException`, `PersonNotFoundException`).
- `soap.host` – Standalone endpoint publisher (`ServiceHost`).

## Tech Stack

- **Language:** Java
- **Build Tool:** Maven (`pom.xml`)
- **Protocol / API:** JAX-WS (SOAP / WSDL)

## Running the Service

```bash
mvn clean compile exec:java -Dexec.mainClass="soap.host.ServiceHost"
