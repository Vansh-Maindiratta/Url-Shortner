package mini.project.UrlShortner.Controller;

import jakarta.validation.Valid;
import mini.project.UrlShortner.Dto.LoginRequestDto;
import mini.project.UrlShortner.Dto.RegisterRequestDto;
import mini.project.UrlShortner.Dto.TokenResponseDto;
import mini.project.UrlShortner.Service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController{

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequestDto request){
        authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("User Registered Successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDto> login(@Valid @RequestBody LoginRequestDto request){
        TokenResponseDto response = authService.login(request);
        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }


}