package com.example.SpringSecurity.configs;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class OAuthSuccessHandler  extends SimpleUrlAuthenticationSuccessHandler {
    private final JWTService jwtService;
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
       // super.onAuthenticationSuccess(request, response, authentication);
        logger.info(request);

        OAuth2AuthenticationToken token =
                (OAuth2AuthenticationToken) authentication;

        OidcUser user =
                (OidcUser) token.getPrincipal();

        String email =
                user.getEmail();
        String name =
                user.getFullName();

        String picture =
                user.getPicture();

        String sub =
                user.getSubject();

        String accessToken =
                jwtService.generateJWTToken(name);

        Cookie cookie =
                new Cookie("accessToken", accessToken);

        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath("/");
        cookie.setMaxAge(3600);

        response.addCookie(cookie);

        getRedirectStrategy()
                .sendRedirect(request,response,"/auth/home");

    }
}
