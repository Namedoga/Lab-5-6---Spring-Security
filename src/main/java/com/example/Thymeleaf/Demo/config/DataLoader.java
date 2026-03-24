package com.example.Thymeleaf.Demo.config;

import com.example.Thymeleaf.Demo.Model.Player;
import com.example.Thymeleaf.Demo.repository.PlayerRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {

    @Bean
    public ApplicationRunner init(PlayerRepository playerRepository, PasswordEncoder passwordEncoder) {
        return args -> {

            Player admin = playerRepository.findByEmail("admin@email.com");

            if (admin == null) {
                Player newAdmin = new Player();
                newAdmin.setName("Admin");
                newAdmin.setEmail("admin@email.com");
                newAdmin.setPassword(passwordEncoder.encode("admin123"));
                newAdmin.setRole("ADMIN");

                playerRepository.save(newAdmin);
            }
        };
    }
}