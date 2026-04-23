package com.example.abc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests((auth) -> auth
                        .requestMatchers("/", "/api/auth/**", 
                                "/member/login", "/member/signup", "/member/user", 
                                "/post/findall/**", "/post/data/findall/**"
                        ).permitAll()
                        .requestMatchers("/admin").hasRole("ADMIN")
                        .requestMatchers("/my/**").hasAnyRole("ADMIN", "USER")
                        .anyRequest().authenticated())
                .formLogin((auth) -> auth
                        .loginPage("/member/login")
                        .loginProcessingUrl("/member/loginProcess")
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .defaultSuccessUrl("/post/findall", true)
                        .permitAll()
                )
                .logout((auth) -> auth
                        .logoutUrl("/member/logout")
                        .logoutSuccessUrl("/post/findall")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID"))
                .csrf((auth) -> auth.disable())
                .build();
    }

    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }
}