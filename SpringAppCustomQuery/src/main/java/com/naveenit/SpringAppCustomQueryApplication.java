package com.naveenit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.naveenit.entity.User;
import com.naveenit.repo.UserRepo;

@SpringBootApplication
public class SpringAppCustomQueryApplication {

	public static void main(String[] args) {
	     ConfigurableApplicationContext   cts =  	SpringApplication.run(SpringAppCustomQueryApplication.class, args);
	
	       UserRepo    re  =cts.getBean( UserRepo.class);
	      
	       
	       


	       }
	
	}


