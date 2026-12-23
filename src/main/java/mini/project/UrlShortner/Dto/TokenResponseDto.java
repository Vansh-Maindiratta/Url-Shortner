package mini.project.UrlShortner.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TokenResponseDto {
    String accessToken;
    String tokenType;
    long expiresIn;
}
