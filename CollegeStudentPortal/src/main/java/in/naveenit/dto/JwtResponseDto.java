package in.naveenit.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtResponseDto {
	
	 private String token;
	  private String type;
	   private Long userId;
	   private String email;
	    private String role;
	    

}
