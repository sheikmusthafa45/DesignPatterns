package SingletonDP;

//5. Serialization-Safe Singleton
//java
import java.io.Serializable;
public class SerializationSafeSingleton implements Serializable {
	private static final long serialVersionUID = 1L;
	private static SerializationSafeSingleton instance;
	private SerializationSafeSingleton() {
		System.out.println("SerializationSafeSingleton instance created");
	}
	public static synchronized SerializationSafeSingleton getInstance() {
		if (instance == null) {
			instance = new SerializationSafeSingleton();
		}
		return instance;
	}
	// This method is called immediately after an object of this class is
	//deserialized
	protected Object readResolve() {
		return getInstance();
	}
	public void showMessage() {
		System.out.println("Hello from SerializationSafeSingleton!");

	}
}
//Key Points:
//● Implements Serializable
//● Includes readResolve() method to prevent creating new instance during
//deserialization
//● Uses synchronized method for thread safety