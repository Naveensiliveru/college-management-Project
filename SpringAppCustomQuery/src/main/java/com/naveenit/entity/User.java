package com.naveenit.entity;

import javax.persistence.Entity;

@Entity
public class User {
	
	 private  Integer  userId;
	  private String   userName;
	  private String  email;
	    private String  Location;
		public Integer getUserId() {
			return userId;
		}
		public void setUserId(Integer userId) {
			this.userId = userId;
		}
		public String getUserName() {
			return userName;
		}
		public void setUserName(String userName) {
			this.userName = userName;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getLocation() {
			return Location;
		}
		public void setLocation(String location) {
			Location = location;
		}
	    
	    

}
