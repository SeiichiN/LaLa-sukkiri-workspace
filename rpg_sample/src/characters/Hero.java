package characters;

import monsters.Matango;

public class Hero {
	private String name;
	private int hp;
	
	public void attack(Matango m) {
		System.out.println(this.name + "の攻撃");
		System.out.println("10のダメージ");
		m.hp -= 10;
	}
}
