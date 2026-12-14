package excelr.assignment._1.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import excelr.assignment._1.entity.Admin;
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
			Admin u=new Admin();
			u.setRole("ADMIN");
			u.setUserName("ADMIN1");
			u.setUserPassword(passwordEncoder.encode("1234"));
			
			userRepository.save(u);
		}
		
		if(userRepository.findByUserName("USER1").isEmpty()) {

		    Admin u = new Admin();

		    u.setRole("USER");
		    u.setUserName("USER1");
		    u.setUserPassword(passwordEncoder.encode("1234"));

		    userRepository.save(u);
		}
		
	}

}
