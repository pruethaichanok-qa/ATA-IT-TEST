import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User06_FilterStatusTest extends BaseTest {
    @Test
    void filterStatus() {
        given()
                .spec(apiClient.request(null))
                .queryParam("status", "inactive")

                .when()
                .get("/users")

                .then()
                .log().all()
                .statusCode(200)
                .body("$", not(empty()))
                .body("status", everyItem(equalTo("inactive")));
    }
}