package in.ashokit.beans;

public class CreditCardPayment implements IPayment {
	

	public CreditCardPayment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public boolean processPayment(double billAmt) {
		System.out.println("CreditCardPayment Sucessfull");
		return true;
	}

}
