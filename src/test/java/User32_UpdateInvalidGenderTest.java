import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User32_UpdateInvalidGenderTest extends BaseTest {
    @Test
    void updateInvalidGender() {
        Map<String,String> original = validUser();
        int id = createTestUser(original);
        Response response = given()
                .spec(apiClient.request(getToken()))
                .pathParam("id", id)
                .body(Map.of("gender", "invalid"))

                .when()
                .put("/users/{id}");
        response.then().log().all().statusCode(422);
        assertError(response, "gender");
        assertUser(get(id), 200, id, original);
    }
}