package SingletonDP;

//3. Eager Initialization
//
//java
public class EagerSingleton {
	// Eager initialization - created when class is loaded
	private static EagerSingleton instance = new EagerSingleton();
	private EagerSingleton() {
		System.out.println("EagerSingleton instance created");
	}
	public static EagerSingleton getInstance() {
		return instance;
	}
	public void showMessage() {
		System.out.println("Hello from EagerSingleton!");
	}
}
//Pros: Simple and thread-safe
//Cons: Instance created even if never used