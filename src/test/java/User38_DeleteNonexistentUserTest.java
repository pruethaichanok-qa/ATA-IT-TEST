import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User38_DeleteNonexistentUserTest extends BaseTest {
    @Test
    void deleteNonexistentUser() {
        int id = deletedUserId();
        Response response = given()
                .spec(apiClient.request(getToken()))
                .pathParam("id", id)

                .when()
                .delete("/users/{id}");
        response.then().log().all().statusCode(404);
        assertMessage(response, 404);
    }
}