package com.naveenit;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.naveenit.entity.Account;
import com.naveenit.entity.AccountPk;
import com.naveenit.repo.AccountRepo;

@SpringBootApplication
public class CompositePkDataJpaApplication {

	public static void main(String[] args) {
		    ConfigurableApplicationContext  t = 
		    		SpringApplication.run(CompositePkDataJpaApplication.class, args);
	        AccountRepo beans = t.getBean(AccountRepo.class);
	       
	        // setting composite key 
			/*
			 * AccountPk pk = new AccountPk(); pk.setAccNum((long) 143534545);
			 * pk.setAccType("Savings"); Account acc = new Account();
			 * acc.setHolderName("Naveen"); acc.setBranch("Khammam"); acc.setAccountPk(pk);
			 * beans.save(acc); System.out.println(" Record saved");
			 */
	        
	        AccountPk pk = new AccountPk();
		    pk.setAccNum((long) 143534545);
		    pk.setAccType("Savings");
		    
			
			  Optional <Account> findById= beans.findById(pk); if(findById.isPresent()) {
			  System.out.println(findById.get()); }
			
			/*
			 * List< Account> p = beans.getUser(); for(Account P: p) {
			 * System.out.println(p);
			 * 
			 * }
			 */
         
         
	}
}
