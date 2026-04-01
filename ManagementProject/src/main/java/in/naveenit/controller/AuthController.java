package in.naveenit.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import in.naveenit.dto.AdminAndLoginDto;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
public class AuthController {
	
	 @PostMapping("/login")
	    public String login(@RequestBody AdminAndLoginDto dto) {
	        return "Login API coming with JWT...";
	    }

}
