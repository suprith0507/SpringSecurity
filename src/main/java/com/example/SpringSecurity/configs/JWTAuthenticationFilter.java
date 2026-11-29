package com.example.SpringSecurity.configs;

import com.example.SpringSecurity.services.CustomerService;
import com.example.SpringSecurity.services.CustomerServiceImpl;
import java.io.IOException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

@Component
@RequiredArgsConstructor
public class JWTAuthenticationFilter
        extends OncePerRequestFilter {

    private final JWTService jwtService;
    @Qualifier("myHandler")
    private final HandlerExceptionResolver handlerExceptionResolver;

    private final CustomerServiceImpl
            userDetailsService;

    @Override
    protected void doFilterInternal(

            HttpServletRequest request,

            HttpServletResponse response,

            FilterChain filterChain)

            throws ServletException,
            IOException {

        try {
            String authHeader =
                    request.getHeader(
                            "Authorization"
                    );

            if (authHeader == null ||
                    !authHeader.startsWith(
                            "Bearer ")) {

                filterChain.doFilter(
                        request,
                        response);

                return;
            }

            String jwt =
                    authHeader.substring(7);

            String username =
                    jwtService.extractUserNamefromToken(
                            jwt
                    );

            if (username != null &&
                    SecurityContextHolder.getContext()
                            .getAuthentication()
                            == null) {

                UserDetails user =
                        userDetailsService
                                .loadUserByUsername(
                                        username);

                if (jwtService.isTokenValid(jwt, user)) {

                    UsernamePasswordAuthenticationToken
                            authentication =
                            new UsernamePasswordAuthenticationToken(
                                    user,
                                    null,
                                    user.getAuthorities());

                    SecurityContextHolder
                            .getContext()
                            .setAuthentication(
                                    authentication);
                }
            }

            filterChain.doFilter(
                    request,
                    response);
        } catch (Exception ex) {
            ex.printStackTrace();
            handlerExceptionResolver.resolveException(
                    request,
                    response,
                    null,
                    ex
            );
        }
    }

}
