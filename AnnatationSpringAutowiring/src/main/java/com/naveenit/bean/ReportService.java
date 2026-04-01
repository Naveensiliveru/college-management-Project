package com.naveenit.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReportService {
	
	///  @Autowired is  to perform  autowiring  annotation
	// @autowired annatation  we can use  at 3 places
	
// variable level
	// condtuctor 
	// setter method level
	
	
	@Autowired
	 private  ReportDao  dao;
	 public void generateReport() {
		 dao.getData();
		 System.out.println("Report generated");
	 }
	
	 
	
	 
	
	

}
