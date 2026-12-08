package main;

import characters.Hero;
import characters.Sword;
import characters.Wand;
import characters.Wizard;
import monsters.Goblin;
import monsters.Matango;

public class Main {

	public static void main(String[] args) {
		Sword sword = new Sword("炎の剣", 10);
		Hero h = new Hero("ミナト", 100);
		h.setSword(sword);
		
		Wand wand = new Wand("魔法の杖", 10);
		Wizard w = new Wizard("アサカ", 100, 50);
		w.setWand(wand);
		
		Matango m = new Matango("おばけキノコ", 50, 'A');
		Goblin g = new Goblin("ゴブリン", 70);
		
		h.attack(m);
		w.attack(g);
		m.attack(h);
		g.attack(w);
		m.run();
		g.run();
		h.run();
		w.run();

	}

}
