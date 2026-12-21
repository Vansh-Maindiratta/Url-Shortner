package mini.project.UrlShortner.Dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.Instant;

@Data
public class UserRequestDto{

    @NotNull(message = "The URL field cannot be blank")
    private String OriginalURL;

    private Instant expiresAt;
}