import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User36_UpdateWithInvalidTokenTest extends BaseTest {
    @Test
    void updateWithInvalidToken() {
        Map<String,String> original = validUser();
        int id = createTestUser(original);
        assertUser(get(id), 200, id, original);
        Response response = given()
                .spec(apiClient.request("invalid-token-123"))
                .pathParam("id", id)
                .body(Map.of("name", "Unauthorized Update"))

                .when()
                .put("/users/{id}");
        response.then().log().all();
        assertUser(get(id), 200, id, original);
        assertMessage(response, 401);
    }
}