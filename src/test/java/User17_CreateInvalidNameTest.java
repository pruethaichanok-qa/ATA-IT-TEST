import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User17_CreateInvalidNameTest extends BaseTest {
    @Test
    void createInvalidName() {
        Map<String,String> data = validUser();
        data.put("name", "A".repeat(201));
        Response response = given()
                .spec(apiClient.request(getToken()))
                .body(data)

                .when()
                .post("/users");
        trackCreatedUser(response);
        response.then().log().all().statusCode(422);
        assertError(response, "name");
    }
}