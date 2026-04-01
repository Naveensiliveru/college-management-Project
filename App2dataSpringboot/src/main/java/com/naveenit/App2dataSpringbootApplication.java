package com.naveenit;


import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.naveenit.entiy.MobileApp;
import com.naveenit.repo.Mobilerepo;

@SpringBootApplication
public class App2dataSpringbootApplication {

	public static void main(String[] args) throws Exception {
		      ConfigurableApplicationContext ctxt=SpringApplication.run(App2dataSpringbootApplication.class, args);
        Mobilerepo repo = ctxt.getBean(Mobilerepo.class);
        
        @SuppressWarnings("unchecked")
		List<MobileApp> mobiles =repo.findBymobilePriceGreaterThan(5000.00);
        
        for(MobileApp b: mobiles ) {
        	System.out.println(mobiles);
        
        
          MobileApp  ma = new MobileApp();
          ma.setMobileId(101);
          ma.setMobilename("redmi");
          ma.setMobilePrice(5000.0);
          ma.setMobileRam(8.0);
       
        
          ma.setMobileRelease("12/10/2001");
          
          
          MobileApp  ma2 = new MobileApp();
          ma2.setMobileId(102);
          ma2.setMobilename("samsang");
          ma2.setMobilePrice(9000.0);
          ma2.setMobileRam(8);
          ma2.setMobileRelease("12/10/2002");
          
          MobileApp ma3= new   MobileApp();
          ma3.setMobileId(103);
          ma3.setMobilename("Apple");
          ma3.setMobilePrice(10000.00);
          ma3.setMobileRam(12);
          ma3.setMobileRelease("12/1/2000");
          List<MobileApp>  mbl=  new ArrayList();
          mbl.add(ma);
          mbl.add(ma2);
          mbl.add(ma3);
          repo.saveAll(mbl);
          
          if(repo.existsById(202)) {
          repo.deleteById(202);
          }
	
	else {
		System.out.println("  No  record found");
	}
          
	 
          
		
	}
	}}


