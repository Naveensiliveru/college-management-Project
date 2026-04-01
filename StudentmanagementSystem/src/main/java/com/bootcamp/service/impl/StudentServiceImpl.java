package com.bootcamp.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bootcamp.entity.Student;
import com.bootcamp.repo.StudentRepository;
import com.bootcamp.service.StudentService;
@Service
public class StudentServiceImpl  implements StudentService{

	@Autowired
	 private  StudentRepository studrepo;
	
	
	

	public StudentServiceImpl(StudentRepository studrepo) {
		super();
		this.studrepo = studrepo;
	}

	
	@Override
	public List<Student> getAllStudents() {
	
		return studrepo.findAll();
	}



}
