package dev.gabriel.biblioteca_castelo.service;

import dev.gabriel.biblioteca_castelo.model.user.UserRole;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.UUID;

@Service
public class JwtService {

    private final String JWT_KEY = System.getenv("JWT_KEY");

    public String generateAccessToken(UserDetails user) {
        return generateToken(user, 1000 * 60 * 60); // 60 min
    }

    public String generateRefreshToken(UserDetails user) {
        return generateToken(user, 1000 * 60 * 60 * 24 * 7); // 7 dias
    }

    public String generateToken(UserDetails user, long expiration) {
        String role = user.getAuthorities()
                .stream()
                .findFirst()
                .map(auth -> auth.getAuthority().replace("ROLE_", ""))
                .orElse("USER");

        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("role", role)
                .setId(UUID.randomUUID().toString())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    public boolean isTokenValid(String token, UserDetails user) {
        final String username = extractUsername(token);
        return username.equals(user.getUsername()) && !isTokenExpired(token);
    }

    public boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }

    private Claims extractClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Key getSignKey() {
        byte[] keyBytes = JWT_KEY.getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String extractTokenId(String token) {
        return extractClaims(token).getId();
    }

    public Date extractExpiration(String token) {
        return extractClaims(token).getExpiration();
    }

    public UserRole extractRole(String token) {
        String role = extractClaims(token).get("role", String.class);

        try {
            return UserRole.valueOf(role);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Role invalida no token");
        }
    }
}

