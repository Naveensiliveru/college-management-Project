package in.naveenit.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class FacultyRegisterDto {
	
	  @NotBlank(message = "Name is required")
	    private String name;

	    @Email(message = "Invalid email")
	    @NotBlank(message = "Email is required")
	    private String email;

	    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits")
	    private String phone;

	    @NotBlank(message = "Password is required")
	    private String password;

	    @NotBlank(message = "Department is required")
	    private String department;

	    @NotBlank(message = "Designation is required")
	    private String designation;


}
