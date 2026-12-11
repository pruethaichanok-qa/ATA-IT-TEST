import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User18_CreateDuplicateEmailTest extends BaseTest {
    @Test
    void createDuplicateEmail() {
        Map<String,String> data = validUser();
        int id = createTestUser(data);
        Map<String,String> duplicate = validUser();
        duplicate.put("email", data.get("email"));
        Response response = given()
                .spec(apiClient.request(getToken()))
                .body(duplicate)

                .when()
                .post("/users");
        trackCreatedUser(response);
        response.then().log().all().statusCode(422);
        assertError(response, "email");
        assertUser(get(id), 200, id, data);
    }
}