package com.bootcamp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.bootcamp.service.StudentService;

@Controller
public class StudentController {
	@Autowired
	private StudentService studentservice;

	public StudentController(StudentService studentservice) {
		super();
		this.studentservice = studentservice;
	}
	@GetMapping("/students")
	 public String  listStudents( Model model) {
		 model.addAttribute("Students", studentservice.getAllStudents() );
		 
		 
		 
		  return "Students";
		  
		 
	 }

}
