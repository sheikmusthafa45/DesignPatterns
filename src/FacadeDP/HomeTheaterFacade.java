package FacadeDP;

//2. Create the Facade class
//
//java
// Facade class
class HomeTheaterFacade {
	private DvdPlayer dvdPlayer;
	private Projector projector;
	private SoundSystem soundSystem;
	private Lights lights;
	public HomeTheaterFacade(DvdPlayer dvdPlayer, Projector projector,
			SoundSystem soundSystem, Lights lights) {

		this.dvdPlayer = dvdPlayer;
		this.projector = projector;
		this.soundSystem = soundSystem;
		this.lights = lights;
	}
	public void watchMovie(String movie) {
		System.out.println("Get ready to watch a movie...");
		lights.dim(10);
		projector.on();
		projector.wideScreenMode();
		soundSystem.on();
		soundSystem.setVolume(7);
		dvdPlayer.on();
		dvdPlayer.play(movie);
	}
	public void endMovie() {
		System.out.println("Shutting down the theater...");
		dvdPlayer.off();
		soundSystem.off();
		projector.off();
		lights.on();
	}
}