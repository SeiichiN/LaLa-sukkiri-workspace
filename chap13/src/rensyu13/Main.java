package rensyu13;

import p482.Hero;

public class Main {

	public static void main(String[] args) {
		Wand wand = new Wand();
		wand.setName("魔法の杖");
		
		Wizard w = new Wizard(wand);
		w.setName("アサカ");
		
		Hero h = new Hero("ミナト");
		// w.heal(h);
	}

}
