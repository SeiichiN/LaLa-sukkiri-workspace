package p458;

public abstract class Character {
	int hp = 100;
	String name;
	
	public Character(String name) {
		this.name = name;
	}
	
	public abstract void attack(Monster m);
}
