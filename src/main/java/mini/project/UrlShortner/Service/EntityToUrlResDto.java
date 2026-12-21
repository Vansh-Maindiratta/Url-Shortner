package mini.project.UrlShortner.Service;

import mini.project.UrlShortner.Dto.UrlResponseDto;
import mini.project.UrlShortner.Entity.Url;
import org.springframework.stereotype.Component;

@Component
public class EntityToUrlResDto {
    public UrlResponseDto toDto(Url url){
        UrlResponseDto urlResponseDto = new UrlResponseDto();
        urlResponseDto.setCreatedAt(url.getCreatedAt());
        urlResponseDto.setShortenedURL(url.getShortenedURL());
        urlResponseDto.setExpiresAt(url.getExpiresAt());
        return urlResponseDto;
    }
}