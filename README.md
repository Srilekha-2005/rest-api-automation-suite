
# REST API Automation Test Suite
[![API Automation Tests](https://github.com/Srilekha-2005/rest-api-automation-suite/actions/workflows/test.yml/badge.svg)](https://github.com/Srilekha-2005/rest-api-automation-suite/actions/workflows/test.yml)
## Overview
A REST API automation testing project built using Java,
RestAssured, TestNG and Maven.

## APIs Tested
- Posts: /posts
- Users: /users
- Comments: /comments

## Test Coverage
15 data-driven test cases covering:
- Positive testing
- Negative testing
- Boundary value testing
- HTTP status code validation
- Response ID validation

## Technologies
- Java 17
- RestAssured
- TestNG
- Maven
- Hamcrest

## Framework Features
- DataProvider for multiple test inputs
- TestNG groups
- Reusable RequestSpecification
- Reusable ResponseSpecification
- TestNG ITestListener

## How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java 17 and Maven are configured.
4. Reload Maven dependencies.
5. Run:

mvn clean test

## Test API
https://jsonplaceholder.typicode.com/

Note: JSONPlaceholder is a mock API used for testing.
CI workflow verification practice.