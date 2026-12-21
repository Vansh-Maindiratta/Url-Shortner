package mini.project.UrlShortner.Dto;

import lombok.Data;

import java.time.Instant;

@Data
public class UserResponseDto {
    private String ShortenedURL;

    private Instant createdAt;
}
