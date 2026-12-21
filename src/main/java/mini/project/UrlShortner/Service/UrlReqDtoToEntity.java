package mini.project.UrlShortner.Service;

import mini.project.UrlShortner.Dto.UrlRequestDto;
import mini.project.UrlShortner.Entity.Url;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Component
public class UrlReqDtoToEntity {
    public Url toEntity(UrlRequestDto urlRequestDto){
        Url url = new Url();
        url.setCreatedAt(Instant.now());
        url.setOriginalURL(urlRequestDto.getOriginalURL());
        url.setIsActive(true);

        if (urlRequestDto.getExpiresAt() != null){
            url.setExpiresAt(urlRequestDto.getExpiresAt());
        }else{
            url.setExpiresAt(Instant.now().plus(10, ChronoUnit.DAYS));
        }
        return url;
    }
}
