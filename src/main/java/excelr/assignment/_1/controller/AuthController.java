package excelr.assignment._1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class AuthController {
	
	@GetMapping("/health")
    public String healthAccess() {
        return "Welcome health! Access granted.";
    }
}
