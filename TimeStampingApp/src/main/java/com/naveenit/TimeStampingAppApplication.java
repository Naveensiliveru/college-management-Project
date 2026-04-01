package com.naveenit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.naveenit.entity.ProductAp;
import com.naveenit.repo.PRepo;

@SpringBootApplication
public class TimeStampingAppApplication {

	public static void main(String[] args) {
		               ConfigurableApplicationContext   cts= SpringApplication.run(TimeStampingAppApplication.class, args);
	
		                         PRepo pr=cts.getBean(PRepo.class);
		                         
		         
		                          ProductAp p1 = new ProductAp();
		                           p1.setpId(101);
		                           p1.setpName("pen");
		                            p1.setPrice(50.0);
		                           
	 pr.save(p1);
	
	
	}

}
