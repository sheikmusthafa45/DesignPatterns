package SingletonDP;

public enum EnumSingleton {
	INSTANCE;
	 EnumSingleton() {
		System.out.println("EnumSingleton instance created");
	}
	public void showMessage() {
		System.out.println("Hello from EnumSingleton!");
	}
	// Usage example
	public static void main(String[] args) {
		EnumSingleton singleton = EnumSingleton.INSTANCE;
		singleton.showMessage();
		EnumSingleton anotherSingleton = EnumSingleton.INSTANCE;

		anotherSingleton.showMessage();
		System.out.println("Same instance? " + (singleton == anotherSingleton));
	}
}