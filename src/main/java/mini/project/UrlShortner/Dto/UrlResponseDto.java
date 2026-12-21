package mini.project.UrlShortner.Dto;

import lombok.Data;

import java.time.Instant;

@Data
public class UrlResponseDto {
    private String ShortenedURL;

    private Instant createdAt;

    private Instant expiresAt;
}
