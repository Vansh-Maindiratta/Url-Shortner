package mini.project.UrlShortner.Service;

import jakarta.transaction.Transactional;
import mini.project.UrlShortner.Dto.UrlRequestDto;
import mini.project.UrlShortner.Dto.UrlResponseDto;
import mini.project.UrlShortner.Entity.Url;
import mini.project.UrlShortner.Repository.UrlRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

@Service
public class UrlService {
    private UrlRepository urlRepository;
    private UrlReqDtoToEntity urlReqDtoToEntity;
    private EntityToUrlResDto entityToUrlResDto;
    private RandomShortcodeGeneration randomShortcodeGeneration;

    public UrlService(UrlRepository urlRepository, EntityToUrlResDto entityToUrlResDto,
                      UrlReqDtoToEntity urlReqDtoToEntity, RandomShortcodeGeneration randomShortcodeGeneration) {
        this.urlRepository = urlRepository;
        this.entityToUrlResDto = entityToUrlResDto;
        this.urlReqDtoToEntity = urlReqDtoToEntity;
        this.randomShortcodeGeneration = randomShortcodeGeneration;
    }

    @Transactional
    public UrlResponseDto addUser(UrlRequestDto urlRequestDto){

        Optional<Url> available = urlRepository.findByOriginalURL(urlRequestDto.getOriginalURL());
        if(available.isEmpty()){
            Url url = urlReqDtoToEntity.toEntity(urlRequestDto);
            Url savedUrl = urlRepository.save(url);

            Long id = savedUrl.getId();
            String morseCode = randomShortcodeGeneration.randomString(8) + id;
            String shortURL = morseCode;
            url.setShortenedURL(shortURL);
            urlRepository.save(url);
            return entityToUrlResDto.toDto(url);
        }

        Url url = available.get();
        url.setIsActive(true);
        url.setExpiresAt(Instant.now().plus(10, ChronoUnit.DAYS));
        return entityToUrlResDto.toDto(url);
    }

    @Transactional
    public UrlResponseDto searchUrl(String originalUrl) {
        Url url = urlRepository.findByOriginalURL(originalUrl)
                .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                            "Resource Not found"
                        )
                );

        return entityToUrlResDto.toDto(url);
    }

    @Transactional
    public String redirectURL(String shortcode) {
        Url url = urlRepository.findByShortenedURL(shortcode)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "URL Not Found"
                ));

        if(!url.getIsActive() || !url.getExpiresAt().isAfter(Instant.now())){
            throw new ResponseStatusException(
                    HttpStatus.GONE, "URL expired"
            );
        }

        return url.getOriginalURL();
    }

    @Transactional
    public void deleteUrl(Long id, String username) {

        Url url = urlRepository
                .findByIdAndUser_Username(id, username)
                .orElseThrow(() ->
                        new RuntimeException("URL not found")
                );

        urlRepository.delete(url);
    }
}
