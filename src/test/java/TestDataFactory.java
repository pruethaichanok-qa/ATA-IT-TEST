import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TestDataFactory {

    public static String uniqueEmail() {

        return "qa." + UUID.randomUUID()
                + "@example.com";
    }

    public static UserRequest validUserRequest() {

        return new UserRequest(
                "QA Automation Test",
                uniqueEmail(),
                "female",
                "active"
        );
    }

    public static Map<String, String> validUser() {

        Map<String, String> data = new HashMap<>();

        data.put("name", "QA Automation Test");
        data.put("email", uniqueEmail());
        data.put("gender", "female");
        data.put("status", "active");

        return data;
    }
}