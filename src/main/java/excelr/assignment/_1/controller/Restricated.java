package excelr.assignment._1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Restricated {
	@GetMapping("/restrict")
    public String restrictAccess() {
        return "no Access granted.";
    }

}
