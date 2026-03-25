package in.naveenit.swag;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/students")

public class StudentController {
	 @Operation(summary = "Get all students")
	    @GetMapping
	    public String getAllStudents() {
	        return "All Students";
	    }
	}
	
	


