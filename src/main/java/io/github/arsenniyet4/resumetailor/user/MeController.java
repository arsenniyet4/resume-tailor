package io.github.arsenniyet4.resumetailor.user;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MeController {

    private final UserRepository userRepository;

    public MeController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/me")
    public MeResponse me(@AuthenticationPrincipal OidcUser principal) {
        User user = userRepository.findByGoogleSub(principal.getSubject())
                .orElseThrow();

        return new MeResponse(user.getId(), user.getEmail(), user.getName());
    }

    public record MeResponse(Long id, String email, String name) {
    }
}
