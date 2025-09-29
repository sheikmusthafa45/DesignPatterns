package Factory;
//Concrete Products
public class CreditCardPayment implements Payment {
	@Override
	public void process(double amount) {
		System.out.println("Processing credit card payment: $" + amount);
	}
}
