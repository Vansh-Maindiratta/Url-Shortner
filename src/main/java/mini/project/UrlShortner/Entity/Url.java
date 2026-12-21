package mini.project.UrlShortner.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Data
@Table(name = "URL_DATA")
@Entity
public class Url {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String OriginalURL;

    @Column(nullable = false, unique = true)
    private String ShortenedURL;

    private Boolean isActive;

    private Instant createdAt;

    private Instant expiresAt;
}
