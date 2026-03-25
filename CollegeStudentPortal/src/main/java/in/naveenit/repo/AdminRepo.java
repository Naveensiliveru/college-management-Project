package in.naveenit.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.naveenit.entity.Admin;

public interface AdminRepo  extends JpaRepository<Admin, Long>{
  Optional<Admin> findByEmail(String email);
}
