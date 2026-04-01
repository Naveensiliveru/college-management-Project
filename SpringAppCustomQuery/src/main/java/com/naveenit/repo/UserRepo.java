package com.naveenit.repo;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.naveenit.entity.User;

public interface UserRepo extends CrudRepository<User, Integer> {
	
	
@Query(value="Insert Into  User (   userName,  email,  Location)" , nativeQuery= true)
public void  saveUser( String   userName, String  email, String  Location );

	
	
}
