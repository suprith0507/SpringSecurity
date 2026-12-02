package com.example.SpringSecurity.configs;

import com.example.SpringSecurity.entities.CustomerEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.validation.Valid;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JWTService {

    @Value("${jwt.access.secret.key}")
    private String acessSecretkey;

    @Value("${jwt.refresh.secret.key}")
    private String refreshSecretkey;

    @Value("${jwt.access.expiration}")
    private Long accessExpiry;

    @Value("${jwt.refresh.expiration}")
    private Long refreshExpiry;

    public String generateJWTToken(String username){



        return Jwts.builder()
                .subject(username)
                .claim("token_type", "ACCESS")
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+accessExpiry))
                .signWith(getSecretKey(acessSecretkey))
                .compact();
    }

    public String generateRefreshJWTToken(String username,String sessionId){



        return Jwts.builder()
                .subject(username)
                .claim("token_type", "REFRESH")
                .claim("sessionId", sessionId)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+refreshExpiry))
                .signWith(getSecretKey(refreshSecretkey))
                .compact();
    }

    private SecretKey getSecretKey( String secretkey){
        byte[] keyBytes =
                Decoders.BASE64.decode(secretkey);

        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String extractUserNamefromToken(String token)
    {
        return Jwts.parser()
                .verifyWith(getSecretKey( acessSecretkey))
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public String extractUserNamefromRefreshToken(String token)
    {
        return Jwts.parser()
                .verifyWith(getSecretKey( refreshSecretkey))
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public String extractSessionId(String refreshToken) {

        return extractRefreshClaims(refreshToken)
                .get("sessionId", String.class);
    }
    public Boolean isTokenExpired(String token)
    {
        Date currentDate =new Date();
        return    currentDate.after (Jwts.parser()
                .verifyWith(getSecretKey(acessSecretkey ))
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration());
    }

    public Boolean isRefreshTokenExpired(String token)
    {
        Date currentDate =new Date();
        return    currentDate.after (Jwts.parser()
                .verifyWith(getSecretKey(refreshSecretkey ))
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration());
    }

    public boolean isTokenValid(
            String token,
            UserDetails userDetails) {
        Claims claims = extractAccessClaims(token);
        String username =
                extractUserNamefromToken(token);

        return username.equals(userDetails.getUsername())
                &&
                !isTokenExpired(token) && "ACCESS".equals(
                claims.get("token_type"));
    }

    public boolean isRefreshTokenValid(
            String token
            ) {

        Claims claims = extractRefreshClaims(token);
        String username =
                extractUserNamefromToken(token);


        return (!isRefreshTokenExpired(token) && "REFRESH".equals(
                claims.get("token_type")));
    }

    public Claims extractAccessClaims(String token) {

        return Jwts.parser()
                .verifyWith(getSecretKey(acessSecretkey))
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public Claims extractRefreshClaims(String token) {

        return Jwts.parser()
                .verifyWith(getSecretKey(refreshSecretkey))
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }



    public String generateSHA256(String value) {

        try {

            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] hash =
                    digest.digest(
                            value.getBytes(StandardCharsets.UTF_8)
                    );

            return HexFormat.of().formatHex(hash);

        } catch (Exception ex) {

            throw new RuntimeException(ex);
        }
    }
}
