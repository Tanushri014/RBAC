package excelr.assignment._1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class AuthController {
	
	@GetMapping("/manager")
    public String managerAccess() {
        return "Welcome Manager! Access granted.";
    }
}
