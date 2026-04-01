package com.naveen.bean;

import java.util.List;

public interface UserDao {
	   int  save();
	    int update(User user );
	     int delete(User user );
	      User findById(int id);
	      
	   List<User> findAll();

}
