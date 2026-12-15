package excelr.assignment._1.security;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import excelr.assignment._1.entity.User;
import excelr.assignment._1.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	
	
	@Autowired 
	private UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User u=userRepository.findByUserName(username).orElseThrow(()->new UsernameNotFoundException("user not found "));
		
		//return user from repository into the suitable userdetailsservice user 
		
		
		
		
		return org.springframework.security.core.userdetails.User
		        .withUsername(u.getUserName())
		        .password(u.getUserPassword())
		        .authorities(u.getRoles().stream().map(role->new SimpleGrantedAuthority("ROLE_"+role.name())).toList())
		        .build();
	}
	
	

}
