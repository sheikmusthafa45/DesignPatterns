package FacadeDP;

//3. Client code using the Facade
//java
public class HomeTheaterTest {
	public static void main(String[] args) {
		// Create subsystem components
		DvdPlayer dvdPlayer = new DvdPlayer();

		Projector projector = new Projector();
		SoundSystem soundSystem = new SoundSystem();
		Lights lights = new Lights();
		// Create the facade
		HomeTheaterFacade homeTheater = new HomeTheaterFacade(dvdPlayer,
				projector, soundSystem, lights);
		// Use the simplified interface
		homeTheater.watchMovie("The Matrix");
		System.out.println("\nMovie is over...\n");
		homeTheater.endMovie();
	}
}
//Key Benefits
//1. Simplifies Client Code: The client doesn't need to know about all the subsystem
//components.
//
//2. Decouples Subsystems: Changes to subsystems don't affect clients as long as
//the facade interface remains the same.
//3. Provides a Single Point of Access: All interactions go through the facade.
//When to Use
//● When you want to provide a simple interface to a complex subsystem
//● When there are many dependencies between clients and implementation classes
//● When you want to layer your subsystems (facade becomes the entry point to
//each layer)
//This pattern is particularly useful in large systems where you want to minimize
//dependencies and provide a clear, easy-to-use interface.