package org.miniproject1.users;

import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpMethod;
import org.springframework.security.authorization.AuthorizationManagers;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

import static org.springframework.security.authorization.AuthorityAuthorizationManager.hasRole;

@Configuration
@EnableMethodSecurity
//@Preauthorize
public class SecurityConfig {
//    @Bean
//    public UserDetailsService userDetailsService() {
//        UserDetailsManager userDetailsManager =
//                new InMemoryUserDetailsManager();
//        userDetailsManager.createUser(
//                User.withDefaultPasswordEncoder()
//                        .username("user")
//                        .password("password")
//                        .roles("USER")
//                        .build());
//        userDetailsManager.createUser(
//                User.withDefaultPasswordEncoder()
//                        .username("admin")
//                        .password("password")
//                        .roles("ADMIN")
//                        .build());
//        return userDetailsManager;
//    }
@Bean
UserDetailsService userService(userRepository repo) {

    return new UserDetailsService() {

        @Override
        public UserDetails loadUserByUsername(String username) {

            users user = repo.findByUsername(username);

            return user.asUser();
        }
    };
}
    @Bean
    CommandLineRunner initUsers(userRepository repository) {
        return args -> {

            if (repository.findByUsername("user") == null) {
                repository.save(
                        new users(
                                "user",
                                "{noop}password",
                                List.of(
                                        new SimpleGrantedAuthority("ROLE_USER")
                                )
                        )
                );
            }

            if (repository.findByUsername("alice") == null) {
                repository.save(
                        new users(
                                "alice",
                                "{noop}password",
                                List.of(
                                        new SimpleGrantedAuthority("ROLE_USER")
                                )
                        )
                );
            }

            if (repository.findByUsername("bob") == null) {
                repository.save(
                        new users(
                                "bob",
                                "{noop}password",
                                List.of(
                                        new SimpleGrantedAuthority("ROLE_USER")
                                )
                        )
                );
            }

            if (repository.findByUsername("admin") == null) {
                repository.save(
                        new users(
                                "admin",
                                "{noop}password",
                                List.of(
                                        new SimpleGrantedAuthority("ROLE_ADMIN")
                                )
                        )
                );
            }
        };
    }
    private final GoogleOidcUserService googleOidcUserService;
    public SecurityConfig(GoogleOidcUserService googleOidcUserService) {
        this.googleOidcUserService = googleOidcUserService;
    }

    @Bean
    SecurityFilterChain configureSecurity(HttpSecurity http)
            throws Exception {
        http
                .authorizeHttpRequests(auth -> auth


                        .requestMatchers("/resources/**", "/about", "/login").permitAll()

                        .requestMatchers("/admin/**").hasRole("ADMIN")


                        .requestMatchers(HttpMethod.GET, "/questions/**")
                        .hasAnyRole("USER", "ADMIN")

                        
                        .requestMatchers(HttpMethod.POST, "/questions/**")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.PUT, "/questions/**")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/questions/**")
                        .hasRole("ADMIN")

                        .anyRequest().authenticated()
                )
                .formLogin(Customizer.withDefaults())
                .oauth2Login(Customizer.withDefaults());
        return http.build();
    }
}