package monsters;

import characters.Hero;

public class Matango {
	private int hp;
	private char suffix;
	
	public void attack(Hero h) {
		System.out.println
		  ("お化けキノコ" + suffix + "の攻撃");
		System.out.println("5のダメージ");
		h.hp -= 5;
	}
}
