package in.naveenit.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.naveenit.entity.Faculty;

public interface FacultyRepo  extends JpaRepository<Faculty, Long> {
	 Optional<Faculty> findByEmail(String email);
}
