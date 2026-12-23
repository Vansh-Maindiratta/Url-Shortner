package mini.project.UrlShortner.Service;

import jakarta.transaction.Transactional;
import mini.project.UrlShortner.Dto.UrlRequestDto;
import mini.project.UrlShortner.Dto.UrlResponseDto;
import mini.project.UrlShortner.Entity.Url;
import mini.project.UrlShortner.Entity.User;
import mini.project.UrlShortner.Exception.ResourceNotFoundException;
import mini.project.UrlShortner.Repository.UrlRepository;
import mini.project.UrlShortner.Repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UrlService {
    private UrlRepository urlRepository;
    private UrlReqDtoToEntity urlReqDtoToEntity;
    private EntityToUrlResDto entityToUrlResDto;
    private RandomShortcodeGeneration randomShortcodeGeneration;
    private UserRepository userRepository;

    public UrlService(UrlRepository urlRepository, UrlReqDtoToEntity urlReqDtoToEntity, EntityToUrlResDto entityToUrlResDto, RandomShortcodeGeneration randomShortcodeGeneration, UserRepository userRepository) {
        this.urlRepository = urlRepository;
        this.urlReqDtoToEntity = urlReqDtoToEntity;
        this.entityToUrlResDto = entityToUrlResDto;
        this.randomShortcodeGeneration = randomShortcodeGeneration;
        this.userRepository = userRepository;
    }

    @Transactional
    public UrlResponseDto addUser(UrlRequestDto urlRequestDto, String username){
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Optional<Url> available = urlRepository.findByOriginalURLAndUser(urlRequestDto.getOriginalURL(), user);

        if(available.isEmpty()){
            Url url = urlReqDtoToEntity.toEntity(urlRequestDto);
            url.setUser(user);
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
                .findByIdAndUser_UserName(id, username)
                .orElseThrow(() ->
                        new RuntimeException("URL not found")
                );

        urlRepository.delete(url);
    }

    @Transactional
    public List<UrlResponseDto> getMyUrls(String username) {

        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        List<Url> allUrl= urlRepository.findURLByUser(user, Instant.now());

        List<UrlResponseDto> response = new ArrayList<>();

        for (Url url : allUrl) {
            UrlResponseDto dto = entityToUrlResDto.toDto(url);
            response.add(dto);
        }

        return response;
    }
}
