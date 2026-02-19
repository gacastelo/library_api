package dev.gabriel.biblioteca_castelo.utils;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
public class Helper {
    public static boolean isBibliotecario() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        assert auth != null;
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("BIBLIOTECARIO"));
    }
}
