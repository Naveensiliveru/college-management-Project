package in.naveenit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.naveenit.dto.StudentRegisterDto;
import in.naveenit.entity.Student;
import in.naveenit.service.StudentService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
public class StudentController {
	
	

    @Autowired
    private StudentService studentService;
    
    @PostMapping("/register")
    public ResponseEntity<Student> register(@RequestBody StudentRegisterDto dto) {
        return ResponseEntity.ok( studentService.register(dto));
    }

    
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "Admin Access";
    }
 
  
	
	
	
	

}
