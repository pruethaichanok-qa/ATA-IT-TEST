
import org.junit.jupiter.api.Test;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class User22_CreateNameLength1Test extends BaseTest {

    @Test
    void createNameLength1() {

        // Prepare test data
        UserRequest data = new UserRequest(
                "A".repeat(1),
                uniqueEmail(),
                "female",
                "active"
        );

        // Send POST request
        Response response = given()
                .spec(apiClient.request(getToken()))
                .body(data)

                .when()
                .post("/users");

        // Track created user for cleanup
        trackCreatedUser(response);

        // Display response
        response.then()
                .log().all();

        // Validate creation and data persistence
        assertCreated(response, data);
    }
}
