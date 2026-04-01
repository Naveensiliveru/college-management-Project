package in.naveenit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.naveenit.dto.AuthResponse;
import in.naveenit.dto.FacultyRegisterDto;
import in.naveenit.dto.LoginRequest;
import in.naveenit.entity.FacultyPersonal;
import in.naveenit.repo.FacultyRepository;
import jakarta.websocket.Encoder;
@Service
public class FacultyService {
	
	@Autowired
	 private  FacultyRepository frepo;
	 public FacultyPersonal register(FacultyRegisterDto dto) {
		 
		  if (frepo.existsByEmail(dto.getEmail())) {
		        throw new RuntimeException("Email already exists");
		    }

	        
	        FacultyPersonal fa = new FacultyPersonal();
	        fa.setName(dto.getName());
	        fa.setEmail(dto.getEmail());
	        fa.setPhone(dto.getPhone());
	        fa.setDepartment(dto.getDepartment());
	        fa.setDesignation(dto.getDesignation());
			return frepo.save(fa);

}
	 
	 
	 
	 public AuthResponse login(LoginRequest dto) {

	        // 🔍 find faculty by email
	        FacultyPersonal f = frepo.findByEmail(dto.getEmail())
	                .orElseThrow(() -> new RuntimeException("Faculty not found"));

	        // 🔐 check password
	        if (!Encoder.matches(dto.getPassword(), f.getPassword())) {
	            throw new RuntimeException("Invalid credentials");
	        }

	        // 🎯 create response (you can replace token with JWT later)
	        return new AuthResponse(
	                "dummy-token",
	                "Bearer",
	                f.getId(),
	                f.getEmail(),
	                f.getName(), 
	               
	        );
	}
	 
}


