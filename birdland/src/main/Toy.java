package main;

public abstract class Toy {
	String name;
	
	public Toy(String name) {
		this.name = name;
	}
	
	public void squawk() {
		System.out.println(this.name + "はガアガア鳴く");
	}
}
