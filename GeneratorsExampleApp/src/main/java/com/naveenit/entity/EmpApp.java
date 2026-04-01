package com.naveenit.entity;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import lombok.Data;
@Entity
@Data
public class EmpApp {
	
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.TABLE)
	 private  Integer  empId;
	  private String  empName;
	   private Double  empSalary;
	    private String  empGender;
	     private String dept;
	   
	     
	     @CreationTimestamp
	     @Column(name = "date_created"  )
	     private LocalDate datecreated;
	     
	     @UpdateTimestamp
	     @Column(name =" last_update" )
	     private LocalDate lastUpdated;

		public Integer getEmpId() {
			return empId;
		}

		public void setEmpId(Integer empId) {
			this.empId = empId;
		}

		public String getEmpName() {
			return empName;
		}

		public void setEmpName(String empName) {
			this.empName = empName;
		}

		public Double getEmpSalary() {
			return empSalary;
		}

		public void setEmpSalary(Double empSalary) {
			this.empSalary = empSalary;
		}

		public String getEmpGender() {
			return empGender;
		}

		public void setEmpGender(String empGender) {
			this.empGender = empGender;
		}

		public String getDept() {
			return dept;
		}

		public void setDept(String dept) {
			this.dept = dept;
		}

		public LocalDate getDatecreated() {
			return datecreated;
		}

		public void setDatecreated(LocalDate datecreated) {
			this.datecreated = datecreated;
		}

		public LocalDate getLastUpdated() {
			return lastUpdated;
		}

		public void setLastUpdated(LocalDate lastUpdated) {
			this.lastUpdated = lastUpdated;
		}
	     
	 
	     
	     

}
 