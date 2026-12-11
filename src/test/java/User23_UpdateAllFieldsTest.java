import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User23_UpdateAllFieldsTest extends BaseTest {
    @Test
    void updateAllFields() {
        int id = createTestUser();
        UserRequest data = new UserRequest("Updated User", uniqueEmail(), "male", "inactive");
        Response response = given()
                .spec(apiClient.request(getToken()))
                .pathParam("id", id)
                .body(data)

                .when()
                .put("/users/{id}");
        response.then().log().all();
        response.then().body("id", equalTo(id));
        AssertionUtils.assertModelResponse(response, 200, data);
        Response retrieved = get(id);
        retrieved.then().body("id", equalTo(id));
        AssertionUtils.assertModelResponse(retrieved, 200, data);
    }
}