package in.naveenit.bean;

public class DebitCardPayment   implements IPayment{

	
	public DebitCardPayment() {
	System.out.println(" DebitCardPayment Contructor Excuted  ");
	}
	@Override
	public boolean PaymentProcess(double billAmt) {
	System.out.println(" DebitCardPayment is Sucessful");
		return true;
	}

}
