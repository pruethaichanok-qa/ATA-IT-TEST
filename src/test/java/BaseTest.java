
import io.github.cdimascio.dotenv.Dotenv;
import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;

import java.util.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

public abstract class BaseTest {

    // ==========================================
    // 1. API Configuration
    // ==========================================

    protected static final String BASE_URL =
            "https://gorest.co.in/public/v2";

    protected final UserApiClient apiClient =
            new UserApiClient(BASE_URL);

    protected final Set<Integer> createdIds =
            new LinkedHashSet<>();


    // ==========================================
    // 2. Authentication Management
    // ==========================================

    protected String getToken() {

        String token = Dotenv.configure()
                .directory(System.getProperty("user.dir"))
                .ignoreIfMissing()
                .load()
                .get("GOREST_API_TOKEN");

        if (token == null || token.isBlank()) {

            throw new IllegalStateException(
                    "Please configure GOREST_API_TOKEN in .env"
            );
        }

        token = token.trim();

        if (token.equals("your_access_token_here")
                || token.equals("your_token_here")) {

            throw new IllegalStateException(
                    "Please replace the placeholder with a valid API token"
            );
        }

        return token;
    }


    // ==========================================
    // 3. Failure Logging Configuration
    // ==========================================

    @BeforeAll
    static void configureLogging() {

        RestAssured.config = RestAssured.config()
                .logConfig(
                        LogConfig.logConfig()
                                .blacklistHeader("Authorization")
                                .enableLoggingOfRequestAndResponseIfValidationFails()
                );
    }


    // ==========================================
    // 4. Reusable Request Configuration
    // ==========================================

    protected RequestSpecification request(String token) {

        return apiClient.request(token);
    }


    // ==========================================
    // 5. Dynamic Test Data Generation
    // ==========================================

    protected Map<String, String> validUser() {

        return TestDataFactory.validUser();
    }

    protected String uniqueEmail() {

        return TestDataFactory.uniqueEmail();
    }

    protected UserRequest validUserRequest() {

        return TestDataFactory.validUserRequest();
    }


    // ==========================================
    // 6. Reusable API Methods
    // ==========================================

    // POST
    protected Response post(Object data, String token) {

        Response response =
                apiClient.createUser(data, token);

        trackCreatedUser(response);

        return response;
    }

    // GET
    protected Response get(int id) {

        return apiClient.getUser(id, getToken());
    }

    // PUT
    protected Response put(
            int id,
            Object data,
            String token) {

        return apiClient.updateUser(id, data, token);
    }

    // DELETE
    protected Response delete(int id, String token) {

        return apiClient.deleteUser(id, token);
    }


    // ==========================================
    // 7. Track Created Test Users
    // ==========================================

    protected void trackCreatedUser(Response response) {

        if (response.statusCode() == 201) {

            Integer id = response.jsonPath()
                    .getObject("id", Integer.class);

            assertNotNull(
                    id,
                    "Created user ID must not be null"
            );

            createdIds.add(id);
        }
    }


    // ==========================================
    // 8. Test Data Preparation
    // ==========================================

    // Create user using Map
    protected int createTestUser(
            Map<String, String> data) {

        Response response = post(data, getToken());

        response.then()
                .statusCode(201)
                .body("id", notNullValue());

        return response.jsonPath().getInt("id");
    }

    // Create user using UserRequest model
    protected int createTestUser(UserRequest data) {

        Response response = post(data, getToken());

        response.then()
                .statusCode(201)
                .body("id", notNullValue());

        return response.jsonPath().getInt("id");
    }

    // Create user using default valid data
    protected int createTestUser() {

        return createTestUser(validUser());
    }


    // ==========================================
    // 9. Generate Nonexistent User ID
    // ==========================================

    protected int deletedUserId() {

        int id = createTestUser();

        delete(id, getToken())
                .then()
                .statusCode(204);

        createdIds.remove(id);

        get(id)
                .then()
                .statusCode(404);

        return id;
    }


    // ==========================================
    // 10. Reusable Assertion Helpers
    // ==========================================

    // Validate user details using Map
    protected void assertUser(
            Response response,
            int expectedStatus,
            int id,
            Map<String, String> expected) {

        AssertionUtils.assertUserDetails(
                response,
                expectedStatus,
                id,
                expected
        );
    }

    // Validate user details using UserRequest model
    protected void assertUser(
            Response response,
            int expectedStatus,
            int id,
            UserRequest expected) {

        AssertionUtils.assertModelResponse(
                response,
                expectedStatus,
                expected
        );

        response.then()
                .body("id", equalTo(id));
    }

    // Validate field-specific error
    protected void assertError(
            Response response,
            String field) {

        AssertionUtils.assertValidationError(
                response,
                field
        );
    }

    // Validate status and nonempty error message
    protected void assertMessage(
            Response response,
            int expectedStatus) {

        response.then()
                .statusCode(expectedStatus)
                .body(
                        "message",
                        not(isEmptyOrNullString())
                );
    }

    // Validate status and exact error message
    protected void assertMessage(
            Response response,
            int expectedStatus,
            String expectedMessage) {

        AssertionUtils.assertErrorMessage(
                response,
                expectedStatus,
                expectedMessage
        );
    }


    // ==========================================
    // 11. Validate Created User - Map Version
    // ==========================================

    protected void assertCreated(
            Response response,
            Map<String, String> expected) {

        trackCreatedUser(response);

        response.then()
                .statusCode(201)
                .body("id", notNullValue());

        int id = response.jsonPath().getInt("id");

        // Validate POST response
        assertUser(response, 201, id, expected);

        // Validate persisted data through GET
        Response getResponse = get(id);

        assertUser(getResponse, 200, id, expected);
    }


    // ==========================================
    // 12. Validate Created User - Model Version
    // ==========================================

    protected void assertCreated(
            Response response,
            UserRequest expected) {

        trackCreatedUser(response);

        // Validate POST response
        AssertionUtils.assertModelResponse(
                response,
                201,
                expected
        );

        // Extract created user ID
        int id = response.jsonPath().getInt("id");

        // Retrieve created user
        Response getResponse = get(id);

        // Validate GET response and persisted data
        AssertionUtils.assertModelResponse(
                getResponse,
                200,
                expected
        );

        // Verify retrieved user ID
        getResponse.then()
                .body("id", equalTo(id));
    }


    // ==========================================
    // 13. Automatic Test Data Cleanup
    // ==========================================

    @AfterEach
    void cleanup() {

        List<String> failures = new ArrayList<>();

        for (int id : createdIds) {

            try {

                Response response =
                        apiClient.deleteUser(
                                id,
                                getToken()
                        );

                response.then()
                        .statusCode(
                                anyOf(is(204), is(404))
                        );

                System.out.println(
                        "Cleanup completed for User ID: "
                                + id
                );

            } catch (Exception | AssertionError e) {

                failures.add(
                        "Cleanup failed for User ID: "
                                + id
                                + " - "
                                + e.getMessage()
                );
            }
        }

        createdIds.clear();

        assertTrue(
                failures.isEmpty(),
                String.join("\n", failures)
        );
    }
}
