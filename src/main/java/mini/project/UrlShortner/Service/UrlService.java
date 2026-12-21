package mini.project.UrlShortner.Service;

import jakarta.transaction.Transactional;
import mini.project.UrlShortner.Dto.UrlRequestDto;
import mini.project.UrlShortner.Dto.UrlResponseDto;
import mini.project.UrlShortner.Entity.Url;
import mini.project.UrlShortner.Repository.UrlRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;
import java.util.UUID;

@Service
public class UrlService {
    private UrlRepository urlRepository;
    private UrlReqDtoToEntity urlReqDtoToEntity;
    private EntityToUrlResDto entityToUrlResDto;

    public UrlService(UrlRepository urlRepository, UrlReqDtoToEntity urlReqDtoToEntity, EntityToUrlResDto entityToUrlResDto) {
        this.urlRepository = urlRepository;
        this.urlReqDtoToEntity = urlReqDtoToEntity;
        this.entityToUrlResDto = entityToUrlResDto;
    }

    @Transactional
    public UrlResponseDto addUser(UrlRequestDto urlRequestDto){
        String random = UUID.randomUUID().toString()
                                         .substring(0,8);

        Url url = urlReqDtoToEntity.toEntity(urlRequestDto);

        Url savedUrl = urlRepository.save(url);

        Long id = savedUrl.getId();
        String morseUrl = random + id;
        url.setShortenedURL(morseUrl);
        urlRepository.save(url);

        return entityToUrlResDto.toDto(url);
    }

    public UrlResponseDto searchUrl(String originalUrl) {
        Optional<Url> UrlData = urlRepository.findByOriginalURL(originalUrl);

        Url neededUrl = null;
        if(UrlData.isPresent()){
            neededUrl = UrlData.get();
            UrlResponseDto urlResponseDto = new UrlResponseDto();
            urlResponseDto.setShortenedURL(neededUrl.getShortenedURL());
            urlResponseDto.setExpiresAt(neededUrl.getExpiresAt());
            urlResponseDto.setCreatedAt(neededUrl.getCreatedAt());

            return urlResponseDto;
        }else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Not Found!!");
        }
    }
}
