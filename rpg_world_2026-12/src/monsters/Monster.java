package monsters;

import characters.Character;

public abstract class Monster {
	private String name;
	private int hp;
	
	public Monster(String name, int hp) {
		this.name = name;
		this.hp = hp;
	}
	public abstract void attack(Character c);
	
	public void run() {
		System.out.println
		  (this.name + "は逃げ出した");
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getHp() {
		return hp;
	}
	public void setHp(int hp) {
		this.hp = hp;
	}
	

}
