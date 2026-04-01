package in.naveenit.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import in.naveenit.dto.AdminRegisterDto;
import in.naveenit.entity.Admin;
import in.naveenit.repo.AdminRepo;

public class AdminService {
	
	 @Autowired
	    private AdminRepo arepo;

	    @Autowired
	    private PasswordEncoder encoder;

	    public Map<String, Object> registerAdmin(AdminRegisterDto dto) {

	        // ✅ Email check
	        if (arepo.findByEmail(dto.getEmail()).isPresent()) {
	            throw new RuntimeException("Email already exists");
	        }

	        // ✅ Create entity
	        Admin a = new Admin();
	        a.setName(dto.getName());
	        a.setEmail(dto.getEmail());
	        a.setPhone(dto.getPhone());
	        a.setPassword(encoder.encode(dto.getPassword()));
	        a.setRole(dto.getRole());

	        // ✅ Save
	        arepo.save(a);

	        // ✅ Response
	        return Map.of(
	                "id", a.getId(),
	                "name", a.getName(),
	                "email", a.getEmail(),
	                "role", "ADMIN"
	        );
	    }
	    
	    
	

}
