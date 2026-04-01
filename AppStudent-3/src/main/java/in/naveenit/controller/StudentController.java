package in.naveenit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import in.naveenit.binding.Student;

@Controller
public class StudentController {
	@GetMapping("/")
	  public  String loadIndexPage(  Model  model) {
		
		 Student  sobj = new Student();
		  model.addAttribute("student", sobj);
		
		 return " index";
		 
		  
	  }

}
