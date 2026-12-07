package in.trueid.employeeapi.employeeapi.config;

import in.trueid.employeeapi.employeeapi.entity.Role;
import in.trueid.employeeapi.employeeapi.entity.User;
import in.trueid.employeeapi.employeeapi.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            createIfMissing(userRepository, passwordEncoder, "admin", "admin123", Role.ROLE_ADMIN);
            createIfMissing(userRepository, passwordEncoder, "hr", "hr123", Role.ROLE_HR);
            createIfMissing(userRepository, passwordEncoder, "emp", "emp123", Role.ROLE_EMPLOYEE);
        };
    }

    private void createIfMissing(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            String username,
            String rawPassword,
            Role role
    ) {
        if (!userRepository.existsByUsername(username)) {
            User user = new User(username, passwordEncoder.encode(rawPassword), role, true);
            userRepository.save(user);
        }
    }
}