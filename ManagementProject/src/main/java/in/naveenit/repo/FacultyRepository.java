package in.naveenit.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.naveenit.entity.FacultyPersonal;
@Repository
public interface FacultyRepository  extends JpaRepository<FacultyPersonal, Long> {
	
	 Optional<FacultyPersonal> findByEmail(String email);
	 boolean existsByEmail(String email);

	

}
