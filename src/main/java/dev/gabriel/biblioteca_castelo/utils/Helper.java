package dev.gabriel.biblioteca_castelo.utils;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
// TODO 13 CHAR VALIDATION
public class Helper {
    public static boolean isBibliotecario() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_BIBLIOTECARIO"));
    }
}
