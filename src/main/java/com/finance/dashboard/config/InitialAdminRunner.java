// Create a startup runner that ensures the requested admin user exists
package com.finance.dashboard.config;

import com.finance.dashboard.entity.User;
import com.finance.dashboard.enums.Role;
import com.finance.dashboard.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class InitialAdminRunner implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        String email = "vishalvana592003@gmail.com";
        String rawPassword = "vishu@123";

        if (!userRepository.existsByEmail(email)) {
            User admin = new User();
            admin.setName("Vishal V");
            admin.setEmail(email);
            admin.setPassword(passwordEncoder.encode(rawPassword));
            admin.setRole(Role.ADMIN);

            userRepository.save(admin);
            System.out.println("Created admin user: " + email);
        } else {
            System.out.println("Admin user already exists: " + email);
        }
    }
}
