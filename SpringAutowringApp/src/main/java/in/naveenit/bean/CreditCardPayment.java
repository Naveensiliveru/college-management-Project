package in.naveenit.bean;

public class CreditCardPayment implements IPayment {
public CreditCardPayment() {
	System.out.println("Credit Card paymentsConstructor is excuted");
}
	@Override
	public boolean PaymentProcess(double billAmt) {
	
		System.out.println(" CreditCard Payment is sucessful ");
		return true;
	}

}
