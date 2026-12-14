package excelr.assignment._1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class AuthController {
	
	
	@GetMapping("/public")
	public String defaultResponce() {
		return "default anyone can acess";
	}
	
	
	@GetMapping("/user")
	public String getUser() {
		return "user responce";
	}
	
	
	@GetMapping("/admin")
	public String getAdmin() {
		return "admin responce";
	}

}
