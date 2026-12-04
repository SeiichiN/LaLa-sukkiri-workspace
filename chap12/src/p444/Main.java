package p444;

public class Main {

	public static void main(String[] args) {
		
		Matango m = new Matango();
		Character c = new Wizard();
		if (c instanceof Wizard) {
			Wizard w = (Wizard) c;
			w.name = "アサカ";
			w.attack(m);
			w.fireball(m);
		}

		/*
		Hero h = (Hero) c;
		h.name = "アサカ";
		h.attack(m);
		// h.fireball(m);
		*/
	}

}
