import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User07_FilterGenderTest extends BaseTest {
    @Test
    void filterGender() {
        given()
                .spec(apiClient.request(null))
                .queryParam("gender", "female")

                .when()
                .get("/users")

                .then()
                .log().all()
                .statusCode(200)
                .body("$", not(empty()))
                .body("gender", everyItem(equalTo("female")));
    }
}