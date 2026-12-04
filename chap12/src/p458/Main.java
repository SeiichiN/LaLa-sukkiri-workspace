package p458;

public class Main {

	public static void main(String[] args) {
		Hero h = new Hero();
		Slime s = new Slime();
		Goblin g = new Goblin();
		DeathBat d = new DeathBat();
		h.attack(s);
		h.attack(g);
		h.attack(d);
	}

}
