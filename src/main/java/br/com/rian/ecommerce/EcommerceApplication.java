package br.com.rian.ecommerce;

import br.com.rian.ecommerce.model.role.Role;
import br.com.rian.ecommerce.model.user.User;
import br.com.rian.ecommerce.repository.RoleRepository;
import br.com.rian.ecommerce.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@EntityScan(basePackages = "br.com.rian.ecommerce.model")
public class EcommerceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcommerceApplication.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(
			RoleRepository roleRepository,
			UserRepository userRepository,
			PasswordEncoder passwordEncoder
	) {
		return args -> {


			Role adminRole = roleRepository.findByName("ROLE_ADMIN")
					.orElseGet(() -> {
						Role role = new Role();
						role.setName("ROLE_ADMIN");
						return roleRepository.save(role);
					});

			Role userRole = roleRepository.findByName("ROLE_USER")
					.orElseGet(() -> {
						Role role = new Role();
						role.setName("ROLE_USER");
						return roleRepository.save(role);
					});

			if(userRepository.findByEmail("admin@ecommerce.com").isEmpty()){

				User admin = User.builder()
						.name("Admin")
						.email("admin@ecommerce.com")
						.password(passwordEncoder.encode("123456"))
						.role(adminRole)
						.accountNonExpired(true)
						.accountNonLocked(true)
						.credentialsNonExpired(true)
						.enabled(true)
						.build();

				userRepository.save(admin);

				System.out.println("ADMIN USER CREATED");
				System.out.println("email: admin@ecommerce.com");
				System.out.println("password: 123456");
			}
		};
	}
}