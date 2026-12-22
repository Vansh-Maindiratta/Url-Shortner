package mini.project.UrlShortner.Service;

import mini.project.UrlShortner.Dto.RegisterRequestDto;
import mini.project.UrlShortner.Entity.User;
import mini.project.UrlShortner.Enum.Roles;
import mini.project.UrlShortner.Repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(RegisterRequestDto request){
        if(userRepository.existsByUserName(request.getUserName())){
            throw new IllegalArgumentException(
                    "Username already exists"
            );
        }
        if(userRepository.existsByEmail(request.getEmail())){
            throw new IllegalArgumentException(
                    "Email already exists"
            );
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );
        user.setUserName(request.getUserName());
        user.setRole(Roles.ROLE_USER);
        userRepository.save(user);
    }
}