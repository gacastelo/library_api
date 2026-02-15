package dev.gabriel.biblioteca_castelo.config;

import dev.gabriel.biblioteca_castelo.model.emprestimo.EmprestimoStatus;
import dev.gabriel.biblioteca_castelo.model.user.User;
import dev.gabriel.biblioteca_castelo.model.user.UserRole;
import dev.gabriel.biblioteca_castelo.model.user.UserStatus;
import dev.gabriel.biblioteca_castelo.repository.EmprestimoRepository;
import dev.gabriel.biblioteca_castelo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            EmprestimoRepository emprestimoRepository
    ) {
        return args -> {

            if (userRepository.count() == 0) {

                User admin = new User();
                admin.setNome("Admin Teste");
                admin.setEmail("admin@teste.com");
                admin.setPassword(passwordEncoder.encode("123"));
                admin.setRole(UserRole.BIBLIOTECARIO);
                admin.setStatus(UserStatus.ativo);
                admin.setValidated(true);

                userRepository.save(admin);

                User basic = new User();
                basic.setNome("Glauber");
                basic.setEmail("glauber@teste.com");
                basic.setPassword(passwordEncoder.encode("123"));
                basic.setRole(UserRole.USER);
                basic.setStatus(UserStatus.ativo);
                basic.setValidated(false);

                userRepository.save(basic);
            }
        };
    }
}

