package com.petfamily.security;

import com.petfamily.services.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class WebSecurityConfig {
    private final CustomUserDetailsService userDetailsService;

    public WebSecurityConfig(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
            throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/pets/auth", "/pets/register", "/pets/home", "/css/**", "/js/**", "/image/**").permitAll()
                        .requestMatchers("/pets/admin/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers("/pets/user/**").hasAuthority("ROLE_USER")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/pets/auth")
                        .loginProcessingUrl("/pets/login")
                        .successHandler((request, response, authentication) -> {
                            var authorities = authentication.getAuthorities();
                            String redirectUrl = "/pets/home";

                            // Lưu userId vào session
                            Object principal = authentication.getPrincipal();
                            if (principal instanceof CustomUserDetails user) {
                                request.getSession().setAttribute("userId", user.getId());
                            }

                            for (var auth : authorities) {
                                if (auth.getAuthority().equals("ROLE_ADMIN")) {
                                    redirectUrl = "/pets/admin/dashboard";
                                    break;
                                } else if (auth.getAuthority().equals("ROLE_USER")) {
                                    redirectUrl = "/pets/home";
                                    break;
                                }
                            }

                            response.sendRedirect(redirectUrl);
                        })
                        .failureUrl("/pets/auth?loginError")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")                     // URL xử lý logout (mặc định là /logout)
                        .logoutSuccessUrl("/pets/auth?logout")    // quay lại login
                        .invalidateHttpSession(true)              // hủy session
                        .deleteCookies("JSESSIONID")              // xóa cookie
                        .permitAll()
                );
        return http.build();
    }
}
