package rensyu13;

import p482.Hero;

public class Wizard {
	private int hp;
	private int mp;
	private String name;
	private Wand wand;
	
	public Wizard(Wand wand) {
		this.setWand(wand);
	}
	
	public void setHp(int hp) {
		if (hp < 0) {
			hp = 0;
		}
		this.hp = hp;
	}
	
	public void setMp(int mp) {
		if (mp < 0) {
			throw new IllegalArgumentException
			    ("mpはゼロ以上です");
		}
		this.mp = mp;
	}
	
	public void setWand(Wand wand) {
		if (wand == null) {
			throw new IllegalArgumentException
			    ("杖がnullです。");
		}
		this.wand = wand;
	}
	
	public void setName(String name) {
		if (name.length() < 3) {
			throw new IllegalArgumentException
			    ("名前は3文字以上です");
		}
		this.name = name;
	}
	
	public void heal(Hero h) {
		int basePoint = 10;
		int recovPoint = (int)(basePoint + this.wand.getPower());
		h.setHp(h.getHp() + recovPoint);
		System.out.println
		    (h.getName() + "のHPを" + recovPoint + "回復した");
	}
}
