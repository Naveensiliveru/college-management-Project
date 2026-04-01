package in.naveenit.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.naveenit.dto.StudentRegisterDto;
import in.naveenit.entity.Student;

public interface StudentRepo  extends JpaRepository<Student, Long>{
	
	Optional<Student> findByEmail(String email);
	
	
}
