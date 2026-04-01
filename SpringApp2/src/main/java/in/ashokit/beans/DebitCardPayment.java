package in.ashokit.beans;

public class DebitCardPayment implements IPayment {
	

	public DebitCardPayment() {
	
	}

	public boolean processPayment(double billAmt) {
	System.out.println(" DebitCardPayment is sucessfull");
	
		return true;
	}
	

}
