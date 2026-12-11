import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User14_CreateInvalidEmailTest extends BaseTest {
    @Test
    void createInvalidEmail() {
        Map<String,String> data = validUser();
        data.put("email", "invalid-email");
        Response response = given()
                .spec(apiClient.request(getToken()))
                .body(data)

                .when()
                .post("/users");
        trackCreatedUser(response);
        response.then().log().all().statusCode(422);
        assertError(response, "email");
    }
}