package mini.project.UrlShortner.Controller;

import mini.project.UrlShortner.Dto.UrlRequestDto;
import mini.project.UrlShortner.Dto.UrlResponseDto;
import mini.project.UrlShortner.Service.UrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/url")
public class UrlController {

    private UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping
    public ResponseEntity<UrlResponseDto> createUrl(@RequestBody UrlRequestDto urlRequestDto){
        UrlResponseDto urlResponseDto = urlService.addUser(urlRequestDto);
        return new ResponseEntity<>(urlResponseDto, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<UrlResponseDto> retrieveUrl(@RequestParam("url") String originalURL){
        UrlResponseDto urlResponseDto = urlService.searchUrl(originalURL);
        return new ResponseEntity<>(urlResponseDto, HttpStatus.CREATED);
    }
}
