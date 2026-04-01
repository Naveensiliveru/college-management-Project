package com.naveenit.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.naveenit.entiy.MobileApp;

public interface Mobilerepo<T>  extends  CrudRepository<MobileApp, Integer>{
	

// elect*from book where book_price >:price

	public List<MobileApp> findBymobilePriceGreaterThan(double price);

	 
	  public List<MobileApp> findbyBooklessthan( double price);
	
	 public List<MobileApp> findbymobileName(String mobileName);
	 
}
