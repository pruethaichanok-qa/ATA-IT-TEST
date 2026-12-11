import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User03_GetNonexistentUserTest extends BaseTest {
    @Test
    void getNonexistentUser() {
        int id = deletedUserId();

        given()
                .spec(apiClient.request(getToken()))
                .pathParam("id", id)

                .when()
                .get("/users/{id}")

                .then()
                .log().all()
                .statusCode(404)
                .body("message", not(isEmptyOrNullString()));
    }
}