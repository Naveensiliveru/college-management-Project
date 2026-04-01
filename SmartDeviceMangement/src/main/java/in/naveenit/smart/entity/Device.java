package in.naveenit.smart.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Device {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)

	 private String id;
	    private String name;
	    private String type;
	    private String status; // active/inactive
	    
	    private LocalDateTime lastActiveAt;
	    @ManyToOne
	     @JoinColumn(name = "owner_id")
	     private User owner;

}
