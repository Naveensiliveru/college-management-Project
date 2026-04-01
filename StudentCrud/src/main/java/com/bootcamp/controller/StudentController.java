package com.bootcamp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.bootcamp.StudentService;
import com.bootcamp.entity.Student;

@Controller
public class StudentController {
@Autowired
 private StudentService studservice;

@GetMapping("/")

 public String  viewHomepage(Model model) {
	 List <Student>liststud = studservice.listAll();
	 model.addAttribute("liststud" , liststud);
	 
	 return "index";
 }


@GetMapping()
 public  String add(Model model) {
	 model.addAttribute("student", new Student());
	 return "new";
 }
 

}
