package org.miniproject1.users;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class GoogleOidcUserService implements OAuth2UserService<OidcUserRequest, OidcUser> {

    private final userRepository repo;

    private final OidcUserService delegate = new OidcUserService();

    public GoogleOidcUserService(userRepository repo) {
        this.repo = repo;
    }

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest) {

        OidcUser oidcUser = delegate.loadUser(userRequest);

        String googleId = oidcUser.getSubject();
        String email = oidcUser.getEmail();

        users user = repo.findByGoogleId(googleId);

        if (user == null) {
            user = repo.findByEmail(email);
        }

        if (user == null) {

            user = new users(
                    email,
                    "{noop}google",
                    List.of(new SimpleGrantedAuthority("ROLE_USER"))
            );

            user.setEmail(email);
            user.setGoogleId(googleId);

            user = repo.save(user);

        } else {

            if (user.getGoogleId() == null) {
                user.setGoogleId(googleId);
                repo.save(user);
            }
        }

        Set<GrantedAuthority> authorities =
                new HashSet<>(oidcUser.getAuthorities());

        authorities.addAll(user.getAuthorities());

        return new DefaultOidcUser(
                authorities,
                oidcUser.getIdToken(),
                oidcUser.getUserInfo()
        );
    }
}