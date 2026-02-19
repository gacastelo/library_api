package dev.gabriel.biblioteca_castelo.auth;

import dev.gabriel.biblioteca_castelo.auth.dto.AuthRequest;
import dev.gabriel.biblioteca_castelo.auth.dto.RefreshRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        return authService.loginAuth(request);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request){
        return authService.logout(request);
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshRequest request){
        return authService.refreshAuth(request);
    }

//    @GetMapping("/claim")
//    public ResponseEntity<?> getMyRoles(@RequestBody RefreshRequest request){
//        return authService.getMyRoles(request.getRefreshToken());
//    }
}

