package in.naveenit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import in.naveenit.dto.AuthResponse;
import in.naveenit.dto.LoginRequest;
import in.naveenit.dto.StudentRegisterDto;
import in.naveenit.entity.Student;
import in.naveenit.repo.StudentRepository;

@Service
public class StudentService {
	
    @Autowired
     private StudentRepository srepo;
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    
    
    public Student register(StudentRegisterDto dto) {

        // 🔥 Check email already exists
        if (srepo.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
    
         Student s = new Student(); 
         s.setName(dto.getName());
        s.setEmail(dto.getEmail());
         s.setPhone(dto.getPhone());
         s.setBranch(dto.getBranch());
         s.setEnrollmentYear(dto.getEnrollmentYear());
         s.setPassword(encoder.encode(dto.getPassword()));
    
         
          return srepo.save(s);
    }
    
    
    
    
    
    public AuthResponse login(LoginRequest dto) {

        // 🔍 Find student by email
        Student s = srepo.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // 🔐 Check password
        if (!encoder.matches(dto.getPassword(), s.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        // 🎯 Return response (use JWT later if needed)
        return new AuthResponse(
                "dummy-token",
                "Bearer",
                s.getId(),
                s.getEmail(),
                s.getName(),
                
        );
    }

}
