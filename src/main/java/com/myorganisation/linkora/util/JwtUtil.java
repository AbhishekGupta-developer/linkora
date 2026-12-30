package com.myorganisation.linkora.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtUtil {

    private final Long jwtExpiration;
    private final String jwtSecret;

    public JwtUtil(@Value("${jwt.expiration}") Long jwtExpiration, @Value("${jwt.secret}") String jwtSecret) {
        this.jwtExpiration = jwtExpiration;
        this.jwtSecret = jwtSecret;
    }

    // Cryptography -> Using secret key and HMAC SHA Algorithm
    private SecretKey getSigningKey() {
        System.out.println(jwtSecret);
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String username) {
        Date now = new Date();
        return Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + jwtExpiration))
//                .claim("role", "admin")
//                .claim("name", "Abhishek")
                .signWith(getSigningKey())
                .compact();
    }

}
