package in.naveenit.bean;

public class PetrolEngine  implements  IEngine{

	
	
	public PetrolEngine() {
		super();
		System.out.println("  petrolEngine is excuted constructor is excuted");
	}

	@Override
	public int start() {
		System.out.println("Petrol engine is Started ");
		
		return 1;
	}

}
