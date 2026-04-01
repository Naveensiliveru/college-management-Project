package com.naveenit.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.naveenit.entity.Book;
import com.naveenit.entity.BookRepo;

@Controller
public class BookController {
	@Autowired
	 private BookRepo repo;
	  
	@GetMapping("/book")
	 public ModelAndView getBookById(  @RequestParam ("id")Integer id) {
	  
		  ModelAndView   mav =    new ModelAndView();
		 
	         Optional  <Book>   FindByid= repo.findById(id);
	         
	         
	          if(FindByid.isPresent()) {
	        	  
	        	  Book bookObj=  FindByid.get();
	        	  mav.addObject("book",bookObj);
	        	  
	        	
	          }
	         mav.setViewName("index");
	         
	          
	          return mav;
	
	 }

}
