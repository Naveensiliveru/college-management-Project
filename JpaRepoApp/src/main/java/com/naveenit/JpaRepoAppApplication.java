package com.naveenit;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Sort;

import com.naveenit.entity.Product;
import com.naveenit.repo.ProductRepo;

@SpringBootApplication
public class JpaRepoAppApplication {

	public static void main(String[] args) {
	               ConfigurableApplicationContext cts =	SpringApplication.run(JpaRepoAppApplication.class, args);
	               ProductRepo p= cts.getBean(ProductRepo.class);
	        Product p1 = new Product(101,"Shirt", 1500.00 );
	        Product p2 = new Product( 102, "mobile", 75000.00);
	           Product p3 = new Product(103, "fruits", 10000);
	            Product p4 = new Product (104, "CupBoard", 15000.00);
	             p.saveAll(Arrays.asList(p1,p2, p3,p4));
	             
	             System.out.println("record saved");
	             
	                    
					/*
					 * 
					 * Sort sort = Sort.by("pName", "price").ascending();
					 * 
					 * List<Product> e1 = p.findAll(sort); e1.forEach(System.out:: println);
					 */
	               
	                
	               // System.out.println( p.getClass().getName());
	               
	
	
	}

}
