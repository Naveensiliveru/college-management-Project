package com.naveen.bean;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

public class UserImple  implements UserDao{
   private  final JdbcTemplate jdbcTemplate;

   
     public  UserImple(JdbcTemplate  jdbcTemplate) {
    	 this.jdbcTemplate  =jdbcTemplate ;
     }
   
   
	@Override
	public int save() {
		
		 String sql = " Insert Into  user";
 		return 0;
	}

	@Override
	public int update(User user) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int delete(User user) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public User findById(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<User> findAll() {
		// TODO Auto-generated method stub
		return null;
	}



}
