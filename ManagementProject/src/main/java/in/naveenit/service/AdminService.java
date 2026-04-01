package in.naveenit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ch.qos.logback.core.encoder.Encoder;
import in.naveenit.dto.AdminRegisterDto;
import in.naveenit.entity.Admin;
import in.naveenit.repo.AdminRepository;

@Service
public class AdminService {
	
	@Autowired
    private AdminRepository adminRepository;
	
	   public Admin register(AdminRegisterDto dto) {

	        // Check if email already exists
	        if (adminRepository.existsByEmail(dto.getEmail())) {
	            throw new RuntimeException("Email already registered");
	        }
	        
	        Admin ad = new Admin();
	        ad.setName(dto.getName());
	        ad.setEmail(dto.getEmail());
	        ad.setPhone(dto.getPhone());
	        ad.setRole(dto.getRole());
	      ad.setPassword(dto.getPassword());
	        
	        return adminRepository.save(ad);
}
	   
}
