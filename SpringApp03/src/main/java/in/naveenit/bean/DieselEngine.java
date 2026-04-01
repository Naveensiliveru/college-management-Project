package in.naveenit.bean;
public class DieselEngine  implements IEngine{
	

	public DieselEngine() {
		super();
		System.out.println(" Diesel Engine constructor is generated");
	}

	@Override
	public int start() {
		System.out.println(" Diesel Engine  started");
		
		return 1;
	}
	

}
