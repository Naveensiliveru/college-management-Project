package in.naveenit.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.naveenit.entity.Admin;
@Repository
public interface AdminRepository  extends JpaRepository<Admin, Long>{
	
    Optional<Admin> findByEmail(String email);
    boolean existsByEmail(String email);
    
    List<Admin> findByRole(String role);
    List<Admin> findByNameContaining(String name);

}
