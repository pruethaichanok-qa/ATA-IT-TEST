import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User09_CreateEmptyBodyTest extends BaseTest {
    @Test
    void createEmptyBody() {
        Response r = given()
                .spec(apiClient.request(getToken()))
                .body(Map.of())

                .when()
                .post("/users");
        trackCreatedUser(r);
        r.then().log().all();
        for (String field : List.of("name", "email", "gender", "status")) {
            assertError(r, field);
        }
    }
}