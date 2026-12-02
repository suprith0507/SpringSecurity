package com.example.SpringSecurity.configs;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.SecretKey;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SpringSecurityOAuth2 {

    private final OAuthSuccessHandler oAuthSuccessHandler;
    @Value("${jwt.access.secret.key}")
    private String acessSecretkey;
    @Bean
    public SecurityFilterChain mySecurityFilterChain2(
            HttpSecurity http
            //, AuthenticationProvider authenticationProvider
            ) throws Exception {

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


    @Bean
    public JwtDecoder jwtDecoder() {


        SecretKey secretKey = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(acessSecretkey)
        );

        return NimbusJwtDecoder
                .withSecretKey(secretKey)
                .build();
    }
    }

