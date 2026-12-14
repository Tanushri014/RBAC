package excelr.assignment._1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class AdminController {
	
	@GetMapping("/admin")
    public String adminAccess() {
        return "Welcome admin! Access granted.";
    }
}
