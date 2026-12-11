import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User02_GetExistingUserTest extends BaseTest {
    @Test
    void getExistingUser() {
        Map<String, String> data = validUser();
        int id = createTestUser(data);

        Response response = given()
                .spec(apiClient.request(getToken()))
                .pathParam("id", id)

                .when()
                .get("/users/{id}");

        response.then().log().all().statusCode(200);
        assertUser(response, 200, id, data);
    }
}