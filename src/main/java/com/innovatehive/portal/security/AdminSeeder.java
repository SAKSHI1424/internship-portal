package com.innovatehive.portal.security;

import com.innovatehive.portal.entity.Role;
import com.innovatehive.portal.entity.User;
import com.innovatehive.portal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final String adminEmail;
    private final String adminPassword;

    public AdminSeeder(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       @Value("${admin.email:}") String adminEmail,
                       @Value("${admin.password:}") String adminPassword) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.adminEmail = adminEmail;
        this.adminPassword = adminPassword;
    }

    @Override
    public void run(String... args) {
        if (adminEmail.isBlank() || adminPassword.isBlank()) {
            return;
        }
        User user = userRepository.findByEmail(adminEmail).orElseGet(User::new);
        user.setEmail(adminEmail);
        if (user.getFullName() == null) {
            user.setFullName("Demo Admin");
        }
        if (user.getPassword() == null) {
            user.setPassword(passwordEncoder.encode(adminPassword));
        }
        user.setRole(Role.ADMIN);
        userRepository.save(user);
    }
}