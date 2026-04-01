package in.naveenit.smart.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.naveenit.smart.entity.User;

public interface UserRepo extends JpaRepository<User, String> {

User findByEmail(String email);
	 
	 
}
