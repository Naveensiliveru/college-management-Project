package com.naveenit;

import java.util.Arrays;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.naveenit.entity.Book;
import com.naveenit.repo.BookRepository;

@SpringBootApplication
public class SpringDataJpaAppApplication {

	public static void main(String[] args) {
		 ConfigurableApplicationContext ctxt=   SpringApplication.run(SpringDataJpaAppApplication.class, args);
		 BookRepository  repo =  ctxt.getBean(BookRepository.class);
		
		  Iterable<Book> findAll   =   repo.findAll();
		  
		 for(Book b:findAll) {
			 System.out.println(b);
			 
		 }
		 
		 
		 
		/* Optional   <Book>    findbyId = repo.findById(103);
		  if(findbyId.isPresent()) {
			  
			  System.out.println(findbyId.get());
		  }
		 
		 
		 
		 
		// System.out.println(   "  Records  count:: "  +repo.count());
		 
		 
		 /*   boolean  status= repo.existsById(102);
		 
		  System.out.println(" Record presence "+ status);*/
		  
		 
	/*	  Book b1 = new Book();
	  b1.setBookId(102);
	    b1.setBookName("React Js");
	    b1.setBookPrice(4000.00);
	   // repo.save(b);
	    
	    Book b2 = new Book();
	    b2.setBookId(103);
	    b2.setBookName("vue js");
	    b2.setBookPrice(4000.00);
	   	    
	     // in general people write like that  
	    
	/*   List   booklist = new  ArrayList();
	   
	   booklist.add(b1);
	   booklist.add(b2);*/
	   
	    
	/* repo.saveAll(Arrays.asList(b1,b2));

	    
	    System.out.println("Record inserted");
	    
	    
	    
	       Optional <Book> findbyId= repo.findById(101);
	     
	     System.out.println(findbyId.get());*/
	     
	     
	     
		  
	}

}
