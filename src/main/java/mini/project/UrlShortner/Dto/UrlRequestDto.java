package mini.project.UrlShortner.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.Instant;

@Data
public class UrlRequestDto {

    @NotBlank(message = "The URL field cannot be blank")
    private String originalURL;

    private Instant expiresAt;
}