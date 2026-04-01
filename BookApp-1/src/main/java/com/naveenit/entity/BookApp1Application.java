package com.naveenit.entity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication

@EnableJpaRepositories(basePackages = "com.naveenit.repo")

public class BookApp1Application {

	public static void main(String[] args) {
		SpringApplication.run(BookApp1Application.class, args);
	}

}
