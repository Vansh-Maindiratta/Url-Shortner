package mini.project.UrlShortner.Dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.validator.constraints.URL;

import java.time.Instant;

@Data
public class UrlRequestDto {

    @NotBlank(message = "The URL field cannot be blank")
    @URL
    private String originalURL;

    @Future(message = "Expiry time must be in the future")
    private Instant expiresAt;
}