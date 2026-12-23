package mini.project.UrlShortner.Repository;

import mini.project.UrlShortner.Entity.Url;
import mini.project.UrlShortner.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<Url, Long> {
    Optional<Url> findByShortenedURL(String shortcode);


    Optional<Url> findByOriginalURLAndUser(String originalUrl, User user);

    Optional<Url> findByIdAndUser_UserName(Long id, String userName);

    @Query(
            """
                    Select u From Url u
                    Where u.user = :user
                    And u.isActive = true
                    And u.expiresAt > :currentTime
            """
    )
    List<Url> findURLByUser(@Param("user")User user, @Param("currentTime") Instant currentTime);
}
