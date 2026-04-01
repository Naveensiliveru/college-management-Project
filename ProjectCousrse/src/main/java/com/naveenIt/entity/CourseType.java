package com.naveenIt.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.Data;

@Entity
@Data
public class CourseType {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long Id;
	  private String name;
	  

}
