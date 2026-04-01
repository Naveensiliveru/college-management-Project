package in.naveenit.bean;

public class PaymentService {

	
	 public PaymentService() {
		super();
	System.out.println("PaymentService  Contructor is excuted");
	}

	private IPayment payment;

	public PaymentService(IPayment payment) {
		super();
		this.payment = payment;
	}
	
	
	
	 public  void doPayment(double billAmt) {
		   boolean   status= payment.PaymentProcess(billAmt); 
		    if(status) {
		    	System.out.println("Recipt is printed ");
		    }else {
		    	System.out.println(" Card is declined");
		    }
		 
	 }
	 
}
