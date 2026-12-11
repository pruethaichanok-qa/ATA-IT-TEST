import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User31_UpdateInvalidEmailTest extends BaseTest {
    @Test
    void updateInvalidEmail() {
        Map<String,String> original = validUser();
        int id = createTestUser(original);
        Response response = given()
                .spec(apiClient.request(getToken()))
                .pathParam("id", id)
                .body(Map.of("email", "invalid-email"))

                .when()
                .put("/users/{id}");
        response.then().log().all().statusCode(422);
        assertError(response, "email");
        assertUser(get(id), 200, id, original);
    }
}