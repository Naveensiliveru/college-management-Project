package in.naveenit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.naveenit.dto.FacultyRegisterDto;

import in.naveenit.entity.FacultyPersonal;
import in.naveenit.service.FacultyService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/faculty")
public class FacultyController {
	
	 @Autowired
	    private FacultyService facultyService;
	    @PostMapping("/register")
	    public ResponseEntity<FacultyPersonal> register(@RequestBody FacultyRegisterDto dto) {
	        return ResponseEntity.ok( facultyService.register(dto));
	    }

	

}
