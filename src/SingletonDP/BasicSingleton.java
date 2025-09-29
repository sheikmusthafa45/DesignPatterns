package SingletonDP;

public class BasicSingleton {
	private static BasicSingleton instance;
	// Private constructor to prevent instantiation
	private BasicSingleton() {
		System.out.println("BasicSingleton instance created");
	}
	// Public method to provide access to the instance
	public static BasicSingleton getInstance() {
		if (instance == null) {
			instance = new BasicSingleton();
		}
		return instance;
	}
	public void showMessage() {
		System.out.println("Hello from BasicSingleton!");
	}
	// Test the singleton
	public static void main(String[] args) {
		BasicSingleton singleton = BasicSingleton.getInstance();
		singleton.showMessage();
		// Try to create another instance
		BasicSingleton anotherSingleton = BasicSingleton.getInstance();
		anotherSingleton.showMessage();

		// Verify both references point to the same object
		System.out.println("Same instance? " + (singleton == anotherSingleton));
	}
}