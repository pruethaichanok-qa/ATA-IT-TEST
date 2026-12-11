import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record UserRequest(

        String name,
        String email,
        String gender,
        String status

) {}