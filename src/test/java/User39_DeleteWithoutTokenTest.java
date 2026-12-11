
import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.Map;

import static io.restassured.RestAssured.*;

public class User39_DeleteWithoutTokenTest extends BaseTest {

    @Test
    void deleteWithoutToken() {

        // Prepare valid test data
        Map<String, String> original = validUser();

        int id = createTestUser(original);

        // Verify user exists before unauthorized deletion
        assertUser(get(id), 200, id, original);

        // Send DELETE request without authentication
        Response response = given()
                .spec(apiClient.request(null))
                .pathParam("id", id)

                .when()
                .delete("/users/{id}");

        // Display API response
        response.then()
                .log().all();

        // Validate observed unauthorized response
        assertMessage(response, 404);

        // Verify user still exists and remains unchanged
        assertUser(get(id), 200, id, original);
    }
}
