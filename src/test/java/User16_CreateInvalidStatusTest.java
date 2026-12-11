import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User16_CreateInvalidStatusTest extends BaseTest {
    @Test
    void createInvalidStatus() {
        Map<String,String> data = validUser();
        data.put("status", "pending");
        Response response = given()
                .spec(apiClient.request(getToken()))
                .body(data)

                .when()
                .post("/users");
        trackCreatedUser(response);
        response.then().log().all().statusCode(422);
        assertError(response, "status");
    }
}