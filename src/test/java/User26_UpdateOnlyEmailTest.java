import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User26_UpdateOnlyEmailTest extends BaseTest {
    @Test
    void updateOnlyEmail() {
        Map<String,String> original = validUser();
        int id = createTestUser(original);
        Map<String,String> change = Map.of("email", uniqueEmail());
        Map<String,String> expected = new HashMap<>(original);
        expected.putAll(change);
        Response response = given()
                .spec(apiClient.request(getToken()))
                .pathParam("id", id)
                .body(change)

                .when()
                .put("/users/{id}");
        response.then().log().all().statusCode(200);
        assertUser(response, 200, id, expected);
        assertUser(get(id), 200, id, expected);
    }
}