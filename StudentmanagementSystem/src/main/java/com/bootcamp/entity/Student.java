package com.bootcamp.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Table;

@Entity
@Table(name="student")
public class Student {
	@javax.persistence.Id
	
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	 private Integer Id;
	
	  private String  fristName;
	   private String lastName;
	    private  String email;
	    
	    

		
		public Student(String fristName, String lastName, String email) {
			super();
			this.fristName = fristName;
			this.lastName = lastName;
			this.email = email;
		}
		public Integer getId() {
			return Id;
		}
		public void setId(Integer id) {
			Id = id;
		}
		public String getFristName() {
			return fristName;
		}
		public void setFristName(String fristName) {
			this.fristName = fristName;
		}
		public String getLastName() {
			return lastName;
		}
		public void setLastName(String lastName) {
			this.lastName = lastName;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
	    

}
