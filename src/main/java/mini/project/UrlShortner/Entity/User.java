package mini.project.UrlShortner.Entity;

import jakarta.persistence.*;
import lombok.Data;
import mini.project.UrlShortner.Enum.Roles;

@Data
@Table(name = "USER_DATA")
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String userName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private Roles role;
}
