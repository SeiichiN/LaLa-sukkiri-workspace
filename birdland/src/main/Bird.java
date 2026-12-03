package main;

public abstract class Bird {
	String name;
	
	public Bird(String name) {
		this.name = name;
	}
	
	public void squawk() {
		System.out.println(this.name + "はガアガア鳴く");
	}
}
