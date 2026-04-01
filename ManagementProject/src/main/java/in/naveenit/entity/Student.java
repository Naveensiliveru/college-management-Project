package in.naveenit.entity;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
@Component
public class Student {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
	  private String name;
	    private String email;
	    private String phone;
	    private String password;
	    private String branch;
	    private Integer enrollmentYear;
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPhone() {
			return phone;
		}
		public void setPhone(String phone) {
			this.phone = phone;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getBranch() {
			return branch;
		}
		public void setBranch(String branch) {
			this.branch = branch;
		}
		public Integer getEnrollmentYear() {
			return enrollmentYear;
		}
		public void setEnrollmentYear(Integer enrollmentYear) {
			this.enrollmentYear = enrollmentYear;
		}
	    
	    
	

}
