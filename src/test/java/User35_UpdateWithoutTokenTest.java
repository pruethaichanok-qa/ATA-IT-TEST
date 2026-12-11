
import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.Map;

import static io.restassured.RestAssured.*;

public class User35_UpdateWithoutTokenTest extends BaseTest {

    @Test
    void updateWithoutToken() {

        // Prepare valid test data
        Map<String, String> original = validUser();

        int id = createTestUser(original);

        // Verify user exists before unauthorized update
        assertUser(get(id), 200, id, original);

        // Prepare updated data
        Map<String, String> change =
                Map.of("name", "Unauthorized Update");

        // Send PUT request without authentication
        Response response = given()
                .spec(apiClient.request(null))
                .pathParam("id", id)
                .body(change)

                .when()
                .put("/users/{id}");

        // Display API response
        response.then()
                .log().all();

        // Validate observed unauthorized response
        assertMessage(response, 404);

        // Verify original data remains unchanged
        assertUser(get(id), 200, id, original);
    }
}
