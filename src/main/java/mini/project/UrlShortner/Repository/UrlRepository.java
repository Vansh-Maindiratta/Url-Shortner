package mini.project.UrlShortner.Repository;

import mini.project.UrlShortner.Entity.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<Url, Long> {
    Optional<Url> findByShortenedURL(String shortcode);

    Optional<Url> findByOriginalURL(String originalUrl);

    Optional<Url> findByIdAndUser_Username(Long id,String username);
}
