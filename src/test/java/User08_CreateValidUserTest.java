import org.junit.jupiter.api.Test;
import io.restassured.response.Response;
import java.util.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class User08_CreateValidUserTest extends BaseTest {

    @Test
    void createValidUser() {

        // Prepare test data
        Map<String, String> data = new HashMap<>();

        data.put("name", "TEST T01");
        data.put("email", "T01@qa.com");
        data.put("gender", "male");
        data.put("status", "active");

        // POST - Create a new user
        Response response = given()
                .baseUri(BASE_URL)
                .auth().oauth2(getToken())
                .contentType("application/json")
                .body(data)

                .when()
                .post("/users");

        // Store the created user ID for cleanup
        if (response.statusCode() == 201) {
            createdIds.add(response.jsonPath().getInt("id"));
        }

        // Validate POST response
        response.then()
                .log().all()
                .statusCode(201)
                .body("id", notNullValue())
                .body("name", equalTo(data.get("name")))
                .body("email", equalTo(data.get("email")))
                .body("gender", equalTo(data.get("gender")))
                .body("status", equalTo(data.get("status")));

        // Extract the generated user ID
        int id = response.jsonPath().getInt("id");

        System.out.println("Created User ID: " + id);

        // GET - Verify the created user
        given()
                .baseUri(BASE_URL)
                .auth().oauth2(getToken())
                .pathParam("id", id)

                .when()
                .get("/users/{id}")

                .then()
                .log().all()
                .statusCode(200)
                .body("id", equalTo(id))
                .body("name", equalTo(data.get("name")))
                .body("email", equalTo(data.get("email")))
                .body("gender", equalTo(data.get("gender")))
                .body("status", equalTo(data.get("status")));
    }
}