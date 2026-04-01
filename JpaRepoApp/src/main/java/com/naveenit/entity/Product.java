package com.naveenit.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

@Table(name ="Product_table")
public class Product {
	
	@Id
	 private  Integer   pId;
	  private String  pName;
	   private double   Price;

	 public Product() {
		
	}

	public Product(Integer pId, String pName, double price) {
		super();
		this.pId = pId;
		this.pName = pName;
		Price = price;
	}

	@Override
	public String toString() {
		return "Product [pId=" + pId + ", pName=" + pName + ", Price=" + Price + "]";
	}
	
	 
	    

}
