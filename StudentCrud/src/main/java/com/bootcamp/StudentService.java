package com.bootcamp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bootcamp.entity.Student;
import com.bootcamp.repo.StudentRepository;

@Service
public class StudentService {
	@Autowired
	 private StudentRepository repo;
	 
	 public List<Student>listAll(){
		 return repo.findAll();
	 }
	  
	  public   void save(Student studId) {
		  repo.save(studId);
		  
	  }
	   public Student get(Student  studId) {
		   return repo.findById((studId).get());
	   }
	    public void delete(Integer id) {
	    	repo.deleteById(id);
	    }
	   
	   
	 

}
