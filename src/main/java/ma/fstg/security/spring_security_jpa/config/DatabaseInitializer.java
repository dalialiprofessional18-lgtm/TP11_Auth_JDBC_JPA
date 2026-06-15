package ma.fstg.security.spring_security_jpa.config;

import ma.fstg.security.spring_security_jpa.entities.Role;
import ma.fstg.security.spring_security_jpa.entities.User;
import ma.fstg.security.spring_security_jpa.repositories.RoleRepository;
import ma.fstg.security.spring_security_jpa.repositories.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;

@Configuration
public class DatabaseInitializer {

    @Bean
    CommandLineRunner init(
            RoleRepository roleRepo,
            UserRepository userRepo,
            BCryptPasswordEncoder encoder) {

        return args -> {

            Role adminRole = new Role();
            adminRole.setName("ROLE_ADMIN");
            roleRepo.save(adminRole);

            Role userRole = new Role();
            userRole.setName("ROLE_USER");
            roleRepo.save(userRole);

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(encoder.encode("1234"));
            admin.setActive(true);
            admin.setRoles(List.of(adminRole, userRole));

            User user = new User();
            user.setUsername("user");
            user.setPassword(encoder.encode("1111"));
            user.setActive(true);
            user.setRoles(List.of(userRole));

            userRepo.saveAll(List.of(admin, user));
        };
    }
}