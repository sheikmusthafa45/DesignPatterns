package Factory;

//Client Code
public class PaymentProcessor {
	public static void main(String[] args) {
		PaymentFactory factory = new PaymentFactory();
		Payment payment = factory.createPayment("paypal");
		payment.process(100.50);
	}
}