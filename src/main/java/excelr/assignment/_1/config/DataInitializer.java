package excelr.assignment._1.config;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import excelr.assignment._1.entity.User;
import excelr.assignment._1.enums.Role;
import excelr.assignment._1.repository.UserRepository;

@Configuration
public class DataInitializer implements CommandLineRunner {

	@Autowired 
	private UserRepository userRepository;
	
	@Autowired 
	private PasswordEncoder passwordEncoder;
	@Override
	public void run(String... args) throws Exception {
		
		
		if(userRepository.findByUserName("ADMIN1").isEmpty()) {
			//create user 
			User u=new User();
			u.setRoles(Set.of(Role.ADMIN,Role.MODERATOR,Role.USER));
			u.setUserName("ADMIN1");
			u.setUserPassword(passwordEncoder.encode("1234"));
			
			userRepository.save(u);
		}
		
		if(userRepository.findByUserName("MODERATOR1").isEmpty()) {

		    User u = new User();

		    u.setRoles(Set.of(Role.MODERATOR));
		    u.setUserName("MODERATOR1");
		    u.setUserPassword(passwordEncoder.encode("1234"));

		    userRepository.save(u);
		}
		
		if(userRepository.findByUserName("USER1").isEmpty()) {

		    User u = new User();

		    u.setRoles(Set.of(Role.USER));
		    u.setUserName("USER1");
		    u.setUserPassword(passwordEncoder.encode("1234"));

		    userRepository.save(u);
		}
		
	}

}
