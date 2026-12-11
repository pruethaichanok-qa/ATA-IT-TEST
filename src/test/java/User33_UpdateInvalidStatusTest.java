import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class User33_UpdateInvalidStatusTest extends BaseTest {

    @Test
    void updateInvalidStatus() {

        // Prepare valid test data
        Map<String, String> original = validUser();

        int id = createTestUser(original);

        // Prepare invalid status
        Map<String, String> change =
                Map.of("status", "pending");

        // Send PUT request
        Response response = given()
                .spec(apiClient.request(getToken()))
                .pathParam("id", id)
                .body(change)

                .when()
                .put("/users/{id}");

        // Validate error response
        response.then()
                .log().all()
                .statusCode(422)
                .body("field", hasItem("status"));

        // Reusable validation helper
        assertError(response, "status");

        // Verify original data remains unchanged
        assertUser(get(id), 200, id, original);
    }
}