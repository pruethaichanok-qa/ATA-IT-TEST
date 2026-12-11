import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User37_DeleteExistingUserTest extends BaseTest {
    @Test
    void deleteExistingUser() {
        int id = createTestUser();
        given()
                .spec(apiClient.request(getToken()))
                .pathParam("id", id)

                .when()
                .delete("/users/{id}")

                .then()
                .log().all()
                .statusCode(204)
                .body(is(emptyString()));
        createdIds.remove(id);
        assertMessage(get(id), 404);
    }
}