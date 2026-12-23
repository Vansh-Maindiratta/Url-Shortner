package mini.project.UrlShortner.Controller;

import jakarta.validation.Valid;
import mini.project.UrlShortner.Dto.UrlRequestDto;
import mini.project.UrlShortner.Dto.UrlResponseDto;
import mini.project.UrlShortner.Entity.User;
import mini.project.UrlShortner.Service.UrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;


@RestController
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    //Save Url
    @PostMapping("/api/url")
    public ResponseEntity<UrlResponseDto> createUrl(@Valid @RequestBody UrlRequestDto urlRequestDto, @AuthenticationPrincipal Jwt jwt){
        UrlResponseDto urlResponseDto = urlService.addUser(urlRequestDto, jwt.getSubject());
        return new ResponseEntity<>(urlResponseDto, HttpStatus.CREATED);
    }

    //Redirect Url
    @GetMapping("/{shortcode}")
    public ResponseEntity<Void> redirectionURL(@PathVariable String shortcode){
        String originalURL = urlService.redirectURL(shortcode);
        return ResponseEntity
                .status(HttpStatus.TEMPORARY_REDIRECT)
                .location(URI.create(originalURL))
                .build();
    }

    //Url Info
    @GetMapping("/api/url")
    public ResponseEntity<UrlResponseDto> aboutURL(@Valid @RequestBody UrlRequestDto urlRequestDto){
        UrlResponseDto urlResponseDto = urlService.searchUrl(urlRequestDto.getOriginalURL());
        return new ResponseEntity<>(urlResponseDto, HttpStatus.OK);
    }

    @DeleteMapping("/api/url/{id}")
    public ResponseEntity<Void> deleteUrl(
            @PathVariable Long id,
            @AuthenticationPrincipal Jwt jwt) {

        urlService.deleteUrl(id, jwt.getSubject());

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/api/urls/my-urls")
    public ResponseEntity<List<UrlResponseDto>> getMyUrls(@AuthenticationPrincipal Jwt jwt){
        return ResponseEntity.ok(
                urlService.getMyUrls(jwt.getSubject())
        );
    }
}
