import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User24_UpdateDuplicateEmailTest extends BaseTest {
    @Test
    void updateDuplicateEmail() {
        Map<String,String> first = validUser();
        createTestUser(first);
        Map<String,String> second = validUser();
        int id = createTestUser(second);
        Response response = given()
                .spec(apiClient.request(getToken()))
                .pathParam("id", id)
                .body(Map.of("email", first.get("email")))

                .when()
                .put("/users/{id}");
        response.then().log().all().statusCode(422);
        assertError(response, "email");
        assertUser(get(id), 200, id, second);
    }
}