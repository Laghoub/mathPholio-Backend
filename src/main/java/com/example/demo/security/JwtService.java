package com.example.demo.security;

import com.example.demo.entite.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    // 1. Utilise une phrase longue (au moins 32 caractères)
    private final String SECRET_STRING = "ma_phrase_secrete_tres_longue_pour_le_projet_sls_portal_2026";

    // 2. Génère la clé de manière sécurisée
    private Key getSigningKey() {
        byte[] keyBytes = SECRET_STRING.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(User user) {
        return Jwts.builder()
                .setSubject(user.getMatricule())
                .claim("role", user.getRole().name())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256) // Utilise la méthode ici
                .compact();
    }
}
