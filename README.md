# E-Commerce API Automation

API test automation project built with **Java 21**, **Rest Assured**, **JUnit 6**, and **Maven**.

The project uses the public [DummyJSON API](https://dummyjson.com/) to practise and demonstrate automated API testing.

## Tech stack

- Java 21
- Maven
- Rest Assured
- JUnit Jupiter 6

## Project structure

```text
src/
└── test/
    └── java/
        └── com/raniel/qa/
            ├── clients/
            ├── config/
            │   └── BaseTest.java
            ├── models/
            ├── tests/
            │   ├── authentication/
            │   ├── carts/
            │   ├── products/
            │   │   └── ProductTest.java
            │   └── users/
            └── utils/
```

## Current test coverage

### Products

| Scenario | Expected result |
|---|---|
| Retrieve all products | HTTP 200 and a non-empty product list |
| Retrieve a product by ID | HTTP 200 and valid product fields |
| Retrieve a non-existent product | HTTP 404 |

**Current execution:** 3 tests passed.

## Run the tests

Make sure Java 21 is installed. From the project root, run:

```bash
mvn clean test
```

## Configuration

The shared test setup is defined in `BaseTest.java`. It configures the API base URL, JSON content negotiation, and request/response logging when a validation fails.

## Project status

This project is under active development. Test coverage and framework components will be added incrementally.

---

Created by [Raniel Schneider](https://github.com/ranielschneider).
