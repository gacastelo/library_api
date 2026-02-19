package dev.gabriel.biblioteca_castelo.auth;

import dev.gabriel.biblioteca_castelo.auth.dto.AuthRequest;
import dev.gabriel.biblioteca_castelo.auth.dto.AuthResponse;
import dev.gabriel.biblioteca_castelo.auth.dto.RefreshRequest;
import dev.gabriel.biblioteca_castelo.auth.dto.RefreshResponse;
import dev.gabriel.biblioteca_castelo.model.token.InvalidatedToken;
import dev.gabriel.biblioteca_castelo.repository.InvalidatedTokenRepository;
import dev.gabriel.biblioteca_castelo.service.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private final InvalidatedTokenRepository invalidatedTokenRepository;

    public AuthService(AuthenticationManager authenticationManager, JwtService jwtService, UserDetailsService userDetailsService, InvalidatedTokenRepository invalidatedTokenRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.invalidatedTokenRepository = invalidatedTokenRepository;
    }

    public ResponseEntity<AuthResponse> loginAuth(AuthRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );
        UserDetails user = userDetailsService.loadUserByUsername(request.getEmail());
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        return ResponseEntity.ok(new AuthResponse(accessToken, refreshToken));
    }

    public ResponseEntity<RefreshResponse> refreshAuth(RefreshRequest request) {
        String refreshToken = request.getRefreshToken();

        if (jwtService.isTokenExpired(refreshToken)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String email = jwtService.extractUsername(refreshToken);
        UserDetails user = userDetailsService.loadUserByUsername(email);

        String newAccessToken = jwtService.generateAccessToken(user);

        return ResponseEntity.ok(new RefreshResponse(newAccessToken));
    }

    public ResponseEntity<?> logout(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {

            String token = authHeader.substring(7);
            String jti = jwtService.extractTokenId(token);
            Date expiration = jwtService.extractExpiration(token);

            invalidatedTokenRepository.save(
                    new InvalidatedToken(jti, expiration)
            );
        }
        return ResponseEntity.ok().build();
    }

    public ResponseEntity<?> getMyRoles(String token) {
        return ResponseEntity.ok(jwtService.extractRole(token));
    }
}
