package excelr.assignment._1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class UserController {
	
	@GetMapping("/user")
    public String userAccess() {
        return "Welcome User! Access granted.";
    }
}
