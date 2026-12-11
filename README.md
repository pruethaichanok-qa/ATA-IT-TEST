# GoREST API Automation Test Suite

## 1. Project Overview

This project is an automated API test suite for the GoREST REST API.

The purpose of this project is to verify that the API works correctly for both valid and invalid requests. The tests cover CRUD operations, input validation, error handling, and edge cases.

The project is designed to be easy to run, understand, maintain, and extend.

**Base URL:** https://gorest.co.in/public/v2

### Technologies Used

- Java 17+
- REST Assured
- JUnit 5
- Maven
- Git and GitHub

## 2. How to Run the Tests

### Prerequisites

- Java 17 or higher
- Maven
- Git
- Internet connection
- Valid GoREST API access token

### Step 1: Clone the repository

`git clone https://github.com/YOUR_USERNAME/gorest-api-automation.git`

### Step 2: Open the project directory

`cd gorest-api-automation`

### Step 3: Set up the API access token

Get an API access token from https://gorest.co.in/.

Set the token as an environment variable.

**macOS / Linux:**

`export GOREST_TOKEN="your_access_token"`

**Windows PowerShell:**

`$env:GOREST_TOKEN="your_access_token"`

The token is not stored directly in the source code for security reasons.

### Step 4: Run all tests

`mvn clean test`

### Step 5: Check the test results

The test results can be viewed in the terminal or in the following folder:

`target/surefire-reports/`

## 3. Architectural Decisions and Why

I designed the test suite to keep the code simple, reusable, and easy to maintain.

| Architectural Decision | Why I Chose It |
|---|---|
| Java and REST Assured | Easy to send API requests and check API responses. |
| JUnit 5 | Helps organize and run automated tests. |
| Maven | Makes it easy to manage dependencies and run tests with a single command. |
| BaseTest class | Keeps common configurations and methods in one place to avoid repeating code. |
| Reusable API methods | Allows common API operations to be reused across multiple test cases. |
| Request and response handling | Makes it easier to prepare test data and validate API responses. |
| Dynamic test data | Generates unique test data to avoid duplicate email issues. |
| Reusable assertion methods | Reduces repeated validation code and keeps validations consistent. |
| Independent test cases | Allows each test to run without depending on the results of other tests. |
| Request and response logging | Helps investigate problems when a test fails. |
| Environment variable | Keeps the API token separate from the source code for security. |

I chose this structure because I wanted the test suite to be easy for other team members to understand, maintain, and add new test cases in the future.

## 4. Test Scenarios and Why I Chose Them

I selected the test scenarios based on the main API functions, business rules, and possible risks.

I included both positive and negative test cases to check how the API responds to different situations.

### 4.1 Positive Test Scenarios

| Test Scenario | Why I Chose It |
|---|---|
| Create a user with valid data | To verify that a new user can be created successfully. |
| Retrieve an existing user | To verify that the correct user information is returned. |
| Update an existing user | To verify that user information can be changed successfully. |
| Delete an existing user | To verify that a user can be deleted successfully. |
| Retrieve a deleted user | To verify that a deleted user is no longer available. |

### 4.2 Negative Test Scenarios and Edge Cases

| Test Scenario | Why I Chose It |
|---|---|
| Create a user with missing required fields | To verify that required fields cannot be skipped. |
| Create a user with empty field values | To verify that empty values are handled correctly. |
| Create a user with an invalid email | To verify email format validation. |
| Create a user with a duplicate email | To verify that duplicate emails are not allowed. |
| Create a user with an invalid gender | To verify that invalid gender values are rejected. |
| Create a user with an invalid status | To verify that invalid status values are rejected. |
| Update a user with invalid data | To verify that validation rules also work when updating a user. |
| Update a user with an invalid status | To verify that invalid status changes are not allowed. |
| Retrieve a non-existent user | To verify that the API returns the correct error when a user does not exist. |
| Update a non-existent user | To verify that a user who does not exist cannot be updated. |
| Delete a non-existent user | To verify that the API handles requests to delete a user who does not exist. |
| Access the API without valid authentication | To verify that protected operations require valid authentication. |

### 4.3 What I Validate

Depending on the test scenario, I validate the following:

- HTTP status codes
- Response body
- Response field values
- Error messages
- Business rules
- Data consistency
- Authentication

I chose these scenarios because checking only successful requests is not enough. It is also important to verify that the API handles invalid requests correctly and protects data from incorrect changes.

## 5. What I Would Improve with More Time

If I had more time, I would improve the following areas:

### Data-Driven Testing

Use parameterized tests to test multiple input values without writing similar test code repeatedly.

### JSON Schema Validation

Add JSON schema validation to check the response structure, required fields, and data types.

### CI/CD Integration

Use GitHub Actions to run automated tests automatically whenever the code is updated.

### Test Reporting

Use Allure Report to make test results easier to read and understand.

### Test Data Cleanup

Improve the cleanup process to automatically remove test data after test execution.

### More Test Coverage

Add more test scenarios, including boundary values, special characters, pagination, and filtering.

### API Reliability Testing

Add more tests to check response times, API rate limits, and unexpected API responses.

### Parallel Test Execution

Explore running multiple tests at the same time to reduce execution time while considering API rate limits.

These improvements would help make the test suite more reliable, efficient, and easier to maintain.

## 6. Conclusion

This project focuses on testing important API functions, business rules, and error handling.

The test suite is designed to be simple, reusable, and easy to maintain. It also allows new test scenarios and improvements to be added in the future.
