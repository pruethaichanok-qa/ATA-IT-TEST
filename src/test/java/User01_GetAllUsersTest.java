import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class User01_GetAllUsersTest extends BaseTest {

    @Test
    void getAllUsers() {

        given()
                .spec(apiClient.request(null))

                .when()
                .get("/users")

                .then()
                .log().all()
                .statusCode(200)
                .body("$", not(empty()))
                .body("id", everyItem(notNullValue()));
    }
}