package com.naveenIt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringAppFristApplication {

	public static void main(String[] args) {
		   ConfigurableApplicationContext ctx =SpringApplication.run(SpringAppFristApplication.class, args);
	
	System.out.println(ctx.getClass().getName());
	
	}
	 @GetMapping("/welcome")
	  public String Welcome() {
		return "Welcome to Singles Party";
	 }

}
