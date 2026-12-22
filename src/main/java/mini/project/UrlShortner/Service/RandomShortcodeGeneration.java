package mini.project.UrlShortner.Service;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class RandomShortcodeGeneration {
    private static final String CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    SecureRandom randomCode = new SecureRandom();
    public String randomString(int length){
        StringBuilder code = new StringBuilder(length);

        for(int i = 0; i < length; i++){
            int index = randomCode.nextInt(CHARACTERS.length());
            code.append(CHARACTERS.charAt(index));
        }

        return code.toString();
    }

}
