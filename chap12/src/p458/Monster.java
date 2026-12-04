package p458;

public abstract class Monster {
	int hp = 100;
	String name;
	
	public Monster(String name) {
		this.name = name;
	}
	
	public abstract void run();
}
