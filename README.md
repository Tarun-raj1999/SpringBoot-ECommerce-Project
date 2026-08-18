# SpringProjectDbCon - E-commerce REST API

## 1. Project purpose

This project implements the uploaded E-commerce REST API specification.

The business modules are:
- Customers
- Products
- Orders
- Order Items
- Shopping Carts
- Cart Items
- Payments

The relationships follow:
- Customer -> Orders = One-to-Many
- Order -> OrderItems = One-to-Many
- Order <-> Product = Many-to-Many through OrderItem
- Customer -> ShoppingCarts = One-to-Many
- ShoppingCart -> CartItems = One-to-Many
- ShoppingCart <-> Product = Many-to-Many through CartItem
- Order -> Payment = One-to-One

## 2. Technology

- Java 17
- Spring Boot 3.5.4
- Spring Web
- Spring Data JPA / Hibernate
- MySQL
- Jakarta Validation
- Swagger/OpenAPI
- Actuator
- Spring Scheduling
- Spring Async
- Maven

## 3. Database setup

Create a NEW database:

```sql
CREATE DATABASE ecommerce_db;
```

The project is configured in:
`src/main/resources/application-dev.properties`

Change username/password if your MySQL credentials are different.

## 4. Import and run

1. Extract the ZIP.
2. Open the root folder in IntelliJ IDEA.
3. Ensure JDK 17 is selected.
4. Let Maven download dependencies.
5. Start MySQL.
6. Create `ecommerce_db`.
7. Run `SpringProjectDbConApplication`.

Or:

```bash
mvn clean install
mvn spring-boot:run
```

## 5. Swagger

Open:

http://localhost:8080/swagger-ui/index.html

OpenAPI JSON:

http://localhost:8080/v3/api-docs

## 6. Actuator

Health:

http://localhost:8080/actuator/health

Info:

http://localhost:8080/actuator/info

Metrics:

http://localhost:8080/actuator/metrics

Scheduled tasks:

http://localhost:8080/actuator/scheduledtasks

## 7. DTO rule

Controllers receive Request DTOs and return Response DTOs.

JPA entities are NOT directly exposed by controller methods.

Example:
POST /api/products receives ProductRequestDto.
The service converts it to Product.
The repository persists Product.
The service converts Product to ProductResponseDto.
The controller returns ResponseEntity<ProductResponseDto>.

## 8. Validation

Validation is performed using Jakarta Validation.

Examples:
- @NotBlank
- @Email
- @NotNull
- @Min
- @DecimalMin
- @Size
- @Pattern
- @Valid

Invalid input is converted into a 400 response by GlobalExceptionHandler.

## 9. Transactions

Write operations use:

@Transactional

Read-only operations use:

@Transactional(readOnly = true)

Order creation is transactional because it updates the order and product stock together. If a runtime exception occurs, the transaction rolls back.

## 10. Custom queries

ProductRepository contains:
1. JPQL price-range query:
   findProductsByPriceRange()
2. Native SQL query:
   findProductsWithStockGreaterThan()
3. NamedQuery:
   Product.findActiveProducts

CustomerRepository contains:
4. JPQL name search:
   searchByName()
5. NamedQuery (declared on the Customer entity, resolved by the
   EntityName.methodName convention, no @Query needed):
   Customer.findByStatus -> findByStatus()

OrderRepository contains:
6. JPQL query navigating the Order -> Customer relationship:
   findByCustomerId()
7. Native SQL query on the orders table:
   findOrdersWithTotalAmountGreaterThan()

This means JPQL, native SQL, and NamedQuery are each demonstrated
across at least two different tables (Product + Customer + Order).

## 11. Image upload/download

Upload:
POST /api/products/{id}/image

Postman:
Body -> form-data
Key: file
Type: File
Select an image.

Download:
GET /api/products/{id}/image

The file is stored under the `uploads` folder.

## 12. Scheduler and multithreading

The application enables:
@EnableScheduling
@EnableAsync

A scheduler runs an inventory report every hour.

BackgroundJobService demonstrates @Async with a custom ThreadPoolTaskExecutor.

## 13. Main Postman endpoints

### Customers

POST http://localhost:8080/api/customers
Create customer.

Body:
```json
{
  "name": "Tarun",
  "email": "tarun@example.com",
  "password": "secret123",
  "phone": "9876543210",
  "address": "Chennai",
  "status": "ACTIVE"
}
```

GET http://localhost:8080/api/customers
List customers.

GET http://localhost:8080/api/customers/1
Get customer by ID.

PUT http://localhost:8080/api/customers/1
Update customer.

DELETE http://localhost:8080/api/customers/1
Delete customer.

GET http://localhost:8080/api/customers/search?name=tar
Custom JPQL search.

### Products

POST http://localhost:8080/api/products

Body:
```json
{
  "name": "Laptop",
  "description": "Business laptop",
  "price": 75000,
  "stockQuantity": 20,
  "status": "ACTIVE"
}
```

GET http://localhost:8080/api/products
List products.

GET http://localhost:8080/api/products/1
Get product.

PUT http://localhost:8080/api/products/1
Update product.

DELETE http://localhost:8080/api/products/1
Delete product.

GET http://localhost:8080/api/products/price-range?min=1000&max=100000
Custom JPQL price query.

POST http://localhost:8080/api/products/1/image
Upload product image using form-data key `file`.

GET http://localhost:8080/api/products/1/image
Download product image.

### Orders

POST http://localhost:8080/api/orders

Body:
```json
{
  "customerId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ]
}
```

GET http://localhost:8080/api/orders
List orders.

GET http://localhost:8080/api/orders/1
Get order.

PUT http://localhost:8080/api/orders/1?status=CONFIRMED
Update order status.

DELETE http://localhost:8080/api/orders/1
Delete order.

### Shopping Carts

POST http://localhost:8080/api/carts

Body:
```json
{
  "customerId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ]
}
```

GET http://localhost:8080/api/carts
List carts.

GET http://localhost:8080/api/carts/1
Get cart.

PUT http://localhost:8080/api/carts/1
Update cart.

DELETE http://localhost:8080/api/carts/1
Delete cart.

### Payments

POST http://localhost:8080/api/payments

Body:
```json
{
  "orderId": 1,
  "amount": 150000,
  "status": "SUCCESS",
  "paymentMethod": "UPI"
}
```

GET http://localhost:8080/api/payments
List payments.

GET http://localhost:8080/api/payments/1
Get payment.

PUT http://localhost:8080/api/payments/1
Update payment.

DELETE http://localhost:8080/api/payments/1
Delete payment.

## 14. HTTP status codes

200 = successful request
201 = resource created
204 = resource deleted
400 = invalid input / validation
404 = resource not found
500 = unexpected server error

## 15. Recommended execution order

1. Start MySQL.
2. Create ecommerce_db.
3. Start Spring Boot.
4. Open Swagger.
5. POST a Customer.
6. POST a Product.
7. POST a Cart.
8. POST an Order.
9. POST a Payment.
10. Test GET/PUT/DELETE.
11. Test product image upload/download.
12. Test custom queries.
13. Open Actuator endpoints.

## 16. Important learning points

Look at the project in this order:

Controller
 -> Service interface
 -> Service implementation
 -> Repository
 -> Entity

For every API, follow the DTO flow:

Request DTO
 -> Controller
 -> Service
 -> Entity
 -> Repository
 -> Entity
 -> Service
 -> Response DTO
 -> Controller
 -> ResponseEntity

This is intentionally structured so you can study each Spring Boot concept separately.


## Testing

The project includes JUnit 5 and Mockito tests for both the service and controller layers.

### Test structure

```text
src/test/java/com/example/demo/
├── controller/
│   ├── CustomerControllerTest.java
│   ├── ProductControllerTest.java
│   ├── OrderControllerTest.java
│   ├── CartControllerTest.java
│   └── PaymentControllerTest.java
├── service/
│   ├── CustomerServiceImplTest.java
│   ├── ProductServiceImplTest.java
│   ├── OrderServiceImplTest.java
│   ├── CartServiceImplTest.java
│   └── PaymentServiceImplTest.java
└── integration/
    └── EcommerceApplicationIntegrationTest.java
```

### What the tests cover

- Service success scenarios
- Service not-found scenarios
- Duplicate customer email
- Insufficient product stock during order creation
- Order total calculation and stock reduction
- Controller HTTP status codes
- Request DTO validation and HTTP 400 responses
- Multipart image upload controller endpoint
- Delete endpoints returning HTTP 204
- Full Spring application context startup with the `test` profile

### Run tests in STS

Right-click the project -> **Run As -> Maven test**.

You can also right-click an individual test class -> **Run As -> JUnit Test**.

The integration tests use H2 through `application-test.properties`, so they do not require your development MySQL database.

### Important repository fix

The `Order` entity stores a `Customer` relationship rather than a persistent `customerId` field. The repository therefore uses JPQL:

```java
@Query("select o from Order o where o.customer.id = :customerId")
List<Order> findByCustomerId(@Param("customerId") Long customerId);
```

This prevents the startup error `Could not resolve attribute 'customerId' of 'Order'`.
