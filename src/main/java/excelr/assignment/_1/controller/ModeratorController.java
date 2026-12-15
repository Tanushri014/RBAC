package excelr.assignment._1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class ModeratorController {
	
	@GetMapping("/moderator")
    public String ModeratorAccess() {
        return "Welcome Moderator! Access granted.";
    }
}
