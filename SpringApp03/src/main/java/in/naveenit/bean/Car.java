package in.naveenit.bean;

public class Car {
	
	
	
	  public Car(IEngine eng) {
		super();
		this.eng = eng;
	}
	  
	private IEngine eng;
	
	  
	   public void setEng(IEngine eng) {
		   this.eng= eng;
		   
	   }
	 public  void  drive() {
		 int status =eng.start();
		  if(status>=1) {
			  System.out.println(" Journey started...");
			  
		  } else {
			  System.out.println(" Engine is trouble");
		  }
	 }

}
