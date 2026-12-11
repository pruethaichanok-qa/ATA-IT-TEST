
import io.restassured.response.Response;
import java.util.Map;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

public class AssertionUtils {

    // Validate user details using Map
    public static void assertUserDetails(
            Response response,
            int expectedStatus,
            int id,
            Map<String, String> expected) {

        response.then()
                .statusCode(expectedStatus)
                .body("id", equalTo(id))
                .body("name",
                        equalTo(expected.get("name")))
                .body("email",
                        equalTo(expected.get("email")))
                .body("gender",
                        equalTo(expected.get("gender")))
                .body("status",
                        equalTo(expected.get("status")));
    }


    // Validate HTTP status and error message
    public static void assertErrorMessage(
            Response response,
            int expectedStatus,
            String expectedMessage) {

        response.then()
                .statusCode(expectedStatus)
                .body("message",
                        equalTo(expectedMessage));
    }


    // Validate field-specific errors
    public static void assertValidationError(
            Response response,
            String field) {

        response.then()
                .statusCode(422)
                .body("field", hasItem(field))
                .body(
                        "find { it.field == '" + field + "' }.message",
                        not(isEmptyOrNullString())
                );

        ErrorResponse[] errors =
                response.as(ErrorResponse[].class);

        boolean found = false;

        for (ErrorResponse error : errors) {

            if (field.equals(error.field())
                    && error.message() != null
                    && !error.message().isBlank()) {

                found = true;
                break;
            }
        }

        assertTrue(
                found,
                "Expected validation error for: " + field
        );
    }


    // Validate user response model
    public static void assertUserModel(
            UserResponse actual,
            UserRequest expected) {

        assertNotNull(actual.id(), "User ID is missing");

        assertEquals(
                expected.name(),
                actual.name(),
                "Name mismatch"
        );

        assertEquals(
                expected.email(),
                actual.email(),
                "Email mismatch"
        );

        assertEquals(
                expected.gender(),
                actual.gender(),
                "Gender mismatch"
        );

        assertEquals(
                expected.status(),
                actual.status(),
                "Status mismatch"
        );
    }


    // Validate HTTP response using Java models
    public static void assertModelResponse(
            Response response,
            int expectedStatus,
            UserRequest expected) {

        response.then()
                .statusCode(expectedStatus)
                .body("id", notNullValue())
                .body("name", equalTo(expected.name()))
                .body("email", equalTo(expected.email()))
                .body("gender", equalTo(expected.gender()))
                .body("status", equalTo(expected.status()));

        UserResponse actual =
                response.as(UserResponse.class);

        assertUserModel(actual, expected);
    }
}
