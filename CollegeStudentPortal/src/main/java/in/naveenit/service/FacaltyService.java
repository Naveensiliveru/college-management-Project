package in.naveenit.service;

import java.util.Map;

import in.naveenit.dto.FacultyRegisterDto;
import in.naveenit.entity.Faculty;

public class FacaltyService {
	
	public Map<String, Object> registerFaculty(FacultyRegisterDto dto) {

	    if (frepo.findByEmail(dto.getEmail()).isPresent()) {
	        throw new RuntimeException("Email already exists");
	        
	    }
	    
	    Faculty f = new Faculty();
	    f.setName(dto.getName());
	    f.setEmail(dto.getEmail());
	    f.setPhone(dto.getPhone());
	    f.setPassword(encoder.encode(dto.getPassword()));
	    f.setDepartment(dto.getDepartment());
	    f.setDesignation(dto.getDesignation());

	    frepo.save(f);

	
	
	}
	


