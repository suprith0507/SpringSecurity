package com.example.SpringSecurity.controllers;

import com.example.SpringSecurity.configs.JWTService;
import com.example.SpringSecurity.dtos.LoginDTO;
import com.example.SpringSecurity.dtos.LoginResponseDTO;
import com.example.SpringSecurity.entities.UserSession;
import com.example.SpringSecurity.exceptions.CustomerNotFoundException;
import com.example.SpringSecurity.repositories.UserSessionRepository;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path="/auth")
@RequiredArgsConstructor
public class AuthenticationController {


    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final UserSessionRepository userSessionRepository;
    private final JWTService jwtService;


    @GetMapping("/home") //redirect here when authentication success
    public ResponseEntity<LoginResponseDTO> home(@CookieValue("accessToken") String accessToken) {
        return new ResponseEntity<>( new LoginResponseDTO (accessToken,accessToken), HttpStatus.OK);
    }

    @PostMapping(path="/login")
    public ResponseEntity<LoginResponseDTO> validateUserDetails (@RequestBody LoginDTO loginBean, HttpServletResponse response)
    {

        Authentication authentication =authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginBean.getUsername(),loginBean.getPassword()));

        UserDetails user =
                (UserDetails) authentication.getPrincipal();

         UserSession userSession= userSessionRepository.findByUserName(user.getUsername()).orElse(null);
        if ( userSession != null && !userSession.isRevoked()) throw new CustomerNotFoundException("Duplicate Login not allowed");

        String accessToken=jwtService.generateJWTToken(loginBean.getUsername());




        String sessionId =
                UUID.randomUUID().toString();

        String deviceId =
                UUID.randomUUID().toString();

        String refreshToken=jwtService.generateRefreshJWTToken(loginBean.getUsername(),sessionId);

        UserSession session = new UserSession();

        session.setSessionId(sessionId);

        session.setUserName(
                user.getUsername()
        );

        session.setDeviceId(deviceId);

        session.setRefreshTokenHash(
                jwtService.generateSHA256(refreshToken)
        );

        session.setRevoked(false);
        session.setRefreshTokenUsedCount(0L);

        session.setExpiryDate(
                LocalDateTime.now().plusDays(30)
        );

        userSessionRepository.save(session);

        Cookie cookie =new Cookie("RefreshToken",refreshToken);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setMaxAge(1 * 60 * 60);
        response.addCookie(cookie);

        return new ResponseEntity<>( new LoginResponseDTO (accessToken,refreshToken), HttpStatus.OK);
    }

   // @Secured("CREATE_USER")
    @PreAuthorize("hasAnyAuthority('CREATE_USER','UDATE_USER')")
    //@PreAuthorize("")
    @PostMapping(path="/refresh")
    public ResponseEntity<LoginResponseDTO> refresh(String refreshToken,
                          HttpServletResponse response) {



        /**************************************************************************************
         * STEP 1
         * VALIDATE JWT
         **************************************************************************************/
        jwtService.isRefreshTokenValid(refreshToken);

        /**************************************************************************************
         * STEP 2
         * EXTRACT SESSION ID
         **************************************************************************************/
        String sessionId =
                jwtService.extractSessionId(refreshToken);

        UserSession session =
                userSessionRepository
                        .findBySessionId(sessionId).orElseThrow(()-> new CustomerNotFoundException("Session Id Doesnt Exist"));
        if (session.isRevoked()) throw new CustomerNotFoundException("Session Id no longer active");
        if (session.getRefreshTokenUsedCount()>=3) throw new CustomerNotFoundException("Refresh Token usage Limit reached");
        /**************************************************************************************
         * STEP 3
         * REUSE DETECTION
         **************************************************************************************/
        boolean validToken =
                jwtService.generateSHA256(refreshToken)
                        .equals(
                                session.getRefreshTokenHash()
                        );
        if(!validToken) {

            session.setRevoked(true);

            userSessionRepository.save(session);

            throw new RuntimeException(
                    "Refresh Token Reuse Detected"
            );
        }

        /**************************************************************************************
         * STEP 4
         * ROTATE TOKEN
         **************************************************************************************/
       /* String newRefreshToken =
                jwtService.generateRefreshJWTToken(
                        session.getUsername(),
                        session.getSessionId()

                );

        session.setRefreshTokenHash(
                jwtService.generateSHA256(
                        newRefreshToken
                )
        );

        userSessionRepository.save(session);
*/
        /**************************************************************************************
         * STEP 5
         * ISSUE NEW ACCESS TOKEN
         **************************************************************************************/
        UserDetails user =
                User.builder()
                        .username(session.getUserName())
                        .password("N/A")
                        .authorities(List.of())
                        .build();

        String newAccessToken =
                jwtService.generateJWTToken(
                        user.getUsername()

                );

        Cookie cookie =
                new Cookie(
                        "refreshToken",
                       // newRefreshToken
                        refreshToken  // dont rotate refresh token. use the same until it is linked to a valid session
                );

        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        Long existingUsageCount =session.getRefreshTokenUsedCount();
        session.setRefreshTokenUsedCount(existingUsageCount+1);

        response.addCookie(cookie);

        return new ResponseEntity<>( new LoginResponseDTO (newAccessToken,refreshToken), HttpStatus.OK);
    }
}



