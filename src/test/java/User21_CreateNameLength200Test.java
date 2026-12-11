import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User21_CreateNameLength200Test extends BaseTest {
    @Test
    void createNameLength200() {
        UserRequest data = new UserRequest("A".repeat(200), uniqueEmail(), "female", "active");
        Response response = given()
                .spec(apiClient.request(getToken()))
                .body(data)

                .when()
                .post("/users");
        trackCreatedUser(response);
        response.then().log().all();
        assertCreated(response, data);
    }
}