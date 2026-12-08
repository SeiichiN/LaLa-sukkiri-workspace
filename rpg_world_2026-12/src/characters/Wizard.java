package characters;

import monsters.Monster;

public class Wizard extends Character {
	private int mp;
	private Wand wand;
	
	public Wizard(String name, int hp, int mp) {
		super(name, hp);
		this.mp = mp;
	}
	
	public void attack(Monster m) {
		System.out.println
		  (this.getName() + "は" 
		   + this.wand.getName() + "で攻撃！");
		System.out.println
		  (this.wand.getDamage() + "のダメージ");
		m.setHp(m.getHp() - this.wand.getDamage());
	}

	public int getMp() {
		return mp;
	}

	public void setMp(int mp) {
		this.mp = mp;
	}

	public Wand getWand() {
		return wand;
	}

	public void setWand(Wand wand) {
		this.wand = wand;
	}
}
