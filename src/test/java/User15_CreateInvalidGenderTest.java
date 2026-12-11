import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class User15_CreateInvalidGenderTest extends BaseTest {
    @Test
    void createInvalidGender() {
        Map<String,String> data = validUser();
        data.put("gender", "invalid");
        Response response = given()
                .spec(apiClient.request(getToken()))
                .body(data)

                .when()
                .post("/users");
        trackCreatedUser(response);
        response.then().log().all().statusCode(422);
        assertError(response, "gender");
    }
}