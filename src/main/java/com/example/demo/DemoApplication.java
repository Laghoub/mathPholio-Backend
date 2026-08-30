package com.example.demo;

import com.example.demo.entite.User;
import com.example.demo.enumération.Role;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

/*
    @Bean
    CommandLineRunner start(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            User admin = new User();
            admin.setMatricule("cmpt01");
            admin.setPassword(encoder.encode("123")); // On hache le MDP
            admin.setPasswordProvisoire("123");
            admin.setRole(Role.COMPTABLE);
            admin.setNom("LAGHOUB");
            admin.setPrenom("Nassim");

            repo.save(admin);
        };
    }

*/



}
