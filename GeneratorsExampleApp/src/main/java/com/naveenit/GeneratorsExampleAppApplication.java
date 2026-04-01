package com.naveenit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.naveenit.entity.EmpApp;
import com.naveenit.repo.EmpRepo;

@SpringBootApplication
public class GeneratorsExampleAppApplication {

	public static void main(String[] args) {
	                ConfigurableApplicationContext  cts =	SpringApplication.run(GeneratorsExampleAppApplication.class, args);
	
	         EmpRepo cs =  cts.getBean(EmpRepo.class);
	         
	       EmpApp e1 = new EmpApp();   
			/* e1.setEmpId(102); */
	       e1.setEmpName("shruthi");
	       e1.setEmpSalary(90000.0);
	       e1.setDept("teamLeader");
	       e1.setEmpGender(" fe-male");
	       
	          e1=  cs.save(e1);
	          System.out.println(" record inserted");
	          
	     
	          
	
	
	}

}
