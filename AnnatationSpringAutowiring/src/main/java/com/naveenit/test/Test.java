package com.naveenit.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.naveenit.AppConfig;
import com.naveenit.bean.ReportService;

public class Test {
	
	public static void main(String[] args) {
	ApplicationContext  context= new   AnnotationConfigApplicationContext(AppConfig.class);	
		 
		 ReportService  service =context.getBean(ReportService.class);
		  service.generateReport();
	}

}
