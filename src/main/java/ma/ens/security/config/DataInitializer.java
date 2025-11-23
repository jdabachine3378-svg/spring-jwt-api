package ma.ens.security.config;

import ma.ens.security.entities.Role;
import ma.ens.security.entities.User;
import ma.ens.security.repositories.RoleRepository;
import ma.ens.security.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository, RoleRepository roleRepository) {
        return args -> {

            // Create roles if not exist
            if (roleRepository.count() == 0) {
                Role adminRole = new Role(null, "ROLE_ADMIN");
                Role userRole = new Role(null, "ROLE_USER");

                roleRepository.saveAll(List.of(adminRole, userRole));
            }

            // Create admin user if not exist
            if (userRepository.count() == 0) {
                Role adminRole = roleRepository.findByName("ROLE_ADMIN");

                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword("1234"); // plain text because no encoder
                admin.setActive(true);
                admin.setRoles(List.of(adminRole));

                userRepository.save(admin);
            }

            System.out.println("✔ Base de données initialisée !");
        };
    }
}
