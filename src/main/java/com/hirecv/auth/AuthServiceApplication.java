package com.hirecv.auth;

import com.hirecv.auth.entity.User;
import com.hirecv.auth.enums.UserRole;
import com.hirecv.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

@SpringBootApplication
public class AuthServiceApplication implements CommandLineRunner {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public static void main(String[] args) {
		SpringApplication.run(AuthServiceApplication.class, args);
	}

	@Override
	@Transactional
	public void run(String... args) throws Exception {
		// SUPER_ADMIN default credentials
		String superAdminEmail = "superadmin@saasportal.com";
		String superAdminPassword = "SuperAdmin@123";

		// Check if SUPER_ADMIN already exists
		if (userRepository.findByUserEmail(superAdminEmail).isEmpty()) {
			User superAdmin = new User();
			superAdmin.setUserEmail(superAdminEmail);
			superAdmin.setUserPassword(passwordEncoder.encode(superAdminPassword));
			superAdmin.setFirstName("Super");
			superAdmin.setLastName("Admin");
			superAdmin.setUserRole(UserRole.SUPER_ADMIN);
			superAdmin.setIsActive(true);
			superAdmin.setIsEmailVerified(true);

			userRepository.save(superAdmin);
			System.out.println("SUPER_ADMIN created: " + superAdminEmail);
		} else {
			System.out.println("SUPER_ADMIN already exists: " + superAdminEmail);
		}
	}
}
