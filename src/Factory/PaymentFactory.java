package Factory;

//Simple Factory
public class PaymentFactory {
public Payment createPayment(String type) {
 switch (type) {
case "creditcard" : new CreditCardPayment();
case "paypal" : new PayPalPayment();
case "crypto" : new CryptoPayment();
default : throw new IllegalArgumentException("Unknown payment type");
}
}
}