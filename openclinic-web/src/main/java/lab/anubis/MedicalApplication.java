package lab.anubis;

import lab.anubis.user.model.Role;
import lab.anubis.user.model.User;
import lab.anubis.user.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@SpringBootApplication
@ComponentScan(basePackages = "lab.anubis")
@PropertySource("classpath:application.yml")
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class MedicalApplication implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(MedicalApplication.class);
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public MedicalApplication(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public static void main(String[] args) {
        SpringApplication.run(MedicalApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User user = new User();
            user.setUsername("admin");
            user.setPassword(passwordEncoder.encode("admin1234"));
            user.setFirstName("adminFirst");
            user.setLastName("adminLast");
            user.setEmail("admin@medical.cd");
            user.setRole(Role.ADMIN);
            user.setEnabled(true);
            user.setCreatedAt(LocalDateTime.now());
            user.setCreatedBy("admin");
            userRepository.save(user);
            log.info("<===== User has been saved successfully =====>");
        }
    }
}
