import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User19_CreateWithoutTokenTest extends BaseTest {
    @Test
    void createWithoutToken() {
        Response response = given()
                .spec(apiClient.request(null))
                .body(validUser())

                .when()
                .post("/users");
        trackCreatedUser(response);
        response.then().log().all().statusCode(401);
        assertMessage(response, 401);
    }
}