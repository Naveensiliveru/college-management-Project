package in.naveenit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.naveenit.dto.AdminRegisterDto;
import in.naveenit.entity.Admin;
import in.naveenit.service.AdminService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/admin")
public class AdminController {
	@Autowired
	
	 private AdminService adservice;
	@PostMapping(" /register")
	 public Admin register(@RequestBody AdminRegisterDto dto) {
	        return  adservice.register(dto);
	    }
	 
	
	@PreAuthorize("hasAnyRole('FACULTY','ADMIN')")
	@GetMapping("/faculty/data")
	public String facultyData() {
	    return "Faculty Access";
	}

}
