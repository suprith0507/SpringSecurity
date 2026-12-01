package com.example.SpringSecurity.configs;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SpringSecurityOAuth2 {

    private final OAuthSuccessHandler oAuthSuccessHandler;
    @Bean
    public SecurityFilterChain mySecurityFilterChain2(
            HttpSecurity http, AuthenticationProvider authenticationProvider) throws Exception {

           return http.csrf(a ->a.disable())
                   //.sessionManagement(b->b.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                   .authorizeHttpRequests(c->c.requestMatchers("/auth/login","/login").permitAll().anyRequest().authenticated())
                   .oauth2Login(d->d.failureUrl("/login?error=true")
                                                                    .successHandler(oAuthSuccessHandler)
                    )
                   .oauth2ResourceServer(g->g.jwt(Customizer.withDefaults()))
                   .build();
           //use oauth2ResourceServer in place of custom jwt filter
    }
    }

