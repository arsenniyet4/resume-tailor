package io.github.arsenniyet4.resumetailor.user;

import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

@Service
public class GoogleUserService extends OidcUserService {

    private final UserRepository userRepository;

    public GoogleUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {
        OidcUser oidcUser = super.loadUser(userRequest);

        userRepository.findByGoogleSub(oidcUser.getSubject())
                .orElseGet(() -> userRepository.save(new User(
                        oidcUser.getSubject(),
                        oidcUser.getEmail(),
                        oidcUser.getFullName())));

        return oidcUser;
    }
}
