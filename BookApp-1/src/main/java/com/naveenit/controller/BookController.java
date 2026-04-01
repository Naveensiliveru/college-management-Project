package com.naveenit.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.naveenit.entity.Book;

import com.naveenit.repo.BookRepository;

@Controller
public class BookController {
	@Autowired
	 private  BookRepository  repo;
	@GetMapping("/ book")
	// public ModelAndView getBookById( @RequestParam("id")Integer id) {
   public String  getBookById( @RequestParam("id")Integer id , Model  model) {
		//  ModelAndView  mav = new ModelAndView();
		  
		   Optional<Book> findById = repo.findById(id);
		    
		    if( findById.isPresent()) {
		   
		    	 Book  bookObj =findById.get();
		    	 
		    	  model.addAttribute("book", bookObj);
		    	//   mav.addObject("book", bookObj);	
		    }
		    // mav.setViewName("Index");
		     //return mav;
		  
		     return " Index";
	 }
	 
	 
	  

}
