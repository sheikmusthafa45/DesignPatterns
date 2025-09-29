package SingletonDP;

//2. Thread-Safe Implementations
//
//2.1 Synchronized Method
///java
public class ThreadSafeSingleton {
	private static ThreadSafeSingleton instance;
	private ThreadSafeSingleton() {
		System.out.println("ThreadSafeSingleton instance created");
	}
	// Synchronized method to ensure thread safety
	public static synchronized ThreadSafeSingleton getInstance() {
		if (instance == null) {
			instance = new ThreadSafeSingleton();
		}
		return instance;
	}
	public void showMessage() {
		System.out.println("Hello from ThreadSafeSingleton!");
	}
}
//Pros: Simple and thread-safe
//Cons: Performance overhead due to synchronization
