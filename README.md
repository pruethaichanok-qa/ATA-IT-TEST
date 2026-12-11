
# GoREST API Automation Testing

## 1. Project Overview

This project is an automated API testing suite developed
to validate the GoREST public REST API.

The project includes 40 test scenarios covering CRUD
operations, input validation, authentication, pagination,
filtering, boundary conditions, and data consistency.

Base URL: https://gorest.co.in/public/v2

## 2. Technologies Used

- Java 17+
- REST Assured
- JUnit 5
- Maven
- Jackson
- Dotenv
- IntelliJ IDEA
- Git and GitHub

## 3. How to Run the Tests

### Prerequisites

- Java JDK 17 or higher
- Apache Maven
- Git
- Valid GoREST API access token
- Internet connection

### Step 1: Clone the repository

```bash
git clone <repository-url>
cd <repository-name>
```

### Step 2: Configure API authentication

Obtain a valid API access token from:

https://gorest.co.in/

Create a `.env` file in the project root directory,
alongside `pom.xml`.

Alternatively, copy the provided example file:

```bash
cp .env.example .env
```

Update the `.env` file with your access token:

```env
GOREST_API_TOKEN=your_access_token
```

The actual API token is excluded from version control
for security purposes.

### Step 3: Run all automated tests

```bash
mvn clean test
```

### Step 4: Run an individual test

```bash
mvn -Dtest=User08_CreateValidUserTest test
```

### Test Results

Test execution results are displayed in the terminal.

Maven Surefire reports are available under:

```text
target/surefire-reports/
```

## 4. Architectural Decisions

### Shared BaseTest Class

A shared BaseTest class is used to centralize common
configuration and reusable test functionality, including:

- Base URL configuration
- API token management
- Test data preparation
- Test user creation
- Test data cleanup

This approach reduces code duplication and improves
maintainability.

### Independent Test Classes

Each test scenario is implemented in a separate Java
class with a unique test case identifier.

This structure improves readability, traceability,
individual test execution, and failure investigation.

### Given-When-Then Structure

REST Assured's Given-When-Then structure is used to
separate request preparation, API execution, and
response validation.

This makes the test flow easier to understand and
maintain.

### Dynamic Test Data Generation

UUID-based email addresses are used where applicable
to generate unique test data and minimize duplicate
email conflicts.

### Test Data Cleanup

Created user IDs are tracked for cleanup after test
execution.

This approach reduces unnecessary test data and
supports repeatable test execution.

### Authentication Management

API credentials are managed through environment
configuration instead of being hardcoded in test
scripts.

The .env file is excluded from Git to protect
sensitive information.

### Response Validation and Logging

Tests validate HTTP status codes, response fields,
error messages, and data consistency.

Response logging is used to support troubleshooting
and failure investigation.

## 5. Test Coverage

| Category | Test Case ID | Total |
|---|---|---:|
| GET | User01 - User07 | 7 |
| POST | User08 - User22 | 15 |
| PUT | User23 - User36 | 14 |
| DELETE | User37 - User40 | 4 |
| Total | | 40 |

### GET Operations

- Retrieve all users
- Retrieve an existing user
- Retrieve a nonexistent user
- Validate pagination
- Validate filtering by status and gender

These scenarios verify data retrieval, filtering,
pagination, and resource availability.

### POST Operations

- Create a user with valid data
- Create a user with an empty JSON object
- Validate missing mandatory fields
- Validate invalid email, gender, and status
- Validate duplicate email
- Validate name length boundaries
- Validate missing and invalid authentication

These scenarios verify user creation, mandatory
field validation, input restrictions, data uniqueness,
and authentication.

### PUT Operations

- Update all editable user fields
- Update individual user fields
- Verify unchanged fields
- Validate duplicate email
- Validate invalid input values
- Update a nonexistent user
- Validate missing and invalid authentication

These scenarios verify update functionality,
data integrity, input validation, and access control.

### DELETE Operations

- Delete an existing user
- Verify that the deleted user cannot be retrieved
- Delete a nonexistent user
- Validate missing and invalid authentication

These scenarios verify resource deletion, resource
availability after deletion, and access control.

## 6. Test Design Approach

The following test design techniques were applied:

- Positive Testing
- Negative Testing
- Equivalence Partitioning
- Boundary Value Analysis
- CRUD Testing
- Authentication Testing
- Data Integrity Testing

The scenarios were selected to prioritize core API
functionality, input validation, authentication,
and data consistency.

## 7. Future Improvements

With additional development time, I would focus on:

- Further separating API operations into dedicated
  client and service layers.
- Introducing dedicated request and response models.
- Expanding reusable assertion utilities.
- Implementing parameterized tests to reduce
  repetitive test code.
- Implementing JSON schema validation.
- Integrating automated tests with GitHub Actions.
- Integrating Allure reporting.
- Expanding performance and reliability test coverage.
- Improving failure logging and environment management.

These improvements would increase scalability,
maintainability, reusability, and test reliability.

## 8. Known Considerations

The test suite uses an external public API.

Test execution may be affected by API availability,
rate limits, access token validity, and changes
to API behavior.

Validation rules and boundary conditions should
be reviewed against the API specification.

Static test data, where used, may require updates
if the corresponding API resources change.
