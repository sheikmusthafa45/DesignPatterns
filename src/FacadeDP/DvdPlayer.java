package FacadeDP;

//Subsystem 1: DVD Player
class DvdPlayer {
	public void on() {
		System.out.println("DVD Player is on");
	}
	public void play(String movie) {
		System.out.println("Playing movie: " + movie);
	}
	public void off() {
		System.out.println("DVD Player is off");
	}
}