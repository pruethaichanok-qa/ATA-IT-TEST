import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User20_CreateWithInvalidTokenTest extends BaseTest {
    @Test
    void createWithInvalidToken() {
        Response response = given()
                .spec(apiClient.request("invalid-token-123"))
                .body(validUser())

                .when()
                .post("/users");
        trackCreatedUser(response);
        response.then().log().all().statusCode(401);
        assertMessage(response, 401);
    }
}