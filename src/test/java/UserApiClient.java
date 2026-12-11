import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class UserApiClient {

    private final String baseUrl;

    public UserApiClient(String baseUrl) {

        this.baseUrl = baseUrl;
    }

    // Reusable request configuration
    public RequestSpecification request(String token) {

        RequestSpecification request = given()
                .baseUri(baseUrl)
                .contentType("application/json")
                .accept("application/json");

        if (token == null) {

            return request.auth().none();
        }

        return request.auth().oauth2(token);
    }

    // GET all users
    public Response getAllUsers(String token) {

        return request(token)
                .when()
                .get("/users");
    }

    // GET existing user
    public Response getUser(int id, String token) {

        return request(token)
                .pathParam("id", id)
                .when()
                .get("/users/{id}");
    }

    // POST create user
    public Response createUser(Object data, String token) {

        return request(token)
                .body(data)
                .when()
                .post("/users");
    }

    // PUT update user
    public Response updateUser(
            int id, Object data, String token) {

        return request(token)
                .pathParam("id", id)
                .body(data)
                .when()
                .put("/users/{id}");
    }

    // DELETE user
    public Response deleteUser(int id, String token) {

        return request(token)
                .pathParam("id", id)
                .when()
                .delete("/users/{id}");
    }
}