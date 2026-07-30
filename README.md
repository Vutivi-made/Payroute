# 💳 PayRoute – Payment Authorization Simulator

## Overview

PayRoute is a backend payment authorization simulator built with Java and Spring Boot. It models the core stages of a card payment transaction by processing payment requests, validating card information, performing fraud checks, simulating issuing bank authorization, and storing transaction records in a PostgreSQL database.

The project demonstrates backend software engineering concepts such as layered architecture, RESTful APIs, database persistence with JPA/Hibernate, service-oriented design, and automated testing.

---

## Features

* ✅ Payment authorization endpoint
* ✅ Card validation
* ✅ Merchant validation
* ✅ Card expiry verification
* ✅ CVV verification
* ✅ Fraud detection
* ✅ Issuing bank authorization simulation
* ✅ Transaction persistence
* ✅ PostgreSQL database integration
* ✅ Unit testing with JUnit 5 and Mockito

---

## Technologies Used

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* PostgreSQL
* Maven
* REST APIs
* JUnit 5
* Mockito
* Postman

---

## Project Architecture

```text
                Payment Request
                       │
                       ▼
            PaymentController
                       │
                       ▼
             PaymentService
      ┌──────────┴──────────┐
      ▼                     ▼
FraudService      IssuingBankService
      │                     │
      └──────────┬──────────┘
                 ▼
        Transaction Repository
                 │
                 ▼
            PostgreSQL Database
```

---

## Project Structure

```text
src
├── controller
├── dto
├── entity
├── enums
├── exception
├── loader
├── repository
├── service
```

---

## API Endpoint

### Authorize Payment

**POST**

```text
/api/payments/authorize
```

### Sample Request

```json
{
  "cardNumber": "4111111111111111",
  "expiryMonth": 12,
  "expiryYear": 2028,
  "cvv": "123",
  "amount": 6000.00,
  "currency": "ZAR",
  "merchantCode": "WOOL001"
}
```

### Sample Successful Response

```json
{
  "approved": true,
  "authorizationCode": "3C61CE90",
  "message": "Payment Approved",
  "declineReason": null
}
```

---

## Business Rules Implemented

The payment authorization process performs the following validations in order:

1. Verify that the card exists.
2. Verify that the merchant exists.
3. Confirm that the card is active.
4. Check whether the card has expired.
5. Validate the CVV.
6. Perform fraud detection.
7. Simulate issuing bank authorization.
8. Store the transaction in PostgreSQL.
9. Return the authorization response.

---

## Running the Project

### Prerequisites

* Java
* Maven
* PostgreSQL


### Configure the database

Update the database settings in:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/payroute
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Start the application

```bash
mvn spring-boot:run
```

---

## Testing

The project includes automated unit tests covering the payment authorization workflow, including successful and declined payment scenarios.

Run the tests using:

```bash
mvn test
```

---

## Screenshots

Please check the screenshot folder for the  screenshots illustrating the following:

* Successful Postman payment request
* PostgreSQL transaction record
* Project structure in IntelliJ
* Swagger UI

---

## Future Improvements


* Authentication and authorization using Spring Security
* JWT-based API security
* Support for multiple issuing banks
* Additional fraud detection rules
* Transaction history endpoints
* Docker containerization
* CI/CD with GitHub Actions
* Payment reversal and refund functionality

---

## Author

**Vutivi**

Backend Developer | Java | Spring Boot | PostgreSQL
