package com.ufps.examenfinal.config;

import com.ufps.examenfinal.model.User;
import com.ufps.examenfinal.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // Usuario normal
        if (userRepository.findByUsername("usuario1").isEmpty()) {
            userRepository.save(new User(
                "usuario1",
                passwordEncoder.encode("password1"),
                "ROLE_USER"
            ));
        }
        // Usuario 2 (para probar envío de mensajes entre usuarios)
        if (userRepository.findByUsername("usuario2").isEmpty()) {
            userRepository.save(new User(
                "usuario2",
                passwordEncoder.encode("password2"),
                "ROLE_USER"
            ));
        }
        // Administrador
        if (userRepository.findByUsername("admin").isEmpty()) {
            userRepository.save(new User(
                "admin",
                passwordEncoder.encode("admin123"),
                "ROLE_USER,ROLE_ADMIN"
            ));
        }

        System.out.println("=== Usuarios creados ===");
        System.out.println("  usuario1 / password1  (USER)");
        System.out.println("  usuario2 / password2  (USER)");
        System.out.println("  admin    / admin123   (ADMIN)");
        System.out.println("========================");
    }
}
