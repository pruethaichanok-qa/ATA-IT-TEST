import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User05_Pagination100Test extends BaseTest {
    @Test
    void pagination100() {
        given()
                .spec(apiClient.request(null))
                .queryParam("page", 1)
                .queryParam("per_page", 100)

                .when()
                .get("/users")

                .then()
                .log().all()
                .statusCode(200)
                .body("$", hasSize(100))
                .body("id", everyItem(notNullValue()));
    }
}