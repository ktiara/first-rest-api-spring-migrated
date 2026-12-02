# Exercise 16 — Task 2: First REST API Application with Spring Boot

## Overview
In **Task 2**, I built a backend-only REST API application (**FirstRestApiSpring**) using **Spring Boot** in IntelliJ IDEA, implementing CRUD operations, centralized exception handling, OpenAPI/Swagger documentation, and an in-memory **H2** database with **Spring Data JPA** and **Hibernate**.

---

## Project Structure & Architecture
The application follows a layered package structure centered around the `product` domain and a `shared` package for common response models:

* `product.api` — REST controller (`ProductController`) handling HTTP requests and responses
* `product.api.request` — incoming request DTOs (`ProductRequest`, `UpdateProductRequest`)
* `product.api.response` — outgoing response DTOs (`ProductResponse`)
* `product.domain` — domain entity (`Product`)
* `product.service` — business logic layer (`ProductService`)
* `product.repository` — data access layer (`ProductRepository`, initially backed by a `HashMap` and later migrated to `JpaRepository`)
* `product.support` — mapping utility (`ProductMapper`)
* `product.support.exception` — custom exceptions (`ProductNotFoundException`), exception supplier (`ProductExceptionSupplier`), and global handler (`ProductExceptionAdvisor`)
* `shared.api.response` — shared error response wrapper (`ErrorMessageResponse`)

---

## Implemented Features (Tasks 2.A – 2.H)

### 2.A — Project Setup, Stereotypes & `POST` Endpoint
* Generated the project via **Spring Initializr** in IntelliJ IDEA with **Spring Web**, **H2 Database**, **Spring Data JPA**, and **Spring Boot DevTools**.
* Used Spring stereotype and web annotations (`@RestController`, `@Service`, `@Repository`, `@Component`, `@RequestMapping`, `@PostMapping`, `@RequestBody`, `ResponseEntity`).
* Implemented `POST /api/v1/products` to create a product and return HTTP **`201 Created`** along with `ProductResponse`.
* Tested request creation and JSON responses in Postman.

### 2.B — Swagger UI & OpenAPI Documentation
* Added `springdoc-openapi-starter-webmvc-ui` (`2.0.0`) to `pom.xml`.
* Configured API metadata via `@OpenAPIDefinition` on `FirstRestApiSpringApplication`.
* Verified interactive documentation at `http://localhost:8080/swagger-ui/index.html` and raw OpenAPI JSON at `http://localhost:8080/v3/api-docs`.

### 2.C — `GET` by ID Endpoint
* Added `GET /api/v1/products/{id}` using `@GetMapping("/{id}")` and `@PathVariable Long id`.
* Returned `ProductResponse` with HTTP **`200 OK`** when found, or threw an exception via `Optional` when missing.
* Tested the endpoint via Postman, Swagger UI, and browser.

### 2.D — Exception Handling
* Created `ProductNotFoundException` (extending `RuntimeException`) with a formatted error message (`String.format("Product with %d not found", id)`).
* Added `ProductExceptionSupplier` returning a `Supplier<ProductNotFoundException>`.
* Added `ErrorMessageResponse` in `shared.api.response`.
* Implemented `ProductExceptionAdvisor` annotated with `@ControllerAdvice` and `@ExceptionHandler(ProductNotFoundException.class)` to log the error and return HTTP **`404 Not Found`** (`@ResponseStatus(HttpStatus.NOT_FOUND)`) with `ErrorMessageResponse` instead of an unhandled `500 Internal Server Error`.

### 2.E — `PUT` Update Endpoint
* Added `PUT /api/v1/products/{id}` in `ProductController` with `UpdateProductRequest`.
* Added `toProduct(Product, UpdateProductRequest)` in `ProductMapper` and `update(...)` in `ProductService`.
* Updated repository logic to handle updating existing entities vs. creating new ones, and verified both successful updates and `404` handling for non-existent IDs.

### 2.F — `GET` All & `DELETE` Endpoints
* Added `GET /api/v1/products` (`findAll()`) returning all products as a list with HTTP **`200 OK`** (or an empty list when no records exist).
* Added `DELETE /api/v1/products/{id}` (`delete()`) removing a product by ID (or throwing `ProductNotFoundException` if not found) and returning HTTP **`204 No Content`**.

### 2.G — H2 Database & Spring Data JPA
* Configured `application.properties` with:
  * `spring.h2.console.enabled=true`
  * `spring.h2.console.path=/console/`
  * `spring.datasource.url=jdbc:h2:mem:testdb`
  * `logging.level.org.hibernate.SQL=DEBUG`
* Converted `Product` into a JPA entity (`@Entity(name = "products")`, `@Id`, `@GeneratedValue`, and a no-arg constructor).
* Replaced the in-memory map repository implementation with `ProductRepository extends JpaRepository<Product, Long>`.
* *Note on how `ProductRepository` works without explicit method implementations:* Spring Data JPA dynamically generates a proxy implementation at runtime for `JpaRepository<Product, Long>` interfaces, providing standard CRUD methods (`save`, `findById`, `findAll`, `deleteById`, etc.) automatically.

### 2.H — Final Testing
* Tested create, read, update, and delete flows via Swagger UI / Postman and inspected persisted data and table structure (`PRODUCTS` with `ID` as `BIGINT` and `NAME` as `CHARACTER VARYING(255)`) in the H2 Console at `http://localhost:8080/console` (`jdbc:h2:mem:testdb`).
